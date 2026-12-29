package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class c0 extends e0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Intent f5008f;
    final /* synthetic */ Activity g;
    final /* synthetic */ int h;

    c0(Intent intent, Activity activity, int i) {
        this.f5008f = intent;
        this.g = activity;
        this.h = i;
    }

    @Override // com.google.android.gms.common.internal.e0
    public final void a() {
        Intent intent = this.f5008f;
        if (intent != null) {
            this.g.startActivityForResult(intent, this.h);
        }
    }
}
