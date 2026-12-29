package com.jbs.hk.c.e;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: IconAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class a0 extends RecyclerView.g<b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10217a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f10219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10220d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.jbs.hk.c.c.h f10222f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String[] f10218b = {"personal_inactive", "home_active", "vehicle_inactive", "education_inactive", "travel_inactive", "wedding_inactive", "family_inactive", "electronics_inactive", "emergency_inactive", "hajj_inactive", "profit_inactive", "gifts_inactive", "shopping_inactive", "party_inactive", "appliances_inactive", "other_inactive"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<b> f10221e = new ArrayList();

    /* JADX INFO: compiled from: IconAdapter.java */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f10223f;

        a(int i) {
            this.f10223f = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a0.this.f10220d = this.f10223f;
            if (a0.this.f10217a == 1) {
                a0.this.f10222f.v(a0.this.f10218b[this.f10223f]);
            } else {
                a0.this.f10222f.v(a0.this.f10218b[this.f10223f]);
            }
            a0.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: IconAdapter.java */
    public class b extends RecyclerView.c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f10224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f10225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RelativeLayout f10226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private RelativeLayout f10227d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f10228e;

        public b(a0 a0Var, View view) {
            super(view);
            this.f10228e = view;
            this.f10225b = (ImageView) view.findViewById(R.id.iv_category);
            this.f10224a = (TextView) view.findViewById(R.id.tv_category);
            this.f10226c = (RelativeLayout) view.findViewById(R.id.rl_background_stroke);
            this.f10227d = (RelativeLayout) view.findViewById(R.id.rl_background_solid);
        }
    }

    public a0(Context context, com.jbs.hk.c.c.h hVar, int i, String str) {
        this.f10219c = context;
        this.f10222f = hVar;
        this.f10217a = i;
    }

    public long d() {
        return this.f10220d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i) {
        int identifier;
        int iD = androidx.core.content.a.d(this.f10219c, R.color.colorPrimaryDark);
        com.jbs.hk.c.k.n.r0(bVar.f10226c, iD);
        bVar.f10224a.setText(this.f10218b[i].split("_")[0].substring(0, 1).toUpperCase() + this.f10218b[i].split("_")[0].substring(1).toLowerCase());
        if (this.f10220d == i) {
            com.jbs.hk.c.k.n.r0(bVar.f10227d, 0);
            com.jbs.hk.c.k.n.r0(bVar.f10226c, iD);
        } else {
            com.jbs.hk.c.k.n.r0(bVar.f10227d, -1);
            com.jbs.hk.c.k.n.r0(bVar.f10226c, 0);
        }
        this.f10221e.add(bVar);
        if (this.f10217a == 1) {
            identifier = this.f10219c.getResources().getIdentifier("@drawable/" + this.f10218b[i], null, this.f10219c.getPackageName());
        } else {
            identifier = this.f10219c.getResources().getIdentifier("@drawable/" + this.f10218b[i], null, this.f10219c.getPackageName());
        }
        bVar.f10225b.setImageResource(identifier);
        bVar.f10228e.setOnClickListener(new a(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new b(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.list_item_categories, viewGroup, false));
    }

    public void g(String str) {
        this.f10220d = Arrays.asList(this.f10218b).indexOf(str.replace("@drawable/", BuildConfig.FLAVOR));
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.f10218b.length;
    }
}
