package com.google.firebase.perf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.installations.g;
import com.google.firebase.perf.internal.GaugeManager;
import com.google.firebase.perf.internal.RemoteConfigManager;
import com.google.firebase.perf.util.d;
import com.google.firebase.remoteconfig.k;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: FirebasePerformance.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f9343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.d.a f9344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f9345c;

    static {
        com.google.firebase.perf.g.a.e();
    }

    c(com.google.firebase.c cVar, com.google.firebase.o.b<k> bVar, g gVar, com.google.firebase.o.b<b.d.a.a.g> bVar2) {
        this(cVar, bVar, gVar, bVar2, RemoteConfigManager.getInstance(), com.google.firebase.perf.d.a.f(), GaugeManager.getInstance());
    }

    private static d a(Context context) {
        Bundle bundle;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e2) {
            Log.d("isEnabled", "No perf enable meta data found " + e2.getMessage());
            bundle = null;
        }
        return bundle != null ? new d(bundle) : new d();
    }

    public static c c() {
        return (c) com.google.firebase.c.j().g(c.class);
    }

    public Map<String, String> b() {
        return new HashMap(this.f9343a);
    }

    c(com.google.firebase.c cVar, com.google.firebase.o.b<k> bVar, g gVar, com.google.firebase.o.b<b.d.a.a.g> bVar2, RemoteConfigManager remoteConfigManager, com.google.firebase.perf.d.a aVar, GaugeManager gaugeManager) {
        this.f9343a = new ConcurrentHashMap();
        if (cVar == null) {
            this.f9344b = aVar;
            this.f9345c = new d(new Bundle());
            return;
        }
        com.google.firebase.perf.h.k.e().l(cVar, gVar, bVar2);
        Context contextI = cVar.i();
        d dVarA = a(contextI);
        this.f9345c = dVarA;
        remoteConfigManager.setFirebaseRemoteConfigProvider(bVar);
        this.f9344b = aVar;
        aVar.O(dVarA);
        aVar.M(contextI);
        gaugeManager.setApplicationContext(contextI);
        aVar.h();
    }
}
