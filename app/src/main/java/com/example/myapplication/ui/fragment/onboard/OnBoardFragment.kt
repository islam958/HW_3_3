package com.example.myapplication.ui.fragment.onboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentOnBoardBinding
import com.example.myapplication.ui.adapter.OnBoardViewPagerAdapter
import com.example.myapplication.utils.SharedPreference
import me.relex.circleindicator.CircleIndicator3

class OnBoardFragment : Fragment() {

    private val binding by lazy {
        FragmentOnBoardBinding.inflate(layoutInflater)
    }
    companion object {
        val sharedPref = SharedPreference()
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        checkFirstTime()
        initialize()
        setUpListener()
    }

    private fun checkFirstTime() {
        sharedPref.unit(requireContext())
        if (!sharedPref.isFirstTime) {
            val action = OnBoardFragmentDirections.actionOnBoardFragmentToNoteFragmentFragment()
            findNavController().navigate(action)
            onDestroyView()
        }
    }

    private fun initialize() = with(binding){
        viewpager2.adapter = OnBoardViewPagerAdapter(this@OnBoardFragment)
        indicator.setViewPager(viewpager2)
    }

    private fun setUpListener() = with(binding.viewpager2) {
        registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (position == 2) {
                    binding.tvSkip.visibility = View.INVISIBLE
                    binding.btnStart.visibility = View.VISIBLE
                }else{
                    binding.tvSkip.visibility = View.VISIBLE
                    binding.btnStart.visibility = View.GONE
                    binding.tvSkip.setOnClickListener{
                        setCurrentItem(currentItem + 2, true)
                    }
                }
            }
        })

        binding.btnStart.setOnClickListener{
            if (!sharedPref.isFirstTime){
                val action = OnBoardFragmentDirections.actionOnBoardFragmentToNoteFragmentFragment()
                findNavController().navigate(action)
                sharedPref.isFirstTime = true
            }
        }
    }
}