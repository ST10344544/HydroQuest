package com.example.hydroquest

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.hydroquest.databinding.FragmentLoginBinding
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HydroViewModel by activityViewModels()
    private var isLogin = true

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.subtitle.text = if (isLogin) {
            "Welcome back! Stay hydrated."
        } else {
            "Join the hydration journey"
        }

        binding.touchIdButton.setOnClickListener {
            showBiometricPrompt("Touch ID")
        }

        binding.faceIdButton.setOnClickListener {
            showBiometricPrompt("Face ID")
        }

        binding.googleButton.setOnClickListener {
            val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build()
            val googleSignInClient = GoogleSignIn.getClient(requireActivity(), gso)
            startActivityForResult(googleSignInClient.signInIntent, 100)
        }

        binding.signInButton.setOnClickListener {
            val email = binding.email.text.toString()
            val password = binding.password.text.toString()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                viewModel.setLoggedIn(true)
                findNavController().navigate(R.id.action_login_to_home)
            }
        }

        binding.toggleText.setOnClickListener {
            isLogin = !isLogin
            binding.subtitle.text = if (isLogin) {
                binding.signInButton.text = "Sign In"
                "Welcome back! Stay hydrated."
            } else {
                binding.signInButton.text = "Create Account"
                "Join the hydration journey"
            }
        }
    }

    private fun showBiometricPrompt(authType: String) {
        val executor = ContextCompat.getMainExecutor(requireContext())
        val biometricPrompt = BiometricPrompt(this, executor, object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                viewModel.setLoggedIn(true)
                findNavController().navigate(R.id.action_login_to_home)
            }
        })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("HydroQuest $authType Login")
            .setSubtitle("Authenticate to continue")
            .setNegativeButtonText("Cancel")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
