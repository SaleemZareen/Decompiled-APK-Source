package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: BiometricManager.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f1276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BiometricManager f1277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a.h.f.a.a f1278c;

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class a {
        static int a(BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        static BiometricManager b(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", android.hardware.biometrics.BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class b {
        static int a(BiometricManager biometricManager, int i) {
            return biometricManager.canAuthenticate(i);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    private static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1279a;

        c(Context context) {
            this.f1279a = context.getApplicationContext();
        }

        @Override // androidx.biometric.e.d
        public boolean a() {
            return m.a(this.f1279a);
        }

        @Override // androidx.biometric.e.d
        public BiometricManager b() {
            return a.b(this.f1279a);
        }

        @Override // androidx.biometric.e.d
        public boolean c() {
            return l.b(this.f1279a);
        }

        @Override // androidx.biometric.e.d
        public boolean d() {
            return i.a(this.f1279a, Build.MODEL);
        }

        @Override // androidx.biometric.e.d
        public boolean e() {
            return l.a(this.f1279a) != null;
        }

        @Override // androidx.biometric.e.d
        public a.h.f.a.a f() {
            return a.h.f.a.a.b(this.f1279a);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    interface d {
        boolean a();

        BiometricManager b();

        boolean c();

        boolean d();

        boolean e();

        a.h.f.a.a f();
    }

    e(d dVar) {
        this.f1276a = dVar;
        int i = Build.VERSION.SDK_INT;
        this.f1277b = i >= 29 ? dVar.b() : null;
        this.f1278c = i <= 29 ? dVar.f() : null;
    }

    private int b(int i) {
        if (!androidx.biometric.b.e(i)) {
            return -2;
        }
        if (i == 0 || !this.f1276a.e()) {
            return 12;
        }
        if (androidx.biometric.b.c(i)) {
            return this.f1276a.c() ? 0 : 11;
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 29) {
            return androidx.biometric.b.f(i) ? f() : e();
        }
        if (i2 != 28) {
            return c();
        }
        if (this.f1276a.a()) {
            return d();
        }
        return 12;
    }

    private int c() {
        a.h.f.a.a aVar = this.f1278c;
        if (aVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        if (aVar.e()) {
            return !this.f1278c.d() ? 11 : 0;
        }
        return 12;
    }

    private int d() {
        if (this.f1276a.c()) {
            return c() == 0 ? 0 : -1;
        }
        return c();
    }

    private int e() {
        android.hardware.biometrics.BiometricPrompt.CryptoObject cryptoObjectD;
        Method methodC = a.c();
        if (methodC != null && (cryptoObjectD = h.d(h.a())) != null) {
            try {
                Object objInvoke = Build.VERSION.SDK_INT == 29 ? methodC.invoke(this.f1277b, cryptoObjectD) : null;
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e2) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e2);
            }
        }
        int iF = f();
        return (this.f1276a.d() || iF != 0) ? iF : d();
    }

    private int f() {
        BiometricManager biometricManager = this.f1277b;
        if (biometricManager != null) {
            return a.a(biometricManager);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    public static e g(Context context) {
        return new e(new c(context));
    }

    public int a(int i) {
        if (Build.VERSION.SDK_INT < 30) {
            return b(i);
        }
        BiometricManager biometricManager = this.f1277b;
        if (biometricManager != null) {
            return b.a(biometricManager, i);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
