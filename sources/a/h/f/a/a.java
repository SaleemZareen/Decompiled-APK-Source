package a.h.f.a;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: FingerprintManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f343a;

    /* JADX INFO: renamed from: a.h.f.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    class C0007a extends FingerprintManager.AuthenticationCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f344a;

        C0007a(b bVar) {
            this.f344a = bVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i, CharSequence charSequence) {
            this.f344a.a(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f344a.b();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i, CharSequence charSequence) {
            this.f344a.c(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f344a.d(new c(a.f(authenticationResult.getCryptoObject())));
        }
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static abstract class b {
        public abstract void a(int i, CharSequence charSequence);

        public abstract void b();

        public abstract void c(int i, CharSequence charSequence);

        public abstract void d(c cVar);
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f345a;

        public c(d dVar) {
            this.f345a = dVar;
        }

        public d a() {
            return this.f345a;
        }
    }

    private a(Context context) {
        this.f343a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    private static FingerprintManager c(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i == 23) {
            return (FingerprintManager) context.getSystemService(FingerprintManager.class);
        }
        if (i <= 23 || !context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
            return null;
        }
        return (FingerprintManager) context.getSystemService(FingerprintManager.class);
    }

    static d f(FingerprintManager.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        if (cryptoObject.getCipher() != null) {
            return new d(cryptoObject.getCipher());
        }
        if (cryptoObject.getSignature() != null) {
            return new d(cryptoObject.getSignature());
        }
        if (cryptoObject.getMac() != null) {
            return new d(cryptoObject.getMac());
        }
        return null;
    }

    private static FingerprintManager.AuthenticationCallback g(b bVar) {
        return new C0007a(bVar);
    }

    private static FingerprintManager.CryptoObject h(d dVar) {
        if (dVar == null) {
            return null;
        }
        if (dVar.a() != null) {
            return new FingerprintManager.CryptoObject(dVar.a());
        }
        if (dVar.c() != null) {
            return new FingerprintManager.CryptoObject(dVar.c());
        }
        if (dVar.b() != null) {
            return new FingerprintManager.CryptoObject(dVar.b());
        }
        return null;
    }

    public void a(d dVar, int i, androidx.core.os.a aVar, b bVar, Handler handler) {
        FingerprintManager fingerprintManagerC;
        if (Build.VERSION.SDK_INT < 23 || (fingerprintManagerC = c(this.f343a)) == null) {
            return;
        }
        fingerprintManagerC.authenticate(h(dVar), aVar != null ? (CancellationSignal) aVar.b() : null, i, g(bVar), handler);
    }

    public boolean d() {
        FingerprintManager fingerprintManagerC;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerC = c(this.f343a)) != null && fingerprintManagerC.hasEnrolledFingerprints();
    }

    public boolean e() {
        FingerprintManager fingerprintManagerC;
        return Build.VERSION.SDK_INT >= 23 && (fingerprintManagerC = c(this.f343a)) != null && fingerprintManagerC.isHardwareDetected();
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f348c;

        public d(Signature signature) {
            this.f346a = signature;
            this.f347b = null;
            this.f348c = null;
        }

        public Cipher a() {
            return this.f347b;
        }

        public Mac b() {
            return this.f348c;
        }

        public Signature c() {
            return this.f346a;
        }

        public d(Cipher cipher) {
            this.f347b = cipher;
            this.f346a = null;
            this.f348c = null;
        }

        public d(Mac mac) {
            this.f348c = mac;
            this.f347b = null;
            this.f346a = null;
        }
    }
}
