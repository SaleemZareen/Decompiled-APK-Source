package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class f4<T> implements Serializable, c4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NullableDecl
    final T f6318f;

    f4(@NullableDecl T t) {
        this.f6318f = t;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (!(obj instanceof f4)) {
            return false;
        }
        T t = this.f6318f;
        T t2 = ((f4) obj).f6318f;
        return t == t2 || t.equals(t2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6318f});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6318f);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.c4
    public final T zza() {
        return this.f6318f;
    }
}
