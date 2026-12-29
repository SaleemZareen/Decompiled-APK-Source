package com.google.firebase.iid;

import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FirebaseInstanceId {
    private static x i;
    static ScheduledExecutorService k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f9091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.c f9092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f9093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f9094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f9095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.installations.g f9096f;
    private boolean g;
    private static final long h = TimeUnit.HOURS.toSeconds(8);
    private static final Pattern j = Pattern.compile("\\AA[\\w-]{38}\\z");

    FirebaseInstanceId(com.google.firebase.c cVar, r rVar, Executor executor, Executor executor2, com.google.firebase.o.b<com.google.firebase.q.i> bVar, com.google.firebase.o.b<com.google.firebase.n.f> bVar2, com.google.firebase.installations.g gVar) {
        this.g = false;
        if (r.c(cVar) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            if (i == null) {
                i = new x(cVar.i());
            }
        }
        this.f9092b = cVar;
        this.f9093c = rVar;
        this.f9094d = new o(cVar, rVar, bVar, bVar2, gVar);
        this.f9091a = executor2;
        this.f9095e = new v(executor);
        this.f9096f = gVar;
    }

    private void D() {
        if (F(p())) {
            C();
        }
    }

    private <T> T a(com.google.android.gms.tasks.j<T> jVar) throws IOException {
        try {
            return (T) com.google.android.gms.tasks.m.b(jVar, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    A();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        }
    }

    private static <T> T b(com.google.android.gms.tasks.j<T> jVar) throws InterruptedException {
        com.google.android.gms.common.internal.p.l(jVar, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        jVar.c(j.f9124a, new com.google.android.gms.tasks.e(countDownLatch) { // from class: com.google.firebase.iid.k

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CountDownLatch f9125a;

            {
                this.f9125a = countDownLatch;
            }

            @Override // com.google.android.gms.tasks.e
            public void onComplete(com.google.android.gms.tasks.j jVar2) {
                this.f9125a.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return (T) l(jVar);
    }

    private static void d(com.google.firebase.c cVar) {
        com.google.android.gms.common.internal.p.h(cVar.m().f(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        com.google.android.gms.common.internal.p.h(cVar.m().c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        com.google.android.gms.common.internal.p.h(cVar.m().b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        com.google.android.gms.common.internal.p.b(u(cVar.m().c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        com.google.android.gms.common.internal.p.b(t(cVar.m().b()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @Keep
    public static FirebaseInstanceId getInstance(com.google.firebase.c cVar) {
        d(cVar);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) cVar.g(FirebaseInstanceId.class);
        com.google.android.gms.common.internal.p.l(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    public static FirebaseInstanceId i() {
        return getInstance(com.google.firebase.c.j());
    }

    private com.google.android.gms.tasks.j<p> k(final String str, String str2) {
        final String strZ = z(str2);
        return com.google.android.gms.tasks.m.f(null).m(this.f9091a, new com.google.android.gms.tasks.c(this, str, strZ) { // from class: com.google.firebase.iid.i

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f9121a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f9122b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f9123c;

            {
                this.f9121a = this;
                this.f9122b = str;
                this.f9123c = strZ;
            }

            @Override // com.google.android.gms.tasks.c
            public Object then(com.google.android.gms.tasks.j jVar) {
                return this.f9121a.y(this.f9122b, this.f9123c, jVar);
            }
        });
    }

    private static <T> T l(com.google.android.gms.tasks.j<T> jVar) {
        if (jVar.s()) {
            return jVar.o();
        }
        if (jVar.q()) {
            throw new CancellationException("Task is already canceled");
        }
        if (jVar.r()) {
            throw new IllegalStateException(jVar.n());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    private String m() {
        return "[DEFAULT]".equals(this.f9092b.l()) ? BuildConfig.FLAVOR : this.f9092b.n();
    }

    static boolean r() {
        return Log.isLoggable("FirebaseInstanceId", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3));
    }

    static boolean t(String str) {
        return j.matcher(str).matches();
    }

    static boolean u(String str) {
        return str.contains(":");
    }

    private static String z(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    synchronized void A() {
        i.d();
    }

    synchronized void B(boolean z) {
        this.g = z;
    }

    synchronized void C() {
        if (this.g) {
            return;
        }
        E(0L);
    }

    synchronized void E(long j2) {
        e(new y(this, Math.min(Math.max(30L, j2 + j2), h)), j2);
        this.g = true;
    }

    boolean F(x.a aVar) {
        return aVar == null || aVar.c(this.f9093c.a());
    }

    String c() throws IOException {
        return o(r.c(this.f9092b), "*");
    }

    void e(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            if (k == null) {
                k = new ScheduledThreadPoolExecutor(1, new com.google.android.gms.common.util.r.b("FirebaseInstanceId"));
            }
            k.schedule(runnable, j2, TimeUnit.SECONDS);
        }
    }

    com.google.firebase.c f() {
        return this.f9092b;
    }

    @Deprecated
    public String g() {
        d(this.f9092b);
        D();
        return h();
    }

    String h() {
        try {
            i.i(this.f9092b.n());
            return (String) b(this.f9096f.c());
        } catch (InterruptedException e2) {
            throw new IllegalStateException(e2);
        }
    }

    @Deprecated
    public com.google.android.gms.tasks.j<p> j() {
        d(this.f9092b);
        return k(r.c(this.f9092b), "*");
    }

    @Deprecated
    public String n() {
        d(this.f9092b);
        x.a aVarP = p();
        if (F(aVarP)) {
            C();
        }
        return x.a.b(aVarP);
    }

    @Deprecated
    public String o(String str, String str2) throws IOException {
        d(this.f9092b);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((p) a(k(str, str2))).a();
        }
        throw new IOException("MAIN_THREAD");
    }

    x.a p() {
        return q(r.c(this.f9092b), "*");
    }

    x.a q(String str, String str2) {
        return i.f(m(), str, str2);
    }

    public boolean s() {
        return this.f9093c.g();
    }

    final /* synthetic */ com.google.android.gms.tasks.j w(String str, String str2, String str3, String str4) throws Exception {
        i.h(m(), str, str2, str4, this.f9093c.a());
        return com.google.android.gms.tasks.m.f(new q(str3, str4));
    }

    final /* synthetic */ com.google.android.gms.tasks.j x(final String str, final String str2, final String str3) {
        return this.f9094d.d(str, str2, str3).u(this.f9091a, new com.google.android.gms.tasks.i(this, str2, str3, str) { // from class: com.google.firebase.iid.m

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f9130a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f9131b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f9132c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f9133d;

            {
                this.f9130a = this;
                this.f9131b = str2;
                this.f9132c = str3;
                this.f9133d = str;
            }

            @Override // com.google.android.gms.tasks.i
            public com.google.android.gms.tasks.j then(Object obj) {
                return this.f9130a.w(this.f9131b, this.f9132c, this.f9133d, (String) obj);
            }
        });
    }

    final /* synthetic */ com.google.android.gms.tasks.j y(final String str, final String str2, com.google.android.gms.tasks.j jVar) throws Exception {
        final String strH = h();
        x.a aVarQ = q(str, str2);
        return !F(aVarQ) ? com.google.android.gms.tasks.m.f(new q(strH, aVarQ.f9163a)) : this.f9095e.a(str, str2, new v.a(this, strH, str, str2) { // from class: com.google.firebase.iid.l

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final FirebaseInstanceId f9126a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f9127b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f9128c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f9129d;

            {
                this.f9126a = this;
                this.f9127b = strH;
                this.f9128c = str;
                this.f9129d = str2;
            }

            @Override // com.google.firebase.iid.v.a
            public com.google.android.gms.tasks.j start() {
                return this.f9126a.x(this.f9127b, this.f9128c, this.f9129d);
            }
        });
    }

    FirebaseInstanceId(com.google.firebase.c cVar, com.google.firebase.o.b<com.google.firebase.q.i> bVar, com.google.firebase.o.b<com.google.firebase.n.f> bVar2, com.google.firebase.installations.g gVar) {
        this(cVar, new r(cVar.i()), h.b(), h.b(), bVar, bVar2, gVar);
    }
}
