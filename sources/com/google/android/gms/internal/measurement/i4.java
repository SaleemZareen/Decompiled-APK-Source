package com.google.android.gms.internal.measurement;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class i4 extends WeakReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6346a;

    public i4(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        this.f6346a = System.identityHashCode(th);
    }

    public final boolean equals(Object obj) {
        if (obj != null && obj.getClass() == i4.class) {
            if (this == obj) {
                return true;
            }
            i4 i4Var = (i4) obj;
            if (this.f6346a == i4Var.f6346a && get() == i4Var.get()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6346a;
    }
}
