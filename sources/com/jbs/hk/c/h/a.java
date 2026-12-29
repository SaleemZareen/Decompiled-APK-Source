package com.jbs.hk.c.h;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: ActivitiesItemHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends RecyclerView.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f11005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f11006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f11007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f11008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f11009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RelativeLayout f11010f;
    public View g;
    public TextView h;
    public TextView i;
    public TextView j;
    public TextView k;
    public TextView l;
    public TextView m;
    public TextView n;

    public a(View view) {
        super(view);
        this.g = view;
        this.f11009e = (ImageView) view.findViewById(R.id.iv_image);
        this.f11006b = view.findViewById(R.id.view_type);
        this.h = (TextView) view.findViewById(R.id.tv_category_name);
        this.f11007c = (TextView) view.findViewById(R.id.tv_account_name);
        this.i = (TextView) view.findViewById(R.id.tv_description);
        this.j = (TextView) view.findViewById(R.id.tv_date);
        this.k = (TextView) view.findViewById(R.id.tv_amount);
        this.l = (TextView) view.findViewById(R.id.tv_day);
        this.m = (TextView) view.findViewById(R.id.tv_pkr);
        this.f11010f = (RelativeLayout) view.findViewById(R.id.iv_store_image);
        this.n = (TextView) view.findViewById(R.id.tv_year);
        this.f11005a = (ImageView) view.findViewById(R.id.iv_more);
        this.f11008d = (TextView) view.findViewById(R.id.tv_travel_amount);
        this.i = (TextView) view.findViewById(R.id.tv_description);
    }
}
