package com.langa.firebase

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // OS CODIGOS RELACIONADOS AO USO DO FIREBASE SERÃO COMENTADOS PARA NÃO DAR ERRO.
    // QUANDO FOR REAPROVEITADO NO MEU PROJETO, DEVERÁ SER DESCOMENTADO.

    lateinit var editTextName : EditText
    lateinit var buttonSend : Button

    lateinit var textViewName : TextView

    //val database : FirebaseDatabase = FirebaseDatabase.getInstance()
    //val reference : DatabaseReference = database.reference.child("Users")     -> vai chegar nos filhos do banco de dados
    //var reference2 : DatabaseReference = database.reference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        editTextName = findViewById(R.id.editTextName)
        buttonSend = findViewById(R.id.buttonSend)
        textViewName = findViewById(R.id.textViewName)

        /*
        PARA PEGAR VALORES DO BANCO DE DADOS

        reference2.addValueEventListener(object : ValueEventListener{
            override fun onDataChance(snapshot: DataSnapshot) {

                val realName : String = snapshot.child("Users).child("name").value as String
                textViewName.text = realName

            }

            override fun onCancelled(error: DatabaseError) {

                TODO("Not yet implemented)

            }


        })

         */

        buttonSend.setOnClickListener {

            val userName : String = editTextName.text.toString()

            //reference.child("userName").setValue(userName)

        }

    }



}