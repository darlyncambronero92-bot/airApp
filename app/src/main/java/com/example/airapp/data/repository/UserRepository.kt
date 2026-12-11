package com.example.airapp.data.repository

import com.example.airapp.data.local.dao.UserDao
import com.example.airapp.data.local.entity.UserEntity
import com.example.airapp.security.PasswordHasher

class UserRepository (private val userDao: UserDao) {
    suspend fun insertUser(user: UserEntity) {
        userDao.insert(user)
    }

    suspend fun findByEmail (email: String): UserEntity? {
        val normalizedEmail = email.trim().lowercase()
        return userDao.findByEmail(normalizedEmail)
    }

    suspend fun authenticate(
        email: String,
        password: String
    ): UserEntity? {
        val normalizedEmail = email.trim().lowercase()
        val user = userDao.findByEmail(normalizedEmail)
            ?: return null

        if (!user.isActive) return null

        val passwordIsValid =
            PasswordHasher.verify(
                password,
                user.passwordHash
            )

        return if (passwordIsValid) {
            user
        } else {
            null
        }
    }
}