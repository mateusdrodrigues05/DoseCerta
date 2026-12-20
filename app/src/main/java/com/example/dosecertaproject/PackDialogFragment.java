package com.example.dosecertaproject;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.DialogFragment;

import com.example.dosecertaproject.Models.Delivery;
import com.example.dosecertaproject.Models.Pack;
import com.example.dosecertaproject.Models.Prato;
import com.example.dosecertaproject.Models.SingletonManagerRestaurant;

import java.util.ArrayList;
import java.util.List;

public class PackDialogFragment extends DialogFragment {

    private Pack pack;
    private TextView tvTotal;


    public static PackDialogFragment newInstance(Pack pack) {
        PackDialogFragment dialog = new PackDialogFragment();

        Bundle args = new Bundle();
        args.putInt("id", pack.getId());
        args.putString("nome", pack.getName());
        args.putString("descricao", pack.getDescription());
        args.putDouble("preco", pack.getPrice());
        args.putInt("num_dishes", pack.getNum_dishes());
        args.putString("foto", pack.getFoto());
        dialog.setArguments(args);

        return dialog;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        //Request a api feito no ficheiro packactivity e aqui so se le a lista que ja esta carregada
        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(requireContext());
        ArrayList<Prato> listPratos = singleton.getListPratos();

        Bundle args = getArguments();
        pack = new Pack(
                args.getInt("id"),
                args.getString("nome"),
                args.getInt("num_dishes"),
                args.getDouble("preco"),
                args.getString("descricao"),
                args.getString("foto")
        );

        // Reset all quantities every time dialog opens
        for (Prato p : listPratos) p.setQuantidade(0);

        // Inflate custom view
        View view = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_pack, null);

        // Header info
        TextView tvNome = view.findViewById(R.id.tvDialogNome);
        TextView tvLimite = view.findViewById(R.id.tvDialogLimite);
        tvTotal = view.findViewById(R.id.tvDialogTotal);

        //Log.d("DEBUG", "pack selecionado -> id " + pack.getId());
        tvNome.setText(pack.getName());
        tvLimite.setText("Seleciona " + pack.getNum_dishes() + " pratos");
        atualizarTotal(listPratos);

        // Add each dish row dynamically
        LinearLayout container = view.findViewById(R.id.containerPratos);

        for (Prato prato : listPratos) {
            View row = LayoutInflater.from(requireContext()).inflate(R.layout.item_prato_dialog, container, false);

            TextView tvNomePrato  = row.findViewById(R.id.tvNomePrato);
            TextView tvQuantidade = row.findViewById(R.id.tvQuantidade);
            Button btnMais        = row.findViewById(R.id.btnMais);
            Button btnMenos       = row.findViewById(R.id.btnMenos);

            tvNomePrato.setText(prato.getName());

            btnMais.setOnClickListener(v -> {
                int total = getTotalSelecionado(listPratos);
                if (total < pack.getNum_dishes()) {
                    prato.setQuantidade(prato.getQuantidade() + 1);
                    tvQuantidade.setText(String.valueOf(prato.getQuantidade()));
                    atualizarTotal(listPratos);
                } else {
                    Toast.makeText(requireContext(),
                            "Limite de " + pack.getNum_dishes() + " pratos atingido!",
                            Toast.LENGTH_SHORT).show();
                }
            });

            btnMenos.setOnClickListener(v -> {
                if (prato.getQuantidade() > 0) {
                    prato.setQuantidade(prato.getQuantidade() - 1);
                    tvQuantidade.setText(String.valueOf(prato.getQuantidade()));
                    atualizarTotal(listPratos);
                }
            });

            container.addView(row);
        }

        return new AlertDialog.Builder(requireContext())
                .setView(view)
                .setPositiveButton("Confirmar", (dialog, which) -> {
                    // Verification — must select exactly num_dishes
                    int total = getTotalSelecionado(listPratos);
                    if (total < pack.getNum_dishes()) {
                        Toast.makeText(requireContext(),
                                "Faltam " + (pack.getNum_dishes() - total) + " Pratos!",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        criarPack(listPratos, pack);
                        Toast.makeText(requireContext(),
                                "Pack confirmado!", Toast.LENGTH_SHORT).show();
                    }

                })
                .setNegativeButton("Cancelar", null)
                .create();
    }

    // Counts total dishes selected across all pratos
    private int getTotalSelecionado(List<Prato> pratos) {
        int total = 0;
        for (Prato p : pratos) total += p.getQuantidade();
        return total;
    }

    // Updates the counter text
    private void atualizarTotal(List<Prato> pratos) {
        int total = getTotalSelecionado(pratos);
        tvTotal.setText(total + " / " + pack.getNum_dishes() + " pratos selecionados");
    }

    private void criarPack(List<Prato> pratos, Pack pack){
        ArrayList<Prato> pratosSelecionados = new ArrayList<>();
        for (Prato prato: pratos) {
            if(prato.getQuantidade() >= 1){
                pratosSelecionados.add(prato);
            }
        }

        //create a delivery list and save on singleton
        /*Delivery novaDelivery = new Delivery(pack.getName(), "pendente", pack.getFoto(), pack.getPrice(), pratosSelecionados);
        SingletonManagerRestaurant singleton = SingletonManagerRestaurant.getInstance(requireContext());
        singleton.criarDelivery(novaDelivery);*/

        for (Prato p : pratosSelecionados) {
            Log.d("DEBUG", p.getName() + " - " + p.getQuantidade());
        }
    }
}
