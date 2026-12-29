package com.bumptech.glide.load.n;

import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.r.j;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: classes.dex */
public class a<T> implements u<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final T f3456f;

    public a(T t) {
        j.d(t);
        this.f3456f = t;
    }

    @Override // com.bumptech.glide.load.engine.u
    public void d() {
    }

    @Override // com.bumptech.glide.load.engine.u
    public final int e() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.u
    public Class<T> f() {
        return (Class<T>) this.f3456f.getClass();
    }

    @Override // com.bumptech.glide.load.engine.u
    public final T get() {
        return this.f3456f;
    }
}
