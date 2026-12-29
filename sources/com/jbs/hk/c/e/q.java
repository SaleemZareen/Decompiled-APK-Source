package com.jbs.hk.c.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.database.Hkb_category;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChooseCategoryAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class q extends RecyclerView.g<a> implements com.jbs.hk.c.c.d, com.jbs.hk.c.c.h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List<List<Hkb_category>> f10491f;
    List<String> g = new ArrayList();
    private List<Object> h;
    private Context i;

    /* JADX INFO: compiled from: ChooseCategoryAdapter.java */
    public class a extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final RecyclerView f10492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public TextView f10493b;

        public a(q qVar, View view) {
            super(view);
            this.f10493b = (TextView) view.findViewById(R.id.tv_date);
            this.f10492a = (RecyclerView) view.findViewById(R.id.recycler_view);
        }
    }

    public q(Context context, List<Object> list, String str) {
        this.f10491f = new ArrayList();
        this.i = context;
        this.h = list;
        this.f10491f = new ArrayList();
        new com.jbs.hk.c.helper.i(context);
    }

    public void a(List<com.jbs.hk.c.g.i.u.a> list) {
        for (int i = 0; i < list.size(); i++) {
            this.f10491f.add(list.get(i).a());
            this.g.add(list.get(i).b());
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        List<Hkb_category> list = this.f10491f.get(i);
        aVar.f10492a.setLayoutManager(new GridLayoutManager(this.i, 3));
        l lVar = new l(this.i, list, this, true);
        aVar.f10492a.setNestedScrollingEnabled(false);
        aVar.f10492a.setAdapter(lVar);
        aVar.f10493b.setText(this.g.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_transactions, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10491f.size();
    }

    @Override // com.jbs.hk.c.c.h
    public void q(long j, String str, String str2) {
    }

    @Override // com.jbs.hk.c.c.h
    public void v(String str) {
    }
}
