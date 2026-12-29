package com.jbs.hk.c.f;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.jbs.hk.c.R;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: OneButtonDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class o extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.jbs.hk.c.c.f f10615f;
    private ImageView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private String k;
    private String l;
    private String m;
    private boolean n;

    @SuppressLint({"ValidFragment"})
    public o(com.jbs.hk.c.c.f fVar) {
        this.f10615f = fVar;
    }

    private void A() {
        if (getArguments() != null) {
            this.l = getArguments().getString("title", BuildConfig.FLAVOR);
            this.m = getArguments().getString("desc", BuildConfig.FLAVOR);
            this.k = getArguments().getString("action", BuildConfig.FLAVOR);
            this.n = getArguments().getBoolean("is_delete", false);
        }
    }

    private void B() {
        this.j.setText(this.m);
        this.i.setText(this.l);
        this.h.setText(this.k);
        if (this.n) {
            this.h.setBackgroundColor(Color.parseColor("#FFFDD1D1"));
            this.h.setTextColor(Color.parseColor("#FF9D5252"));
        }
    }

    private void C(View view) {
        this.g = (ImageView) view.findViewById(R.id.iv_close);
        this.h = (TextView) view.findViewById(R.id.btn_action);
        this.i = (TextView) view.findViewById(R.id.tv_title);
        this.j = (TextView) view.findViewById(R.id.tv_desc);
    }

    private void D() {
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_action) {
            this.f10615f.r();
            getDialog().dismiss();
        } else {
            if (id != R.id.iv_close) {
                return;
            }
            getDialog().dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_one_button, viewGroup, false);
        A();
        C(viewInflate);
        B();
        D();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }

    public o() {
    }
}
