package com.example.sahanasub.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sahanasub.databinding.ItemEmergencyBinding
import com.example.sahanasub.model.EmergencyPost

class EmergencyAdapter(private val items: List<EmergencyPost>) :
    RecyclerView.Adapter<EmergencyAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemEmergencyBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEmergencyBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val post = items[position]
        holder.binding.tvAlertTitle.text = "Urgent ${post.bloodGroupNeeded} needed at ${post.hospitalName}"
        holder.binding.tvAlertLocation.text = "Location: ${post.location}"

        holder.binding.btnComing.setOnClickListener {
            holder.binding.btnComing.visibility = View.GONE
            holder.binding.tvComingStatus.visibility = View.VISIBLE
        }
    }

    override fun getItemCount() = items.size
}
