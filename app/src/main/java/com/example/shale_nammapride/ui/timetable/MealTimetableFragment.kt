package com.example.shale_nammapride.ui.timetable

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.shale_nammapride.R
import com.example.shale_nammapride.databinding.FragmentMealTimetableBinding
import java.util.Calendar

class MealTimetableFragment : Fragment() {
    private var _binding: FragmentMealTimetableBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMealTimetableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        displayTodayMenu()
    }

    private fun displayTodayMenu() {
        val calendar = Calendar.getInstance()
        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
        
        val milkStr = getString(R.string.meal_milk)
        val eggStr = getString(R.string.meal_egg)
        
        // Randomly show egg on 3 specific days for simulation (e.g., Tue, Thu, Sat)
        val showEgg = dayOfWeek == Calendar.TUESDAY || dayOfWeek == Calendar.THURSDAY || dayOfWeek == Calendar.SATURDAY

        val menu = when (dayOfWeek) {
            Calendar.MONDAY -> getString(R.string.meal_mon)
            Calendar.TUESDAY -> getString(R.string.meal_tue)
            Calendar.WEDNESDAY -> getString(R.string.meal_wed)
            Calendar.THURSDAY -> getString(R.string.meal_thu)
            Calendar.FRIDAY -> getString(R.string.meal_fri)
            Calendar.SATURDAY -> getString(R.string.meal_sat)
            else -> "Sunday - Holiday"
        }

        val fullMenu = StringBuilder()
        fullMenu.append("• ").append(milkStr).append("\n")
        fullMenu.append("• ").append(menu)
        if (showEgg) {
            fullMenu.append("\n• ").append(eggStr)
        }

        binding.tvTodayItems.text = fullMenu.toString()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}