package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import com.google.firebase.abt.AbtException;
import com.google.firebase.remoteconfig.internal.m;
import com.google.firebase.remoteconfig.internal.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FirebaseRemoteConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.abt.b f9515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f9516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.e f9517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.e f9518d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.e f9519e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.k f9520f;
    private final m g;
    private final n h;
    private final com.google.firebase.installations.g i;

    e(Context context, com.google.firebase.c cVar, com.google.firebase.installations.g gVar, com.google.firebase.abt.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.e eVar, com.google.firebase.remoteconfig.internal.e eVar2, com.google.firebase.remoteconfig.internal.e eVar3, com.google.firebase.remoteconfig.internal.k kVar, m mVar, n nVar) {
        this.i = gVar;
        this.f9515a = bVar;
        this.f9516b = executor;
        this.f9517c = eVar;
        this.f9518d = eVar2;
        this.f9519e = eVar3;
        this.f9520f = kVar;
        this.g = mVar;
        this.h = nVar;
    }

    public static e g() {
        return h(com.google.firebase.c.j());
    }

    public static e h(com.google.firebase.c cVar) {
        return ((k) cVar.g(k.class)).d();
    }

    private static boolean i(com.google.firebase.remoteconfig.internal.f fVar, com.google.firebase.remoteconfig.internal.f fVar2) {
        return fVar2 == null || !fVar.e().equals(fVar2.e());
    }

    static /* synthetic */ com.google.android.gms.tasks.j j(e eVar, com.google.android.gms.tasks.j jVar, com.google.android.gms.tasks.j jVar2, com.google.android.gms.tasks.j jVar3) throws Exception {
        if (!jVar.s() || jVar.o() == null) {
            return com.google.android.gms.tasks.m.f(Boolean.FALSE);
        }
        com.google.firebase.remoteconfig.internal.f fVar = (com.google.firebase.remoteconfig.internal.f) jVar.o();
        return (!jVar2.s() || i(fVar, (com.google.firebase.remoteconfig.internal.f) jVar2.o())) ? eVar.f9518d.i(fVar).k(eVar.f9516b, a.a(eVar)) : com.google.android.gms.tasks.m.f(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m(com.google.android.gms.tasks.j<com.google.firebase.remoteconfig.internal.f> jVar) {
        if (!jVar.s()) {
            return false;
        }
        this.f9517c.b();
        if (jVar.o() != null) {
            p(jVar.o().c());
            return true;
        }
        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
        return true;
    }

    static List<Map<String, String>> o(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    public com.google.android.gms.tasks.j<Boolean> b() {
        com.google.android.gms.tasks.j<com.google.firebase.remoteconfig.internal.f> jVarC = this.f9517c.c();
        com.google.android.gms.tasks.j<com.google.firebase.remoteconfig.internal.f> jVarC2 = this.f9518d.c();
        return com.google.android.gms.tasks.m.j(jVarC, jVarC2).m(this.f9516b, c.a(this, jVarC, jVarC2));
    }

    public com.google.android.gms.tasks.j<Void> c() {
        return this.f9520f.d().t(d.a());
    }

    public com.google.android.gms.tasks.j<Boolean> d() {
        return c().u(this.f9516b, b.a(this));
    }

    public Map<String, h> e() {
        return this.g.c();
    }

    public f f() {
        return this.h.c();
    }

    void n() {
        this.f9518d.c();
        this.f9519e.c();
        this.f9517c.c();
    }

    void p(JSONArray jSONArray) {
        if (this.f9515a == null) {
            return;
        }
        try {
            this.f9515a.k(o(jSONArray));
        } catch (AbtException e2) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e2);
        } catch (JSONException e3) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e3);
        }
    }
}
