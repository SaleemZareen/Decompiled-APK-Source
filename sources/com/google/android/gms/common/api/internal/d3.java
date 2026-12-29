package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class d3 extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f4823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e3 f4824b;

    d3(e3 e3Var, Dialog dialog) {
        this.f4824b = e3Var;
        this.f4823a = dialog;
    }

    @Override // com.google.android.gms.common.api.internal.p1
    public final void a() {
        this.f4824b.g.o();
        if (this.f4823a.isShowing()) {
            this.f4823a.dismiss();
        }
    }
}
