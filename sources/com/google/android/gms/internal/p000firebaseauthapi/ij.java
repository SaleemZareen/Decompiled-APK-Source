package com.google.android.gms.internal.p000firebaseauthapi;

import a.e.a;
import com.google.firebase.c;
import java.lang.ref.WeakReference;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ij {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, gj> f5914a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, WeakReference<hj>> f5915b = new a();

    public static boolean a(c cVar) {
        return f5914a.containsKey(cVar.m().b());
    }

    public static void b(String str, hj hjVar) {
        Map<String, WeakReference<hj>> map = f5915b;
        synchronized (map) {
            map.put(str, new WeakReference<>(hjVar));
        }
    }

    public static String c(String str) {
        gj gjVar;
        String strConcat;
        Map<String, gj> map = f5914a;
        synchronized (map) {
            gjVar = map.get(str);
        }
        if (gjVar != null) {
            String strValueOf = String.valueOf(g(gjVar.a(), gjVar.b(), gjVar.a().contains(":")));
            strConcat = strValueOf.length() != 0 ? BuildConfig.FLAVOR.concat(strValueOf) : new String(BuildConfig.FLAVOR);
        } else {
            strConcat = "https://";
        }
        return String.valueOf(strConcat).concat("securetoken.googleapis.com/v1");
    }

    public static String d(String str) {
        gj gjVar;
        String strConcat;
        Map<String, gj> map = f5914a;
        synchronized (map) {
            gjVar = map.get(str);
        }
        if (gjVar != null) {
            String strValueOf = String.valueOf(g(gjVar.a(), gjVar.b(), gjVar.a().contains(":")));
            strConcat = strValueOf.length() != 0 ? BuildConfig.FLAVOR.concat(strValueOf) : new String(BuildConfig.FLAVOR);
        } else {
            strConcat = "https://";
        }
        return String.valueOf(strConcat).concat("www.googleapis.com/identitytoolkit/v3/relyingparty");
    }

    public static String e(String str) {
        gj gjVar;
        String strConcat;
        Map<String, gj> map = f5914a;
        synchronized (map) {
            gjVar = map.get(str);
        }
        if (gjVar != null) {
            String strValueOf = String.valueOf(g(gjVar.a(), gjVar.b(), gjVar.a().contains(":")));
            strConcat = strValueOf.length() != 0 ? BuildConfig.FLAVOR.concat(strValueOf) : new String(BuildConfig.FLAVOR);
        } else {
            strConcat = "https://";
        }
        return String.valueOf(strConcat).concat("identitytoolkit.googleapis.com/v2/accounts");
    }

    public static String f(String str) {
        gj gjVar;
        Map<String, gj> map = f5914a;
        synchronized (map) {
            gjVar = map.get(str);
        }
        if (gjVar != null) {
            return String.valueOf(g(gjVar.a(), gjVar.b(), gjVar.a().contains(":"))).concat("emulator/auth/handler");
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    private static String g(String str, int i, boolean z) {
        if (z) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("http://[");
            sb.append(str);
            sb.append("]:");
            sb.append(i);
            sb.append("/");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 20);
        sb2.append("http://");
        sb2.append(str);
        sb2.append(":");
        sb2.append(i);
        sb2.append("/");
        return sb2.toString();
    }
}
