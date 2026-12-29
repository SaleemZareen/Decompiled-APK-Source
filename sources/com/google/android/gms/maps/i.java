package com.google.android.gms.maps;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class i extends com.google.android.gms.maps.g.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final /* synthetic */ e f6739f;

    i(MapView.a aVar, e eVar) {
        this.f6739f = eVar;
    }

    @Override // com.google.android.gms.maps.g.h
    public final void X0(com.google.android.gms.maps.g.b bVar) throws RemoteException {
        this.f6739f.a(new c(bVar));
    }
}
