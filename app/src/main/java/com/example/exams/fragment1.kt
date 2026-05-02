package com.example.exams
import android.view.View
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.example.exams.databinding.ActivityMainBinding
import com.example.exams.databinding.Fragment1Binding
import java.util.zip.Inflater

class fragment1:Fragment(R.layout.fragment1) {
    private var _binding: Fragment1Binding? = null
    private val binding get() = _binding!!
    override fun onViewCreated(view:View,savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = Fragment1Binding.bind(view)

        binding.submitButton.setOnClickListener {

            val slr = binding.salaryGap.text.toString().toDoubleOrNull()
            val rnt = binding.spentOnRentGap.text.toString().toDoubleOrNull()
            val fd = binding.spentOnFoodGap.text.toString().toDoubleOrNull()

            if (slr!=null && rnt!=null && fd!=null) {

                val result = Bundle().apply {
                    putDouble("salary",slr)
                    putDouble("rent",rnt)
                    putDouble("food",fd)
                }

                parentFragmentManager.setFragmentResult("key_request", result)

                parentFragmentManager.beginTransaction()
                    .replace(R.id.main_screen_fragment_container,fragment2())
                    .addToBackStack(null)
                    .commit()
            }else{

               binding.popTextForNotFillingGapsCorrectly.text = "fill all gaps with numbers"
            }
        }



    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}