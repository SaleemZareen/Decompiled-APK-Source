package com.google.android.gms.internal.vision;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<e, List<Throwable>> f6564a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f6565b = new ReferenceQueue<>();

    f() {
    }

    public final List<Throwable> a(Throwable th, boolean z) {
        Reference<? extends Throwable> referencePoll = this.f6565b.poll();
        while (referencePoll != null) {
            this.f6564a.remove(referencePoll);
            referencePoll = this.f6565b.poll();
        }
        List<Throwable> list = this.f6564a.get(new e(th, null));
        if (!z || list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.f6564a.putIfAbsent(new e(th, this.f6565b), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
