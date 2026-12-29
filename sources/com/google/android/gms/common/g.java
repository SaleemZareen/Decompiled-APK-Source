package com.google.android.gms.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.google.errorprone.annotations.CheckReturnValue;
import com.google.errorprone.annotations.RestrictedInheritance;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
@RestrictedInheritance(allowedOnPath = ".*java.*/com/google/android/gms/common/testing/.*", explanation = "Sub classing of GMS Core's APIs are restricted to testing fakes.", link = "go/gmscore-restrictedinheritance")
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static g f4983c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f4985b;

    public g(Context context) {
        this.f4984a = context.getApplicationContext();
    }

    public static g a(Context context) {
        com.google.android.gms.common.internal.p.k(context);
        synchronized (g.class) {
            if (f4983c == null) {
                a0.d(context);
                f4983c = new g(context);
            }
        }
        return f4983c;
    }

    static final w d(PackageInfo packageInfo, w... wVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null) {
            return null;
        }
        if (signatureArr.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        x xVar = new x(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < wVarArr.length; i++) {
            if (wVarArr[i].equals(xVar)) {
                return wVarArr[i];
            }
        }
        return null;
    }

    public static final boolean e(PackageInfo packageInfo, boolean z) {
        if (z && packageInfo != null && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z ? d(packageInfo, z.f5125a) : d(packageInfo, z.f5125a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private final h0 f(String str, boolean z, boolean z2) {
        h0 h0VarC;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return h0.c("null pkg");
        }
        if (str.equals(this.f4985b)) {
            return h0.b();
        }
        if (a0.e()) {
            h0VarC = a0.b(str, f.g(this.f4984a), false, false);
        } else {
            try {
                PackageInfo packageInfo = this.f4984a.getPackageManager().getPackageInfo(str, 64);
                boolean zG = f.g(this.f4984a);
                if (packageInfo == null) {
                    h0VarC = h0.c("null pkg");
                } else {
                    Signature[] signatureArr = packageInfo.signatures;
                    if (signatureArr == null || signatureArr.length != 1) {
                        h0VarC = h0.c("single cert required");
                    } else {
                        x xVar = new x(packageInfo.signatures[0].toByteArray());
                        String str2 = packageInfo.packageName;
                        h0 h0VarA = a0.a(str2, xVar, zG, false);
                        h0VarC = (!h0VarA.f4988a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !a0.a(str2, xVar, false, true).f4988a) ? h0VarA : h0.c("debuggable release cert app rejected");
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                return h0.d("no pkg ".concat(str), e2);
            }
        }
        if (h0VarC.f4988a) {
            this.f4985b = str;
        }
        return h0VarC;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (e(packageInfo, false)) {
            return true;
        }
        if (e(packageInfo, true)) {
            if (f.g(this.f4984a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i) {
        h0 h0VarC;
        int length;
        String[] packagesForUid = this.f4984a.getPackageManager().getPackagesForUid(i);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            h0VarC = null;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    com.google.android.gms.common.internal.p.k(h0VarC);
                    break;
                }
                h0VarC = f(packagesForUid[i2], false, false);
                if (h0VarC.f4988a) {
                    break;
                }
                i2++;
            }
        } else {
            h0VarC = h0.c("no pkgs");
        }
        h0VarC.e();
        return h0VarC.f4988a;
    }
}
