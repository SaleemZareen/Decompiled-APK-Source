package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference<y> f9320d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f9321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w f9322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f9323c;

    private y(SharedPreferences sharedPreferences, Executor executor) {
        this.f9323c = executor;
        this.f9321a = sharedPreferences;
    }

    public static synchronized y a(Context context, Executor executor) {
        WeakReference<y> weakReference = f9320d;
        y yVar = weakReference != null ? weakReference.get() : null;
        if (yVar != null) {
            return yVar;
        }
        y yVar2 = new y(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
        yVar2.c();
        f9320d = new WeakReference<>(yVar2);
        return yVar2;
    }

    private synchronized void c() {
        this.f9322b = w.c(this.f9321a, "topic_operation_queue", ",", this.f9323c);
    }

    synchronized x b() {
        return x.a(this.f9322b.e());
    }

    synchronized boolean d(x xVar) {
        return this.f9322b.f(xVar.e());
    }
}
