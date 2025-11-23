package com.example.myapplication;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EditFragment extends Fragment {
    private EditText editTextName, editTextYear;
    private Button buttonSave, buttonDelete;
    private DatabaseAdapter dbAdapter;
    private User currentUser = new User();
    private boolean isEditMode = false;

    public EditFragment() {
    }
    public static EditFragment newInstance() {
        EditFragment fragment = new EditFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_edit, container, false);

        editTextName = view.findViewById(R.id.editTextText);
        editTextYear = view.findViewById(R.id.editTextText2);
        buttonSave = view.findViewById(R.id.buttonSave);
        buttonDelete = view.findViewById(R.id.buttonDelete);

        dbAdapter = new DatabaseAdapter(getContext()).open();

        if (getArguments() != null && getArguments().containsKey("userId")) {
            long userId = getArguments().getLong("userId");
            currentUser = dbAdapter.getUser(userId);
            if (currentUser != null) {
                isEditMode = true;
                editTextName.setText(currentUser.getName());
                editTextYear.setText(String.valueOf(currentUser.getYear()));
                buttonDelete.setVisibility(View.VISIBLE);
            }
        }

        buttonDelete.setOnClickListener(v -> onClickDelete());
        buttonSave.setOnClickListener(v -> onClickSave());

        return view;
    }

    public void onClickDelete() {
        dbAdapter.delete(currentUser.getId());

        dbAdapter.close();

        NavController navController = NavHostFragment.findNavController(this);
        navController.popBackStack();
    }

    public void onClickSave() {
        String name = editTextName.getText().toString().trim();
        String yearStr = editTextYear.getText().toString().trim();

        int year;
        try {
            year = Integer.parseInt(yearStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Введите корректный год", Toast.LENGTH_SHORT).show();
            return;
        }

        currentUser.setName(name);
        currentUser.setYear(year);
        if (isEditMode) {
            dbAdapter.update(currentUser);
        } else {
            dbAdapter.insert(currentUser);
        }

        dbAdapter.close();

        NavController navController = NavHostFragment.findNavController(this);
        navController.popBackStack();
    }
}