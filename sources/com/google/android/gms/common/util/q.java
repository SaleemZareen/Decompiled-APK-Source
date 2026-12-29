package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Method f5115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Method f5116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f5117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f5118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Boolean f5119e;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", Integer.TYPE);
        } catch (Exception unused) {
            method = null;
        }
        f5115a = method;
        if (m.c()) {
            try {
                method2 = WorkSource.class.getMethod("add", Integer.TYPE, String.class);
            } catch (Exception unused2) {
                method2 = null;
            }
        } else {
            method2 = null;
        }
        f5116b = method2;
        try {
            method3 = WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused3) {
            method3 = null;
        }
        f5117c = method3;
        try {
            WorkSource.class.getMethod("get", Integer.TYPE);
        } catch (Exception unused4) {
        }
        if (m.c()) {
            try {
                method4 = WorkSource.class.getMethod("getName", Integer.TYPE);
            } catch (Exception unused5) {
                method4 = null;
            }
        } else {
            method4 = null;
        }
        f5118d = method4;
        if (m.i()) {
            try {
                WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception e2) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e2);
            }
        }
        if (m.i()) {
            try {
                Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", Integer.TYPE, String.class);
            } catch (Exception e3) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e3);
            }
        }
        if (m.i()) {
            try {
                WorkSource.class.getMethod("isEmpty", new Class[0]).setAccessible(true);
            } catch (Exception unused6) {
            }
        }
        f5119e = null;
    }

    public static void a(WorkSource workSource, int i, String str) {
        Method method = f5116b;
        if (method != null) {
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
            try {
                method.invoke(workSource, Integer.valueOf(i), str);
                return;
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                return;
            }
        }
        Method method2 = f5115a;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i));
            } catch (Exception e3) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e3);
            }
        }
    }

    public static WorkSource b(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo applicationInfoC = com.google.android.gms.common.m.c.a(context).c(str, 0);
                if (applicationInfoC == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i = applicationInfoC.uid;
                WorkSource workSource = new WorkSource();
                a(workSource, i, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    public static String c(WorkSource workSource, int i) {
        Method method = f5118d;
        if (method == null) {
            return null;
        }
        try {
            return (String) method.invoke(workSource, Integer.valueOf(i));
        } catch (Exception e2) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            return null;
        }
    }

    public static List<String> d(WorkSource workSource) {
        ArrayList arrayList = new ArrayList();
        int iF = workSource == null ? 0 : f(workSource);
        if (iF != 0) {
            for (int i = 0; i < iF; i++) {
                String strC = c(workSource, i);
                if (!o.b(strC)) {
                    com.google.android.gms.common.internal.p.k(strC);
                    arrayList.add(strC);
                }
            }
        }
        return arrayList;
    }

    public static synchronized boolean e(Context context) {
        Boolean bool = f5119e;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(androidx.core.content.a.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0);
        f5119e = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static int f(WorkSource workSource) {
        Method method = f5117c;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(workSource, new Object[0]);
                com.google.android.gms.common.internal.p.k(objInvoke);
                return ((Integer) objInvoke).intValue();
            } catch (Exception e2) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
            }
        }
        return 0;
    }
}
