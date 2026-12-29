package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.firebase.iid.FirebaseInstanceId;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    @SuppressLint({"FirebaseUnknownNullness"})
    static b.d.a.a.g g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.c f9261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FirebaseInstanceId f9262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f9263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f9264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.tasks.j<a0> f9265f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.firebase.m.d f9266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.google.firebase.m.b<com.google.firebase.a> f9268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f9269d;

        a(com.google.firebase.m.d dVar) {
            this.f9266a = dVar;
        }

        private Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextI = FirebaseMessaging.this.f9261b.i();
            SharedPreferences sharedPreferences = contextI.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextI.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextI.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void a() {
            if (this.f9267b) {
                return;
            }
            Boolean boolE = e();
            this.f9269d = boolE;
            if (boolE == null) {
                com.google.firebase.m.b<com.google.firebase.a> bVar = new com.google.firebase.m.b(this) { // from class: com.google.firebase.messaging.k

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private final FirebaseMessaging.a f9297a;

                    {
                        this.f9297a = this;
                    }

                    @Override // com.google.firebase.m.b
                    public void a(com.google.firebase.m.a aVar) {
                        this.f9297a.d(aVar);
                    }
                };
                this.f9268c = bVar;
                this.f9266a.a(com.google.firebase.a.class, bVar);
            }
            this.f9267b = true;
        }

        synchronized boolean b() {
            Boolean bool;
            a();
            bool = this.f9269d;
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f9261b.s();
        }

        final /* synthetic */ void c() {
            FirebaseMessaging.this.f9262c.n();
        }

        final /* synthetic */ void d(com.google.firebase.m.a aVar) {
            if (b()) {
                FirebaseMessaging.this.f9264e.execute(new Runnable(this) { // from class: com.google.firebase.messaging.l

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    private final FirebaseMessaging.a f9298f;

                    {
                        this.f9298f = this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f9298f.c();
                    }
                });
            }
        }
    }

    FirebaseMessaging(com.google.firebase.c cVar, final FirebaseInstanceId firebaseInstanceId, com.google.firebase.o.b<com.google.firebase.q.i> bVar, com.google.firebase.o.b<com.google.firebase.n.f> bVar2, com.google.firebase.installations.g gVar, b.d.a.a.g gVar2, com.google.firebase.m.d dVar) {
        try {
            Class.forName("com.google.firebase.iid.FirebaseInstanceIdReceiver");
            g = gVar2;
            this.f9261b = cVar;
            this.f9262c = firebaseInstanceId;
            this.f9263d = new a(dVar);
            Context contextI = cVar.i();
            this.f9260a = contextI;
            ScheduledExecutorService scheduledExecutorServiceB = h.b();
            this.f9264e = scheduledExecutorServiceB;
            scheduledExecutorServiceB.execute(new Runnable(this, firebaseInstanceId) { // from class: com.google.firebase.messaging.i

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private final FirebaseMessaging f9295f;
                private final FirebaseInstanceId g;

                {
                    this.f9295f = this;
                    this.g = firebaseInstanceId;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.f9295f.f(this.g);
                }
            });
            com.google.android.gms.tasks.j<a0> jVarD = a0.d(cVar, firebaseInstanceId, new com.google.firebase.iid.r(contextI), bVar, bVar2, gVar, contextI, h.e());
            this.f9265f = jVarD;
            jVarD.i(h.f(), new com.google.android.gms.tasks.g(this) { // from class: com.google.firebase.messaging.j

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final FirebaseMessaging f9296a;

                {
                    this.f9296a = this;
                }

                @Override // com.google.android.gms.tasks.g
                public void b(Object obj) {
                    this.f9296a.g((a0) obj);
                }
            });
        } catch (ClassNotFoundException unused) {
            throw new IllegalStateException("FirebaseMessaging and FirebaseInstanceId versions not compatible. Update to latest version of firebase-messaging.");
        }
    }

    public static b.d.a.a.g d() {
        return g;
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(com.google.firebase.c cVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) cVar.g(FirebaseMessaging.class);
        com.google.android.gms.common.internal.p.l(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public boolean e() {
        return this.f9263d.b();
    }

    final /* synthetic */ void f(FirebaseInstanceId firebaseInstanceId) {
        if (this.f9263d.b()) {
            firebaseInstanceId.n();
        }
    }

    final /* synthetic */ void g(a0 a0Var) {
        if (e()) {
            a0Var.o();
        }
    }
}
