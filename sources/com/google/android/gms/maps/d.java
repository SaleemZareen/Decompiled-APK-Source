package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.maps.g.n;
import com.google.android.gms.maps.g.o;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f6729a = false;

    public static synchronized int a(Context context) {
        p.l(context, "Context is null");
        if (f6729a) {
            return 0;
        }
        try {
            o oVarA = n.a(context);
            try {
                b.c(oVarA.zze());
                com.google.android.gms.maps.model.b.b(oVarA.zzf());
                f6729a = true;
                return 0;
            } catch (RemoteException e2) {
                throw new RuntimeRemoteException(e2);
            }
        } catch (GooglePlayServicesNotAvailableException e3) {
            return e3.f4753f;
        }
    }
}
