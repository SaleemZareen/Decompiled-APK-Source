package com.google.firebase.remoteconfig.internal;

import java.util.Date;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class h implements com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.tasks.j f9555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.tasks.j f9556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Date f9557d;

    private h(k kVar, com.google.android.gms.tasks.j jVar, com.google.android.gms.tasks.j jVar2, Date date) {
        this.f9554a = kVar;
        this.f9555b = jVar;
        this.f9556c = jVar2;
        this.f9557d = date;
    }

    public static com.google.android.gms.tasks.c a(k kVar, com.google.android.gms.tasks.j jVar, com.google.android.gms.tasks.j jVar2, Date date) {
        return new h(kVar, jVar, jVar2, date);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(com.google.android.gms.tasks.j jVar) {
        return k.o(this.f9554a, this.f9555b, this.f9556c, this.f9557d, jVar);
    }
}
