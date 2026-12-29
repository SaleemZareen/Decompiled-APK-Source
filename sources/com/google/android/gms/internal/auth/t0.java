package com.google.android.gms.internal.auth;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class t0 implements Serializable, s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final s0 f5344f;
    volatile transient boolean g;
    transient Object h;

    t0(s0 s0Var) {
        Objects.requireNonNull(s0Var);
        this.f5344f = s0Var;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (this.g) {
            obj = "<supplier that returned " + this.h + ">";
        } else {
            obj = this.f5344f;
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
                    Object objZza = this.f5344f.zza();
                    this.h = objZza;
                    this.g = true;
                    return objZza;
                }
            }
        }
        return this.h;
    }
}
