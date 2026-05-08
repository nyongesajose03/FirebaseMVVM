package com.josephnyongesa.joesfirebasemvvm.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.josephnyongesa.joesfirebasemvvm.models.User
import com.josephnyongesa.joesfirebasemvvm.navigation.ROUTE_HOME
import com.josephnyongesa.joesfirebasemvvm.navigation.ROUTE_LOGIN

class AuthViewModel(var navController: NavHostController, var context: Context) {
    var mAuth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signup(fullname: String, email: String, password: String, confirmPassword: String) {
        if (fullname.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_LONG).show()
            return
        }
        if (password != confirmPassword) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
            return
        }

        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val userId = mAuth.currentUser!!.uid
                val userdata = User(fullname, email, password, userId)
                val regRef = FirebaseDatabase.getInstance().getReference()
                    .child("users/$userId")
                regRef.setValue(userdata).addOnCompleteListener { dbTask ->
                    if (dbTask.isSuccessful) {
                        Toast.makeText(context, "Signup successful", Toast.LENGTH_LONG).show()
                        navController.navigate(ROUTE_LOGIN)
                    } else {
                        Toast.makeText(context, "Database error: " + dbTask.exception?.message, Toast.LENGTH_LONG).show()
                    }
                }
            } else {
                Toast.makeText(context, "Signup failed: " + task.exception?.message, Toast.LENGTH_LONG).show()
            }
        }
    }

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Please fill all fields", Toast.LENGTH_LONG).show()
            return
        }

        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Login successful", Toast.LENGTH_LONG).show()
                navController.navigate(ROUTE_HOME)
            } else {
                Toast.makeText(context, "Login failed: " + task.exception?.message, Toast.LENGTH_LONG).show()
            }
        }
    }

    fun logout() {
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN)
    }

    fun isLoggedin(): Boolean {
        return mAuth.currentUser != null
    }
}