package com.example.shale_nammapride.ui.faculty

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentFacultyBinding

class FacultyFragment : Fragment() {
    private var _binding: FragmentFacultyBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentFacultyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val facultyList = listOf(
            FacultyAdapter.Faculty(getString(R.string.faculty_1_name), getString(R.string.faculty_1_qual), getString(R.string.faculty_1_des), "navadeep"),
            FacultyAdapter.Faculty(getString(R.string.faculty_2_name), getString(R.string.faculty_2_qual), getString(R.string.faculty_2_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_3_name), getString(R.string.faculty_3_qual), getString(R.string.faculty_3_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_4_name), getString(R.string.faculty_4_qual), getString(R.string.faculty_4_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_5_name), getString(R.string.faculty_5_qual), getString(R.string.faculty_5_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_6_name), getString(R.string.faculty_6_qual), getString(R.string.faculty_6_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_7_name), getString(R.string.faculty_7_qual), getString(R.string.faculty_7_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_8_name), getString(R.string.faculty_8_qual), getString(R.string.faculty_8_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_9_name), getString(R.string.faculty_9_qual), getString(R.string.faculty_9_des), ""),
            FacultyAdapter.Faculty(getString(R.string.faculty_10_name), getString(R.string.faculty_10_qual), getString(R.string.faculty_10_des), "")
        )

        binding.rvFaculty.layoutManager = LinearLayoutManager(context)
        binding.rvFaculty.adapter = FacultyAdapter(facultyList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}