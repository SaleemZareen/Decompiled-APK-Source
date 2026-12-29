package com.google.android.gms.internal.p000firebaseauthapi;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<hc, List<Throwable>> f5907a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReferenceQueue<Throwable> f5908b = new ReferenceQueue<>();

    ic() {
    }

    public final List<Throwable> a(Throwable th, boolean z) {
        ReferenceQueue<Throwable> referenceQueue = this.f5908b;
        while (true) {
            Reference<? extends Throwable> referencePoll = referenceQueue.poll();
            if (referencePoll == null) {
                break;
            }
            this.f5907a.remove(referencePoll);
            referenceQueue = this.f5908b;
        }
        List<Throwable> list = this.f5907a.get(new hc(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> listPutIfAbsent = this.f5907a.putIfAbsent(new hc(th, this.f5908b), vector);
        return listPutIfAbsent == null ? vector : listPutIfAbsent;
    }
}
