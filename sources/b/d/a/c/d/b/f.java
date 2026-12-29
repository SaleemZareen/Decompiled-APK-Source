package b.d.a.c.d.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends a implements IInterface {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    public final void z2(h hVar) throws RemoteException {
        Parcel parcelD2 = d2();
        e.b(parcelD2, hVar);
        y2(1, parcelD2);
    }
}
