package com.google.android.gms.internal.measurement;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class e4<T> implements c4<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile c4<T> f6310f;
    volatile boolean g;

    @NullableDecl
    T h;

    e4(c4<T> c4Var) {
        Objects.requireNonNull(c4Var);
        this.f6310f = c4Var;
    }

    public final String toString() {
        Object string = this.f6310f;
        if (string == null) {
            String strValueOf = String.valueOf(this.h);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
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
                    T tZza = this.f6310f.zza();
                    this.h = tZza;
                    this.g = true;
                    this.f6310f = null;
                    return tZza;
                }
            }
        }
        return this.h;
    }
}
