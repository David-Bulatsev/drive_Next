package com.example.mobiledevelopmentapp1.data.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "email")
    val email: String,

    @ColumnInfo(name = "password")
    val password: String,

    @ColumnInfo(name = "surname")
    val surname: String,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "patronymic")
    val patronymic: String?,

    @ColumnInfo(name = "birth_date")
    val birthDate: String,

    @ColumnInfo(name = "gender")
    val gender: String,

    @ColumnInfo(name = "license_number")
    val licenseNumber: String,

    @ColumnInfo(name = "issue_date")
    val issueDate: String,

    @ColumnInfo(name = "profile_photo")
    val profilePhotoUri: String?,

    @ColumnInfo(name = "license_photo")
    val licensePhotoUri: String?,

    @ColumnInfo(name = "passport_photo")
    val passportPhotoUri: String?,

    @ColumnInfo(name = "registration_date")
    val registrationDate: String = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
)