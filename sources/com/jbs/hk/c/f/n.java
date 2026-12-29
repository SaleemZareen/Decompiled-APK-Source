package com.jbs.hk.c.f;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.jbs.hk.c.R;

/* JADX INFO: compiled from: NitSubmissionDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class n extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f10614f;
    private TextView g;
    private TextView h;
    com.jbs.hk.c.c.q i;

    public n(com.jbs.hk.c.c.q qVar) {
        this.i = qVar;
    }

    private void A() {
        getDialog().setCanceledOnTouchOutside(false);
        getDialog().setCancelable(false);
    }

    private void B(View view) {
        this.f10614f = (ImageView) view.findViewById(R.id.iv_close);
        this.g = (TextView) view.findViewById(R.id.tv_continue);
        this.h = (TextView) view.findViewById(R.id.tv_cancel);
    }

    private void C() {
        this.f10614f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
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
            this.i.a();
            getDialog().dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_nit_submission, viewGroup, false);
        B(viewInflate);
        A();
        C();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }
}
