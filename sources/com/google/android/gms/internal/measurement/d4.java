package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class d4<T> implements Serializable, c4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final c4<T> f6303f;
    volatile transient boolean g;

    @NullableDecl
    transient T h;

    d4(c4<T> c4Var) {
        Objects.requireNonNull(c4Var);
        this.f6303f = c4Var;
    }

    public final String toString() {
        Object string;
        if (this.g) {
            String strValueOf = String.valueOf(this.h);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        } else {
            string = this.f6303f;
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.c4
    public final T zza() {
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    T tZza = this.f6303f.zza();
                    this.h = tZza;
                    this.g = true;
                    return tZza;
                }
            }
        }
        return this.h;
    }
}
