package com.google.firebase.auth.internal;

import android.content.Context;
import com.google.firebase.auth.AuthResult;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class m implements com.google.android.gms.tasks.g<AuthResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.k f7987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f7988b;

    m(s sVar, com.google.android.gms.tasks.k kVar, Context context) {
        this.f7987a = kVar;
        this.f7988b = context;
    }

    @Override // com.google.android.gms.tasks.g
    public final /* bridge */ /* synthetic */ void b(AuthResult authResult) {
        this.f7987a.c(authResult);
        s.c(this.f7988b);
    }
}
