package com.jbs.hk.c.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: RecordSyncedUnsyncedAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class g0 extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f10328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10329c;

    /* JADX INFO: compiled from: RecordSyncedUnsyncedAdapter.java */
    class a implements View.OnClickListener {
        a(g0 g0Var) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* JADX INFO: compiled from: RecordSyncedUnsyncedAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f10330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f10331b;

        public b(g0 g0Var, View view) {
            super(view);
            this.f10330a = (TextView) view.findViewById(R.id.tv_record_count);
            this.f10331b = (TextView) view.findViewById(R.id.tv_record_name);
        }
    }

    public g0(Context context, ArrayList<String> arrayList, int i) {
        this.f10327a = context;
        this.f10328b = arrayList;
        this.f10329c = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        String[] strArrSplit = this.f10328b.get(i).split(" ", 2);
        bVar.f10330a.setText(strArrSplit[0]);
        bVar.f10331b.setText(strArrSplit[1]);
        if (this.f10329c == 1) {
            bVar.f10330a.setTextColor(this.f10327a.getResources().getColor(R.color.red));
        } else {
            bVar.f10330a.setTextColor(this.f10327a.getResources().getColor(R.color.colorAccent));
        }
        bVar.itemView.setOnClickListener(new a(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_synced_unsynced_record, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10328b.size();
    }
}
