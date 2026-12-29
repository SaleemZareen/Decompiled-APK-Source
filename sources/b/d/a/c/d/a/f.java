package b.d.a.c.d.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends a implements d {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // b.d.a.c.d.a.d
    public final String c() throws RemoteException {
        Parcel parcelY2 = y2(1, d2());
        String string = parcelY2.readString();
        parcelY2.recycle();
        return string;
    }

    @Override // b.d.a.c.d.a.d
    public final boolean u(boolean z) throws RemoteException {
        Parcel parcelD2 = d2();
        c.a(parcelD2, true);
        Parcel parcelY2 = y2(2, parcelD2);
        boolean zB = c.b(parcelY2);
        parcelY2.recycle();
        return zB;
    }
}
