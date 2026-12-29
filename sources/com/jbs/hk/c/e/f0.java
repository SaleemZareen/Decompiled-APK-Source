package com.jbs.hk.c.e;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: RecentSeachAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class f0 extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<String> f10314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.jbs.hk.c.c.p f10315b;

    /* JADX INFO: compiled from: RecentSeachAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10316f;

        a(int i) {
            this.f10316f = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            f0.this.f10315b.d(0, (String) f0.this.f10314a.get(this.f10316f));
        }
    }

    /* JADX INFO: compiled from: RecentSeachAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f10317a;

        public b(f0 f0Var, View view) {
            super(view);
            this.f10317a = (TextView) view.findViewById(R.id.tv_name);
        }
    }

    public f0(androidx.fragment.app.c cVar, ArrayList<String> arrayList, com.jbs.hk.c.c.p pVar) {
        this.f10314a = arrayList;
        this.f10315b = pVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        bVar.f10317a.setText(this.f10314a.get(i));
        bVar.itemView.setOnClickListener(new a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_recent_search, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10314a.size();
    }
}
