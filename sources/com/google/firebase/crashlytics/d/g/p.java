package com.google.firebase.crashlytics.d.g;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
/* JADX INFO: loaded from: classes.dex */
class p implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f8199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.m.e f8200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f8201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f8202d = new AtomicBoolean(false);

    /* JADX INFO: compiled from: CrashlyticsUncaughtExceptionHandler.java */
    interface a {
        void a(com.google.firebase.crashlytics.d.m.e eVar, Thread thread, Throwable th);
    }

    public p(a aVar, com.google.firebase.crashlytics.d.m.e eVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f8199a = aVar;
        this.f8200b = eVar;
        this.f8201c = uncaughtExceptionHandler;
    }

    boolean a() {
        return this.f8202d.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.firebase.crashlytics.d.b] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.firebase.crashlytics.d.b] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f8202d.set(true);
        ?? r1 = "Crashlytics completed exception processing. Invoking default exception handler.";
        try {
            if (thread == 0) {
                com.google.firebase.crashlytics.d.b.f().d("Could not handle uncaught exception; null thread");
            } else if (th == null) {
                com.google.firebase.crashlytics.d.b.f().d("Could not handle uncaught exception; null throwable");
            } else {
                this.f8199a.a(this.f8200b, thread, th);
            }
        } catch (Exception e2) {
            com.google.firebase.crashlytics.d.b.f().e("An error occurred in the uncaught exception handler", e2);
        } finally {
            com.google.firebase.crashlytics.d.b.f().b(r1);
            this.f8201c.uncaughtException(thread, th);
            this.f8202d.set(false);
        }
    }
}
