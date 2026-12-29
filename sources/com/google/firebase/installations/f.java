package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FirebaseInstallations.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements g {
    private static final Object m = new Object();
    private static final ThreadFactory n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.c f9183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.installations.q.c f9184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.installations.p.c f9185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f9186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.installations.p.b f9187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f9188f;
    private final Object g;
    private final ExecutorService h;
    private final ExecutorService i;
    private String j;
    private Set<com.google.firebase.installations.o.a> k;
    private final List<m> l;

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final AtomicInteger f9189f = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f9189f.getAndIncrement())));
        }
    }

    /* JADX INFO: compiled from: FirebaseInstallations.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9191b;

        static {
            int[] iArr = new int[com.google.firebase.installations.q.f.b.values().length];
            f9191b = iArr;
            try {
                iArr[com.google.firebase.installations.q.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9191b[com.google.firebase.installations.q.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9191b[com.google.firebase.installations.q.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[com.google.firebase.installations.q.d.b.values().length];
            f9190a = iArr2;
            try {
                iArr2[com.google.firebase.installations.q.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9190a[com.google.firebase.installations.q.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    f(com.google.firebase.c cVar, com.google.firebase.o.b<com.google.firebase.q.i> bVar, com.google.firebase.o.b<com.google.firebase.n.f> bVar2) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n), cVar, new com.google.firebase.installations.q.c(cVar.i(), bVar, bVar2), new com.google.firebase.installations.p.c(cVar), n.c(), new com.google.firebase.installations.p.b(cVar), new l());
    }

    private synchronized void A(com.google.firebase.installations.p.d dVar, com.google.firebase.installations.p.d dVar2) {
        if (this.k.size() != 0 && !dVar.d().equals(dVar2.d())) {
            Iterator<com.google.firebase.installations.o.a> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(dVar2.d());
            }
        }
    }

    private com.google.android.gms.tasks.j<k> b() {
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        e(new i(this.f9186d, kVar));
        return kVar.a();
    }

    private com.google.android.gms.tasks.j<String> d() {
        com.google.android.gms.tasks.k kVar = new com.google.android.gms.tasks.k();
        e(new j(kVar));
        return kVar.a();
    }

    private void e(m mVar) {
        synchronized (this.g) {
            this.l.add(mVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(boolean z) {
        com.google.firebase.installations.p.d dVarW;
        com.google.firebase.installations.p.d dVarN = n();
        try {
            if (dVarN.i() || dVarN.l()) {
                dVarW = w(dVarN);
            } else {
                if (!z && !this.f9186d.f(dVarN)) {
                    return;
                }
                dVarW = h(dVarN);
            }
            q(dVarW);
            A(dVarN, dVarW);
            if (dVarW.k()) {
                z(dVarW.d());
            }
            if (dVarW.i()) {
                x(new FirebaseInstallationsException(FirebaseInstallationsException.a.BAD_CONFIG));
            } else if (dVarW.j()) {
                x(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                y(dVarW);
            }
        } catch (FirebaseInstallationsException e2) {
            x(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(boolean z) {
        com.google.firebase.installations.p.d dVarO = o();
        if (z) {
            dVarO = dVarO.p();
        }
        y(dVarO);
        this.i.execute(e.a(this, z));
    }

    private com.google.firebase.installations.p.d h(com.google.firebase.installations.p.d dVar) throws FirebaseInstallationsException {
        com.google.firebase.installations.q.f fVarE = this.f9184b.e(i(), dVar.d(), p(), dVar.f());
        int i = b.f9191b[fVarE.b().ordinal()];
        if (i == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.f9186d.b());
        }
        if (i == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
        }
        z(null);
        return dVar.r();
    }

    private synchronized String k() {
        return this.j;
    }

    public static f l() {
        return m(com.google.firebase.c.j());
    }

    public static f m(com.google.firebase.c cVar) {
        p.b(cVar != null, "Null is not a valid value of FirebaseApp.");
        return (f) cVar.g(g.class);
    }

    private com.google.firebase.installations.p.d n() {
        com.google.firebase.installations.p.d dVarC;
        synchronized (m) {
            com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f9183a.i(), "generatefid.lock");
            try {
                dVarC = this.f9185c.c();
                if (bVarA != null) {
                    bVarA.b();
                }
            } catch (Throwable th) {
                if (bVarA != null) {
                    bVarA.b();
                }
                throw th;
            }
        }
        return dVarC;
    }

    private com.google.firebase.installations.p.d o() {
        com.google.firebase.installations.p.d dVarC;
        synchronized (m) {
            com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f9183a.i(), "generatefid.lock");
            try {
                dVarC = this.f9185c.c();
                if (dVarC.j()) {
                    String strV = v(dVarC);
                    com.google.firebase.installations.p.c cVar = this.f9185c;
                    dVarC = dVarC.t(strV);
                    cVar.a(dVarC);
                }
                if (bVarA != null) {
                    bVarA.b();
                }
            } catch (Throwable th) {
                if (bVarA != null) {
                    bVarA.b();
                }
                throw th;
            }
        }
        return dVarC;
    }

    private void q(com.google.firebase.installations.p.d dVar) {
        synchronized (m) {
            com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f9183a.i(), "generatefid.lock");
            try {
                this.f9185c.a(dVar);
                if (bVarA != null) {
                    bVarA.b();
                }
            } catch (Throwable th) {
                if (bVarA != null) {
                    bVarA.b();
                }
                throw th;
            }
        }
    }

    private void u() {
        p.h(j(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        p.h(p(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        p.h(i(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        p.b(n.h(j()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        p.b(n.g(i()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String v(com.google.firebase.installations.p.d dVar) {
        if ((!this.f9183a.l().equals("CHIME_ANDROID_SDK") && !this.f9183a.t()) || !dVar.m()) {
            return this.f9188f.a();
        }
        String strF = this.f9187e.f();
        return TextUtils.isEmpty(strF) ? this.f9188f.a() : strF;
    }

    private com.google.firebase.installations.p.d w(com.google.firebase.installations.p.d dVar) throws FirebaseInstallationsException {
        com.google.firebase.installations.q.d dVarD = this.f9184b.d(i(), dVar.d(), p(), j(), (dVar.d() == null || dVar.d().length() != 11) ? null : this.f9187e.i());
        int i = b.f9190a[dVarD.e().ordinal()];
        if (i == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f9186d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.a.UNAVAILABLE);
    }

    private void x(Exception exc) {
        synchronized (this.g) {
            Iterator<m> it = this.l.iterator();
            while (it.hasNext()) {
                if (it.next().a(exc)) {
                    it.remove();
                }
            }
        }
    }

    private void y(com.google.firebase.installations.p.d dVar) {
        synchronized (this.g) {
            Iterator<m> it = this.l.iterator();
            while (it.hasNext()) {
                if (it.next().b(dVar)) {
                    it.remove();
                }
            }
        }
    }

    private synchronized void z(String str) {
        this.j = str;
    }

    @Override // com.google.firebase.installations.g
    public com.google.android.gms.tasks.j<k> a(boolean z) {
        u();
        com.google.android.gms.tasks.j<k> jVarB = b();
        this.h.execute(d.a(this, z));
        return jVarB;
    }

    @Override // com.google.firebase.installations.g
    public com.google.android.gms.tasks.j<String> c() {
        u();
        String strK = k();
        if (strK != null) {
            return com.google.android.gms.tasks.m.f(strK);
        }
        com.google.android.gms.tasks.j<String> jVarD = d();
        this.h.execute(c.a(this));
        return jVarD;
    }

    String i() {
        return this.f9183a.m().b();
    }

    String j() {
        return this.f9183a.m().c();
    }

    String p() {
        return this.f9183a.m().f();
    }

    f(ExecutorService executorService, com.google.firebase.c cVar, com.google.firebase.installations.q.c cVar2, com.google.firebase.installations.p.c cVar3, n nVar, com.google.firebase.installations.p.b bVar, l lVar) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.f9183a = cVar;
        this.f9184b = cVar2;
        this.f9185c = cVar3;
        this.f9186d = nVar;
        this.f9187e = bVar;
        this.f9188f = lVar;
        this.h = executorService;
        this.i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n);
    }
}
