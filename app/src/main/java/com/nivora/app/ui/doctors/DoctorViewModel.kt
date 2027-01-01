package com.nivora.app.ui.doctors

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nivora.app.data.db.DoctorDao
import com.nivora.app.data.db.entities.DoctorEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class DoctorViewModel @Inject constructor(
    private val dao: DoctorDao
) : ViewModel() {

    private val _cityFilter = MutableStateFlow("")
    val cityFilter = _cityFilter.asStateFlow()

    val doctors = _cityFilter
        .flatMapLatest { city -> dao.searchByCity(city) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favorites = dao.favorites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init { seedDoctors() }

    fun setCity(c: String) { _cityFilter.value = c }

    fun toggleFavorite(doctor: DoctorEntity) {
        viewModelScope.launch { dao.setFavorite(doctor.id, !doctor.isFavorite) }
    }

    private fun seedDoctors() {
        viewModelScope.launch {
            dao.insertAll(SAMPLE_DOCTORS)
        }
    }

    companion object {
        private val SAMPLE_DOCTORS = listOf(
            DoctorEntity("dr001","Dr. Priya Sharma","Dietitian & Nutritionist","Sharma Wellness Clinic","Bengaluru","9800000001",true,4.8f,312,400,true,"Kannada, Hindi, English",false),
            DoctorEntity("dr002","Dr. Rajesh Iyer","Endocrinologist (Diabetes)","Apollo Spectra","Chennai","9800000002",true,4.7f,509,600,true,"Tamil, English",false),
            DoctorEntity("dr003","Dr. Sunita Patel","Cardiologist","Medanta","Ahmedabad","9800000003",true,4.9f,728,800,false,"Gujarati, Hindi, English",false),
            DoctorEntity("dr004","Dr. Anil Mehta","General Physician","City Care Clinic","Mumbai","9800000004",true,4.5f,214,300,true,"Marathi, Hindi, English",false),
            DoctorEntity("dr005","Dr. Kavitha Rao","Dietitian & Nutritionist","Rao Nutrition Centre","Hyderabad","9800000005",true,4.6f,187,350,true,"Telugu, Hindi, English",false),
            DoctorEntity("dr006","Dr. Suresh Nair","Gastroenterologist","KIMS Hospital","Thiruvananthapuram","9800000006",true,4.7f,392,700,false,"Malayalam, English",false),
            DoctorEntity("dr007","Dr. Meena Gupta","Nutritionist & Wellness Coach","Gupta Wellness","Delhi","9800000007",true,4.4f,156,300,true,"Hindi, Punjabi, English",false),
            DoctorEntity("dr008","Dr. Arjun Reddy","Internal Medicine","Yashoda Hospital","Hyderabad","9800000008",true,4.8f,621,500,true,"Telugu, Hindi, English",false),
            DoctorEntity("dr009","Dr. Lalitha Krishnan","Thyroid & Endocrine","Manipal Hospital","Bengaluru","9800000009",true,4.6f,280,600,true,"Kannada, Tamil, English",false),
            DoctorEntity("dr010","Dr. Vikram Singh","Sports Medicine & Fitness","AIIMS","Delhi","9800000010",true,4.9f,445,800,false,"Hindi, English",false),
            DoctorEntity("dr011","Dr. Fatima Shaikh","Dietitian","Kokilaben Hospital","Mumbai","9800000011",true,4.5f,199,400,true,"Urdu, Hindi, English",false),
            DoctorEntity("dr012","Dr. Ramesh Choudhary","General Physician","Fortis","Jaipur","9800000012",false,4.2f,89,200,false,"Hindi, Rajasthani",false)
        )
    }
}
