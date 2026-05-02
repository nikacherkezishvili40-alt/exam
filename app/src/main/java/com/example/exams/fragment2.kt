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
import com.example.exams.databinding.Fragment2Binding
import java.util.zip.Inflater

class fragment2:Fragment(R.layout.fragment2) {
    private var _binding: Fragment2Binding? = null
    private val binding get() = _binding!!
    override fun onViewCreated(view:View,savedInstanceState: Bundle?) {
        _binding = Fragment2Binding.bind(view)
        parentFragmentManager.setFragmentResultListener("key_request", viewLifecycleOwner
        ){ _,bundle->

            val salary = bundle.getDouble("salary",-1.0)
            val rent = bundle.getDouble("rent",-1.0)
            val food = bundle.getDouble("food",-1.0)

            val model = Financemodel(salary,rent,food)
            val manager = FinanceManager(model)


            binding.results.text = "salary: $salary\nrent: $rent\nfood: $food\nsavings: ${manager.getSavings()}"
            if(manager.savingsColor()){
                binding.results.setTextColor(android.graphics.Color.GREEN)
            }else{
                binding.results.setTextColor((android.graphics.Color.RED))
            }

            binding.authorsInfo.text = "name: Nika\nlast name: Cherkezishvili\nborn year: 2006"
        }

        }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}