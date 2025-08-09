package com.example.record

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView

class RecordActivity : AppCompatActivity() {

    lateinit var recyclerView : RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_record)
        recyclerView =findViewById<RecyclerView>(R.id.rv_list)
        findViewById<View>(R.id.tv_add).setOnClickListener {

            startActivity(Intent(this,RecordDetailActivity::class.java))
        }
    }
}