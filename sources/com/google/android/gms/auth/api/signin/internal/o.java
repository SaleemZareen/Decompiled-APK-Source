package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static o f4658c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f4659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    GoogleSignInAccount f4660b;

    private o(Context context) {
        b bVarB = b.b(context);
        this.f4659a = bVarB;
        this.f4660b = bVarB.c();
        bVarB.d();
    }

    public static synchronized o b(Context context) {
        return e(context.getApplicationContext());
    }

    private static synchronized o e(Context context) {
        o oVar = f4658c;
        if (oVar != null) {
            return oVar;
        }
        o oVar2 = new o(context);
        f4658c = oVar2;
        return oVar2;
    }

    public final synchronized GoogleSignInAccount a() {
        return this.f4660b;
    }

    public final synchronized void c() {
        this.f4659a.a();
        this.f4660b = null;
    }

    public final synchronized void d(GoogleSignInOptions googleSignInOptions, GoogleSignInAccount googleSignInAccount) {
        this.f4659a.f(googleSignInAccount, googleSignInOptions);
        this.f4660b = googleSignInAccount;
    }
}
