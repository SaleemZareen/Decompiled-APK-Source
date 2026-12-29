package com.jbs.hk.c.f;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.jbs.hk.c.R;
import com.jbs.hk.c.components.GradientButton;

/* JADX INFO: compiled from: BackupNoteDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends androidx.fragment.app.b implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.jbs.hk.c.helper.i f10572f;
    GradientButton g;
    ImageView h;

    public b(com.jbs.hk.c.helper.i iVar, com.jbs.hk.c.c.f fVar) {
        this.f10572f = iVar;
    }

    private void A(View view) {
        this.h = (ImageView) view.findViewById(R.id.iv_close);
        this.g = (GradientButton) view.findViewById(R.id.btn_continue);
    }

    private void B() {
        this.h.setOnClickListener(this);
        this.g.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_continue || id == R.id.iv_close) {
            this.f10572f.f0(Boolean.TRUE);
            dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_backup_note_dialog, viewGroup, false);
        A(viewInflate);
        B();
        getDialog().getWindow().setBackgroundDrawableResource(R.drawable.round_shape_edittext);
        getDialog().getWindow().requestFeature(1);
        return viewInflate;
    }
}
