package com.example.dreamcycle.data.auth

import android.os.Build
import androidx.annotation.RequiresApi
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

data class UserData(
    val uid: String,
    val email: String,
    val displayName: String? = null,
    val dateOfBirth: String? = null
)

class AuthService @Inject constructor(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {
    val currentUser: FirebaseUser?
        get() = auth.currentUser

    suspend fun signUp(
        email: String,
        password: String,
        displayName: String,
        dateOfBirth: String
    ): Result<UserData> {
        return try {
            val authResult = auth.createUserWithEmailAndPassword(email, password).await()
            val user = authResult.user ?: throw Exception("User creation failed")

            val userData = UserData(
                uid = user.uid,
                email = user.email!!,
                displayName = displayName,
                dateOfBirth = dateOfBirth
            )

            firestore.collection("users").document(user.uid).set(userData).await()
            Result.success(userData)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    suspend fun signIn(email: String, password: String): Result<UserData> {
        return try {
            val authResult = auth.signInWithEmailAndPassword(email, password).await()
            val user = authResult.user ?: throw Exception("Sign in failed")

            val userDoc = firestore.collection("users").document(user.uid).get().await()
            val userData = userDoc.toObject(UserData::class.java) ?: throw Exception("User data not found")

            Result.success(userData)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun signOut() {
        auth.signOut()
    }

    fun isUserOver18(dateOfBirth: String): Boolean {
        return true // Simplified for example
    }
}