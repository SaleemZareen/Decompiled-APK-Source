package com.google.firebase.iid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class e0 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f9108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f9109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Queue<a> f9110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b0 f9111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9112f;

    /* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f9113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.tasks.k<Void> f9114b = new com.google.android.gms.tasks.k<>();

        a(Intent intent) {
            this.f9113a = intent;
        }

        void a(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable(this) { // from class: com.google.firebase.iid.c0

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private final e0.a f9103f;

                {
                    this.f9103f = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.f9103f.d();
                }
            }, 9000L, TimeUnit.MILLISECONDS);
            c().c(scheduledExecutorService, new com.google.android.gms.tasks.e(scheduledFutureSchedule) { // from class: com.google.firebase.iid.d0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final ScheduledFuture f9105a;

                {
                    this.f9105a = scheduledFutureSchedule;
                }

                @Override // com.google.android.gms.tasks.e
                public void onComplete(com.google.android.gms.tasks.j jVar) {
                    this.f9105a.cancel(false);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            this.f9114b.e(null);
        }

        com.google.android.gms.tasks.j<Void> c() {
            return this.f9114b.a();
        }

        final /* synthetic */ void d() {
            String action = this.f9113a.getAction();
            StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
            sb.append("Service took too long to process intent: ");
            sb.append(action);
            sb.append(" App may get closed.");
            Log.w("FirebaseInstanceId", sb.toString());
            b();
        }
    }

    public e0(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new com.google.android.gms.common.util.r.b("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    private void a() {
        while (!this.f9110d.isEmpty()) {
            this.f9110d.poll().b();
        }
    }

    private synchronized void b() {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "flush queue called");
        }
        while (true) {
            if (this.f9110d.isEmpty()) {
                return;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "found intent to be delivered");
            }
            b0 b0Var = this.f9111e;
            if (b0Var == null || !b0Var.isBinderAlive()) {
                d();
                return;
            }
            if (Log.isLoggable("FirebaseInstanceId", 3)) {
                Log.d("FirebaseInstanceId", "binder is alive, sending the intent.");
            }
            this.f9111e.b(this.f9110d.poll());
        }
    }

    private void d() {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            boolean z = this.f9112f;
            StringBuilder sb = new StringBuilder(39);
            sb.append("binder is dead. start connection? ");
            sb.append(!z);
            Log.d("FirebaseInstanceId", sb.toString());
        }
        if (this.f9112f) {
            return;
        }
        this.f9112f = true;
        try {
            if (com.google.android.gms.common.l.a.b().a(this.f9107a, this.f9108b, this, 65)) {
                return;
            } else {
                Log.e("FirebaseInstanceId", "binding to the service failed");
            }
        } catch (SecurityException e2) {
            Log.e("FirebaseInstanceId", "Exception while binding the service", e2);
        }
        this.f9112f = false;
        a();
    }

    public synchronized com.google.android.gms.tasks.j<Void> c(Intent intent) {
        a aVar;
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            Log.d("FirebaseInstanceId", "new intent queued in the bind-strategy delivery");
        }
        aVar = new a(intent);
        aVar.a(this.f9109c);
        this.f9110d.add(aVar);
        b();
        return aVar.c();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 20);
            sb.append("onServiceConnected: ");
            sb.append(strValueOf);
            Log.d("FirebaseInstanceId", sb.toString());
        }
        this.f9112f = false;
        if (iBinder instanceof b0) {
            this.f9111e = (b0) iBinder;
            b();
            return;
        }
        String strValueOf2 = String.valueOf(iBinder);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 28);
        sb2.append("Invalid service connection: ");
        sb2.append(strValueOf2);
        Log.e("FirebaseInstanceId", sb2.toString());
        a();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            String strValueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23);
            sb.append("onServiceDisconnected: ");
            sb.append(strValueOf);
            Log.d("FirebaseInstanceId", sb.toString());
        }
        b();
    }

    e0(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f9110d = new ArrayDeque();
        this.f9112f = false;
        Context applicationContext = context.getApplicationContext();
        this.f9107a = applicationContext;
        this.f9108b = new Intent(str).setPackage(applicationContext.getPackageName());
        this.f9109c = scheduledExecutorService;
    }
}
