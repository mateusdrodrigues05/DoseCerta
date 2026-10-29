package com.example.dosecertaproject;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

public class PackDialogFragment extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return new AlertDialog.Builder(requireContext())
                .setTitle("Pack Selecionado")
                .setMessage("Aqui aparece a informação do pack.")
                .setPositiveButton("OK", null)
                .create();
    }
}
