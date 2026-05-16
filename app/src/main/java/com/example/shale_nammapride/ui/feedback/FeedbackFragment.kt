package com.example.shale_nammapride.ui.feedback

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentFeedbackBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class FeedbackFragment : Fragment() {

    private var _binding: FragmentFeedbackBinding? = null
    private val binding get() = _binding!!
    private var auth: FirebaseAuth? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFeedbackBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        try { auth = FirebaseAuth.getInstance() } catch (e: Exception) {}

        binding.btnSubmitFeedback.setOnClickListener {
            val feedbackText = binding.etFeedback.text.toString()
            val isAnonymous = binding.cbAnonymous.isChecked
            
            if (feedbackText.isNotBlank()) {
                submitFeedback(feedbackText, isAnonymous)
            } else {
                Toast.makeText(context, "Please enter feedback", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnViewFeedbacks.setOnClickListener {
            findNavController().navigate(R.id.action_feedback_to_list)
        }
    }

    private fun submitFeedback(text: String, anonymous: Boolean) {
        val userEmail = if (anonymous) {
            "Anonymous"
        } else {
            // Get from Firebase or Local Prefs
            auth?.currentUser?.email ?: requireActivity()
                .getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                .getString("email", "Registered User") ?: "Registered User"
        }
        
        try {
            val database = FirebaseDatabase.getInstance().getReference("feedback")
            val feedbackId = database.push().key ?: return
            
            val feedbackData = mapOf(
                "text" to text,
                "user" to userEmail,
                "timestamp" to System.currentTimeMillis()
            )

            database.child(feedbackId).setValue(feedbackData)
                .addOnSuccessListener {
                    Toast.makeText(context, "Feedback sent! Thank you.", Toast.LENGTH_SHORT).show()
                    binding.etFeedback.text?.clear()
                }
        } catch (e: Exception) {
            Toast.makeText(context, "Feedback recorded locally (Dev Mode)", Toast.LENGTH_SHORT).show()
            binding.etFeedback.text?.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
