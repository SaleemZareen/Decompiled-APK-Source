package com.google.firebase.auth.internal;

import android.content.Context;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class n implements com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.k f7989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f7990b;

    n(s sVar, com.google.android.gms.tasks.k kVar, Context context) {
        this.f7989a = kVar;
        this.f7990b = context;
    }

    @Override // com.google.android.gms.tasks.f
    public final void c(Exception exc) {
        this.f7989a.b(exc);
        s.c(this.f7990b);
    }
}
