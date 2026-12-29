package com.google.android.gms.internal.measurement;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<i4, List<Throwable>> f6354a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f6355b = new ReferenceQueue<>();

    j4() {
    }

    public final List<Throwable> a(Throwable th, boolean z) {
        ReferenceQueue<Throwable> referenceQueue = this.f6355b;
        while (true) {
            Reference<? extends Throwable> referencePoll = referenceQueue.poll();
            if (referencePoll == null) {
                break;
            }
            this.f6354a.remove(referencePoll);
            referenceQueue = this.f6355b;
        }
        List<Throwable> list = this.f6354a.get(new i4(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.f6354a.putIfAbsent(new i4(th, this.f6355b), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
