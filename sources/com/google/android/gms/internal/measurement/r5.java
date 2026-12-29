package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class r5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6431b;

    r5(Object obj, int i) {
        this.f6430a = obj;
        this.f6431b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r5)) {
            return false;
        }
        r5 r5Var = (r5) obj;
        return this.f6430a == r5Var.f6430a && this.f6431b == r5Var.f6431b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6430a) * 65535) + this.f6431b;
    }
}
