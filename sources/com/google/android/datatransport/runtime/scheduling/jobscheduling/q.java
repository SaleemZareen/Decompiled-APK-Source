package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkInitializer.java */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.x.j.c f4625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f4626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.synchronization.a f4627d;

    q(Executor executor, b.d.a.a.i.x.j.c cVar, s sVar, com.google.android.datatransport.runtime.synchronization.a aVar) {
        this.f4624a = executor;
        this.f4625b = cVar;
        this.f4626c = sVar;
        this.f4627d = aVar;
    }

    static /* synthetic */ Object b(q qVar) {
        Iterator<b.d.a.a.i.m> it = qVar.f4625b.J0().iterator();
        while (it.hasNext()) {
            qVar.f4626c.a(it.next(), 1);
        }
        return null;
    }

    public void a() {
        this.f4624a.execute(o.a(this));
    }
}
