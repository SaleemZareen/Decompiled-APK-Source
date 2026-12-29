package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.x0;
import com.google.android.gms.common.internal.y0;
import com.google.android.gms.common.util.k;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.errorprone.annotations.CheckReturnValue;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final y f4757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final y f4758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile y0 f4759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f4760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Context f4761e;

    static {
        new s(w.z2("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        new t(w.z2("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        f4757a = new u(w.z2("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        f4758b = new v(w.z2("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        f4760d = new Object();
    }

    static h0 a(String str, w wVar, boolean z, boolean z2) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, wVar, z, z2);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    static h0 b(String str, boolean z, boolean z2, boolean z3) {
        return g(str, z, false, false, true);
    }

    static /* synthetic */ String c(boolean z, String str, w wVar) throws Exception {
        String str2 = true != (!z && f(str, wVar, true, false).f4988a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestB = com.google.android.gms.common.util.a.b("SHA-256");
        com.google.android.gms.common.internal.p.k(messageDigestB);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, k.a(messageDigestB.digest(wVar.A2())), Boolean.valueOf(z), "12451000.false");
    }

    static synchronized void d(Context context) {
        if (f4761e != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f4761e = context.getApplicationContext();
        }
    }

    static boolean e() {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                h();
                return f4759c.a();
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.LoadingException e2) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            return false;
        }
    }

    private static h0 f(final String str, final w wVar, final boolean z, boolean z2) {
        try {
            h();
            com.google.android.gms.common.internal.p.k(f4761e);
            try {
                return f4759c.m0(new zzs(str, wVar, z, z2), com.google.android.gms.dynamic.d.A2(f4761e.getPackageManager())) ? h0.b() : new f0(new Callable() { // from class: com.google.android.gms.common.r
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return a0.c(z, str, wVar);
                    }
                }, null);
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return h0.d("module call", e2);
            }
        } catch (DynamiteModule.LoadingException e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return h0.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, com.google.android.gms.dynamic.b] */
    private static h0 g(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        h0 h0VarD;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            com.google.android.gms.common.internal.p.k(f4761e);
            try {
                h();
                zzo zzoVar = new zzo(str, z, false, com.google.android.gms.dynamic.d.A2(f4761e), false, true);
                try {
                    zzq zzqVarO1 = z4 ? f4759c.O1(zzoVar) : f4759c.E(zzoVar);
                    if (zzqVarO1.W1()) {
                        h0VarD = h0.f(zzqVarO1.X1());
                    } else {
                        String strZza = zzqVarO1.zza();
                        PackageManager.NameNotFoundException nameNotFoundException = zzqVarO1.Y1() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strZza == null) {
                            strZza = "error checking package certificate";
                        }
                        h0VarD = h0.g(zzqVarO1.X1(), zzqVarO1.Y1(), strZza, nameNotFoundException);
                    }
                } catch (RemoteException e2) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                    h0VarD = h0.d("module call", e2);
                }
            } catch (DynamiteModule.LoadingException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
                h0VarD = h0.d("module init: ".concat(String.valueOf(e3.getMessage())), e3);
            }
            return h0VarD;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    private static void h() throws DynamiteModule.LoadingException {
        if (f4759c != null) {
            return;
        }
        com.google.android.gms.common.internal.p.k(f4761e);
        synchronized (f4760d) {
            if (f4759c == null) {
                f4759c = x0.y2(DynamiteModule.e(f4761e, DynamiteModule.f5218d, "com.google.android.gms.googlecertificates").d("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
    }
}
