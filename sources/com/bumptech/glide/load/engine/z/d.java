package com.bumptech.glide.load.engine.z;

import com.bumptech.glide.load.engine.z.m;
import java.util.Queue;

/* JADX INFO: compiled from: BaseKeyPool.java */
/* JADX INFO: loaded from: classes.dex */
abstract class d<T extends m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f3315a = com.bumptech.glide.r.k.e(20);

    d() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f3315a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t) {
        if (this.f3315a.size() < 20) {
            this.f3315a.offer(t);
        }
    }
}
