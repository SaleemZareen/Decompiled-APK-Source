package com.google.firebase.crashlytics.d.g;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CrashlyticsCore.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f8181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8182c = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f8183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private m f8184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private j f8185f;
    private final v g;
    private final com.google.firebase.crashlytics.d.f.b h;
    private final com.google.firebase.crashlytics.d.e.a i;
    private final ExecutorService j;
    private final h k;
    private final com.google.firebase.crashlytics.d.a l;

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class a implements Callable<com.google.android.gms.tasks.j<Void>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.crashlytics.d.m.e f8186f;

        a(com.google.firebase.crashlytics.d.m.e eVar) {
            this.f8186f = eVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.j<Void> call() throws Exception {
            return l.this.f(this.f8186f);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.crashlytics.d.m.e f8187f;

        b(com.google.firebase.crashlytics.d.m.e eVar) {
            this.f8187f = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f(this.f8187f);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class c implements Callable<Boolean> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            try {
                boolean zD = l.this.f8183d.d();
                com.google.firebase.crashlytics.d.b.f().b("Initialization marker file removed: " + zD);
                return Boolean.valueOf(zD);
            } catch (Exception e2) {
                com.google.firebase.crashlytics.d.b.f().e("Problem encountered deleting Crashlytics initialization marker.", e2);
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class d implements Callable<Boolean> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            return Boolean.valueOf(l.this.f8185f.n());
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    private static final class e implements com.google.firebase.crashlytics.d.h.b.InterfaceC0238b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.crashlytics.d.k.h f8190a;

        public e(com.google.firebase.crashlytics.d.k.h hVar) {
            this.f8190a = hVar;
        }

        @Override // com.google.firebase.crashlytics.d.h.b.InterfaceC0238b
        public File a() {
            File file = new File(this.f8190a.b(), "log-files");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        }
    }

    public l(com.google.firebase.c cVar, v vVar, com.google.firebase.crashlytics.d.a aVar, r rVar, com.google.firebase.crashlytics.d.f.b bVar, com.google.firebase.crashlytics.d.e.a aVar2, ExecutorService executorService) {
        this.f8181b = rVar;
        this.f8180a = cVar.i();
        this.g = vVar;
        this.l = aVar;
        this.h = bVar;
        this.i = aVar2;
        this.j = executorService;
        this.k = new h(executorService);
    }

    private void d() {
        try {
            Boolean.TRUE.equals((Boolean) h0.a(this.k.g(new d())));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.tasks.j<Void> f(com.google.firebase.crashlytics.d.m.e eVar) {
        m();
        try {
            this.h.a(k.b(this));
            if (!eVar.a().b().f8531a) {
                com.google.firebase.crashlytics.d.b.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return com.google.android.gms.tasks.m.e(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.f8185f.v()) {
                com.google.firebase.crashlytics.d.b.f().b("Could not finalize previous sessions.");
            }
            return this.f8185f.N(eVar.b());
        } catch (Exception e2) {
            com.google.firebase.crashlytics.d.b.f().e("Crashlytics encountered a problem during asynchronous initialization.", e2);
            return com.google.android.gms.tasks.m.e(e2);
        } finally {
            l();
        }
    }

    private void h(com.google.firebase.crashlytics.d.m.e eVar) {
        Future<?> futureSubmit = this.j.submit(new b(eVar));
        com.google.firebase.crashlytics.d.b.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            com.google.firebase.crashlytics.d.b.f().e("Crashlytics was interrupted during initialization.", e2);
        } catch (ExecutionException e3) {
            com.google.firebase.crashlytics.d.b.f().e("Problem encountered during Crashlytics initialization.", e3);
        } catch (TimeoutException e4) {
            com.google.firebase.crashlytics.d.b.f().e("Crashlytics timed out during initialization.", e4);
        }
    }

    public static String i() {
        return "17.3.1";
    }

    static boolean j(String str, boolean z) {
        if (!z) {
            com.google.firebase.crashlytics.d.b.f().b("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    boolean e() {
        return this.f8183d.c();
    }

    public com.google.android.gms.tasks.j<Void> g(com.google.firebase.crashlytics.d.m.e eVar) {
        return h0.b(this.j, new a(eVar));
    }

    public void k(String str) {
        this.f8185f.T(System.currentTimeMillis() - this.f8182c, str);
    }

    void l() {
        this.k.g(new c());
    }

    void m() {
        this.k.b();
        this.f8183d.a();
        com.google.firebase.crashlytics.d.b.f().b("Initialization marker file created.");
    }

    public boolean n(com.google.firebase.crashlytics.d.g.a aVar, com.google.firebase.crashlytics.d.m.e eVar) {
        if (!j(aVar.f8124b, g.k(this.f8180a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
        }
        try {
            com.google.firebase.crashlytics.d.k.i iVar = new com.google.firebase.crashlytics.d.k.i(this.f8180a);
            this.f8184e = new m("crash_marker", iVar);
            this.f8183d = new m("initialization_marker", iVar);
            f0 f0Var = new f0();
            e eVar2 = new e(iVar);
            com.google.firebase.crashlytics.d.h.b bVar = new com.google.firebase.crashlytics.d.h.b(this.f8180a, eVar2);
            this.f8185f = new j(this.f8180a, this.k, this.g, this.f8181b, iVar, this.f8184e, aVar, f0Var, bVar, eVar2, d0.b(this.f8180a, this.g, iVar, aVar, bVar, f0Var, new com.google.firebase.crashlytics.d.n.a(1024, new com.google.firebase.crashlytics.d.n.c(10)), eVar), this.l, this.i);
            boolean zE = e();
            d();
            this.f8185f.s(Thread.getDefaultUncaughtExceptionHandler(), eVar);
            if (!zE || !g.c(this.f8180a)) {
                com.google.firebase.crashlytics.d.b.f().b("Exception handling initialization successful");
                return true;
            }
            com.google.firebase.crashlytics.d.b.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            h(eVar);
            return false;
        } catch (Exception e2) {
            com.google.firebase.crashlytics.d.b.f().e("Crashlytics was not started due to an exception during initialization", e2);
            this.f8185f = null;
            return false;
        }
    }
}
