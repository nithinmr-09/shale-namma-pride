package com.example.shale_nammapride.ui.home

import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.example.shale_nammapride.databinding.FragmentMealUpdateBinding
import com.google.firebase.storage.FirebaseStorage
import java.io.ByteArrayOutputStream

class MealUpdateFragment : Fragment() {
    private var _binding: FragmentMealUpdateBinding? = null
    private val binding get() = _binding!!
    private var capturedBitmap: Bitmap? = null

    private val takePicturePreview = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) {
            capturedBitmap = bitmap
            binding.imgPreview.setImageBitmap(bitmap)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMealUpdateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnCapture.setOnClickListener {
            takePicturePreview.launch(null)
        }

        binding.btnUpload.setOnClickListener {
            val bitmap = capturedBitmap
            if (bitmap != null) {
                uploadImageToFirebase(bitmap)
            } else {
                Toast.makeText(context, "Please capture a photo first", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun uploadImageToFirebase(bitmap: Bitmap) {
        val storageRef = FirebaseStorage.getInstance().reference
        val mealPhotoRef = storageRef.child("meal_photos/today_meal.jpg")

        // Convert Bitmap to ByteArray
        val baos = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos)
        val data = baos.toByteArray()

        binding.btnUpload.isEnabled = false
        binding.btnUpload.text = "Uploading..."

        mealPhotoRef.putBytes(data)
            .addOnSuccessListener {
                Toast.makeText(context, "Meal photo uploaded to Firebase!", Toast.LENGTH_SHORT).show()
                requireActivity().onBackPressedDispatcher.onBackPressed()
            }
            .addOnFailureListener { e ->
                Toast.makeText(context, "Upload failed: ${e.message}", Toast.LENGTH_SHORT).show()
                binding.btnUpload.isEnabled = true
                binding.btnUpload.text = "Upload to Server"
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
