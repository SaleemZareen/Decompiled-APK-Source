package com.google.firebase.auth.internal;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.internal.p000firebaseauthapi.zzwg;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile int f7957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f7958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f7959c;

    public a0(com.google.firebase.c cVar) {
        Context contextI = cVar.i();
        j jVar = new j(cVar);
        this.f7959c = false;
        this.f7957a = 0;
        this.f7958b = jVar;
        com.google.android.gms.common.api.internal.c.c((Application) contextI.getApplicationContext());
        com.google.android.gms.common.api.internal.c.b().a(new z(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean g() {
        return this.f7957a > 0 && !this.f7959c;
    }

    public final void a(int i) {
        if (i > 0 && this.f7957a == 0) {
            this.f7957a = i;
            if (g()) {
                this.f7958b.a();
            }
        } else if (i == 0 && this.f7957a != 0) {
            this.f7958b.c();
        }
        this.f7957a = i;
    }

    public final void b(zzwg zzwgVar) {
        if (zzwgVar == null) {
            return;
        }
        long jA2 = zzwgVar.a2();
        if (jA2 <= 0) {
            jA2 = 3600;
        }
        long jC2 = zzwgVar.c2();
        j jVar = this.f7958b;
        jVar.f7976b = jC2 + (jA2 * 1000);
        jVar.f7977c = -1L;
        if (g()) {
            this.f7958b.a();
        }
    }

    public final void c() {
        this.f7958b.c();
    }
}
