package com.google.firebase.database.s.f0;

import com.google.firebase.database.s.l;

/* JADX INFO: compiled from: Operation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f8756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final e f8757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final l f8758c;

    /* JADX INFO: compiled from: Operation.java */
    public enum a {
        Overwrite,
        Merge,
        AckUserWrite,
        ListenComplete
    }

    protected d(a aVar, e eVar, l lVar) {
        this.f8756a = aVar;
        this.f8757b = eVar;
        this.f8758c = lVar;
    }

    public l a() {
        return this.f8758c;
    }

    public e b() {
        return this.f8757b;
    }

    public a c() {
        return this.f8756a;
    }

    public abstract d d(com.google.firebase.database.u.b bVar);
}
