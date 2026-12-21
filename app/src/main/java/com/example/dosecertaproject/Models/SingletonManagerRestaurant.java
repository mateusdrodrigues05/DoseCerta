package com.example.dosecertaproject.Models;

import android.app.DownloadManager;
import android.content.Context;
import android.location.GnssAntennaInfo;
import android.util.Log;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.dosecertaproject.R;
import com.example.dosecertaproject.listener.PacksListener;
import com.example.dosecertaproject.utils.PackJsonParser;
import com.example.dosecertaproject.utils.PratosJsonParser;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import kotlin.collections.ArrayDeque;

public class SingletonManagerRestaurant {

    private static SingletonManagerRestaurant instance;

    private static RequestQueue volleyQueue;

    private static final String mUrlAPI = "http://vps-mateus.fernandomarcos.me/dosecerta/api";

    //private static final String TOKEN = "";


    /*Map<String, String> authHeaders() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + TOKEN);
        return headers;
    }*/

    private SingletonManagerRestaurant() {
        //pratos = new ArrayList<>();
        deliveries = new ArrayList<>();
        //users = new ArrayList<>();
        //loadPratos();
        loadDeliveries();
        //loadUsers();
    }

    public static SingletonManagerRestaurant getInstance(Context context){
        if(instance == null){
            instance = new SingletonManagerRestaurant();
            volleyQueue = Volley.newRequestQueue(context);
        }
        return instance;
    }

    public String getUrlAPI(){
        return mUrlAPI.replace("api", "");
    }

    //======================== PACKS REQUESTS ================================

    //  region - Packs API
    private ArrayList<Pack> listPacks = new ArrayList<>();

    public void getAllPacksAPI(final Context context, PacksListener listener) {
        Log.d("debug", "A chamar: " + mUrlAPI);
        if (!PackJsonParser.isConnectionInternet(context)) {
            return;
        }


        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, mUrlAPI + "/packs", null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                Log.d("debug", "chegou -> " + jsonArray.length() + " itens");
                ArrayList<Pack> packsAPI = PackJsonParser.parserJsonToPacks(jsonArray);
                adicionarPackLista(packsAPI);

                if(listener != null) {
                    listener.onRefreshListaPacks(packsAPI);
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("VOLLEY", "Tipo: " + error.getClass().getName());
                Log.e("VOLLEY", "Mensagem: " + error.getMessage(), error);

                if (error.networkResponse != null) {
                    Log.e("VOLLEY", "HTTP: " + error.networkResponse.statusCode);
                }
            }
        });

        volleyQueue.add(request);
    }

    public void adicionarPackLista(ArrayList<Pack> packs){
        this.listPacks.clear();
        for (Pack pack : packs){
            listPacks.add(pack);
        }
    }

    public ArrayList<Pack> getListPacks(){
        return listPacks;
    }

    public ArrayList<Pack> popularPacks(){
        ArrayList<Pack> listPopularPacks = new ArrayList<>(listPacks.subList(0, Math.min(4, listPacks.size())));
        return listPopularPacks;
    }

    //endregion

    //====================== END PACKS REQUESTS ==============================

    //==============BD===============
    //======packs=======
    /*public List<Pack> getPacks(){
        return bdHelper.getAllPacksBD();
    }

    public ArrayList<Pack> getPopularPacks() {
        return new ArrayList<>(bdHelper.getAllPacksBD().subList(0, Math.min(4, bdHelper.getAllPacksBD().size())));
    }*/



    //========Dishes==========
    public ArrayList<Prato> listPratos = new ArrayList<>();
    private List<Prato> popularPratos;

    //public List<Prato> getPratos() { return pratos; }
    public void getAlPratosAPI(final Context context){
        if(!PackJsonParser.isConnectionInternet(context)){
            return;
        }

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, mUrlAPI + "/pratos", null, new Response.Listener<JSONArray>() {
            @Override
            public void onResponse(JSONArray jsonArray) {
                ArrayList<Prato> pratosAPI = PratosJsonParser.parserJsonToPratos(jsonArray);
                Log.d("debug", pratosAPI.toString());
                adicionarPratosLista(pratosAPI);
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.e("VOLLEY", "Tipo: " + error.getClass().getName());
                Log.e("VOLLEY", "Mensagem: " + error.getMessage(), error);

                if (error.networkResponse != null) {
                    Log.e("VOLLEY", "HTTP: " + error.networkResponse.statusCode);
                }
            }
        });

        volleyQueue.add(request);
    }

    private void adicionarPratosLista(ArrayList<Prato> pratosAPI) {
        listPratos.clear();
        for (Prato prato: pratosAPI) {
            listPratos.add(prato);
        }
    }

    public ArrayList<Prato> getListPratos(){
        return listPratos;
    }

    public ArrayList<Prato> getPopularDishes() {
        popularPratos = listPratos.subList(0, Math.min(5, listPratos.size()));
        return new ArrayList<>(popularPratos);
    }

    /*private void loadPratos() {
        pratos.add(new Prato("Frango Grelhado",    "Frango grelhado com legumes", 12.99, null));
        pratos.add(new Prato("Bacalhau com Natas", "Bacalhau cremoso com natas", 12.99, null));
        pratos.add(new Prato("Arroz de Pato",      "Arroz de pato estufado", 12.99, null));
        pratos.add(new Prato("Salmão no Forno",    "Salmão assado com batata", 12.99, null));
        pratos.add(new Prato("Massa à Bolonhesa",  "Massa com molho de carne", 12.99, null));
    }*/

    public Prato getPrato(int id){
        if(id >= 0 && id < listPratos.size()){
            return listPratos.get(id);
        }
        return null;
    }


    //=========Delivery=========
    private List<Delivery> deliveries = new ArrayList<>();

    public List<Delivery> getDeliveries() { return deliveries; }

    private void loadDeliveries() {

    }

    public void criarDelivery(Delivery delivery){
        deliveries.add(delivery);
    }


    //================== USER AUTH ==========================

    //region - LOGIN | LOGOUT
    //callback authentication
    public interface AuthCallback{
        void onSuccess(String token);
        void onError(String message);
    }
    //login request
    public void login(String email, String pass, AuthCallback callback){
        JSONObject body = new JSONObject();
        try{
            body.put("email", email);
            body.put("password", pass);
        } catch (Exception e) {
            Log.d("debug", "Body nao foi enviado/criado");
            throw new RuntimeException(e);
        }
        Log.d("debug", body.toString());

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, mUrlAPI + "/login", body, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                Log.d("debug", "Entrou na api e fez o login");
                try{
                    String token = jsonObject.getString("token");
                    callback.onSuccess(token);
                    //Log.d("debug", "Token -> " + token);
                } catch (Exception e) {
                    Log.d("debug", "Nao encontrou token");
                    callback.onError("Não foi possivel encontrar o user");
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                if (volleyError.networkResponse != null) {
                    Log.d("debug", "Erro " + volleyError.networkResponse.statusCode + ": "
                            + new String(volleyError.networkResponse.data));
                    callback.onError("Email ou Password Incorretos");
                } else {
                    Log.d("debug", "Sem ligacao: " + volleyError.toString());
                    callback.onError("Sem ligação ao servidor");
                }
            }
        }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> h = new HashMap<>();
                h.put("Accept", "application/json");
                return h;
            }
        };

        volleyQueue.add(request);
    }


    //callback user
    public interface UserCallback{
        void onSuccess (JSONObject user);
        void onError(int code, String message);
    }
    //get User Current user
    public void getCurrentUser(String token, UserCallback callback){
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, mUrlAPI + "/user", null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                callback.onSuccess(jsonObject);
                Log.d("debug", "pegou o user");
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                int code = volleyError.networkResponse != null ? volleyError.networkResponse.statusCode : 0;
                callback.onError(code, "Erro ao obter o user");
                Log.d("debug","Erro ao obter o user");
            }
        }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> h = new HashMap<>();
                h.put("Accept", "application/json");
                h.put("Authorization", "Bearer " + token);
                return h;
            }
        };

        volleyQueue.add(request);
    }


    public interface LogoutCallback{
        void onDone();
    }
    public void logout(String token, LogoutCallback callback){
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, mUrlAPI + "/logout", null, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                callback.onDone();
                Log.d("debug", "Entrou na api e fez logout");
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                callback.onDone();
                Log.d("debug", "Fez logout local");
            }
        }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> h = new HashMap<>();
                h.put("Accept", "application/json");
                h.put("Authorization", "Bearer " + token);
                return h;
            }
        };

        volleyQueue.add(request);
    }

    public void register(String username, String email, String password, AuthCallback callback){
        JSONObject body = new JSONObject();
        try{
            body.put("username", username);
            body.put("email", email);
            body.put("password", password);
        } catch (Exception e) {
            Log.d("debug", "Body nao foi enviado/criado");
            callback.onError("Erro ao criar pedido");
            return;
        }
        Log.d("debug", "Dados register -> " + body.toString());

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, mUrlAPI + "/register", body, new Response.Listener<JSONObject>() {
            @Override
            public void onResponse(JSONObject jsonObject) {
                Log.d("debug", "Entrou na api e fez o register");
                try{
                    String token = jsonObject.getString("token");
                    callback.onSuccess(token);
                    //Log.d("debug", "Token -> " + token);
                } catch (Exception e) {
                    Log.d("debug", "Nao consegue criar conta");
                    callback.onError("Não foi possivel criar conta");
                }
            }
        }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError volleyError) {
                if (volleyError.networkResponse != null) {
                    int code = volleyError.networkResponse.statusCode;
                    Log.d("debug", "Erro " + code + ": " + new String(volleyError.networkResponse.data));

                    if (code == 422) {
                        callback.onError("Dados inválidos ou email já registado");
                    } else {
                        callback.onError("Erro ao criar conta");
                    }
                } else {
                    callback.onError("Sem ligação ao servidor");
                }
            }
        }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> h = new HashMap<>();
                h.put("Accept", "application/json");
                return h;
            }
        };


        volleyQueue.add(request);
    }

    //endregion

    //================ END USER AUTH ========================
}
