package com.google.android.gms.maps;

import android.os.RemoteException;
import b.d.a.c.d.j.g;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.maps.g.b f6728a;

    public interface a {
        void x(LatLng latLng);
    }

    public interface b {
        void a(com.google.android.gms.maps.model.c cVar);

        void b(com.google.android.gms.maps.model.c cVar);

        void c(com.google.android.gms.maps.model.c cVar);
    }

    public c(com.google.android.gms.maps.g.b bVar) {
        p.k(bVar);
        this.f6728a = bVar;
    }

    public final com.google.android.gms.maps.model.c a(MarkerOptions markerOptions) {
        try {
            g gVarB2 = this.f6728a.b2(markerOptions);
            if (gVarB2 != null) {
                return new com.google.android.gms.maps.model.c(gVarB2);
            }
            return null;
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void b(com.google.android.gms.maps.a aVar) {
        try {
            this.f6728a.T0(aVar.a());
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void c() {
        try {
            this.f6728a.clear();
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void d(a aVar) {
        try {
            if (aVar == null) {
                this.f6728a.P1(null);
            } else {
                this.f6728a.P1(new l(this, aVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    public final void e(b bVar) {
        try {
            if (bVar == null) {
                this.f6728a.m2(null);
            } else {
                this.f6728a.m2(new k(this, bVar));
            }
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }
}
