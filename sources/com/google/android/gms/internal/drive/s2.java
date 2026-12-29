package com.google.android.gms.internal.drive;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class s2 extends t implements r2 {
    public static r2 y2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.drive.realtime.internal.IRealtimeService");
        return iInterfaceQueryLocalInterface instanceof r2 ? (r2) iInterfaceQueryLocalInterface : new t2(iBinder);
    }
}
