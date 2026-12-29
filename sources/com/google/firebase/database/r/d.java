package com.google.firebase.database.r;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: ConnectionContext.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f8642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f8643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.database.t.d f8644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f8647f;
    private final String g;
    private final String h;

    public d(com.google.firebase.database.t.d dVar, c cVar, ScheduledExecutorService scheduledExecutorService, boolean z, String str, String str2, String str3, String str4) {
        this.f8644c = dVar;
        this.f8643b = cVar;
        this.f8642a = scheduledExecutorService;
        this.f8645d = z;
        this.f8646e = str;
        this.f8647f = str2;
        this.g = str3;
        this.h = str4;
    }

    public String a() {
        return this.g;
    }

    public c b() {
        return this.f8643b;
    }

    public String c() {
        return this.f8646e;
    }

    public ScheduledExecutorService d() {
        return this.f8642a;
    }

    public com.google.firebase.database.t.d e() {
        return this.f8644c;
    }

    public String f() {
        return this.h;
    }

    public String g() {
        return this.f8647f;
    }

    public boolean h() {
        return this.f8645d;
    }
}
