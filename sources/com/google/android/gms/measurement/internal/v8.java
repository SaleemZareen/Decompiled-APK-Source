package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class v8 extends c4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f7106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final u8 f7107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final t8 f7108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final r8 f7109f;

    v8(o4 o4Var) {
        super(o4Var);
        this.f7107d = new u8(this);
        this.f7108e = new t8(this);
        this.f7109f = new r8(this);
    }

    static /* synthetic */ void o(v8 v8Var, long j) {
        v8Var.h();
        v8Var.s();
        v8Var.f6902a.a().w().b("Activity resumed, time", Long.valueOf(j));
        e eVarZ = v8Var.f6902a.z();
        w2<Boolean> w2Var = x2.u0;
        if (eVarZ.w(null, w2Var)) {
            if (v8Var.f6902a.z().C() || v8Var.f6902a.A().v.a()) {
                v8Var.f7108e.a(j);
            }
            v8Var.f7109f.a();
        } else {
            v8Var.f7109f.a();
            if (v8Var.f6902a.z().C()) {
                v8Var.f7108e.a(j);
            }
        }
        u8 u8Var = v8Var.f7107d;
        u8Var.f7091a.h();
        if (u8Var.f7091a.f6902a.k()) {
            if (!u8Var.f7091a.f6902a.z().w(null, w2Var)) {
                u8Var.f7091a.f6902a.A().v.b(false);
            }
            u8Var.b(u8Var.f7091a.f6902a.b().a(), false);
        }
    }

    static /* synthetic */ void p(v8 v8Var, long j) {
        v8Var.h();
        v8Var.s();
        v8Var.f6902a.a().w().b("Activity paused, time", Long.valueOf(j));
        v8Var.f7109f.b(j);
        if (v8Var.f6902a.z().C()) {
            v8Var.f7108e.b(j);
        }
        u8 u8Var = v8Var.f7107d;
        if (u8Var.f7091a.f6902a.z().w(null, x2.u0)) {
            return;
        }
        u8Var.f7091a.f6902a.A().v.b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.f7106c == null) {
            this.f7106c = new com.google.android.gms.internal.measurement.l9(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.c4
    protected final boolean m() {
        return false;
    }
}
