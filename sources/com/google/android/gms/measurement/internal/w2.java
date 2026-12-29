package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class w2<V> {
    private static final Object h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u2<V> f7116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V f7117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final V f7118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f7119e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile V f7120f = null;
    private volatile V g = null;

    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ w2(String str, Object obj, Object obj2, u2 u2Var, t2 t2Var) {
        this.f7115a = str;
        this.f7117c = obj;
        this.f7118d = obj2;
        this.f7116b = u2Var;
    }

    public final String a() {
        return this.f7115a;
    }

    public final V b(V v) {
        synchronized (this.f7119e) {
        }
        if (v != null) {
            return v;
        }
        if (v2.f7097a == null) {
            return this.f7117c;
        }
        synchronized (h) {
            if (fa.a()) {
                return this.g == null ? this.f7117c : this.g;
            }
            try {
                Iterator it = x2.f7134a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    w2 w2Var = (w2) it.next();
                    if (fa.a()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    V vZza = null;
                    try {
                        u2<V> u2Var = w2Var.f7116b;
                        if (u2Var != null) {
                            vZza = u2Var.zza();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (h) {
                        w2Var.g = vZza;
                    }
                }
            } catch (SecurityException unused2) {
            }
            u2<V> u2Var2 = this.f7116b;
            if (u2Var2 == null) {
                return this.f7117c;
            }
            try {
                return u2Var2.zza();
            } catch (IllegalStateException unused3) {
                return this.f7117c;
            } catch (SecurityException unused4) {
                return this.f7117c;
            }
        }
    }
}
