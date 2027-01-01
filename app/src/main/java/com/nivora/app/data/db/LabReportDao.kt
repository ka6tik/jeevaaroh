package com.nivora.app.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nivora.app.data.db.entities.LabBiomarkerEntity
import com.nivora.app.data.db.entities.LabReportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LabReportDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: LabReportEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBiomarkers(markers: List<LabBiomarkerEntity>)

    @Query("SELECT * FROM lab_reports WHERE userId = :userId ORDER BY reportDateMs DESC")
    fun reportsForUser(userId: String): Flow<List<LabReportEntity>>

    @Query("SELECT * FROM lab_biomarkers WHERE reportId = :reportId ORDER BY name ASC")
    fun biomarkersForReport(reportId: String): Flow<List<LabBiomarkerEntity>>

    @Query("DELETE FROM lab_reports WHERE id = :id")
    suspend fun deleteReport(id: String)
}
