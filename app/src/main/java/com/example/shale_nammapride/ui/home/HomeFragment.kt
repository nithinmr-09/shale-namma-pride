package com.example.shale_nammapride.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentHomeBinding
import java.util.Calendar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Daily Meal Sliders at the top
        setupMealSliders()

        // Navigation Card Clicks
        binding.cardUpdateMeal.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_mealUpdate)
        }

        binding.cardClassTimetable.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_timetable)
        }

        binding.cardMealTimetable.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_mealTimetable)
        }

        binding.cardFaculty.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_faculty)
        }

        // Setup Student Stars
        val students = listOf(
            StudentAdapter.Student(getString(R.string.student_1_name), getString(R.string.student_1_ach)),
            StudentAdapter.Student(getString(R.string.student_2_name), getString(R.string.student_2_ach)),
            StudentAdapter.Student(getString(R.string.student_3_name), getString(R.string.student_3_ach))
        )

        binding.rvStudentStars.layoutManager = LinearLayoutManager(context)
        binding.rvStudentStars.adapter = StudentAdapter(students)
    }

    private fun setupMealSliders() {
        val meals = listOf(
            MealAdapter.Meal(getString(R.string.day_mon), getString(R.string.meal_mon), R.drawable.my_picture),
            MealAdapter.Meal(getString(R.string.day_tue), getString(R.string.meal_tue), R.drawable.my_picture),
            MealAdapter.Meal(getString(R.string.day_wed), getString(R.string.meal_wed), R.drawable.my_picture),
            MealAdapter.Meal(getString(R.string.day_thu), getString(R.string.meal_thu), R.drawable.my_picture),
            MealAdapter.Meal(getString(R.string.day_fri), getString(R.string.meal_fri), R.drawable.my_picture),
            MealAdapter.Meal(getString(R.string.day_sat), getString(R.string.meal_sat), R.drawable.my_picture)
        )

        binding.viewPagerMeal.adapter = MealAdapter(meals)

        // Automatically show today's meal
        val calendar = Calendar.getInstance()
        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
        
        val todayIndex = when (dayOfWeek) {
            Calendar.MONDAY -> 0
            Calendar.TUESDAY -> 1
            Calendar.WEDNESDAY -> 2
            Calendar.THURSDAY -> 3
            Calendar.FRIDAY -> 4
            Calendar.SATURDAY -> 5
            else -> 0 // Default to Monday if it's Sunday
        }
        
        binding.viewPagerMeal.post {
            binding.viewPagerMeal.setCurrentItem(todayIndex, false)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
