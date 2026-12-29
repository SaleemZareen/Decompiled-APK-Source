package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UnwrappedWakefulBroadcastReceiver"})
public abstract class g extends Service {
    private Binder g;
    private int i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final ExecutorService f9293f = h.c();
    private final Object h = new Object();
    private int j = 0;

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    class a implements com.google.firebase.iid.b0.a {
        a() {
        }

        @Override // com.google.firebase.iid.b0.a
        public com.google.android.gms.tasks.j<Void> a(Intent intent) {
            return g.this.h(intent);
        }
    }

    private void b(Intent intent) {
        if (intent != null) {
            com.google.firebase.iid.z.b(intent);
        }
        synchronized (this.h) {
            int i = this.j - 1;
            this.j = i;
            if (i == 0) {
                i(this.i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.tasks.j<Void> h(final Intent intent) {
        if (e(intent)) {
            return com.google.android.gms.tasks.m.f(null);
        }
        final com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        this.f9293f.execute(new Runnable(this, intent, kVar) { // from class: com.google.firebase.messaging.d

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final g f9289f;
            private final Intent g;
            private final com.google.android.gms.tasks.k h;

            {
                this.f9289f = this;
                this.g = intent;
                this.h = kVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f9289f.g(this.g, this.h);
            }
        });
        return kVar.a();
    }

    protected abstract Intent c(Intent intent);

    public abstract void d(Intent intent);

    public abstract boolean e(Intent intent);

    final /* synthetic */ void f(Intent intent, com.google.android.gms.tasks.j jVar) {
        b(intent);
    }

    final /* synthetic */ void g(Intent intent, com.google.android.gms.tasks.k kVar) {
        try {
            d(intent);
        } finally {
            kVar.c(null);
        }
    }

    boolean i(int i) {
        return stopSelfResult(i);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.g == null) {
            this.g = new com.google.firebase.iid.b0(new a());
        }
        return this.g;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f9293f.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.h) {
            this.i = i2;
            this.j++;
        }
        Intent intentC = c(intent);
        if (intentC == null) {
            b(intent);
            return 2;
        }
        com.google.android.gms.tasks.j<Void> jVarH = h(intentC);
        if (jVarH.r()) {
            b(intent);
            return 2;
        }
        jVarH.c(e.f9290a, new com.google.android.gms.tasks.e(this, intent) { // from class: com.google.firebase.messaging.f

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final g f9291a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Intent f9292b;

            {
                this.f9291a = this;
                this.f9292b = intent;
            }

            @Override // com.google.android.gms.tasks.e
            public void onComplete(com.google.android.gms.tasks.j jVar) {
                this.f9291a.f(this.f9292b, jVar);
            }
        });
        return 3;
    }
}
