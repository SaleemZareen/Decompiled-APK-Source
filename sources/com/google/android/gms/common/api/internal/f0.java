package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b1 f4828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4829b = false;

    public f0(b1 b1Var) {
        this.f4828a = b1Var;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void b(ConnectionResult connectionResult, com.google.android.gms.common.api.a<?> aVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void c(int i) {
        this.f4828a.n(null);
        this.f4828a.s.b(i, this.f4829b);
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void d() {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void e() {
        if (this.f4829b) {
            this.f4829b = false;
            this.f4828a.o(new e0(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.h, T extends d<R, A>> T f(T t) {
        h(t);
        return t;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final boolean g() {
        if (this.f4829b) {
            return false;
        }
        Set<r2> set = this.f4828a.r.w;
        if (set == null || set.isEmpty()) {
            this.f4828a.n(null);
            return true;
        }
        this.f4829b = true;
        Iterator<r2> it = set.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.h, A>> T h(T t) {
        try {
            this.f4828a.r.x.a(t);
            x0 x0Var = this.f4828a.r;
            com.google.android.gms.common.api.a.f fVar = x0Var.o.get(t.u());
            com.google.android.gms.common.internal.p.l(fVar, "Appropriate Api was not requested.");
            if (fVar.a() || !this.f4828a.l.containsKey(t.u())) {
                t.w(fVar);
            } else {
                t.y(new Status(17));
            }
        } catch (DeadObjectException unused) {
            this.f4828a.o(new d0(this, this));
        }
        return t;
    }

    final void j() {
        if (this.f4829b) {
            this.f4829b = false;
            this.f4828a.r.x.b();
            g();
        }
    }
}
