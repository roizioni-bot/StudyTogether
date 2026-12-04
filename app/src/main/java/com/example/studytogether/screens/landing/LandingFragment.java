package com.example.studytogether.screens.landing;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.studytogether.R;
import com.example.studytogether.core.BaseFragment;
import com.example.studytogether.screens.home.HomeViewModel;
import com.example.studytogether.screens.login.LoginFragment;
import com.example.studytogether.screens.register.RegisterFragment;

public class LandingFragment extends BaseFragment<LandingViewModel>{

    Button toLogin, toRegister;

    public static LandingFragment newInstance() {
        return new LandingFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_landing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view ,savedInstanceState);
        viewModel = getViewModel(LandingViewModel.class);
        // TODO: Use the ViewModel

        toLogin = view.findViewById(R.id.btn_landing_to_login);
        toRegister = view.findViewById(R.id.btn_landing_to_register);

        toLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigationHost.navigateTo(LoginFragment.newInstance(), true);
            }
        });

        toRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigationHost.navigateTo(RegisterFragment.newInstance(), true);
            }
        });
    }

    @NonNull
    @Override
    protected String getTitle() {
        return "Landing";
    }

    @Override
    protected boolean shouldShowBackButton() {
        return false;
    }
}
