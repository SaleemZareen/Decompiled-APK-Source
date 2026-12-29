package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class k2 extends com.google.android.gms.signin.internal.c implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c {
    private static final com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> m = b.d.a.c.e.e.f2484c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f4860f;
    private final Handler g;
    private final com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> h;
    private final Set<Scope> i;
    private final com.google.android.gms.common.internal.d j;
    private b.d.a.c.e.f k;
    private j2 l;

    public k2(Context context, Handler handler, com.google.android.gms.common.internal.d dVar) {
        com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a = m;
        this.f4860f = context;
        this.g = handler;
        com.google.android.gms.common.internal.p.l(dVar, "ClientSettings must not be null");
        this.j = dVar;
        this.i = dVar.g();
        this.h = abstractC0175a;
    }

    static /* bridge */ /* synthetic */ void A2(k2 k2Var, zak zakVar) {
        ConnectionResult connectionResultW1 = zakVar.W1();
        if (connectionResultW1.a2()) {
            zav zavVarX1 = zakVar.X1();
            com.google.android.gms.common.internal.p.k(zavVarX1);
            zav zavVar = zavVarX1;
            ConnectionResult connectionResultW2 = zavVar.W1();
            if (!connectionResultW2.a2()) {
                String strValueOf = String.valueOf(connectionResultW2);
                String.valueOf(strValueOf).length();
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(strValueOf)), new Exception());
                k2Var.l.c(connectionResultW2);
                k2Var.k.s();
                return;
            }
            k2Var.l.b(zavVar.X1(), k2Var.i);
        } else {
            k2Var.l.c(connectionResultW1);
        }
        k2Var.k.s();
    }

    @Override // com.google.android.gms.signin.internal.e
    public final void A0(zak zakVar) {
        this.g.post(new i2(this, zakVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [b.d.a.c.e.f, com.google.android.gms.common.api.a$f] */
    public final void B2(j2 j2Var) {
        b.d.a.c.e.f fVar = this.k;
        if (fVar != null) {
            fVar.s();
        }
        this.j.l(Integer.valueOf(System.identityHashCode(this)));
        com.google.android.gms.common.api.a.AbstractC0175a<? extends b.d.a.c.e.f, b.d.a.c.e.a> abstractC0175a = this.h;
        Context context = this.f4860f;
        Looper looper = this.g.getLooper();
        com.google.android.gms.common.internal.d dVar = this.j;
        this.k = abstractC0175a.c(context, looper, dVar, dVar.h(), this, this);
        this.l = j2Var;
        Set<Scope> set = this.i;
        if (set == null || set.isEmpty()) {
            this.g.post(new h2(this));
        } else {
            this.k.v();
        }
    }

    public final void C2() {
        b.d.a.c.e.f fVar = this.k;
        if (fVar != null) {
            fVar.s();
        }
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnected(Bundle bundle) {
        this.k.j(this);
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        this.l.c(connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void onConnectionSuspended(int i) {
        this.k.s();
    }
}
