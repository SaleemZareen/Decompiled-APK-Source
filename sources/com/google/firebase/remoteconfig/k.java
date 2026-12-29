package com.google.firebase.remoteconfig;

import android.content.Context;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.n;
import com.google.firebase.remoteconfig.internal.o;
import com.google.firebase.remoteconfig.internal.r;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: RemoteConfigComponent.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    private static final com.google.android.gms.common.util.f j = com.google.android.gms.common.util.i.d();
    private static final Random k = new Random();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, e> f9596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f9597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f9598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.c f9599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.installations.g f9600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.abt.b f9601f;
    private final com.google.firebase.analytics.a.a g;
    private final String h;
    private Map<String, String> i;

    k(Context context, com.google.firebase.c cVar, com.google.firebase.installations.g gVar, com.google.firebase.abt.b bVar, com.google.firebase.analytics.a.a aVar) {
        this(context, Executors.newCachedThreadPool(), cVar, gVar, bVar, aVar, true);
    }

    private com.google.firebase.remoteconfig.internal.e c(String str, String str2) {
        return com.google.firebase.remoteconfig.internal.e.f(Executors.newCachedThreadPool(), o.c(this.f9597b, String.format("%s_%s_%s_%s.json", "frc", this.h, str, str2)));
    }

    private m g(com.google.firebase.remoteconfig.internal.e eVar, com.google.firebase.remoteconfig.internal.e eVar2) {
        return new m(this.f9598c, eVar, eVar2);
    }

    static n h(Context context, String str, String str2) {
        return new n(context.getSharedPreferences(String.format("%s_%s_%s_%s", "frc", str, str2, "settings"), 0));
    }

    private static r i(com.google.firebase.c cVar, String str, com.google.firebase.analytics.a.a aVar) {
        if (k(cVar) && str.equals("firebase") && aVar != null) {
            return new r(aVar);
        }
        return null;
    }

    private static boolean j(com.google.firebase.c cVar, String str) {
        return str.equals("firebase") && k(cVar);
    }

    private static boolean k(com.google.firebase.c cVar) {
        return cVar.l().equals("[DEFAULT]");
    }

    synchronized e a(com.google.firebase.c cVar, String str, com.google.firebase.installations.g gVar, com.google.firebase.abt.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.e eVar, com.google.firebase.remoteconfig.internal.e eVar2, com.google.firebase.remoteconfig.internal.e eVar3, com.google.firebase.remoteconfig.internal.k kVar, m mVar, n nVar) {
        if (!this.f9596a.containsKey(str)) {
            e eVar4 = new e(this.f9597b, cVar, gVar, j(cVar, str) ? bVar : null, executor, eVar, eVar2, eVar3, kVar, mVar, nVar);
            eVar4.n();
            this.f9596a.put(str, eVar4);
        }
        return this.f9596a.get(str);
    }

    public synchronized e b(String str) {
        com.google.firebase.remoteconfig.internal.e eVarC;
        com.google.firebase.remoteconfig.internal.e eVarC2;
        com.google.firebase.remoteconfig.internal.e eVarC3;
        n nVarH;
        m mVarG;
        eVarC = c(str, "fetch");
        eVarC2 = c(str, "activate");
        eVarC3 = c(str, "defaults");
        nVarH = h(this.f9597b, this.h, str);
        mVarG = g(eVarC2, eVarC3);
        r rVarI = i(this.f9599d, str, this.g);
        if (rVarI != null) {
            rVarI.getClass();
            mVarG.a(j.b(rVarI));
        }
        return a(this.f9599d, str, this.f9600e, this.f9601f, this.f9598c, eVarC, eVarC2, eVarC3, e(str, eVarC, nVarH), mVarG, nVarH);
    }

    e d() {
        return b("firebase");
    }

    synchronized com.google.firebase.remoteconfig.internal.k e(String str, com.google.firebase.remoteconfig.internal.e eVar, n nVar) {
        return new com.google.firebase.remoteconfig.internal.k(this.f9600e, k(this.f9599d) ? this.g : null, this.f9598c, j, k, eVar, f(this.f9599d.m().b(), str, nVar), nVar, this.i);
    }

    ConfigFetchHttpClient f(String str, String str2, n nVar) {
        return new ConfigFetchHttpClient(this.f9597b, this.f9599d.m().c(), str, str2, nVar.b(), nVar.b());
    }

    protected k(Context context, ExecutorService executorService, com.google.firebase.c cVar, com.google.firebase.installations.g gVar, com.google.firebase.abt.b bVar, com.google.firebase.analytics.a.a aVar, boolean z) {
        this.f9596a = new HashMap();
        this.i = new HashMap();
        this.f9597b = context;
        this.f9598c = executorService;
        this.f9599d = cVar;
        this.f9600e = gVar;
        this.f9601f = bVar;
        this.g = aVar;
        this.h = cVar.m().c();
        if (z) {
            com.google.android.gms.tasks.m.c(executorService, i.a(this));
        }
    }
}
