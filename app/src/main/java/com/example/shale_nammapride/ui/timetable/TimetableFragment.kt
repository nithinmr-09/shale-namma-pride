package com.example.shale_nammapride.ui.timetable

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TableRow
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.shale_nammapride.databinding.FragmentTimetableBinding

class TimetableFragment : Fragment() {
    private var _binding: FragmentTimetableBinding? = null
    private val binding get() = _binding!!

    private val classes = (1..10).map { "Class $it" }

    private val timetableData = mapOf(
        "Class 1" to listOf(
            listOf("Monday", "English", "Maths", "EVS", "Kannada", "Drawing", "Games", "Story"),
            listOf("Tuesday", "Maths", "English", "Kannada", "EVS", "Music", "GK", "Games"),
            listOf("Wednesday", "EVS", "Maths", "English", "Kannada", "Craft", "Reading", "Games"),
            listOf("Thursday", "Kannada", "EVS", "Maths", "English", "Computer", "Activity", "Library"),
            listOf("Friday", "English", "Maths", "EVS", "Kannada", "Drawing", "Games", "Cleanliness"),
            listOf("Saturday", "Revision", "Story", "Drawing", "Games", "Library", "Activity", "PT")
        ),
        "Class 2" to listOf(
            listOf("Monday", "Maths", "English", "EVS", "Kannada", "Drawing", "Games", "GK"),
            listOf("Tuesday", "English", "Maths", "Kannada", "EVS", "Music", "PT", "Story"),
            listOf("Wednesday", "EVS", "English", "Maths", "Kannada", "Craft", "Reading", "Games"),
            listOf("Thursday", "Kannada", "EVS", "English", "Maths", "Computer", "Library", "Activity"),
            listOf("Friday", "Maths", "English", "EVS", "Kannada", "Drawing", "PT", "Cleanliness"),
            listOf("Saturday", "Revision", "Story", "Games", "Drawing", "Library", "Activity", "GK")
        ),
        "Class 3" to listOf(
            listOf("Monday", "English", "Maths", "Science", "Kannada", "Social", "PT", "Computer"),
            listOf("Tuesday", "Maths", "English", "Kannada", "Science", "Drawing", "GK", "Games"),
            listOf("Wednesday", "Science", "Maths", "English", "Kannada", "Library", "Reading", "Activity"),
            listOf("Thursday", "Kannada", "Science", "Maths", "English", "Social", "Computer", "PT"),
            listOf("Friday", "English", "Maths", "Science", "Kannada", "Drawing", "Games", "Cleanliness"),
            listOf("Saturday", "Revision", "Quiz", "Library", "Games", "Activity", "PT", "GK")
        ),
        "Class 4" to listOf(
            listOf("Monday", "Maths", "English", "Science", "Kannada", "Social", "PT", "Computer"),
            listOf("Tuesday", "English", "Maths", "Kannada", "Science", "Drawing", "Games", "GK"),
            listOf("Wednesday", "Science", "English", "Maths", "Kannada", "Library", "Reading", "Activity"),
            listOf("Thursday", "Kannada", "Science", "Maths", "English", "Social", "Computer", "PT"),
            listOf("Friday", "English", "Maths", "Science", "Kannada", "Drawing", "Games", "Cleanliness"),
            listOf("Saturday", "Revision", "Quiz", "Library", "Games", "Activity", "PT", "Story")
        ),
        "Class 5" to listOf(
            listOf("Monday", "English", "Maths", "Science", "Social", "Kannada", "Computer", "PT"),
            listOf("Tuesday", "Maths", "English", "Kannada", "Science", "Drawing", "GK", "Games"),
            listOf("Wednesday", "Science", "Maths", "English", "Kannada", "Social", "Reading", "Activity"),
            listOf("Thursday", "Kannada", "Science", "Maths", "English", "Computer", "Library", "PT"),
            listOf("Friday", "English", "Maths", "Science", "Social", "Drawing", "Games", "Cleanliness"),
            listOf("Saturday", "Revision", "Quiz", "Library", "Activity", "PT", "Games", "GK")
        ),
        "Class 6" to getMiddleSchoolData(),
        "Class 7" to getMiddleSchoolData(),
        "Class 8" to getMiddleSchoolData(),
        "Class 9" to getHighSchoolData(),
        "Class 10" to getHighSchoolData()
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTimetableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, classes)
        binding.spinnerClassSelector.setAdapter(adapter)

        binding.spinnerClassSelector.setOnItemClickListener { _, _, position, _ ->
            updateTimetable(classes[position])
        }

        // Default to Class 1
        binding.spinnerClassSelector.setText(classes[0], false)
        updateTimetable(classes[0])
    }

    private fun updateTimetable(className: String) {
        val data = timetableData[className] ?: return
        
        // Keep only header row (index 0)
        val childCount = binding.tableClassTimetable.childCount
        if (childCount > 1) {
            binding.tableClassTimetable.removeViews(1, childCount - 1)
        }

        for (rowData in data) {
            val tableRow = TableRow(context)
            tableRow.setPadding(0, 4, 0, 4)
            
            for (cell in rowData) {
                val textView = TextView(context)
                textView.text = cell
                textView.setPadding(16, 16, 16, 16)
                tableRow.addView(textView)
            }
            binding.tableClassTimetable.addView(tableRow)
        }
    }

    private fun getMiddleSchoolData() = listOf(
        listOf("Monday", "English", "Maths", "Science", "Social", "Kannada", "Computer", "PT"),
        listOf("Tuesday", "Maths", "English", "Social", "Science", "Hindi", "Library", "GK"),
        listOf("Wednesday", "Science", "Maths", "English", "Kannada", "Social", "PT", "Activity"),
        listOf("Thursday", "Social", "Science", "Maths", "English", "Hindi", "Computer", "Reading"),
        listOf("Friday", "English", "Maths", "Science", "Social", "Kannada", "Drawing", "PT"),
        listOf("Saturday", "Revision", "Quiz", "Science Lab", "Library", "Activity", "Games", "Cleanliness")
    )

    private fun getHighSchoolData() = listOf(
        listOf("Monday", "English", "Maths", "Physics", "Chemistry", "Kannada", "Computer", "PT"),
        listOf("Tuesday", "Maths", "English", "Biology", "Social", "Hindi", "Lab", "GK"),
        listOf("Wednesday", "Physics", "Maths", "English", "Kannada", "Social", "PT", "Revision"),
        listOf("Thursday", "Social", "Chemistry", "Maths", "English", "Hindi", "Computer", "Reading"),
        listOf("Friday", "English", "Maths", "Biology", "Social", "Kannada", "Test", "PT"),
        listOf("Saturday", "Revision", "Mock Test", "Science Lab", "Library", "Career Guidance", "Games", "Cleanliness")
    )

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}