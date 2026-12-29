package com.jbs.hk.c.e;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import java.util.List;

/* JADX INFO: compiled from: WishListOfferAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class p0 extends RecyclerView.g<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.fragment.app.c f10483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.jbs.hk.c.i.s> f10484b;

    /* JADX INFO: compiled from: WishListOfferAdapter.java */
    public class a extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TextView f10485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f10486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TextView f10487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextView f10488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ImageView f10489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final TextView f10490f;

        public a(p0 p0Var, View view) {
            super(view);
            this.f10485a = (TextView) view.findViewById(R.id.tv_deal_name);
            this.f10486b = (TextView) view.findViewById(R.id.tv_deal_category);
            this.f10487c = (TextView) view.findViewById(R.id.tv_deal_expiry);
            this.f10488d = (TextView) view.findViewById(R.id.tv_deal_price);
            this.f10490f = (TextView) view.findViewById(R.id.tv_deal_discount_price);
            this.f10489e = (ImageView) view.findViewById(R.id.iv_image);
        }
    }

    public p0(androidx.fragment.app.c cVar, List<com.jbs.hk.c.i.s> list) {
        this.f10483a = cVar;
        this.f10484b = list;
    }

    public void a(a aVar, int i) {
        com.jbs.hk.c.i.s sVar = this.f10484b.get(i);
        aVar.f10485a.setText(sVar.a().f());
        TextView unused = aVar.f10486b;
        sVar.a().a().a();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_wishlist_offers, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10484b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.c0 c0Var, int i) {
        a((a) c0Var, i);
        throw null;
    }
}
