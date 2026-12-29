package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public interface j extends IInterface {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
    public static abstract class a extends b.d.a.c.d.f.b implements j {
        public static j y2(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICancelToken");
            return iInterfaceQueryLocalInterface instanceof j ? (j) iInterfaceQueryLocalInterface : new u1(iBinder);
        }
    }

    void cancel() throws RemoteException;
}
