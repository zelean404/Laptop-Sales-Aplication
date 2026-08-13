package com.example.akademik_mysql;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class CariData extends AppCompatActivity {

    //deklarasi variabel
    private EditText code_txtCari;
    private Button code_btnCari;
    private TextView code_txtStatus;
    private ListView code_lvMahasiswa;

    //deklarasi variabel tambahan
    //private String URL = "http://192.168.120.95/_edo/mobile2/select.php";
    private String URL = "http://172.16.41.210/_edo/mobile2/search.php";
    //Catatan: URL di atas tolong disesuaikan dengan IP4 kalian, cek di Command Prompt, ketik ipconfig

    //Stringrequest salah satu library volley utk menangkap data
    StringRequest stringRequest;
    RequestQueue requestQueue;

    //deklarasi variable untuk Json
    private JSONObject jsonObj; //digunakan untuk proses pengambilan data JSon
    private JSONArray jsonMahasiswa, jsonMahasiswa2;
    private JSONObject jsonData, jsonData2;

    //arrayadapter digunakan untuk menampung data dalam array
    private ArrayAdapter adapterMahasiswa;

    //variabel temporary
    String nim, nama; //variabel ini digunakan untuk menampung isi dari nim dan nama

    //variabel statis untuk dikirim datanya menggunakan putExtra dan dikenal di activity lain
    static String tampung_nim, tampung_nama;
    static ArrayList array_nim, array_nama;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cari_data);

        //konfigurasi
        code_txtCari = (EditText) findViewById(R.id.txtCari);
        code_btnCari = (Button)findViewById(R.id.btnCari);
        code_txtStatus = (TextView) findViewById(R.id.txtStatus);
        code_lvMahasiswa = (ListView)findViewById(R.id.lvMahasiswa);

        //membuat constructor ArrayAdapter (dengan 2 parameter)
        //android.R.layout.simple_list_item_1 adalah layout bawaan dari Android sendiri
        adapterMahasiswa = new ArrayAdapter(getApplicationContext(), android.R.layout.simple_list_item_1);

        //ketika btnCari diklik
        code_btnCari.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //selalu mulai dengan try...catch...
                try {
                    //untuk memastikan data yang terkirim sudah terisi di EditText, maka EditText tidak boleh kosong
                    //tampung data dari EditText ke variabel
                    nim = code_txtCari.getText().toString().trim();

                    //instance of class
                    stringRequest = new StringRequest(Request.Method.POST, URL, new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            code_txtStatus.setText("masuk di method onResponse()");

                            //selalu mulai dengan try...catch...
                            try {
                                //bersihkan adapter
                                adapterMahasiswa.clear();

                                //instance of class JSONObj
                                jsonObj = new JSONObject(response);
                                //instance of class JSONObj. Isi parameter berdasarkan dari nama array di JSON
                                jsonMahasiswa = jsonObj.getJSONArray("mahasiswa");
                                //hitung jumlah baris data
                                for (int i = 0; i < jsonMahasiswa.length(); i++)
                                {
                                    jsonData = jsonMahasiswa.getJSONObject(i);
                                    //tampung data ke dalam variabel
                                    nim = jsonData.getString("nim");
                                    nama = jsonData.getString("nama");

                                    //membuat data adapter menggunakan method add()
                                    adapterMahasiswa.add("NIM = " + nim + "\n" + "Nama = " + nama);
                                }
                                //mengirim data adapter utk di tempatkan ke dalam List view menggunakan method setAdapter()
                                code_lvMahasiswa.setAdapter(adapterMahasiswa);
                            }
                            catch (Exception e) {
                                e.printStackTrace();
                            }

                            //888888
                            //selalu mulai dengan try...catch...
                            try {
                                //instance of class JSONObj
                                jsonObj = new JSONObject(response);
                                //instance of class JSONObj. Isi parameter berdasarkan dari nama array di JSON
                                jsonMahasiswa2 = jsonObj.getJSONArray("mahasiswa");

                                //hitung jumlah baris data
                                for (int i = 0; i < jsonMahasiswa2.length(); i++)
                                {
                                    jsonData2 = jsonMahasiswa2.getJSONObject(i);
                                    //tampung data ke dalam variabel
                                    nim = jsonData2.getString("nim");
                                    nama = jsonData2.getString("nama");

                                    //tampung ke dalam arraylist agar bisa dibaca di intent
                                    array_nim.add(nim);
                                    array_nama.add(nama);
                                }
                            }
                            catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            code_txtStatus.setText("masuk di method onError()");
                        }
                    })
                    {
                        //anda cukup menuliskan "map", lalu enter. Otomatis method getParams akan terbentuk
                        @Nullable
                        @Override
                        protected Map<String, String> getParams() throws AuthFailureError {
                            //jika script masih ada warning, brarti blom di transfer menggunakan method POST
                            //oleh karena itu, dibutuhkan 3 baris script ini untuk mengirim data ke login.php
                            Map<String, String> data = new HashMap<>();
                            data.put("nim", nim);
                            return data;
                        }
                    };
                    //request ke Volley
                    requestQueue = Volley.newRequestQueue(getApplicationContext());
                    requestQueue.add(stringRequest);
                }
                catch (Exception e) {
                    e.printStackTrace();
                }

            }
        });

        //ketika list item pada listview diklik
        code_lvMahasiswa.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                //ambil data, gunakan Intent
                //method konstruktor menggunakan 2 parameter
                //Parameter pertama berisi getApplicationContext()
                //Parameter kedua berisi class yang akan dituju
                //--Intent intent = new Intent(getApplicationContext(), UbahData.class);
                //menggunakan method putExtra dengan 2 parameter, untuk mengirim data
                //parameter 1 berisi variabel yang akan dikirim datanya ke activity lain
                //parameter 2 berisi isi/value yang diambil dari posisi list item adapater yang dipilih
                //intent.putExtra(tampung_nim, adapterMahasiswa.getItem(position).toString());
                //--intent.putExtra(tampung_nim, array_nim.get(position).toString());
                //--intent.putExtra(tampung_nama, array_nama.get(position).toString());
                //startactivity digunakan menjalankan intent
                //--startActivity(intent);

               /* Bundle extras = new Bundle();
                extras.putString(tampung_nim, array_nim.get(position).toString());
                extras.putString(tampung_nama, array_nama.get(position).toString());
                intent.putExtras(extras);
                startActivity(intent);*/

                //Toast.makeText(getApplicationContext(), (array_nim.get(position)).toString(), Toast.LENGTH_LONG).show(); //cara 2 dengan Toast

            }
        });
    }
}