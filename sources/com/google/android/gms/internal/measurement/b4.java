package com.google.android.gms.internal.measurement;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class b4<T> extends a4<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final T f6289f;

    b4(T t) {
        this.f6289f = t;
    }

    @Override // com.google.android.gms.internal.measurement.a4
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.a4
    public final T b() {
        return this.f6289f;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof b4) {
            return this.f6289f.equals(((b4) obj).f6289f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6289f.hashCode() + 1502476572;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6289f);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 13);
        sb.append("Optional.of(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
