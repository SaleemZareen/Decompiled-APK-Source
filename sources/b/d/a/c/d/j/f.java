package b.d.a.c.d.j;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a implements d {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // b.d.a.c.d.j.d
    public final com.google.android.gms.dynamic.b q0(float f2) throws RemoteException {
        Parcel parcelD2 = d2();
        parcelD2.writeFloat(f2);
        Parcel parcelY2 = y2(5, parcelD2);
        com.google.android.gms.dynamic.b bVarY2 = com.google.android.gms.dynamic.b.a.y2(parcelY2.readStrongBinder());
        parcelY2.recycle();
        return bVarY2;
    }
}
