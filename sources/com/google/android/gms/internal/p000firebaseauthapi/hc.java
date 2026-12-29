package com.google.android.gms.internal.p000firebaseauthapi;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class hc extends WeakReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5893a;

    public hc(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.f5893a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == hc.class) {
            if (this == obj) {
                return true;
            }
            hc hcVar = (hc) obj;
            if (this.f5893a == hcVar.f5893a && get() == hcVar.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5893a;
    }
}
