package com.google.firebase.crashlytics.d.g;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes.dex */
class j {
    static final FilenameFilter r = i.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f8162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f8163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f8164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f8165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.k.h f8166f;
    private final com.google.firebase.crashlytics.d.g.a g;
    private final com.google.firebase.crashlytics.d.h.b.InterfaceC0238b h;
    private final com.google.firebase.crashlytics.d.h.b i;
    private final com.google.firebase.crashlytics.d.a j;
    private final String k;
    private final com.google.firebase.crashlytics.d.e.a l;
    private final d0 m;
    private p n;
    final com.google.android.gms.tasks.k<Boolean> o = new com.google.android.gms.tasks.k<>();
    final com.google.android.gms.tasks.k<Boolean> p = new com.google.android.gms.tasks.k<>();
    final com.google.android.gms.tasks.k<Void> q = new com.google.android.gms.tasks.k<>();

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class a implements Callable<Void> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8167f;

        a(long j) {
            this.f8167f = j;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f8167f);
            j.this.l.a("_ae", bundle);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class b implements p.a {
        b() {
        }

        @Override // com.google.firebase.crashlytics.d.g.p.a
        public void a(com.google.firebase.crashlytics.d.m.e eVar, Thread thread, Throwable th) {
            j.this.E(eVar, thread, th);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class c implements Callable<com.google.android.gms.tasks.j<Void>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Date f8169f;
        final /* synthetic */ Throwable g;
        final /* synthetic */ Thread h;
        final /* synthetic */ com.google.firebase.crashlytics.d.m.e i;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements com.google.android.gms.tasks.i<com.google.firebase.crashlytics.d.m.i.a, Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Executor f8170a;

            a(Executor executor) {
                this.f8170a = executor;
            }

            @Override // com.google.android.gms.tasks.i
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.google.android.gms.tasks.j<Void> then(com.google.firebase.crashlytics.d.m.i.a aVar) throws Exception {
                if (aVar != null) {
                    return com.google.android.gms.tasks.m.h(j.this.L(), j.this.m.n(this.f8170a));
                }
                com.google.firebase.crashlytics.d.b.f().k("Received null app settings, cannot send reports at crash time.");
                return com.google.android.gms.tasks.m.f(null);
            }
        }

        c(Date date, Throwable th, Thread thread, com.google.firebase.crashlytics.d.m.e eVar) {
            this.f8169f = date;
            this.g = th;
            this.h = thread;
            this.i = eVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.j<Void> call() throws Exception {
            long jD = j.D(this.f8169f);
            String strY = j.this.y();
            if (strY == null) {
                com.google.firebase.crashlytics.d.b.f().d("Tried to write a fatal exception while no session was open.");
                return com.google.android.gms.tasks.m.f(null);
            }
            j.this.f8163c.a();
            j.this.m.l(this.g, this.h, strY, jD);
            j.this.r(this.f8169f.getTime());
            j.this.o();
            j.this.q();
            if (!j.this.f8162b.d()) {
                return com.google.android.gms.tasks.m.f(null);
            }
            Executor executorC = j.this.f8164d.c();
            return this.i.b().u(executorC, new a(executorC));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class d implements com.google.android.gms.tasks.i<Void, Boolean> {
        d(j jVar) {
        }

        @Override // com.google.android.gms.tasks.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.j<Boolean> then(Void r1) throws Exception {
            return com.google.android.gms.tasks.m.f(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class e implements com.google.android.gms.tasks.i<Boolean, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.android.gms.tasks.j f8172a;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements Callable<com.google.android.gms.tasks.j<Void>> {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Boolean f8174f;

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.d.g.j$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsController.java */
            class C0236a implements com.google.android.gms.tasks.i<com.google.firebase.crashlytics.d.m.i.a, Void> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Executor f8175a;

                C0236a(Executor executor) {
                    this.f8175a = executor;
                }

                @Override // com.google.android.gms.tasks.i
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public com.google.android.gms.tasks.j<Void> then(com.google.firebase.crashlytics.d.m.i.a aVar) throws Exception {
                    if (aVar == null) {
                        com.google.firebase.crashlytics.d.b.f().k("Received null app settings, cannot send reports during app startup.");
                        return com.google.android.gms.tasks.m.f(null);
                    }
                    j.this.L();
                    j.this.m.n(this.f8175a);
                    j.this.q.e(null);
                    return com.google.android.gms.tasks.m.f(null);
                }
            }

            a(Boolean bool) {
                this.f8174f = bool;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public com.google.android.gms.tasks.j<Void> call() throws Exception {
                if (this.f8174f.booleanValue()) {
                    com.google.firebase.crashlytics.d.b.f().b("Reports are being sent.");
                    j.this.f8162b.c(this.f8174f.booleanValue());
                    Executor executorC = j.this.f8164d.c();
                    return e.this.f8172a.u(executorC, new C0236a(executorC));
                }
                com.google.firebase.crashlytics.d.b.f().b("Reports are being deleted.");
                j.m(j.this.H());
                j.this.m.m();
                j.this.q.e(null);
                return com.google.android.gms.tasks.m.f(null);
            }
        }

        e(com.google.android.gms.tasks.j jVar) {
            this.f8172a = jVar;
        }

        @Override // com.google.android.gms.tasks.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.gms.tasks.j<Void> then(Boolean bool) throws Exception {
            return j.this.f8164d.h(new a(bool));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class f implements Callable<Void> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8177f;
        final /* synthetic */ String g;

        f(long j, String str) {
            this.f8177f = j;
            this.g = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (j.this.F()) {
                return null;
            }
            j.this.i.g(this.f8177f, this.g);
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class g implements Callable<Void> {
        g() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            j.this.q();
            return null;
        }
    }

    j(Context context, h hVar, v vVar, r rVar, com.google.firebase.crashlytics.d.k.h hVar2, m mVar, com.google.firebase.crashlytics.d.g.a aVar, f0 f0Var, com.google.firebase.crashlytics.d.h.b bVar, com.google.firebase.crashlytics.d.h.b.InterfaceC0238b interfaceC0238b, d0 d0Var, com.google.firebase.crashlytics.d.a aVar2, com.google.firebase.crashlytics.d.e.a aVar3) {
        new AtomicBoolean(false);
        this.f8161a = context;
        this.f8164d = hVar;
        this.f8165e = vVar;
        this.f8162b = rVar;
        this.f8166f = hVar2;
        this.f8163c = mVar;
        this.g = aVar;
        this.i = bVar;
        this.h = interfaceC0238b;
        this.j = aVar2;
        this.k = aVar.g.a();
        this.l = aVar3;
        this.m = d0Var;
    }

    static List<z> B(com.google.firebase.crashlytics.d.d dVar, String str, File file, byte[] bArr) {
        y yVar = new y(file);
        File fileB = yVar.b(str);
        File fileA = yVar.a(str);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.google.firebase.crashlytics.d.g.e("logs_file", "logs", bArr));
        arrayList.add(new u("crash_meta_file", "metadata", dVar.f()));
        arrayList.add(new u("session_meta_file", "session", dVar.e()));
        arrayList.add(new u("app_meta_file", "app", dVar.a()));
        arrayList.add(new u("device_meta_file", "device", dVar.c()));
        arrayList.add(new u("os_meta_file", "os", dVar.b()));
        arrayList.add(new u("minidump_file", "minidump", dVar.d()));
        arrayList.add(new u("user_meta_file", "user", fileB));
        arrayList.add(new u("keys_file", "keys", fileA));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long D(Date date) {
        return date.getTime() / 1000;
    }

    private static File[] I(File file, FilenameFilter filenameFilter) {
        return t(file.listFiles(filenameFilter));
    }

    private File[] J(FilenameFilter filenameFilter) {
        return I(A(), filenameFilter);
    }

    private com.google.android.gms.tasks.j<Void> K(long j) {
        if (!w()) {
            return com.google.android.gms.tasks.m.c(new ScheduledThreadPoolExecutor(1), new a(j));
        }
        com.google.firebase.crashlytics.d.b.f().b("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
        return com.google.android.gms.tasks.m.f(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.tasks.j<Void> L() {
        ArrayList arrayList = new ArrayList();
        for (File file : H()) {
            try {
                arrayList.add(K(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                com.google.firebase.crashlytics.d.b.f().b("Could not parse timestamp from file " + file.getName());
            }
            file.delete();
        }
        return com.google.android.gms.tasks.m.g(arrayList);
    }

    private com.google.android.gms.tasks.j<Boolean> O() {
        if (this.f8162b.d()) {
            com.google.firebase.crashlytics.d.b.f().b("Automatic data collection is enabled. Allowing upload.");
            this.o.e(Boolean.FALSE);
            return com.google.android.gms.tasks.m.f(Boolean.TRUE);
        }
        com.google.firebase.crashlytics.d.b.f().b("Automatic data collection is disabled.");
        com.google.firebase.crashlytics.d.b.f().b("Notifying that unsent reports are available.");
        this.o.e(Boolean.TRUE);
        com.google.android.gms.tasks.j<TContinuationResult> jVarT = this.f8162b.g().t(new d(this));
        com.google.firebase.crashlytics.d.b.f().b("Waiting for send/deleteUnsentReports to be called.");
        return h0.d(jVarT, this.p.a());
    }

    private void P(String str, long j) {
        this.j.e(str, String.format(Locale.US, "Crashlytics Android SDK/%s", l.i()), j);
    }

    private void Q(String str) {
        String strD = this.f8165e.d();
        com.google.firebase.crashlytics.d.g.a aVar = this.g;
        this.j.d(str, strD, aVar.f8127e, aVar.f8128f, this.f8165e.a(), s.a(this.g.f8125c).g(), this.k);
    }

    private void R(String str) {
        Context contextX = x();
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        this.j.c(str, com.google.firebase.crashlytics.d.g.g.l(), Build.MODEL, Runtime.getRuntime().availableProcessors(), com.google.firebase.crashlytics.d.g.g.t(), ((long) statFs.getBlockSize()) * ((long) statFs.getBlockCount()), com.google.firebase.crashlytics.d.g.g.y(contextX), com.google.firebase.crashlytics.d.g.g.m(contextX), Build.MANUFACTURER, Build.PRODUCT);
    }

    private void S(String str) {
        this.j.f(str, Build.VERSION.RELEASE, Build.VERSION.CODENAME, com.google.firebase.crashlytics.d.g.g.z(x()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(File[] fileArr) {
        if (fileArr == null) {
            return;
        }
        for (File file : fileArr) {
            file.delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void p(boolean z) {
        List<String> listH = this.m.h();
        if (listH.size() <= z) {
            com.google.firebase.crashlytics.d.b.f().b("No open sessions to be closed.");
            return;
        }
        String str = listH.get(z ? 1 : 0);
        if (this.j.h(str)) {
            u(str);
            if (!this.j.a(str)) {
                com.google.firebase.crashlytics.d.b.f().b("Could not finalize native session: " + str);
            }
        }
        this.m.d(z(), z != 0 ? listH.get(0) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        long jZ = z();
        String string = new com.google.firebase.crashlytics.d.g.f(this.f8165e).toString();
        com.google.firebase.crashlytics.d.b.f().b("Opening a new session with ID " + string);
        this.j.g(string);
        P(string, jZ);
        Q(string);
        S(string);
        R(string);
        this.i.e(string);
        this.m.i(string, jZ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(long j) {
        try {
            new File(A(), ".ae" + j).createNewFile();
        } catch (IOException unused) {
            com.google.firebase.crashlytics.d.b.f().b("Could not write app exception marker.");
        }
    }

    private static File[] t(File[] fileArr) {
        return fileArr == null ? new File[0] : fileArr;
    }

    private void u(String str) {
        com.google.firebase.crashlytics.d.b.f().b("Finalizing native report for session " + str);
        com.google.firebase.crashlytics.d.d dVarB = this.j.b(str);
        File fileD = dVarB.d();
        if (fileD == null || !fileD.exists()) {
            com.google.firebase.crashlytics.d.b.f().k("No minidump data found for session " + str);
            return;
        }
        long jLastModified = fileD.lastModified();
        com.google.firebase.crashlytics.d.h.b bVar = new com.google.firebase.crashlytics.d.h.b(this.f8161a, this.h, str);
        File file = new File(C(), str);
        if (!file.mkdirs()) {
            com.google.firebase.crashlytics.d.b.f().b("Couldn't create native sessions directory");
            return;
        }
        r(jLastModified);
        List<z> listB = B(dVarB, str, A(), bVar.b());
        a0.b(file, listB);
        this.m.c(str, listB);
        bVar.a();
    }

    private static boolean w() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private Context x() {
        return this.f8161a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String y() {
        List<String> listH = this.m.h();
        if (listH.isEmpty()) {
            return null;
        }
        return listH.get(0);
    }

    private static long z() {
        return D(new Date());
    }

    File A() {
        return this.f8166f.b();
    }

    File C() {
        return new File(A(), "native-sessions");
    }

    synchronized void E(com.google.firebase.crashlytics.d.m.e eVar, Thread thread, Throwable th) {
        com.google.firebase.crashlytics.d.b.f().b("Crashlytics is handling uncaught exception \"" + th + "\" from thread " + thread.getName());
        try {
            h0.a(this.f8164d.h(new c(new Date(), th, thread, eVar)));
        } catch (Exception e2) {
            Log.e("WILLIS", "ERROR", e2);
        }
    }

    boolean F() {
        p pVar = this.n;
        return pVar != null && pVar.a();
    }

    File[] H() {
        return J(r);
    }

    void M() {
        this.f8164d.g(new g());
    }

    com.google.android.gms.tasks.j<Void> N(com.google.android.gms.tasks.j<com.google.firebase.crashlytics.d.m.i.a> jVar) {
        if (this.m.f()) {
            com.google.firebase.crashlytics.d.b.f().b("Unsent reports are available.");
            return O().t(new e(jVar));
        }
        com.google.firebase.crashlytics.d.b.f().b("No reports are available.");
        this.o.e(Boolean.FALSE);
        return com.google.android.gms.tasks.m.f(null);
    }

    void T(long j, String str) {
        this.f8164d.g(new f(j, str));
    }

    boolean n() {
        if (!this.f8163c.c()) {
            String strY = y();
            return strY != null && this.j.h(strY);
        }
        com.google.firebase.crashlytics.d.b.f().b("Found previous crash marker.");
        this.f8163c.d();
        return true;
    }

    void o() {
        p(false);
    }

    void s(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, com.google.firebase.crashlytics.d.m.e eVar) {
        M();
        p pVar = new p(new b(), eVar, uncaughtExceptionHandler);
        this.n = pVar;
        Thread.setDefaultUncaughtExceptionHandler(pVar);
    }

    boolean v() {
        this.f8164d.b();
        if (F()) {
            com.google.firebase.crashlytics.d.b.f().b("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        com.google.firebase.crashlytics.d.b.f().b("Finalizing previously open sessions.");
        try {
            p(true);
            com.google.firebase.crashlytics.d.b.f().b("Closed all previously open sessions");
            return true;
        } catch (Exception e2) {
            com.google.firebase.crashlytics.d.b.f().e("Unable to finalize previously open sessions.", e2);
            return false;
        }
    }
}
