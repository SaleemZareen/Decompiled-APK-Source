package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class pm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6044b;

    pm(Object obj, int i) {
        this.f6043a = obj;
        this.f6044b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pm)) {
            return false;
        }
        pm pmVar = (pm) obj;
        return this.f6043a == pmVar.f6043a && this.f6044b == pmVar.f6044b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f6043a) * 65535) + this.f6044b;
    }
}
