package androidx.biometric;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.x;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class BiometricPrompt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.fragment.app.l f1233a;

    private static class ResetCallbackObserver implements androidx.lifecycle.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<f> f1234a;

        @androidx.lifecycle.r(androidx.lifecycle.g.a.ON_DESTROY)
        public void resetCallback() {
            if (this.f1234a.get() != null) {
                this.f1234a.get().D();
            }
        }
    }

    public static abstract class a {
        public void a(int i, CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(b bVar) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f1235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1236b;

        b(c cVar, int i) {
            this.f1235a = cVar;
            this.f1236b = i;
        }

        public int a() {
            return this.f1236b;
        }

        public c b() {
            return this.f1235a;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f1241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final CharSequence f1242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CharSequence f1243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final CharSequence f1244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f1245e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f1246f;
        private final int g;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private CharSequence f1247a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f1248b = null;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f1249c = null;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f1250d = null;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f1251e = true;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f1252f = false;
            private int g = 0;

            public d a() {
                if (TextUtils.isEmpty(this.f1247a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                }
                if (!androidx.biometric.b.e(this.g)) {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + ": " + androidx.biometric.b.a(this.g));
                }
                int i = this.g;
                boolean zC = i != 0 ? androidx.biometric.b.c(i) : this.f1252f;
                if (TextUtils.isEmpty(this.f1250d) && !zC) {
                    throw new IllegalArgumentException("Negative text must be set and non-empty.");
                }
                if (TextUtils.isEmpty(this.f1250d) || !zC) {
                    return new d(this.f1247a, this.f1248b, this.f1249c, this.f1250d, this.f1251e, this.f1252f, this.g);
                }
                throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
            }

            public a b(CharSequence charSequence) {
                this.f1250d = charSequence;
                return this;
            }

            public a c(CharSequence charSequence) {
                this.f1247a = charSequence;
                return this;
            }
        }

        d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, boolean z, boolean z2, int i) {
            this.f1241a = charSequence;
            this.f1242b = charSequence2;
            this.f1243c = charSequence3;
            this.f1244d = charSequence4;
            this.f1245e = z;
            this.f1246f = z2;
            this.g = i;
        }

        public int a() {
            return this.g;
        }

        public CharSequence b() {
            return this.f1243c;
        }

        public CharSequence c() {
            CharSequence charSequence = this.f1244d;
            return charSequence != null ? charSequence : BuildConfig.FLAVOR;
        }

        public CharSequence d() {
            return this.f1242b;
        }

        public CharSequence e() {
            return this.f1241a;
        }

        public boolean f() {
            return this.f1245e;
        }

        @Deprecated
        public boolean g() {
            return this.f1246f;
        }
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(androidx.fragment.app.c cVar, Executor executor, a aVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        }
        if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
        f(cVar.getSupportFragmentManager(), e(cVar), executor, aVar);
    }

    private void b(d dVar, c cVar) {
        androidx.fragment.app.l lVar = this.f1233a;
        if (lVar == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (lVar.y0()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            d(this.f1233a).A(dVar, cVar);
        }
    }

    private static androidx.biometric.d c(androidx.fragment.app.l lVar) {
        return (androidx.biometric.d) lVar.Z("androidx.biometric.BiometricFragment");
    }

    private static androidx.biometric.d d(androidx.fragment.app.l lVar) {
        androidx.biometric.d dVarC = c(lVar);
        if (dVarC != null) {
            return dVarC;
        }
        androidx.biometric.d dVarP = androidx.biometric.d.P();
        androidx.fragment.app.s sVarJ = lVar.j();
        sVarJ.f(dVarP, "androidx.biometric.BiometricFragment");
        sVarJ.k();
        lVar.V();
        return dVarP;
    }

    private static f e(androidx.fragment.app.c cVar) {
        if (cVar != null) {
            return (f) new x(cVar).a(f.class);
        }
        return null;
    }

    private void f(androidx.fragment.app.l lVar, f fVar, Executor executor, a aVar) {
        this.f1233a = lVar;
        if (fVar != null) {
            if (executor != null) {
                fVar.M(executor);
            }
            fVar.L(aVar);
        }
    }

    public void a(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        }
        b(dVar, null);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signature f1237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f1238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Mac f1239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final IdentityCredential f1240d;

        public c(Signature signature) {
            this.f1237a = signature;
            this.f1238b = null;
            this.f1239c = null;
            this.f1240d = null;
        }

        public Cipher a() {
            return this.f1238b;
        }

        public IdentityCredential b() {
            return this.f1240d;
        }

        public Mac c() {
            return this.f1239c;
        }

        public Signature d() {
            return this.f1237a;
        }

        public c(Cipher cipher) {
            this.f1237a = null;
            this.f1238b = cipher;
            this.f1239c = null;
            this.f1240d = null;
        }

        public c(Mac mac) {
            this.f1237a = null;
            this.f1238b = null;
            this.f1239c = mac;
            this.f1240d = null;
        }

        public c(IdentityCredential identityCredential) {
            this.f1237a = null;
            this.f1238b = null;
            this.f1239c = null;
            this.f1240d = identityCredential;
        }
    }
}
