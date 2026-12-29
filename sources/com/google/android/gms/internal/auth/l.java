package com.google.android.gms.internal.auth;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class l extends j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f5293b;

    l(Context context, s0 s0Var) {
        Objects.requireNonNull(context, "Null context");
        this.f5292a = context;
        this.f5293b = s0Var;
    }

    @Override // com.google.android.gms.internal.auth.j0
    final Context a() {
        return this.f5292a;
    }

    @Override // com.google.android.gms.internal.auth.j0
    final s0 b() {
        return this.f5293b;
    }

    public final boolean equals(Object obj) {
        s0 s0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            if (this.f5292a.equals(j0Var.a()) && ((s0Var = this.f5293b) != null ? s0Var.equals(j0Var.b()) : j0Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f5292a.hashCode() ^ 1000003) * 1000003;
        s0 s0Var = this.f5293b;
        return iHashCode ^ (s0Var == null ? 0 : s0Var.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f5292a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f5293b) + "}";
    }
}
