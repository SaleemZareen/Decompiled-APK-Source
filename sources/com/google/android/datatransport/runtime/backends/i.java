package com.google.android.datatransport.runtime.backends;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory.java */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4566c;

    i(Context context, b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2) {
        this.f4564a = context;
        this.f4565b = aVar;
        this.f4566c = aVar2;
    }

    h a(String str) {
        return h.a(this.f4564a, this.f4565b, this.f4566c, str);
    }
}
