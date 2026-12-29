package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f<T extends IInterface> extends c<T> implements com.google.android.gms.common.api.a.f, h0 {
    private final d D;
    private final Set<Scope> E;
    private final Account F;

    @Deprecated
    protected f(Context context, Looper looper, int i, d dVar, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
        this(context, looper, i, dVar, (com.google.android.gms.common.api.internal.f) bVar, (com.google.android.gms.common.api.internal.m) cVar);
    }

    private final Set<Scope> r0(Set<Scope> set) {
        q0(set);
        Iterator<Scope> it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return set;
    }

    @Override // com.google.android.gms.common.internal.c
    public final Account A() {
        return this.F;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Executor C() {
        return null;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Set<Scope> I() {
        return this.E;
    }

    @Override // com.google.android.gms.common.api.a.f
    public Set<Scope> e() {
        return u() ? this.E : Collections.emptySet();
    }

    protected final d p0() {
        return this.D;
    }

    protected Set<Scope> q0(Set<Scope> set) {
        return set;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected f(Context context, Looper looper, int i, d dVar, com.google.android.gms.common.api.internal.f fVar, com.google.android.gms.common.api.internal.m mVar) {
        g gVarC = g.c(context);
        com.google.android.gms.common.c cVarQ = com.google.android.gms.common.c.q();
        p.k(fVar);
        p.k(mVar);
        this(context, looper, gVarC, cVarQ, i, dVar, fVar, mVar);
    }

    protected f(Context context, Looper looper, g gVar, com.google.android.gms.common.c cVar, int i, d dVar, com.google.android.gms.common.api.internal.f fVar, com.google.android.gms.common.api.internal.m mVar) {
        super(context, looper, gVar, cVar, i, fVar == null ? null : new f0(fVar), mVar == null ? null : new g0(mVar), dVar.j());
        this.D = dVar;
        this.F = dVar.a();
        Set<Scope> setD = dVar.d();
        r0(setD);
        this.E = setD;
    }
}
