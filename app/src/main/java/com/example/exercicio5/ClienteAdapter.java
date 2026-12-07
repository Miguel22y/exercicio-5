package com.example.exercicio5;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ClienteAdapter extends RecyclerView.Adapter<ClienteAdapter.ClienteHolder> {
    private final List<Cliente> dados = new ArrayList<>();

    public ClienteAdapter(List<Cliente> iniciais) {
        this.dados.addAll(iniciais);
    }

    public void atualizar(List<Cliente> novosDados) {
        dados.clear();
        dados.addAll(novosDados);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ClienteHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cliente, parent, false);
        return new ClienteHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClienteHolder holder, int position) {
        Cliente c = dados.get(position);
        holder.tvNome.setText(c.getNome());
        holder.tvTelefone.setText(c.getTelefone());
    }

    @Override
    public int getItemCount() {
        return dados.size();
    }

    static class ClienteHolder extends RecyclerView.ViewHolder {
        final TextView tvNome;
        final TextView tvTelefone;

        ClienteHolder(@NonNull View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvTelefone = itemView.findViewById(R.id.tvTelefone);
        }
    }
}