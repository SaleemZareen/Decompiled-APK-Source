package com.google.firebase.database.s.f0;

import com.google.firebase.database.s.h0.l;
import com.google.firebase.database.s.i0.h;

/* JADX INFO: compiled from: OperationSource.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f8760d = new e(a.User, null, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f8761e = new e(a.Server, null, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f8762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f8763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8764c;

    /* JADX INFO: compiled from: OperationSource.java */
    private enum a {
        User,
        Server
    }

    public e(a aVar, h hVar, boolean z) {
        this.f8762a = aVar;
        this.f8763b = hVar;
        this.f8764c = z;
        l.f(!z || c());
    }

    public static e a(h hVar) {
        return new e(a.Server, hVar, true);
    }

    public h b() {
        return this.f8763b;
    }

    public boolean c() {
        return this.f8762a == a.Server;
    }

    public boolean d() {
        return this.f8762a == a.User;
    }

    public boolean e() {
        return this.f8764c;
    }

    public String toString() {
        return "OperationSource{source=" + this.f8762a + ", queryParams=" + this.f8763b + ", tagged=" + this.f8764c + '}';
    }
}
