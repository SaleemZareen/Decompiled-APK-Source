package com.google.firebase.crashlytics.d.g;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class g0 implements com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f8149a;

    private g0(CountDownLatch countDownLatch) {
        this.f8149a = countDownLatch;
    }

    public static com.google.android.gms.tasks.c a(CountDownLatch countDownLatch) {
        return new g0(countDownLatch);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(com.google.android.gms.tasks.j jVar) {
        return h0.c(this.f8149a, jVar);
    }
}
