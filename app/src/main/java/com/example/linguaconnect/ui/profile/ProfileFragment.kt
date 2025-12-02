package com.example.linguaconnect.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.linguaconnect.R
import com.example.linguaconnect.data.db.AppDatabase
import com.example.linguaconnect.data.db.Prefs
import com.example.linguaconnect.ui.auth.RegisterActivity

class ProfileFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = Prefs(requireContext())
        val tvUserName = view.findViewById<TextView>(R.id.tvUserName)
        val tvNativeLanguage = view.findViewById<TextView>(R.id.tvNativeLanguage)
        val tvLearningLanguage = view.findViewById<TextView>(R.id.tvLearningLanguage)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        // Display user info
        tvUserName.text = prefs.userName ?: "User"
        tvNativeLanguage.text = "Native: ${prefs.nativeLanguage ?: "Not set"}"
        tvLearningLanguage.text = "Learning: ${prefs.learningLanguage ?: "Not set"}"

        btnLogout.setOnClickListener {
            prefs.userName = null
            prefs.nativeLanguage = null
            prefs.learningLanguage = null


            val intent = Intent(requireContext(), RegisterActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            activity?.finish()
        }
    }
}

