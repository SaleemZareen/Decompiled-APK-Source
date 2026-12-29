package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
class a0 {
    private static final long i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FirebaseInstanceId f9276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.iid.r f9278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.iid.o f9279d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f9281f;
    private final y h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, ArrayDeque<com.google.android.gms.tasks.k<Void>>> f9280e = new a.e.a();
    private boolean g = false;

    private a0(FirebaseInstanceId firebaseInstanceId, com.google.firebase.iid.r rVar, y yVar, com.google.firebase.iid.o oVar, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f9276a = firebaseInstanceId;
        this.f9278c = rVar;
        this.h = yVar;
        this.f9279d = oVar;
        this.f9277b = context;
        this.f9281f = scheduledExecutorService;
    }

    private static <T> T a(com.google.android.gms.tasks.j<T> jVar) throws IOException {
        try {
            return (T) com.google.android.gms.tasks.m.b(jVar, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e3);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    private void b(String str) throws IOException {
        com.google.firebase.iid.p pVar = (com.google.firebase.iid.p) a(this.f9276a.j());
        a(this.f9279d.j(pVar.c(), pVar.a(), str));
    }

    private void c(String str) throws IOException {
        com.google.firebase.iid.p pVar = (com.google.firebase.iid.p) a(this.f9276a.j());
        a(this.f9279d.k(pVar.c(), pVar.a(), str));
    }

    static com.google.android.gms.tasks.j<a0> d(com.google.firebase.c cVar, FirebaseInstanceId firebaseInstanceId, com.google.firebase.iid.r rVar, com.google.firebase.o.b<com.google.firebase.q.i> bVar, com.google.firebase.o.b<com.google.firebase.n.f> bVar2, com.google.firebase.installations.g gVar, Context context, ScheduledExecutorService scheduledExecutorService) {
        return e(firebaseInstanceId, rVar, new com.google.firebase.iid.o(cVar, rVar, bVar, bVar2, gVar), context, scheduledExecutorService);
    }

    static com.google.android.gms.tasks.j<a0> e(final FirebaseInstanceId firebaseInstanceId, final com.google.firebase.iid.r rVar, final com.google.firebase.iid.o oVar, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return com.google.android.gms.tasks.m.c(scheduledExecutorService, new Callable(context, scheduledExecutorService, firebaseInstanceId, rVar, oVar) { // from class: com.google.firebase.messaging.z

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final Context f9324f;
            private final ScheduledExecutorService g;
            private final FirebaseInstanceId h;
            private final com.google.firebase.iid.r i;
            private final com.google.firebase.iid.o j;

            {
                this.f9324f = context;
                this.g = scheduledExecutorService;
                this.h = firebaseInstanceId;
                this.i = rVar;
                this.j = oVar;
            }

            @Override // java.util.concurrent.Callable
            public Object call() {
                return a0.i(this.f9324f, this.g, this.h, this.i, this.j);
            }
        });
    }

    static boolean g() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    static final /* synthetic */ a0 i(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseInstanceId firebaseInstanceId, com.google.firebase.iid.r rVar, com.google.firebase.iid.o oVar) throws Exception {
        return new a0(firebaseInstanceId, rVar, y.a(context, scheduledExecutorService), oVar, context, scheduledExecutorService);
    }

    private void j(x xVar) {
        synchronized (this.f9280e) {
            String strE = xVar.e();
            if (this.f9280e.containsKey(strE)) {
                ArrayDeque<com.google.android.gms.tasks.k<Void>> arrayDeque = this.f9280e.get(strE);
                com.google.android.gms.tasks.k<Void> kVarPoll = arrayDeque.poll();
                if (kVarPoll != null) {
                    kVarPoll.c(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.f9280e.remove(strE);
                }
            }
        }
    }

    private void n() {
        if (h()) {
            return;
        }
        q(0L);
    }

    boolean f() {
        return this.h.b() != null;
    }

    synchronized boolean h() {
        return this.g;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    boolean k(x xVar) throws IOException {
        byte b2;
        try {
            String strB = xVar.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (strB.equals("S")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                b(xVar.c());
                if (g()) {
                    String strC = xVar.c();
                    StringBuilder sb = new StringBuilder(String.valueOf(strC).length() + 31);
                    sb.append("Subscribe to topic: ");
                    sb.append(strC);
                    sb.append(" succeeded.");
                    Log.d("FirebaseMessaging", sb.toString());
                }
            } else if (b2 == 1) {
                c(xVar.c());
                if (g()) {
                    String strC2 = xVar.c();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strC2).length() + 35);
                    sb2.append("Unsubscribe from topic: ");
                    sb2.append(strC2);
                    sb2.append(" succeeded.");
                    Log.d("FirebaseMessaging", sb2.toString());
                }
            } else if (g()) {
                String strValueOf = String.valueOf(xVar);
                StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf).length() + 24);
                sb3.append("Unknown topic operation");
                sb3.append(strValueOf);
                sb3.append(".");
                Log.d("FirebaseMessaging", sb3.toString());
            }
            return true;
        } catch (IOException e2) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e2.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e2.getMessage())) {
                if (e2.getMessage() != null) {
                    throw e2;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            String message = e2.getMessage();
            StringBuilder sb4 = new StringBuilder(String.valueOf(message).length() + 53);
            sb4.append("Topic operation failed: ");
            sb4.append(message);
            sb4.append(". Will retry Topic operation.");
            Log.e("FirebaseMessaging", sb4.toString());
            return false;
        }
    }

    void l(Runnable runnable, long j) {
        this.f9281f.schedule(runnable, j, TimeUnit.SECONDS);
    }

    synchronized void m(boolean z) {
        this.g = z;
    }

    void o() {
        if (f()) {
            n();
        }
    }

    boolean p() throws IOException {
        while (true) {
            synchronized (this) {
                x xVarB = this.h.b();
                if (xVarB == null) {
                    if (g()) {
                        Log.d("FirebaseMessaging", "topic sync succeeded");
                    }
                    return true;
                }
                if (!k(xVarB)) {
                    return false;
                }
                this.h.d(xVarB);
                j(xVarB);
            }
        }
    }

    void q(long j) {
        l(new b0(this, this.f9277b, this.f9278c, Math.min(Math.max(30L, j + j), i)), j);
        m(true);
    }
}
