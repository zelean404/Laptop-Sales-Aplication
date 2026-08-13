package com.example.akademik_mysql;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class UbahData extends AppCompatActivity {
    //deklarasi variabel
    private EditText code_txtNIM, code_txtNama;
    private Button code_btnUbah, code_btnHapus;
    private TextView code_txtStatus;

    //deklarasi variabel tambahan
    private String URL = "default";
    //Catatan: URL di atas tolong disesuaikan dengan IP4 kalian, cek di Command Prompt, ketik ipconfig
    //URL ini berubah sesuai dengan button yang diklik

    //Stringrequest salah satu library volley utk menangkap data
    StringRequest stringRequest;
    RequestQueue requestQueue;

    //deklarasi variabel tambahan
    private String nim, nama; //variabel ini digunakan untuk menampung isi dari "code_txtNIM" dan "code_txtNama"

    //variabel tambahan untuk temporary pengambilan data dari Intent
    private String temp_nim, temp_nama;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubah_data);

        //konfigurasi
        code_txtNIM = (EditText)findViewById(R.id.txtNIM);
        code_txtNama = (EditText)findViewById(R.id.txtNama);
        code_btnUbah = (Button)findViewById(R.id.btnUbah);
        code_btnHapus = (Button)findViewById(R.id.btnHapus);
        code_txtStatus = (TextView) findViewById(R.id.txtStatus);

        //mengirim data yang diperoleh dari activity sebelumnya menggunakan intent
        //menggunakan getIntent untuk mengakses intent sebelumnya
        Intent intent = getIntent();
        //masukan variabel nim ke dalam variabel temporary nim
        temp_nim = intent.getStringExtra(CariData.tampung_nim);
        code_txtNIM.setText(temp_nim);
        //masukan variabel nama ke dalam variabel temporary nama
        temp_nama = intent.getStringExtra(CariData.tampung_nama);
        code_txtNama.setText(temp_nama);

        /*
        MASIH COBA2
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        String username_string = extras.getString("EXTRA_USERNAME");
        String password_string = extras.getString("EXTRA_PASSWORD");*/

        //ketika btnUbah diklik
        code_btnUbah.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //selalu mulai dengan try...catch...
                try {
                    //untuk memastikan data yang terkirim sudah terisi di EditText, maka EditText tidak boleh kosong
                    //tampung data dari EditText ke variabel
                    nim = code_txtNIM.getText().toString().trim();
                    nama = code_txtNama.getText().toString().trim();

                    //cek terlebih dahulu jika inputan nama kosong atau tidak
                    if (nama.equals("")) //jika inputan kosong
                    {
                        code_txtStatus.setText("Nama masih kosong"); //cara 1 dengan TextView
                        //Toast.makeText(getApplicationContext(), "Nama masih kosong", Toast.LENGTH_LONG).show(); //cara 2 dengan Toast
                    }
                    else
                    {
                        //isi URL sesuai file update.php
                        URL = "http://192.168.237.145/_edo/mobile2/update.php";

                        //instance of class
                        stringRequest = new StringRequest(Request.Method.POST, URL, new Response.Listener<String>() {
                            @Override
                            public void onResponse(String response) {
                                //untuk mengecek masuk di method onResponse()
                                //code_txtStatus.setText("masuk di method onResponse()"); //cara 1 dengan TextView
                                //Toast.makeText(getApplicationContext(), "masuk di method onResponse()", Toast.LENGTH_LONG).show(); //cara 2 dengan Toast

                                //cek apakah response = "Update" atau "Gagal Update"
                                //jika response = "Update", akan muncul Toast Data Berhasil Dirubah
                                if (response.equals("Update"))
                                    //membuat Toast untuk pesan data tersimpan
                                    Toast.makeText(getApplicationContext(), "Data Berhasil Diubah", Toast.LENGTH_LONG).show();
                                else
                                    Toast.makeText(getApplicationContext(), "Data Gagal Diubah", Toast.LENGTH_LONG).show();

                            }
                        }, new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                code_txtStatus.setText("masuk di method onError()"); //cara 1 dengan TextView
                                //Toast.makeText(getApplicationContext(), "masuk di method onError()", Toast.LENGTH_LONG).show(); //cara 2 dengan Toast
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
                                data.put("nama", nama);
                                return data;
                            }
                        };
                        //request ke Volley
                        requestQueue = Volley.newRequestQueue(getApplicationContext());
                        requestQueue.add(stringRequest);
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        //ketika btnHapus diklik
        code_btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //selalu mulai dengan try...catch...
                try {
                    //untuk memastikan data yang terkirim sudah terisi di EditText, maka EditText tidak boleh kosong
                    //tampung data dari EditText ke variabel
                    nim = code_txtNIM.getText().toString().trim();

                    //isi URL sesuai file delete.php
                    URL = "http://192.168.237.145/_edo/mobile2/delete.php";

                    //instance of class
                    stringRequest = new StringRequest(Request.Method.POST, URL, new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            //untuk mengecek masuk di method onResponse()
                            //code_txtStatus.setText("masuk di method onResponse()"); //cara 1 dengan TextView
                            //Toast.makeText(getApplicationContext(), "masuk di method onResponse()", Toast.LENGTH_LONG).show(); //cara 2 dengan Toast

                            //cek apakah response = "Delete" atau "Gagal Delete"
                            //jika response = "Delete", akan muncul Toast Data Berhasil Dihapus
                            if (response.equals("Delete"))
                                //membuat Toast untuk pesan data tersimpan
                                Toast.makeText(getApplicationContext(), "Data Berhasil Dihapus", Toast.LENGTH_LONG).show();
                            else
                                Toast.makeText(getApplicationContext(), "Data Gagal Dihapus", Toast.LENGTH_LONG).show();

                        }
                    }, new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            code_txtStatus.setText("masuk di method onError()"); //cara 1 dengan TextView
                            //Toast.makeText(getApplicationContext(), "masuk di method onError()", Toast.LENGTH_LONG).show(); //cara 2 dengan Toast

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
    }
}