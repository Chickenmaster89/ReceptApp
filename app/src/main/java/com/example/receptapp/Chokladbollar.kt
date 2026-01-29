package com.example.receptapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [Chokladbollar.newInstance] factory method to
 * create an instance of this fragment.
 */
class Chokladbollar : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_chokladbollar, container, false)
        val heartBtn = view.findViewById<android.widget.Button>(R.id.button14)
        val sharedPref = requireActivity().getSharedPreferences("MinaFavoriter",android.content.Context.MODE_PRIVATE)
        if (sharedPref.getBoolean("Choklad_status",false))
        {
            heartBtn.text="❤"
        }
        else {
            heartBtn.text = "🤍 "
        }
        heartBtn.setOnClickListener {
            val editor = sharedPref.edit()
            if (heartBtn.text.toString() == "🤍")
            {
                activity?.findViewById<android.view.View>(R.id.textView6)?.visibility = android.view.View.VISIBLE
                editor.putBoolean("Choklad_status", true)
                heartBtn.text="❤"
            }
            else {
                heartBtn.text = "🤍"
                activity?.findViewById<android.view.View>(R.id.textView6)?.visibility = android.view.View.GONE
                editor.putBoolean("Choklad_status", false)
            }
            editor.apply()
        }
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val backButton = view.findViewById<Button>(R.id.button13)

        backButton.setOnClickListener {
            val fragContainer = requireActivity().findViewById<View>(R.id.chokladboll)
            fragContainer?.visibility = View.GONE
        }
    }
        companion object {
            /**
             * Use this factory method to create a new instance of
             * this fragment using the provided parameters.
             *
             * @param param1 Parameter 1.
             * @param param2 Parameter 2.
             * @return A new instance of fragment Chokladbollar.
             */
            // TODO: Rename and change types and number of parameters
            @JvmStatic
            fun newInstance(param1: String, param2: String) =
                Chokladbollar().apply {
                    arguments = Bundle().apply {
                        putString(ARG_PARAM1, param1)
                        putString(ARG_PARAM2, param2)
                    }
                }
        }
    }