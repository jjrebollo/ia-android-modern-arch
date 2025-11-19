package com.example.modernarch.data

interface UserRepository {
    suspend fun saveUser(username: String)
    suspend fun getLastUser(): UserEntity?
}

class UserRepositoryImpl(private val dao: UserDao) : UserRepository {
    override suspend fun saveUser(username: String) {
        dao.insert(UserEntity(username = username))
    }

    override suspend fun getLastUser(): UserEntity? = dao.getLastUser()
}
