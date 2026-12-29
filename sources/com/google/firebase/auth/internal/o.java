package com.google.firebase.auth.internal;

import android.content.Context;
import com.google.firebase.auth.AuthResult;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o implements com.google.android.gms.tasks.g<AuthResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.k f7991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f7992b;

    o(s sVar, com.google.android.gms.tasks.k kVar, Context context) {
        this.f7991a = kVar;
        this.f7992b = context;
    }

    @Override // com.google.android.gms.tasks.g
    public final /* bridge */ /* synthetic */ void b(AuthResult authResult) {
        this.f7991a.c(authResult);
        s.c(this.f7992b);
    }
}
