package androidx.biometric;

import android.os.Build;
import android.os.CancellationSignal;
import android.util.Log;

/* JADX INFO: compiled from: CancellationSignalProvider.java */
/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f1289a = new a(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CancellationSignal f1290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.core.os.a f1291c;

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    class a implements c {
        a(g gVar) {
        }

        @Override // androidx.biometric.g.c
        public CancellationSignal a() {
            return b.b();
        }

        @Override // androidx.biometric.g.c
        public androidx.core.os.a b() {
            return new androidx.core.os.a();
        }
    }

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    private static class b {
        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    /* JADX INFO: compiled from: CancellationSignalProvider.java */
    interface c {
        CancellationSignal a();

        androidx.core.os.a b();
    }

    g() {
    }

    void a() {
        CancellationSignal cancellationSignal;
        if (Build.VERSION.SDK_INT >= 16 && (cancellationSignal = this.f1290b) != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e2) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e2);
            }
            this.f1290b = null;
        }
        androidx.core.os.a aVar = this.f1291c;
        if (aVar != null) {
            try {
                aVar.a();
            } catch (NullPointerException e3) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e3);
            }
            this.f1291c = null;
        }
    }

    CancellationSignal b() {
        if (this.f1290b == null) {
            this.f1290b = this.f1289a.a();
        }
        return this.f1290b;
    }

    androidx.core.os.a c() {
        if (this.f1291c == null) {
            this.f1291c = this.f1289a.b();
        }
        return this.f1291c;
    }
}
