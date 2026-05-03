package com.example.healthapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.healthapp.R
import com.example.healthapp.data.HealthEntity

class HealthAdapter(
    private val listHealth: ArrayList<HealthEntity>
) : RecyclerView.Adapter<HealthAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvPenyakit =
            itemView.findViewById<TextView>(R.id.tvPenyakit)

        val tvRisiko =
            itemView.findViewById<TextView>(R.id.tvRisiko)

        val tvDeskripsi =
            itemView.findViewById<TextView>(R.id.tvDeskripsi)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_health,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val data = listHealth[position]

        holder.tvPenyakit.text =
            data.penyakit

        holder.tvRisiko.text =
            data.risiko

        holder.tvDeskripsi.text =
            data.deskripsi
    }

    override fun getItemCount(): Int {

        return listHealth.size
    }
}