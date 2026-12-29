package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class k3 extends j5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char f6930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i3 f6933f;
    private final i3 g;
    private final i3 h;
    private final i3 i;
    private final i3 j;
    private final i3 k;
    private final i3 l;
    private final i3 m;
    private final i3 n;

    k3(o4 o4Var) {
        super(o4Var);
        this.f6930c = (char) 0;
        this.f6931d = -1L;
        this.f6933f = new i3(this, 6, false, false);
        this.g = new i3(this, 6, true, false);
        this.h = new i3(this, 6, false, true);
        this.i = new i3(this, 5, false, false);
        this.j = new i3(this, 5, true, false);
        this.k = new i3(this, 5, false, true);
        this.l = new i3(this, 4, false, false);
        this.m = new i3(this, 3, false, false);
        this.n = new i3(this, 2, false, false);
    }

    static String A(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = BuildConfig.FLAVOR;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        String strB = B(z, obj);
        String strB2 = B(z, obj2);
        String strB3 = B(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb.append(str2);
            sb.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb.append(str3);
            sb.append(strB3);
        }
        return sb.toString();
    }

    static String B(boolean z, Object obj) {
        String className;
        String str = BuildConfig.FLAVOR;
        if (obj == null) {
            return BuildConfig.FLAVOR;
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return String.valueOf(obj);
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return String.valueOf(obj);
            }
            if (String.valueOf(obj).charAt(0) == '-') {
                str = "-";
            }
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(str.length() + 43 + str.length());
            sb.append(str);
            sb.append(jRound);
            sb.append("...");
            sb.append(str);
            sb.append(jRound2);
            return sb.toString();
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof j3) {
                return ((j3) obj).f6914a;
            }
            return z ? "-" : String.valueOf(obj);
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strG = G(o4.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && G(className).equals(strG)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
        }
        return sb2.toString();
    }

    static /* synthetic */ long F(k3 k3Var, long j) {
        k3Var.f6931d = 39000L;
        return 39000L;
    }

    private static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return BuildConfig.FLAVOR;
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    protected static Object x(String str) {
        if (str == null) {
            return null;
        }
        return new j3(str);
    }

    @Override // com.google.android.gms.measurement.internal.j5
    protected final boolean i() {
        return false;
    }

    public final i3 o() {
        return this.f6933f;
    }

    public final i3 p() {
        return this.g;
    }

    public final i3 q() {
        return this.h;
    }

    public final i3 r() {
        return this.i;
    }

    public final i3 s() {
        return this.j;
    }

    public final i3 t() {
        return this.k;
    }

    public final i3 u() {
        return this.l;
    }

    public final i3 v() {
        return this.m;
    }

    public final i3 w() {
        return this.n;
    }

    protected final void y(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(z(), i)) {
            Log.println(i, z(), A(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        com.google.android.gms.common.internal.p.k(str);
        l4 l4VarE = this.f6902a.E();
        if (l4VarE == null) {
            Log.println(6, z(), "Scheduler not set. Not logging error/warn");
        } else if (l4VarE.k()) {
            l4VarE.r(new h3(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
        } else {
            Log.println(6, z(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    protected final String z() {
        String str;
        synchronized (this) {
            if (this.f6932e == null) {
                if (this.f6902a.N() != null) {
                    this.f6932e = this.f6902a.N();
                } else {
                    this.f6932e = this.f6902a.z().l();
                }
            }
            com.google.android.gms.common.internal.p.k(this.f6932e);
            str = this.f6932e;
        }
        return str;
    }
}
