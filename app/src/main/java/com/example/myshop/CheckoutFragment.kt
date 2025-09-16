package com.example.myshop

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.myshop.databinding.FragmentCheckoutBinding

/**
 * A simple [Fragment] subclass.
 * Use the [CheckoutFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CheckoutFragment : Fragment() {

    private var _binding: FragmentCheckoutBinding? = null
    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
       _binding = FragmentCheckoutBinding.inflate(inflater, container, false)
       return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val args: CheckoutFragmentArgs by navArgs()
        val productName = args.productName
        
        binding.txtProductName.text = productName
        
        binding.editAddress.setOnClickListener {
            val action = CheckoutFragmentDirections.actionCheckoutFragmentToAddressFragment()
            findNavController().navigate(action)
        }
        
        binding.btnDone.setOnClickListener {
            findNavController().navigateUp()
        }
        
        findNavController()
            .currentBackStackEntry
            ?.savedStateHandle
            ?.getLiveData<String>("address")
            ?.observe(viewLifecycleOwner) { address ->
                binding.editAddress.setText(address)
            }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
