package com.bumptech.glide.load.engine.a0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: DiskCacheWriteLocker.java */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f3187a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3188b = new b();

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f3189a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f3190b;

        a() {
        }
    }

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f3191a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f3191a) {
                aVarPoll = this.f3191a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void b(a aVar) {
            synchronized (this.f3191a) {
                if (this.f3191a.size() < 10) {
                    this.f3191a.offer(aVar);
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            aVarA = this.f3187a.get(str);
            if (aVarA == null) {
                aVarA = this.f3188b.a();
                this.f3187a.put(str, aVarA);
            }
            aVarA.f3190b++;
        }
        aVarA.f3189a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            a aVar2 = this.f3187a.get(str);
            com.bumptech.glide.r.j.d(aVar2);
            aVar = aVar2;
            int i = aVar.f3190b;
            if (i < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f3190b);
            }
            int i2 = i - 1;
            aVar.f3190b = i2;
            if (i2 == 0) {
                a aVarRemove = this.f3187a.remove(str);
                if (!aVarRemove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                }
                this.f3188b.b(aVarRemove);
            }
        }
        aVar.f3189a.unlock();
    }
}
