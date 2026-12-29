package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: MetadataBackendRegistry_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements b.d.a.a.i.u.a.b<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a.a<Context> f4575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d.a.a<i> f4576b;

    public l(d.a.a<Context> aVar, d.a.a<i> aVar2) {
        this.f4575a = aVar;
        this.f4576b = aVar2;
    }

    public static l a(d.a.a<Context> aVar, d.a.a<i> aVar2) {
        return new l(aVar, aVar2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c(this.f4575a.get(), this.f4576b.get());
    }
}
