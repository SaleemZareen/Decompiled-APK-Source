package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements b.d.a.a.i.u.a.b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<Context> f4567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f4568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a.a<b.d.a.a.i.y.a> f4569c;

    public j(d.a.a<Context> aVar, d.a.a<b.d.a.a.i.y.a> aVar2, d.a.a<b.d.a.a.i.y.a> aVar3) {
        this.f4567a = aVar;
        this.f4568b = aVar2;
        this.f4569c = aVar3;
    }

    public static j a(d.a.a<Context> aVar, d.a.a<b.d.a.a.i.y.a> aVar2, d.a.a<b.d.a.a.i.y.a> aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static i c(Context context, b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(this.f4567a.get(), this.f4568b.get(), this.f4569c.get());
    }
}
