package b.d.a.c.d.j;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a implements g {
    i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // b.d.a.c.d.j.g
    public final int b() throws RemoteException {
        Parcel parcelY2 = y2(17, d2());
        int i = parcelY2.readInt();
        parcelY2.recycle();
        return i;
    }

    @Override // b.d.a.c.d.j.g
    public final boolean d0(g gVar) throws RemoteException {
        Parcel parcelD2 = d2();
        c.b(parcelD2, gVar);
        Parcel parcelY2 = y2(16, parcelD2);
        boolean zD = c.d(parcelY2);
        parcelY2.recycle();
        return zD;
    }

    @Override // b.d.a.c.d.j.g
    public final LatLng getPosition() throws RemoteException {
        Parcel parcelY2 = y2(4, d2());
        LatLng latLng = (LatLng) c.a(parcelY2, LatLng.CREATOR);
        parcelY2.recycle();
        return latLng;
    }
}
