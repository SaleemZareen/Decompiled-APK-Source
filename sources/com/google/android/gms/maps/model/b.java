package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.p;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b.d.a.c.d.j.d f6752a;

    public static a a(float f2) {
        try {
            return new a(c().q0(f2));
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public static void b(b.d.a.c.d.j.d dVar) {
        if (f6752a != null) {
            return;
        }
        p.k(dVar);
        f6752a = dVar;
    }

    private static b.d.a.c.d.j.d c() {
        b.d.a.c.d.j.d dVar = f6752a;
        p.l(dVar, "IBitmapDescriptorFactory is not initialized");
        return dVar;
    }
}
