package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import java.util.ArrayList;
import java.util.List;

public class BlankFragment extends Fragment implements SitesRecyclerAdapter.OnFragmentSendDataListener {

    List<User> siteList = new ArrayList<>();
    RecyclerView recyclerView;
    SitesRecyclerAdapter adapter;
    DatabaseAdapter dbAdapter;

    public BlankFragment() {
    }
    public static BlankFragment newInstance() {
        BlankFragment fragment = new BlankFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_blank, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        adapter = new SitesRecyclerAdapter(getContext(), siteList, this::onSendData);

        recyclerView.setAdapter(adapter);

        Button buttonCreate = view.findViewById(R.id.buttonCreate);
        buttonCreate.setOnClickListener(v -> onSendData(null));
        return view;
    }

    private void loadUsers() {
        dbAdapter = new DatabaseAdapter(getContext()).open();
        List<User> users = dbAdapter.getUsers();
        Log.i("MYCUSTOMDATA", "usersCount: " + users.size());
        dbAdapter.close();
        adapter.updateUsers(users);
    }

    @Override
    public void onResume() {
        super.onResume();
        loadUsers();
    }

    @Override
    public void onSendData(User user) {
        Bundle args = new Bundle();
        if(user != null) {
            args.putLong("userId", user.getId());
        }
        NavController navController = NavHostFragment.findNavController(this);
        navController.navigate(R.id.editFragment, args);
    }
}