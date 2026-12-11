
cat << 'EOF' > app/src/main/java/com/example/airapp/data/local/dao/CustomerDao.kt
package com.example.airapp.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.example.airapp.data.local.entity.CustomerEntity

@Dao
interface CustomerDao {
    @Insert
    suspend fun insert(customer: CustomerEntity)

    @Update
    suspend fun update(customer: CustomerEntity)

    @Delete
    suspend fun delete(customer: CustomerEntity)

    @Query("SELECT * FROM customers ORDER BY name")
    suspend fun getAll(): List<CustomerEntity>

    @Query("SELECT * FROM customers WHERE isActive = 1 ORDER BY name")
    suspend fun getActive(): List<CustomerEntity>

    @Query("UPDATE customers SET isActive = 0 WHERE id = :customerId")
    suspend fun deactivate(customerId: Long)

    @Query("UPDATE customers SET isActive = 1 WHERE id = :customerId")
    suspend fun reactivate(customerId: Long)

    @Query("SELECT * FROM customers WHERE isActive = 0 ORDER BY name")
    suspend fun getInactive(): List<CustomerEntity>
}
EOF
