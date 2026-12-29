package com.google.firebase.crashlytics.d.g;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: classes.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f8135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.k.g f8136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.l.c f8137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.crashlytics.d.h.b f8138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f0 f8139e;

    d0(n nVar, com.google.firebase.crashlytics.d.k.g gVar, com.google.firebase.crashlytics.d.l.c cVar, com.google.firebase.crashlytics.d.h.b bVar, f0 f0Var) {
        this.f8135a = nVar;
        this.f8136b = gVar;
        this.f8137c = cVar;
        this.f8138d = bVar;
        this.f8139e = f0Var;
    }

    public static d0 b(Context context, v vVar, com.google.firebase.crashlytics.d.k.h hVar, a aVar, com.google.firebase.crashlytics.d.h.b bVar, f0 f0Var, com.google.firebase.crashlytics.d.n.d dVar, com.google.firebase.crashlytics.d.m.e eVar) {
        return new d0(new n(context, vVar, aVar, dVar), new com.google.firebase.crashlytics.d.k.g(new File(hVar.a()), eVar), com.google.firebase.crashlytics.d.l.c.a(context), bVar, f0Var);
    }

    private static List<com.google.firebase.crashlytics.d.i.v.b> e(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            com.google.firebase.crashlytics.d.i.v.b.a aVarA = com.google.firebase.crashlytics.d.i.v.b.a();
            aVarA.b(entry.getKey());
            aVarA.c(entry.getValue());
            arrayList.add(aVarA.a());
        }
        Collections.sort(arrayList, c0.a());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(com.google.android.gms.tasks.j<o> jVar) {
        if (!jVar.s()) {
            com.google.firebase.crashlytics.d.b.f().c("Crashlytics report could not be enqueued to DataTransport", jVar.n());
            return false;
        }
        o oVarO = jVar.o();
        com.google.firebase.crashlytics.d.b.f().b("Crashlytics report successfully enqueued to DataTransport: " + oVarO.c());
        this.f8136b.h(oVarO.c());
        return true;
    }

    private void k(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        boolean zEquals = str2.equals("crash");
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d abstractC0243dB = this.f8135a.b(th, thread, str2, j, 4, 8, z);
        com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b bVarG = abstractC0243dB.g();
        String strC = this.f8138d.c();
        if (strC != null) {
            com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.AbstractC0254d.a aVarA = com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.AbstractC0254d.a();
            aVarA.b(strC);
            bVarG.d(aVarA.a());
        } else {
            com.google.firebase.crashlytics.d.b.f().b("No log data to include with this event.");
        }
        List<com.google.firebase.crashlytics.d.i.v.b> listE = e(this.f8139e.a());
        if (!listE.isEmpty()) {
            com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.AbstractC0244a abstractC0244aF = abstractC0243dB.b().f();
            abstractC0244aF.c(com.google.firebase.crashlytics.d.i.w.b(listE));
            bVarG.b(abstractC0244aF.a());
        }
        this.f8136b.C(bVarG.a(), str, zEquals);
    }

    public void c(String str, List<z> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<z> it = list.iterator();
        while (it.hasNext()) {
            com.google.firebase.crashlytics.d.i.v.c.b bVarC = it.next().c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        com.google.firebase.crashlytics.d.k.g gVar = this.f8136b;
        com.google.firebase.crashlytics.d.i.v.c.a aVarA = com.google.firebase.crashlytics.d.i.v.c.a();
        aVarA.b(com.google.firebase.crashlytics.d.i.w.b(arrayList));
        gVar.j(str, aVarA.a());
    }

    public void d(long j, String str) {
        this.f8136b.i(str, j);
    }

    public boolean f() {
        return this.f8136b.r();
    }

    public List<String> h() {
        return this.f8136b.y();
    }

    public void i(String str, long j) {
        this.f8136b.D(this.f8135a.c(str, j));
    }

    public void l(Throwable th, Thread thread, String str, long j) {
        com.google.firebase.crashlytics.d.b.f().b("Persisting fatal event for session " + str);
        k(th, thread, str, "crash", j, true);
    }

    public void m() {
        this.f8136b.g();
    }

    public com.google.android.gms.tasks.j<Void> n(Executor executor) {
        List<o> listZ = this.f8136b.z();
        ArrayList arrayList = new ArrayList();
        Iterator<o> it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f8137c.e(it.next()).k(executor, b0.a(this)));
        }
        return com.google.android.gms.tasks.m.g(arrayList);
    }
}
