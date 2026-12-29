package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Uploader_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class n implements b.d.a.a.i.u.a.b<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<Context> f4616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.backends.e> f4617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.x.j.c> f4618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d.a.a<s> f4619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.a.a<Executor> f4620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d.a.a<com.google.android.datatransport.runtime.synchronization.a> f4621f;
    private final d.a.a<b.d.a.a.i.y.a> g;

    public n(d.a.a<Context> aVar, d.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, d.a.a<b.d.a.a.i.x.j.c> aVar3, d.a.a<s> aVar4, d.a.a<Executor> aVar5, d.a.a<com.google.android.datatransport.runtime.synchronization.a> aVar6, d.a.a<b.d.a.a.i.y.a> aVar7) {
        this.f4616a = aVar;
        this.f4617b = aVar2;
        this.f4618c = aVar3;
        this.f4619d = aVar4;
        this.f4620e = aVar5;
        this.f4621f = aVar6;
        this.g = aVar7;
    }

    public static n a(d.a.a<Context> aVar, d.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, d.a.a<b.d.a.a.i.x.j.c> aVar3, d.a.a<s> aVar4, d.a.a<Executor> aVar5, d.a.a<com.google.android.datatransport.runtime.synchronization.a> aVar6, d.a.a<b.d.a.a.i.y.a> aVar7) {
        return new n(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static m c(Context context, com.google.android.datatransport.runtime.backends.e eVar, b.d.a.a.i.x.j.c cVar, s sVar, Executor executor, com.google.android.datatransport.runtime.synchronization.a aVar, b.d.a.a.i.y.a aVar2) {
        return new m(context, eVar, cVar, sVar, executor, aVar, aVar2);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public m get() {
        return c(this.f4616a.get(), this.f4617b.get(), this.f4618c.get(), this.f4619d.get(), this.f4620e.get(), this.f4621f.get(), this.g.get());
    }
}
