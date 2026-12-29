package com.facebook.internal;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: LockOnGetVariable.java */
/* JADX INFO: loaded from: classes.dex */
public class q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T f3843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CountDownLatch f3844b = new CountDownLatch(1);

    /* JADX INFO: compiled from: LockOnGetVariable.java */
    class a implements Callable<Void> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Callable f3845f;

        a(Callable callable) {
            this.f3845f = callable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            try {
                q.this.f3843a = this.f3845f.call();
                return null;
            } finally {
                q.this.f3844b.countDown();
            }
        }
    }

    public q(Callable<T> callable) {
        com.facebook.h.m().execute(new FutureTask(new a(callable)));
    }
}
