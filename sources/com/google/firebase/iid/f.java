package com.google.firebase.iid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f9115c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static e0 f9116d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f9118b;

    public f(Context context) {
        this.f9117a = context;
        this.f9118b = a.f9097a;
    }

    public f(Context context, ExecutorService executorService) {
        this.f9117a = context;
        this.f9118b = executorService;
    }

    private static com.google.android.gms.tasks.j<Integer> a(Context context, Intent intent) {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "Binding to service");
        }
        return b(context, "com.google.firebase.MESSAGING_EVENT").c(intent).k(h.a(), d.f9104a);
    }

    private static e0 b(Context context, String str) {
        e0 e0Var;
        synchronized (f9115c) {
            if (f9116d == null) {
                f9116d = new e0(context, "com.google.firebase.MESSAGING_EVENT");
            }
            e0Var = f9116d;
        }
        return e0Var;
    }

    static final /* synthetic */ Integer c(com.google.android.gms.tasks.j jVar) throws Exception {
        return -1;
    }

    static final /* synthetic */ Integer e(com.google.android.gms.tasks.j jVar) throws Exception {
        return 403;
    }

    static final /* synthetic */ com.google.android.gms.tasks.j f(Context context, Intent intent, com.google.android.gms.tasks.j jVar) throws Exception {
        return (com.google.android.gms.common.util.m.h() && ((Integer) jVar.o()).intValue() == 402) ? a(context, intent).k(h.a(), e.f9106a) : jVar;
    }

    public com.google.android.gms.tasks.j<Integer> g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.f9117a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public com.google.android.gms.tasks.j<Integer> h(final Context context, final Intent intent) {
        boolean z = false;
        if (com.google.android.gms.common.util.m.h() && context.getApplicationInfo().targetSdkVersion >= 26) {
            z = true;
        }
        return (z && (intent.getFlags() & 268435456) == 0) ? a(context, intent) : com.google.android.gms.tasks.m.c(this.f9118b, new Callable(context, intent) { // from class: com.google.firebase.iid.b

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final Context f9099f;
            private final Intent g;

            {
                this.f9099f = context;
                this.g = intent;
            }

            @Override // java.util.concurrent.Callable
            public Object call() {
                return Integer.valueOf(w.b().g(this.f9099f, this.g));
            }
        }).m(this.f9118b, new com.google.android.gms.tasks.c(context, intent) { // from class: com.google.firebase.iid.c

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Context f9101a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f9102b;

            {
                this.f9101a = context;
                this.f9102b = intent;
            }

            @Override // com.google.android.gms.tasks.c
            public Object then(com.google.android.gms.tasks.j jVar) {
                return f.f(this.f9101a, this.f9102b, jVar);
            }
        });
    }
}
