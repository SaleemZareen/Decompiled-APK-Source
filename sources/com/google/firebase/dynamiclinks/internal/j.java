package com.google.firebase.dynamiclinks.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.t;

/* JADX INFO: loaded from: classes.dex */
final class j extends t<d, com.google.firebase.j.c> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a f9060e;

    j(com.google.firebase.analytics.a.a aVar, String str) {
        this.f9059d = str;
        this.f9060e = aVar;
    }

    @Override // com.google.android.gms.common.api.internal.t
    protected final /* synthetic */ void b(com.google.android.gms.common.api.a.b bVar, com.google.android.gms.tasks.k<com.google.firebase.j.c> kVar) throws RemoteException {
        d dVar = (d) bVar;
        try {
            ((k) dVar.J()).e0(new h(this.f9060e, kVar), this.f9059d);
        } catch (RemoteException unused) {
        }
    }
}
