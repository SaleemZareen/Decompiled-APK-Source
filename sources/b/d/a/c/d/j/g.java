package b.d.a.c.d.j;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public interface g extends IInterface {
    int b() throws RemoteException;

    boolean d0(g gVar) throws RemoteException;

    LatLng getPosition() throws RemoteException;
}
