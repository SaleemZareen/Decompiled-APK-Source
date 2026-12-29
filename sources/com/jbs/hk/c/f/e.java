package com.jbs.hk.c.f;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: ConfirmationDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f10575f;
    private TextView g;
    private TextView h;
    private TextView i;
    private ImageView j;
    private com.jbs.hk.c.c.t k;
    private String l;
    private String m;

    public e(String str, String str2, com.jbs.hk.c.c.t tVar) {
        this.l = str;
        this.m = str2;
        this.k = tVar;
    }

    private void A() {
        this.f10575f.setText(this.l);
        this.g.setText(this.m);
    }

    private void B(View view) {
        this.j = (ImageView) view.findViewById(R.id.iv_close);
        this.h = (TextView) view.findViewById(R.id.btn_yes);
        this.i = (TextView) view.findViewById(R.id.btn_no);
        this.f10575f = (TextView) view.findViewById(R.id.tv_title);
        this.g = (TextView) view.findViewById(R.id.tv_description);
    }

    private void C() {
        this.j.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.btn_no) {
            if (id == R.id.btn_yes) {
                this.k.a(1);
                return;
            } else if (id != R.id.iv_close) {
                return;
            }
        }
        getDialog().dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_confirmation, viewGroup, false);
        B(viewInflate);
        C();
        A();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }
}
