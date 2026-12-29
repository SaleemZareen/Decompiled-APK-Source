package com.google.android.gms.internal.measurement;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class y3<T> extends a4<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final y3<Object> f6510f = new y3<>();

    private y3() {
    }

    @Override // com.google.android.gms.internal.measurement.a4
    public final boolean a() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.a4
    public final T b() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public final boolean equals(@NullableDecl Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
