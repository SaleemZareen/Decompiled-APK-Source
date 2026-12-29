package com.google.android.gms.appinvite;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ PreviewActivity f4632f;

    a(PreviewActivity previewActivity) {
        this.f4632f = previewActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f4632f.finish();
    }
}
