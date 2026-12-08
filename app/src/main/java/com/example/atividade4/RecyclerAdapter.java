package com.example.atividade4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {

    private ArrayList<ChamadaRecebida> listaChamadas;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditar(ChamadaRecebida chamada);
        void onExcluir(ChamadaRecebida chamada);
    }

    public RecyclerAdapter(ArrayList<ChamadaRecebida> listaChamadas, OnItemClickListener listener) {
        this.listaChamadas = listaChamadas;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contato, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        ChamadaRecebida chamada = listaChamadas.get(position);

        holder.text_nome.setText(chamada.getNome());
        holder.text_numero.setText(chamada.getNumero());
        holder.text_qntLigacoes.setText("Ligações: " + chamada.getQntLigacoes());

        holder.btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.onEditar(chamada);
            }
        });

        holder.btnExcluir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                listener.onExcluir(chamada);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaChamadas.size();
    }

    public void atualizarLista(ArrayList<ChamadaRecebida> novaLista) {
        this.listaChamadas = novaLista;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView text_nome;
        TextView text_numero;
        TextView text_qntLigacoes;
        ImageButton btnEditar;
        ImageButton btnExcluir;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            text_nome = itemView.findViewById(R.id.text_nome);
            text_numero = itemView.findViewById(R.id.text_numero);
            text_qntLigacoes = itemView.findViewById(R.id.text_qntLigacoes);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnExcluir = itemView.findViewById(R.id.btnExcluir);
        }
    }
}