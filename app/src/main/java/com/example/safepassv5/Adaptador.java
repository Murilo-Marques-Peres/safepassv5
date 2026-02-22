package com.example.safepassv5;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Adaptador extends RecyclerView.Adapter<Adaptador.NossoViewHolder> {
    private ArrayList<InfoPass> lista1 = new ArrayList<>();

    @NonNull
    @Override
    public Adaptador.NossoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.itens, parent, false);
        NossoViewHolder viewHolder = new NossoViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull Adaptador.NossoViewHolder holder, int position) {
        InfoPass infoPass = lista1.get(position);
        holder.mTextViewPlataforma.setText(infoPass.getPlataforma1());
        holder.mTextViewConta.setText(infoPass.getUsuario1());
        holder.mTextViewSenha.setText(infoPass.getSenha1());

    }

    @Override
    public int getItemCount() {
        if(lista1 == null) {
            return 0;
        }
        return lista1.size();
    }
    public class NossoViewHolder extends RecyclerView.ViewHolder {
        TextView mTextViewPlataforma, mTextViewConta, mTextViewSenha;
        public NossoViewHolder(@NonNull View itemView) {
            super(itemView);

            mTextViewPlataforma = itemView.findViewById(R.id.plataformaTV);
            mTextViewConta = itemView.findViewById(R.id.usuarioTV);
            mTextViewSenha = itemView.findViewById(R.id.senhaTV);
        }
    }
    public void atualizarListagemCompleta(ArrayList<InfoPass> lista1){
        this.lista1 = lista1;
        notifyDataSetChanged();
    }
}
