package com.jbs.hk.c.f;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: AccountExistDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f10571f;
    private TextView g;
    private String h;

    public a(String str) {
        this.h = str;
    }

    private void A() {
        this.f10571f.setText(this.h);
    }

    private void B(View view) {
        this.f10571f = (TextView) view.findViewById(R.id.tv_description);
        this.g = (TextView) view.findViewById(R.id.tv_okay);
    }

    private void C() {
        this.g.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R.id.tv_okay) {
            return;
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_account_exist, viewGroup, false);
        B(viewInflate);
        C();
        A();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }
}
