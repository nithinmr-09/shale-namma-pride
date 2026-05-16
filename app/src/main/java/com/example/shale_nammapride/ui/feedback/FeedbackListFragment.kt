package com.example.shale_nammapride.ui.feedback

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.shale_nammapride.databinding.FragmentFeedbackListBinding
import com.google.firebase.database.*

class FeedbackListFragment : Fragment() {
    private var _binding: FragmentFeedbackListBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: FeedbackListAdapter
    private val feedbackList = mutableListOf<FeedbackItem>()

    data class FeedbackItem(val user: String = "", val text: String = "")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFeedbackListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        adapter = FeedbackListAdapter(feedbackList)
        binding.rvFeedbackList.layoutManager = LinearLayoutManager(context)
        binding.rvFeedbackList.adapter = adapter

        fetchFeedbacks()
    }

    private fun fetchFeedbacks() {
        try {
            val ref = FirebaseDatabase.getInstance().getReference("feedback")
            ref.addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    feedbackList.clear()
                    for (data in snapshot.children) {
                        val text = data.child("text").getValue(String::class.java) ?: ""
                        val user = data.child("user").getValue(String::class.java) ?: "Unknown"
                        feedbackList.add(FeedbackItem(user, text))
                    }
                    adapter.notifyDataSetChanged()
                }
                override fun onCancelled(error: DatabaseError) {}
            })
        } catch (e: Exception) {
            // Mock data for display if Firebase is not connected
            feedbackList.add(FeedbackItem("student@school.com", "The new science lab is amazing!"))
            feedbackList.add(FeedbackItem("Anonymous", "Need more Kannada story books in the library."))
            adapter.notifyDataSetChanged()
        }
    }

    class FeedbackListAdapter(private val list: List<FeedbackItem>) : RecyclerView.Adapter<FeedbackListAdapter.VH>() {
        class VH(view: View) : RecyclerView.ViewHolder(view) {
            val tvUser: TextView = view.findViewById(android.R.id.text1)
            val tvText: TextView = view.findViewById(android.R.id.text2)
        }
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = VH(
            LayoutInflater.from(parent.context).inflate(android.R.layout.simple_list_item_2, parent, false)
        )
        override fun onBindViewHolder(holder: VH, position: Int) { 
            holder.tvUser.text = list[position].user
            holder.tvUser.setTextColor(0xFF1B5E20.toInt()) // Dark Green
            holder.tvText.text = list[position].text 
        }
        override fun getItemCount() = list.size
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}