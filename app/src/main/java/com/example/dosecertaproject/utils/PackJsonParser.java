package com.example.dosecertaproject.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

import com.example.dosecertaproject.Models.Pack;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class PackJsonParser {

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

    public static ArrayList<Pack> parserJsonToPacks(JSONArray packsJson){
        ArrayList<Pack> packsAPI = new ArrayList<>();

        try{
            for (int i = 0; i < packsJson.length(); i++) {
                JSONObject packJson = (JSONObject) packsJson.get(i);
                int idPack = packJson.getInt("id");
                String namePack = packJson.getString("nome");
                int maxPratosPack = packJson.getInt("max_pratos");
                double precoPack = packJson.getDouble("preco");
                String descricaoPack = packJson.getString("descricao");
                String capaPack = packJson.getString("capa");

                Pack packAux = new Pack(idPack, namePack, maxPratosPack, precoPack, descricaoPack, capaPack);
                packsAPI.add(packAux);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return packsAPI;
    }
}
