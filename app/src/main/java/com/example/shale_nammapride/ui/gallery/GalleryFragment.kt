package com.example.shale_nammapride.ui.gallery

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentGalleryBinding
import com.google.android.material.tabs.TabLayoutMediator

class GalleryFragment : Fragment() {

    private var _binding: FragmentGalleryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGalleryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // List of all 16 items. First 3 lead to detailed lists.
        val facilities = listOf(
            FacilityItem(getString(R.string.facility_labs), getDrawableId("img_1")),
            FacilityItem(getString(R.string.facility_library), getDrawableId("img_2")),
            FacilityItem(getString(R.string.facility_toilets), getDrawableId("img_3")),
            FacilityItem("Classrooms", getDrawableId("img_4")),
            FacilityItem("Playground", getDrawableId("img_5")),
            FacilityItem("Main Entrance", getDrawableId("img_6")),
            FacilityItem("School Garden", getDrawableId("img_7")),
            FacilityItem("Computer Lab", getDrawableId("img_8")),
            FacilityItem("Mid-day Meal Hall", getDrawableId("img_9")),
            FacilityItem("Office Room", getDrawableId("img_10")),
            FacilityItem("Staff Room", getDrawableId("img_11")),
            FacilityItem("Sports Room", getDrawableId("img_12")),
            FacilityItem("Water Station", getDrawableId("img_13")),
            FacilityItem("Prayer Hall", getDrawableId("img_14")),
            FacilityItem("School Building", getDrawableId("img_15")),
            FacilityItem("Exhibition Area", getDrawableId("img_16"))
        )

        val adapter = GalleryAdapter(facilities) { position ->
            when (position) {
                0 -> findNavController().navigate(R.id.action_gallery_to_scienceLab)
                1 -> findNavController().navigate(R.id.action_gallery_to_library)
                2 -> findNavController().navigate(R.id.action_gallery_to_hygiene)
            }
        }
        binding.viewPagerGallery.adapter = adapter

        TabLayoutMediator(binding.tabDots, binding.viewPagerGallery) { _, _ -> }.attach()
    }

    private fun getDrawableId(name: String): Int {
        val id = resources.getIdentifier(name, "drawable", requireContext().packageName)
        return if (id != 0) id else R.drawable.my_picture // Placeholder if img not found
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    data class FacilityItem(val name: String, val imageRes: Int)
}
