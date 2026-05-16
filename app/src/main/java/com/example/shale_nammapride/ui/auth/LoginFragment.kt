package com.example.shale_nammapride.ui.auth

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private var auth: FirebaseAuth? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        try {
            auth = FirebaseAuth.getInstance()
        } catch (e: Exception) {
            auth = null
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(context, "Please enter both email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (auth != null && auth?.app != null) {
                // Real Firebase Login
                auth?.signInWithEmailAndPassword(email, password)
                    ?.addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            findNavController().navigate(R.id.action_login_to_home)
                        } else {
                            Toast.makeText(context, "Wrong password or mail id", Toast.LENGTH_SHORT).show()
                        }
                    }
            } else {
                // Fallback: Check local "Registered" data
                val prefs = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                val registeredEmail = prefs.getString("email", "admin@school.com")
                val registeredPass = prefs.getString("password", "123456")

                if (email == registeredEmail && password == registeredPass) {
                    findNavController().navigate(R.id.action_login_to_home)
                } else {
                    Toast.makeText(context, "Wrong password or mail id", Toast.LENGTH_SHORT).show()
                }
            }
        }

        binding.tvRegister.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_register)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
