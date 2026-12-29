package com.google.firebase.database;

import android.text.TextUtils;
import com.google.firebase.database.s.p;

/* JADX INFO: compiled from: FirebaseDatabase.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.o f8567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.s.h f8568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.firebase.l.a f8569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.firebase.database.s.n f8570d;

    f(com.google.firebase.c cVar, com.google.firebase.database.s.o oVar, com.google.firebase.database.s.h hVar) {
        this.f8567a = oVar;
        this.f8568b = hVar;
    }

    private synchronized void a() {
        if (this.f8570d == null) {
            this.f8567a.a(this.f8569c);
            this.f8570d = p.b(this.f8568b, this.f8567a, this);
        }
    }

    public static f b() {
        com.google.firebase.c cVarJ = com.google.firebase.c.j();
        if (cVarJ != null) {
            return c(cVarJ);
        }
        throw new DatabaseException("You must call FirebaseApp.initialize() first.");
    }

    public static f c(com.google.firebase.c cVar) {
        String strD = cVar.m().d();
        if (strD == null) {
            if (cVar.m().f() == null) {
                throw new DatabaseException("Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration.");
            }
            strD = "https://" + cVar.m().f() + "-default-rtdb.firebaseio.com";
        }
        return d(cVar, strD);
    }

    public static synchronized f d(com.google.firebase.c cVar, String str) {
        g gVar;
        com.google.firebase.database.s.h0.h hVarH;
        if (TextUtils.isEmpty(str)) {
            throw new DatabaseException("Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call.");
        }
        com.google.android.gms.common.internal.p.l(cVar, "Provided FirebaseApp must not be null.");
        gVar = (g) cVar.g(g.class);
        com.google.android.gms.common.internal.p.l(gVar, "Firebase Database component is not present.");
        hVarH = com.google.firebase.database.s.h0.l.h(str);
        if (!hVarH.f8812b.isEmpty()) {
            throw new DatabaseException("Specified Database URL '" + str + "' is invalid. It should point to the root of a Firebase Database but it includes a path: " + hVarH.f8812b.toString());
        }
        return gVar.a(hVarH.f8811a);
    }

    public static String f() {
        return "19.6.0";
    }

    public c e() {
        a();
        return new c(this.f8570d, com.google.firebase.database.s.l.S());
    }
}
