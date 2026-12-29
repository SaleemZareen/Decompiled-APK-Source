package com.jbs.hk.c.f;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: ReminderIntervalDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class q extends androidx.fragment.app.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.jbs.hk.c.c.p f10619f;
    private RadioGroup g;
    private ImageView h;
    private ImageView i;

    /* JADX INFO: compiled from: ReminderIntervalDialog.java */
    class a implements RadioGroup.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            q.this.f10619f.d(i, ((RadioButton) radioGroup.findViewById(i)).getText().toString());
            q.this.getDialog().dismiss();
        }
    }

    /* JADX INFO: compiled from: ReminderIntervalDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.this.getDialog().dismiss();
        }
    }

    /* JADX INFO: compiled from: ReminderIntervalDialog.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.this.getDialog().dismiss();
        }
    }

    @SuppressLint({"ValidFragment"})
    public q(com.jbs.hk.c.c.p pVar) {
        this.f10619f = pVar;
    }

    private void B(View view) {
        this.g = (RadioGroup) view.findViewById(R.id.rg_interval);
        this.h = (ImageView) view.findViewById(R.id.iv_back);
        this.i = (ImageView) view.findViewById(R.id.iv_close);
    }

    private void C() {
        this.h.setOnClickListener(new b());
        this.i.setOnClickListener(new c());
    }

    private void D() {
        this.g.setOnCheckedChangeListener(new a());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_interval_reminder, viewGroup, false);
        B(viewInflate);
        D();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        C();
        return viewInflate;
    }

    public q() {
    }
}
