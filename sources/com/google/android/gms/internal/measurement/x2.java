package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class x2 extends t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c4<a4<i3>> f6501b;

    x2(Context context, c4<a4<i3>> c4Var) {
        Objects.requireNonNull(context, "Null context");
        this.f6500a = context;
        this.f6501b = c4Var;
    }

    @Override // com.google.android.gms.internal.measurement.t3
    final Context a() {
        return this.f6500a;
    }

    @Override // com.google.android.gms.internal.measurement.t3
    final c4<a4<i3>> b() {
        return this.f6501b;
    }

    public final boolean equals(Object obj) {
        c4<a4<i3>> c4Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof t3) {
            t3 t3Var = (t3) obj;
            if (this.f6500a.equals(t3Var.a()) && ((c4Var = this.f6501b) != null ? c4Var.equals(t3Var.b()) : t3Var.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f6500a.hashCode() ^ 1000003) * 1000003;
        c4<a4<i3>> c4Var = this.f6501b;
        return iHashCode ^ (c4Var == null ? 0 : c4Var.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6500a);
        String strValueOf2 = String.valueOf(this.f6501b);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 46 + String.valueOf(strValueOf2).length());
        sb.append("FlagsContext{context=");
        sb.append(strValueOf);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}
