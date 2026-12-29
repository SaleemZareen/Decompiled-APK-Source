package com.jbs.hk.c.f;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.c.z;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: WipeAllDataDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class u extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f10629f;
    private TextView g;
    private TextView h;
    private ImageView i;
    private z j;
    private ProgressDialog k;

    public u(z zVar) {
        this.j = zVar;
    }

    private void A(View view) {
        this.i = (ImageView) view.findViewById(R.id.iv_close);
        this.f10629f = (TextView) view.findViewById(R.id.tv_wipe_local);
        this.g = (TextView) view.findViewById(R.id.tv_wipe_server);
        this.h = (TextView) view.findViewById(R.id.tv_cancel);
    }

    private void B() {
        this.i.setOnClickListener(this);
        this.f10629f.setOnClickListener(this);
        this.g.setOnClickListener(this);
        this.h.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.iv_close /* 2131296849 */:
            case R.id.tv_cancel /* 2131297753 */:
                getDialog().dismiss();
                break;
            case R.id.tv_wipe_local /* 2131298069 */:
                this.j.a(0, this.k);
                break;
            case R.id.tv_wipe_server /* 2131298070 */:
                if (!com.jbs.hk.c.k.i.b(getContext())) {
                    com.jbs.hk.c.k.m.c(getView(), "Check your internet connection.", 2000);
                } else {
                    getDialog().dismiss();
                    ProgressDialog progressDialogShow = ProgressDialog.show(getContext(), BuildConfig.FLAVOR, "Wiping data..");
                    this.k = progressDialogShow;
                    progressDialogShow.show();
                    this.j.a(1, this.k);
                }
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_wipe_all_data, viewGroup, false);
        A(viewInflate);
        B();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }
}
