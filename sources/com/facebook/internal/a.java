package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.facebook.FacebookException;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: AttributionIdentifiers.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3765f = "com.facebook.internal.a";
    private static a g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3770e;

    /* JADX INFO: compiled from: AttributionIdentifiers.java */
    private static final class b implements IInterface {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IBinder f3771f;

        b(IBinder iBinder) {
            this.f3771f = iBinder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f3771f;
        }

        public String d2() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f3771f.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        public boolean y2() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f3771f.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* JADX INFO: compiled from: AttributionIdentifiers.java */
    private static final class c implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicBoolean f3772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BlockingQueue<IBinder> f3773b;

        private c() {
            this.f3772a = new AtomicBoolean(false);
            this.f3773b = new LinkedBlockingDeque();
        }

        public IBinder a() throws InterruptedException {
            if (this.f3772a.compareAndSet(true, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            return this.f3773b.take();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.f3773b.put(iBinder);
                } catch (InterruptedException unused) {
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    private static a a(a aVar) {
        aVar.f3770e = System.currentTimeMillis();
        g = aVar;
        return aVar;
    }

    private static a c(Context context) {
        a aVarD = d(context);
        if (aVarD != null) {
            return aVarD;
        }
        a aVarE = e(context);
        return aVarE == null ? new a() : aVarE;
    }

    private static a d(Context context) {
        Method methodA;
        Object objH;
        try {
            if (!j(context) || (methodA = x.A("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objH = x.H(null, methodA, context)) == null) {
                return null;
            }
            Method methodZ = x.z(objH.getClass(), "getId", new Class[0]);
            Method methodZ2 = x.z(objH.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
            if (methodZ != null && methodZ2 != null) {
                a aVar = new a();
                aVar.f3767b = (String) x.H(objH, methodZ, new Object[0]);
                aVar.f3769d = ((Boolean) x.H(objH, methodZ2, new Object[0])).booleanValue();
                return aVar;
            }
            return null;
        } catch (Exception e2) {
            x.S("android_id", e2);
            return null;
        }
    }

    private static a e(Context context) {
        c cVar = new c();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (context.bindService(intent, cVar, 1)) {
            try {
                b bVar = new b(cVar.a());
                a aVar = new a();
                aVar.f3767b = bVar.d2();
                aVar.f3769d = bVar.y2();
                return aVar;
            } catch (Exception e2) {
                x.S("android_id", e2);
                return null;
            } finally {
                context.unbindService(cVar);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006d A[Catch: all -> 0x00d8, Exception -> 0x00da, TryCatch #4 {Exception -> 0x00da, all -> 0x00d8, blocks: (B:3:0x000b, B:5:0x0015, B:7:0x0019, B:10:0x002a, B:12:0x0045, B:14:0x004d, B:21:0x0067, B:23:0x006d, B:25:0x0071, B:27:0x0075, B:17:0x0057, B:19:0x005f, B:50:0x00d0, B:51:0x00d7), top: B:70:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[Catch: all -> 0x00d8, Exception -> 0x00da, TryCatch #4 {Exception -> 0x00da, all -> 0x00d8, blocks: (B:3:0x000b, B:5:0x0015, B:7:0x0019, B:10:0x002a, B:12:0x0045, B:14:0x004d, B:21:0x0067, B:23:0x006d, B:25:0x0071, B:27:0x0075, B:17:0x0057, B:19:0x005f, B:50:0x00d0, B:51:0x00d7), top: B:70:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0075 A[Catch: all -> 0x00d8, Exception -> 0x00da, TRY_LEAVE, TryCatch #4 {Exception -> 0x00da, all -> 0x00d8, blocks: (B:3:0x000b, B:5:0x0015, B:7:0x0019, B:10:0x002a, B:12:0x0045, B:14:0x004d, B:21:0x0067, B:23:0x006d, B:25:0x0071, B:27:0x0075, B:17:0x0057, B:19:0x005f, B:50:0x00d0, B:51:0x00d7), top: B:70:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    /* JADX WARN: Code duplicated, block: B:32:0x0089 A[Catch: all -> 0x00c7, Exception -> 0x00cb, TryCatch #5 {Exception -> 0x00cb, all -> 0x00c7, blocks: (B:29:0x0082, B:32:0x0089, B:35:0x009f, B:37:0x00a5, B:42:0x00be), top: B:69:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:63:0x0100  */
    /* JADX WARN: Code duplicated, block: B:69:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static a h(Context context) {
        Cursor cursor;
        Uri uri;
        Uri uri2;
        String strI;
        Cursor cursorQuery;
        int columnIndex;
        int columnIndex2;
        a aVarC = c(context);
        Cursor cursor2 = null;
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
            }
            if (g != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                a aVar = g;
                if (jCurrentTimeMillis - aVar.f3770e < 3600000) {
                    return aVar;
                }
            }
            String[] strArr = {"aid", "androidid", "limit_tracking"};
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
            ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
            if (providerInfoResolveContentProvider == null || !h.b(context, providerInfoResolveContentProvider.packageName)) {
                if (providerInfoResolveContentProvider2 == null || !h.b(context, providerInfoResolveContentProvider2.packageName)) {
                    uri = null;
                } else {
                    uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                }
                strI = i(context);
                if (strI != null) {
                    aVarC.f3768c = strI;
                }
                if (uri == null) {
                    a(aVarC);
                    return aVarC;
                }
                cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.moveToFirst()) {
                            int columnIndex3 = cursorQuery.getColumnIndex("aid");
                            columnIndex = cursorQuery.getColumnIndex("androidid");
                            columnIndex2 = cursorQuery.getColumnIndex("limit_tracking");
                            aVarC.f3766a = cursorQuery.getString(columnIndex3);
                            if (columnIndex > 0 && columnIndex2 > 0 && aVarC.b() == null) {
                                aVarC.f3767b = cursorQuery.getString(columnIndex);
                                aVarC.f3769d = Boolean.parseBoolean(cursorQuery.getString(columnIndex2));
                            }
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            a(aVarC);
                            return aVarC;
                        }
                    } catch (Exception e2) {
                        cursor = cursorQuery;
                        e = e2;
                        try {
                            x.T(f3765f, "Caught unexpected exception in getAttributionId(): " + e.toString());
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        cursor2 = cursorQuery;
                        th = th2;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        throw th;
                    }
                }
                a(aVarC);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return aVarC;
            }
            uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
            uri = uri2;
            strI = i(context);
            if (strI != null) {
                aVarC.f3768c = strI;
            }
            if (uri == null) {
                a(aVarC);
                return aVarC;
            }
            cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
            if (cursorQuery != null) {
                if (!cursorQuery.moveToFirst()) {
                    int columnIndex4 = cursorQuery.getColumnIndex("aid");
                    columnIndex = cursorQuery.getColumnIndex("androidid");
                    columnIndex2 = cursorQuery.getColumnIndex("limit_tracking");
                    aVarC.f3766a = cursorQuery.getString(columnIndex4);
                    if (columnIndex > 0) {
                        aVarC.f3767b = cursorQuery.getString(columnIndex);
                        aVarC.f3769d = Boolean.parseBoolean(cursorQuery.getString(columnIndex2));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    a(aVarC);
                    return aVarC;
                }
            }
            a(aVarC);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return aVarC;
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static String i(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            return packageManager.getInstallerPackageName(context.getPackageName());
        }
        return null;
    }

    private static boolean j(Context context) {
        Method methodA = x.A("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodA == null) {
            return false;
        }
        Object objH = x.H(null, methodA, context);
        return (objH instanceof Integer) && ((Integer) objH).intValue() == 0;
    }

    public static boolean l(Context context) {
        a aVarH = h(context);
        return aVarH != null && aVarH.k();
    }

    public String b() {
        if (com.facebook.h.u() && com.facebook.h.d()) {
            return this.f3767b;
        }
        return null;
    }

    public String f() {
        return this.f3768c;
    }

    public String g() {
        return this.f3766a;
    }

    public boolean k() {
        return this.f3769d;
    }
}
