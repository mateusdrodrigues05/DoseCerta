package com.example.dosecertaproject.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

import com.example.dosecertaproject.Models.Pack;
import com.example.dosecertaproject.Models.Prato;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class PratosJsonParser {
    public static boolean isConnectionInternet(Context context){
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if(cm == null){
            return false;
        }

        Network network = cm.getActiveNetwork();
        if(network == null){
            return false;
        }

        NetworkCapabilities capabilities = cm.getNetworkCapabilities(network);
        if(capabilities == null){
            return false;
        }
        boolean result = capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH);

        return result;
    }

    public static ArrayList<Prato> parserJsonToPratos(JSONArray pratosJson){
        ArrayList<Prato> pratosAPI = new ArrayList<>();

        try{
            for (int i = 0; i < pratosJson.length(); i++) {
                JSONObject pratoJson = pratosJson.getJSONObject(i);
                int idPrato = pratoJson.getInt("id");
                String nomePrato = pratoJson.getString("nome");
                String descricaoPrato = pratoJson.getString("descricao");
                String imagemPrato = pratoJson.getString("imagem");

                Prato pratoAux = new Prato(idPrato, nomePrato, descricaoPrato, imagemPrato);
                pratosAPI.add(pratoAux);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return pratosAPI;

    }
}
