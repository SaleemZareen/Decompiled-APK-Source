package com.jbs.hk.c.e;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.database.Hkb_category;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ChartLegendsAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class o extends RecyclerView.g<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f10467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Hkb_category> f10468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<Float> f10470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10471e;

    /* JADX INFO: compiled from: ChartLegendsAdapter.java */
    public class a extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f10472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f10473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TextView f10474c;

        public a(o oVar, View view) {
            super(view);
            this.f10473b = (TextView) view.findViewById(R.id.tv_legend_name);
            this.f10474c = (TextView) view.findViewById(R.id.tv_amount);
            this.f10472a = (ImageView) view.findViewById(R.id.iv_color);
        }
    }

    public o(Context context, List<Hkb_category> list, List<Float> list2, int[] iArr, ArrayList<Integer> arrayList) {
        new ArrayList();
        new ArrayList();
        this.f10469c = context;
        this.f10468b = list;
        this.f10470d = list2;
        this.f10467a = iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i) {
        aVar.f10474c.setText(com.jbs.hk.c.k.n.q(Math.abs(this.f10468b.get(i).getBalance_amount()), new com.jbs.hk.c.helper.i(this.f10469c).n().intValue(), false));
        aVar.f10473b.setText(this.f10468b.get(i).getTitile());
        try {
            aVar.f10472a.setColorFilter(this.f10468b.get(i).getBox_color() != null ? Color.parseColor(this.f10468b.get(i).getBox_color()) : -16777216);
        } catch (Exception unused) {
            aVar.f10472a.setColorFilter(this.f10467a[i]);
        }
        if (i == this.f10471e) {
            aVar.f10473b.setTypeface(Typeface.createFromAsset(this.f10469c.getAssets(), "fonts/Montserrat-Bold.ttf"));
            aVar.f10474c.setTypeface(Typeface.createFromAsset(this.f10469c.getAssets(), "fonts/Montserrat-Bold.ttf"));
        } else {
            aVar.f10473b.setTypeface(Typeface.createFromAsset(this.f10469c.getAssets(), "fonts/Montserrat-Regular.ttf"));
            aVar.f10474c.setTypeface(Typeface.createFromAsset(this.f10469c.getAssets(), "fonts/Montserrat-Regular.ttf"));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_chart_legends, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10468b.size();
    }
}
