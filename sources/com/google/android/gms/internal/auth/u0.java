package com.google.android.gms.internal.auth;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class u0 implements s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile s0 f5349f;
    volatile boolean g;
    Object h;

    u0(s0 s0Var) {
        Objects.requireNonNull(s0Var);
        this.f5349f = s0Var;
    }

    public final String toString() {
        Object obj = this.f5349f;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.h + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.auth.s0
    public final Object zza() {
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    s0 s0Var = this.f5349f;
                    s0Var.getClass();
                    Object objZza = s0Var.zza();
                    this.h = objZza;
                    this.g = true;
                    this.f5349f = null;
                    return objZza;
                }
            }
        }
        return this.h;
    }
}
