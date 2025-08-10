package com.example.record

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RecordActivity : AppCompatActivity() {

    private val TAG: String = "RecordActivity"
    lateinit var recyclerView : RecyclerView
    var data = mutableListOf<Order>()
    var  mAdapter =  MyAdapter(data)

    var maxId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_record)
        recyclerView =findViewById<RecyclerView>(R.id.rv_list)
        findViewById<View>(R.id.tv_add).setOnClickListener {
            var intent = Intent(this,RecordDetailActivity::class.java)
            var o = Order()
            maxId++
            o.id = maxId
            intent.putExtra(RecordDetailActivity.DATA,o)
            intent.putExtra(RecordDetailActivity.TYPE,RecordDetailActivity.WRITE_ONLY)
            startActivity(intent)

        }

        findViewById<View>(R.id.tv_refresh).setOnClickListener {
            DBHandler.dbHandler.getAll{
                Log.d(TAG, "onCreate: ${it.size}")
                it.lastOrNull()?.let { maxId = it.id }
                data.clear()
                data.addAll(it)
                mAdapter.notifyDataSetChanged()
            }

        }

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = mAdapter
        mAdapter.setOnItemClickListener{
            var intent = Intent(this,RecordDetailActivity::class.java)
            intent.putExtra(RecordDetailActivity.DATA,it)
            intent.putExtra(RecordDetailActivity.TYPE,RecordDetailActivity.READ_AND_WRITE)
            startActivity(intent)
        }
    }
}