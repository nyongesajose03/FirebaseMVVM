package com.josephnyongesa.joesfirebasemvvm.data

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.navigation.NavHostController
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.josephnyongesa.joesfirebasemvvm.models.Products
import com.josephnyongesa.joesfirebasemvvm.navigation.ROUTE_LOGIN

class ProductViewModel(var navController: NavHostController, var context: Context) {
    var mAuth = AuthViewModel(navController, context)

    init {
        if (!mAuth.isLoggedin()) {
            navController.navigate(ROUTE_LOGIN)
        }
    }

    fun saveProduct(productName: String, productQuantity: String, productPrice: String) {
        val id = System.currentTimeMillis().toString()
        val productData = Products(productName, productQuantity, productPrice, id)
        val productRef = FirebaseDatabase.getInstance().getReference()
            .child("Products/$id")

        productRef.setValue(productData).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Saved successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "ERROR: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun viewProducts(products: SnapshotStateList<Products>): SnapshotStateList<Products> {
        val ref = FirebaseDatabase.getInstance().getReference().child("Products")
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                products.clear()
                for (snap in snapshot.children) {
                    val product = snap.getValue(Products::class.java)
                    product?.let { products.add(it) }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, error.message, Toast.LENGTH_SHORT).show()
            }
        })
        return products
    }

    fun deleteProduct(id: String) {
        val ref = FirebaseDatabase.getInstance().getReference().child("Products/$id")
        ref.removeValue().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(context, "Deleted successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "ERROR: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}