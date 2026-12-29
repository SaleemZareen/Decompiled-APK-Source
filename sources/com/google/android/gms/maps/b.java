package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.google.android.gms.maps.g.a f6727a;

    public static a a(LatLng latLng) {
        try {
            return new a(d().M0(latLng));
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public static a b(LatLng latLng, float f2) {
        try {
            return new a(d().y1(latLng, f2));
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public static void c(com.google.android.gms.maps.g.a aVar) {
        p.k(aVar);
        f6727a = aVar;
    }

    private static com.google.android.gms.maps.g.a d() {
        com.google.android.gms.maps.g.a aVar = f6727a;
        p.l(aVar, "CameraUpdateFactory is not initialized");
        return aVar;
    }
}
