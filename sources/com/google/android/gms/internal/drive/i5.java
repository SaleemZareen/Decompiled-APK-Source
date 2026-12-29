package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class i5<T> implements r5<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d5 f5604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i6<?, ?> f5605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p3<?> f5607d;

    private i5(i6<?, ?> i6Var, p3<?> p3Var, d5 d5Var) {
        this.f5605b = i6Var;
        this.f5606c = p3Var.f(d5Var);
        this.f5607d = p3Var;
        this.f5604a = d5Var;
    }

    static <T> i5<T> g(i6<?, ?> i6Var, p3<?> p3Var, d5 d5Var) {
        return new i5<>(i6Var, p3Var, d5Var);
    }

    @Override // com.google.android.gms.internal.drive.r5
    public final boolean a(T t, T t2) {
        if (!this.f5605b.g(t).equals(this.f5605b.g(t2))) {
            return false;
        }
        if (this.f5606c) {
            return this.f5607d.c(t).equals(this.f5607d.c(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.drive.r5
    public final int b(T t) {
        int iHashCode = this.f5605b.g(t).hashCode();
        return this.f5606c ? (iHashCode * 53) + this.f5607d.c(t).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.drive.r5
    public final void c(T t, T t2) {
        t5.g(this.f5605b, t, t2);
        if (this.f5606c) {
            t5.e(this.f5607d, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.drive.r5
    public final int d(T t) {
        i6<?, ?> i6Var = this.f5605b;
        int iH = i6Var.h(i6Var.g(t)) + 0;
        return this.f5606c ? iH + this.f5607d.c(t).q() : iH;
    }

    @Override // com.google.android.gms.internal.drive.r5
    public final void e(T t, c7 c7Var) throws IOException {
        Iterator itD = this.f5607d.c(t).d();
        while (itD.hasNext()) {
            Map.Entry entry = (Map.Entry) itD.next();
            u3 u3Var = (u3) entry.getKey();
            if (u3Var.n() != b7.MESSAGE || u3Var.w() || u3Var.A()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof h4) {
                c7Var.zza(u3Var.e(), ((h4) entry).a().a());
            } else {
                c7Var.zza(u3Var.e(), entry.getValue());
            }
        }
        i6<?, ?> i6Var = this.f5605b;
        i6Var.b(i6Var.g(t), c7Var);
    }

    @Override // com.google.android.gms.internal.drive.r5
    public final boolean f(T t) {
        return this.f5607d.c(t).c();
    }

    @Override // com.google.android.gms.internal.drive.r5
    public final void zzd(T t) {
        this.f5605b.c(t);
        this.f5607d.e(t);
    }
}
