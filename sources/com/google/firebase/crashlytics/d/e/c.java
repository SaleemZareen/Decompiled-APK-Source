package com.google.firebase.crashlytics.d.e;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BlockingAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements b, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f8116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8117b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f8118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f8119d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownLatch f8120e;

    public c(e eVar, int i, TimeUnit timeUnit) {
        this.f8116a = eVar;
        this.f8117b = i;
        this.f8118c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.d.e.a
    public void a(String str, Bundle bundle) {
        synchronized (this.f8119d) {
            com.google.firebase.crashlytics.d.b.f().b("Logging Crashlytics event to Firebase");
            this.f8120e = new CountDownLatch(1);
            this.f8116a.a(str, bundle);
            com.google.firebase.crashlytics.d.b.f().b("Awaiting app exception callback from FA...");
            try {
                if (this.f8120e.await(this.f8117b, this.f8118c)) {
                    com.google.firebase.crashlytics.d.b.f().b("App exception callback received from FA listener.");
                } else {
                    com.google.firebase.crashlytics.d.b.f().b("Timeout exceeded while awaiting app exception callback from FA listener.");
                }
            } catch (InterruptedException unused) {
                com.google.firebase.crashlytics.d.b.f().b("Interrupted while awaiting app exception callback from FA listener.");
            }
            this.f8120e = null;
        }
    }

    @Override // com.google.firebase.crashlytics.d.e.b
    public void y(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f8120e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
