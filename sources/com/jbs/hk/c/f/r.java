package com.jbs.hk.c.f;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: SessionBreakAlertDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class r extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.jbs.hk.c.c.f f10623f;
    private ImageView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private String k;

    @SuppressLint({"ValidFragment"})
    public r(String str, com.jbs.hk.c.c.f fVar) {
        this.k = str;
        this.f10623f = fVar;
    }

    private void A() {
        this.i.setText("Hello " + this.k);
    }

    private void B(View view) {
        this.g = (ImageView) view.findViewById(R.id.iv_close);
        this.h = (TextView) view.findViewById(R.id.tv_continue);
        this.j = (TextView) view.findViewById(R.id.tv_cancel);
        this.i = (TextView) view.findViewById(R.id.tv_title);
    }

    private void C() {
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.j.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.iv_close || id == R.id.tv_cancel) {
            getDialog().dismiss();
        } else {
            if (id != R.id.tv_continue) {
                return;
            }
            this.f10623f.r();
            getDialog().dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_session_break_alert, viewGroup, false);
        B(viewInflate);
        A();
        C();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }

    public r() {
    }
}
