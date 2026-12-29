package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.j;
import com.google.android.gms.tasks.m;
import com.google.firebase.crashlytics.d.e.e;
import com.google.firebase.crashlytics.d.e.f;
import com.google.firebase.crashlytics.d.g.l;
import com.google.firebase.crashlytics.d.g.r;
import com.google.firebase.crashlytics.d.g.t;
import com.google.firebase.crashlytics.d.g.v;
import com.google.firebase.crashlytics.d.m.d;
import com.google.firebase.installations.g;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FirebaseCrashlytics.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class a implements com.google.android.gms.tasks.c<Void, Object> {
        a() {
        }

        @Override // com.google.android.gms.tasks.c
        public Object then(j<Void> jVar) throws Exception {
            if (jVar.s()) {
                return null;
            }
            com.google.firebase.crashlytics.d.b.f().e("Error fetching settings.", jVar.n());
            return null;
        }
    }

    /* JADX INFO: compiled from: FirebaseCrashlytics.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f8111f;
        final /* synthetic */ l g;
        final /* synthetic */ d h;

        b(boolean z, l lVar, d dVar) {
            this.f8111f = z;
            this.g = lVar;
            this.h = dVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (!this.f8111f) {
                return null;
            }
            this.g.g(this.h);
            return null;
        }
    }

    private c(l lVar) {
    }

    static c a(com.google.firebase.c cVar, g gVar, com.google.firebase.crashlytics.d.a aVar, com.google.firebase.analytics.a.a aVar2) {
        com.google.firebase.crashlytics.d.f.b cVar2;
        com.google.firebase.crashlytics.d.e.a fVar;
        com.google.firebase.crashlytics.d.f.b cVar3;
        com.google.firebase.crashlytics.d.e.a aVar3;
        com.google.firebase.crashlytics.d.b.f().g("Initializing Firebase Crashlytics " + l.i());
        Context contextI = cVar.i();
        v vVar = new v(contextI, contextI.getPackageName(), gVar);
        r rVar = new r(cVar);
        if (aVar == null) {
            aVar = new com.google.firebase.crashlytics.d.c();
        }
        com.google.firebase.crashlytics.d.a aVar4 = aVar;
        if (aVar2 != null) {
            com.google.firebase.crashlytics.d.b.f().b("Firebase Analytics is available.");
            e eVar = new e(aVar2);
            com.google.firebase.crashlytics.a aVar5 = new com.google.firebase.crashlytics.a();
            if (b(aVar2, aVar5) != null) {
                com.google.firebase.crashlytics.d.b.f().b("Firebase Analytics listener registered successfully.");
                com.google.firebase.crashlytics.d.e.d dVar = new com.google.firebase.crashlytics.d.e.d();
                com.google.firebase.crashlytics.d.e.c cVar4 = new com.google.firebase.crashlytics.d.e.c(eVar, 500, TimeUnit.MILLISECONDS);
                aVar5.d(dVar);
                aVar5.e(cVar4);
                aVar3 = cVar4;
                cVar3 = dVar;
            } else {
                com.google.firebase.crashlytics.d.b.f().b("Firebase Analytics listener registration failed.");
                aVar3 = eVar;
                cVar3 = new com.google.firebase.crashlytics.d.f.c();
            }
            fVar = aVar3;
            cVar2 = cVar3;
        } else {
            com.google.firebase.crashlytics.d.b.f().b("Firebase Analytics is unavailable.");
            cVar2 = new com.google.firebase.crashlytics.d.f.c();
            fVar = new f();
        }
        l lVar = new l(cVar, vVar, aVar4, rVar, cVar2, fVar, t.c("Crashlytics Exception Handler"));
        String strC = cVar.m().c();
        String strO = com.google.firebase.crashlytics.d.g.g.o(contextI);
        com.google.firebase.crashlytics.d.b.f().b("Mapping file ID is: " + strO);
        try {
            com.google.firebase.crashlytics.d.g.a aVarA = com.google.firebase.crashlytics.d.g.a.a(contextI, vVar, strC, strO, new com.google.firebase.crashlytics.d.o.a(contextI));
            com.google.firebase.crashlytics.d.b.f().b("Installer package name is: " + aVarA.f8125c);
            ExecutorService executorServiceC = t.c("com.google.firebase.crashlytics.startup");
            d dVarL = d.l(contextI, strC, vVar, new com.google.firebase.crashlytics.d.j.b(), aVarA.f8127e, aVarA.f8128f, rVar);
            dVarL.p(executorServiceC).k(executorServiceC, new a());
            m.c(executorServiceC, new b(lVar.n(aVarA, dVarL), lVar, dVarL));
            return new c(lVar);
        } catch (PackageManager.NameNotFoundException e2) {
            com.google.firebase.crashlytics.d.b.f().e("Could not retrieve app info, initialization failed.", e2);
            return null;
        }
    }

    private static com.google.firebase.analytics.a.a.InterfaceC0234a b(com.google.firebase.analytics.a.a aVar, com.google.firebase.crashlytics.a aVar2) {
        com.google.firebase.analytics.a.a.InterfaceC0234a interfaceC0234aE = aVar.e("clx", aVar2);
        if (interfaceC0234aE == null) {
            com.google.firebase.crashlytics.d.b.f().b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
            interfaceC0234aE = aVar.e("crash", aVar2);
            if (interfaceC0234aE != null) {
                com.google.firebase.crashlytics.d.b.f().k("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
            }
        }
        return interfaceC0234aE;
    }
}
