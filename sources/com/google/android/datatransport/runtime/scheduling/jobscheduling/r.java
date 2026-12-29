package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: WorkInitializer_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class r implements b.d.a.a.i.u.a.b<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<Executor> f4628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.x.j.c> f4629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<s> f4630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.synchronization.a> f4631d;

    public r(d.a.a<Executor> aVar, d.a.a<b.d.a.a.i.x.j.c> aVar2, d.a.a<s> aVar3, d.a.a<com.google.android.datatransport.runtime.synchronization.a> aVar4) {
        this.f4628a = aVar;
        this.f4629b = aVar2;
        this.f4630c = aVar3;
        this.f4631d = aVar4;
    }

    public static r a(d.a.a<Executor> aVar, d.a.a<b.d.a.a.i.x.j.c> aVar2, d.a.a<s> aVar3, d.a.a<com.google.android.datatransport.runtime.synchronization.a> aVar4) {
        return new r(aVar, aVar2, aVar3, aVar4);
    }

    public static q c(Executor executor, b.d.a.a.i.x.j.c cVar, s sVar, com.google.android.datatransport.runtime.synchronization.a aVar) {
        return new q(executor, cVar, sVar, aVar);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c(this.f4628a.get(), this.f4629b.get(), this.f4630c.get(), this.f4631d.get());
    }
}
