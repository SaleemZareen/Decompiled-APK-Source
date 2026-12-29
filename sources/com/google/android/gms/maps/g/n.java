package com.google.android.gms.maps.g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f6736a = "n";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    private static Context f6737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static o f6738c;

    public static o a(Context context) throws GooglePlayServicesNotAvailableException {
        o pVar;
        com.google.android.gms.common.internal.p.k(context);
        o oVar = f6738c;
        if (oVar != null) {
            return oVar;
        }
        int iH = com.google.android.gms.common.e.h(context, 13400000);
        if (iH != 0) {
            throw new GooglePlayServicesNotAvailableException(iH);
        }
        Log.i(f6736a, "Making Creator dynamically");
        IBinder iBinder = (IBinder) c(d(context).getClassLoader(), "com.google.android.gms.maps.internal.CreatorImpl");
        if (iBinder == null) {
            pVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
            pVar = iInterfaceQueryLocalInterface instanceof o ? (o) iInterfaceQueryLocalInterface : new p(iBinder);
        }
        f6738c = pVar;
        try {
            pVar.b1(com.google.android.gms.dynamic.d.A2(d(context).getResources()), com.google.android.gms.common.e.f4976f);
            return f6738c;
        } catch (RemoteException e2) {
            throw new RuntimeRemoteException(e2);
        }
    }

    private static <T> T b(Class<?> cls) {
        try {
            return (T) cls.newInstance();
        } catch (IllegalAccessException unused) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to call the default constructor of ".concat(strValueOf) : new String("Unable to call the default constructor of "));
        } catch (InstantiationException unused2) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new IllegalStateException(strValueOf2.length() != 0 ? "Unable to instantiate the dynamic class ".concat(strValueOf2) : new String("Unable to instantiate the dynamic class "));
        }
    }

    private static <T> T c(ClassLoader classLoader, String str) {
        try {
            com.google.android.gms.common.internal.p.k(classLoader);
            return (T) b(classLoader.loadClass(str));
        } catch (ClassNotFoundException unused) {
            String strValueOf = String.valueOf(str);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to find dynamic class ".concat(strValueOf) : new String("Unable to find dynamic class "));
        }
    }

    private static Context d(Context context) {
        Context context2 = f6737b;
        if (context2 != null) {
            return context2;
        }
        Context contextE = e(context);
        f6737b = contextE;
        return contextE;
    }

    private static Context e(Context context) {
        try {
            return DynamiteModule.e(context, DynamiteModule.f5216b, "com.google.android.gms.maps_dynamite").b();
        } catch (Exception e2) {
            Log.e(f6736a, "Failed to load maps module, use legacy", e2);
            return com.google.android.gms.common.e.e(context);
        }
    }
}
