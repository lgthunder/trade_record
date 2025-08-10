package com.example.record

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.record.ui.TextWatcherAdapter


open class MyAdapter(private val mData: List<Order>) :
    RecyclerView.Adapter<MyAdapter.IViewHolder>() {

    private lateinit var mListener: (Order)->Unit


    fun setOnItemClickListener(listener: (Order)->Unit) {
        mListener = listener
    }

    open class IViewHolder(itemView: View) : ViewHolder(itemView) {
        var openPrice: TextView = itemView.findViewById<TextView>(R.id.open_price)
        var closePrice: TextView = itemView.findViewById<TextView>(R.id.close_price)
        var title: TextView = itemView.findViewById<TextView>(R.id.name)
        var status: TextView = itemView.findViewById(R.id.order_satus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IViewHolder {
        val view: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_layout, parent, false)
        return IViewHolder(view)
    }

    override fun onBindViewHolder(holder: IViewHolder, position: Int) {
        holder.title.text = "${mData[position].id}"
        holder.openPrice.text = "${mData[position].openPrice}"
        holder.closePrice.text = "${mData[position].closePrice}"
        holder.status.text = "${mData[position].closeReason}"

        holder.itemView.setOnClickListener {
            mListener.invoke(mData[position])
        }
    }


    override fun getItemCount(): Int {
        return mData.size
    }
}
