package com.google.firebase.remoteconfig.internal;

import java.util.Date;

/* JADX INFO: compiled from: ConfigFetchHandler.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class i implements com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f9558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Date f9559b;

    private i(k kVar, Date date) {
        this.f9558a = kVar;
        this.f9559b = date;
    }

    public static com.google.android.gms.tasks.c a(k kVar, Date date) {
        return new i(kVar, date);
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(com.google.android.gms.tasks.j jVar) throws Exception {
        k.p(this.f9558a, this.f9559b, jVar);
        return jVar;
    }
}
