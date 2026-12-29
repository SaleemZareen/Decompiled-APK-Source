package com.android.volley.o;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HttpResponse.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.android.volley.e> f3091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InputStream f3093d;

    public h(int i, List<com.android.volley.e> list) {
        this(i, list, -1, null);
    }

    public final InputStream a() {
        return this.f3093d;
    }

    public final int b() {
        return this.f3092c;
    }

    public final List<com.android.volley.e> c() {
        return Collections.unmodifiableList(this.f3091b);
    }

    public final int d() {
        return this.f3090a;
    }

    public h(int i, List<com.android.volley.e> list, int i2, InputStream inputStream) {
        this.f3090a = i;
        this.f3091b = list;
        this.f3092c = i2;
        this.f3093d = inputStream;
    }
}
