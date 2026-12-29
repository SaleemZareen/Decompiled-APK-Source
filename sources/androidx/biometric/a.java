package androidx.biometric;

import android.os.Build;

/* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private android.hardware.biometrics.BiometricPrompt.AuthenticationCallback f1253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a.h.f.a.a.b f1254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d f1255c;

    /* JADX INFO: renamed from: androidx.biometric.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    class C0049a extends a.h.f.a.a.b {
        C0049a() {
        }

        @Override // a.h.f.a.a.b
        public void a(int i, CharSequence charSequence) {
            a.this.f1255c.a(i, charSequence);
        }

        @Override // a.h.f.a.a.b
        public void b() {
            a.this.f1255c.b();
        }

        @Override // a.h.f.a.a.b
        public void c(int i, CharSequence charSequence) {
            a.this.f1255c.c(charSequence);
        }

        @Override // a.h.f.a.a.b
        public void d(a.h.f.a.a.c cVar) {
            a.this.f1255c.d(new BiometricPrompt.b(cVar != null ? h.c(cVar.a()) : null, 2));
        }
    }

    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    private static class b {

        /* JADX INFO: renamed from: androidx.biometric.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
        class C0050a extends android.hardware.biometrics.BiometricPrompt.AuthenticationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f1257a;

            C0050a(d dVar) {
                this.f1257a = dVar;
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence charSequence) {
                this.f1257a.a(i, charSequence);
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                this.f1257a.b();
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationHelp(int i, CharSequence charSequence) {
            }

            @Override // android.hardware.biometrics.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
                BiometricPrompt.c cVarB = authenticationResult != null ? h.b(b.b(authenticationResult)) : null;
                int i = Build.VERSION.SDK_INT;
                int iA = -1;
                if (i >= 30) {
                    if (authenticationResult != null) {
                        iA = c.a(authenticationResult);
                    }
                } else if (i != 29) {
                    iA = 2;
                }
                this.f1257a.d(new BiometricPrompt.b(cVarB, iA));
            }
        }

        static android.hardware.biometrics.BiometricPrompt.AuthenticationCallback a(d dVar) {
            return new C0050a(dVar);
        }

        static android.hardware.biometrics.BiometricPrompt.CryptoObject b(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getCryptoObject();
        }
    }

    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    private static class c {
        static int a(android.hardware.biometrics.BiometricPrompt.AuthenticationResult authenticationResult) {
            return authenticationResult.getAuthenticationType();
        }
    }

    /* JADX INFO: compiled from: AuthenticationCallbackProvider.java */
    static class d {
        d() {
        }

        void a(int i, CharSequence charSequence) {
            throw null;
        }

        void b() {
            throw null;
        }

        void c(CharSequence charSequence) {
            throw null;
        }

        void d(BiometricPrompt.b bVar) {
            throw null;
        }
    }

    a(d dVar) {
        this.f1255c = dVar;
    }

    android.hardware.biometrics.BiometricPrompt.AuthenticationCallback a() {
        if (this.f1253a == null) {
            this.f1253a = b.a(this.f1255c);
        }
        return this.f1253a;
    }

    a.h.f.a.a.b b() {
        if (this.f1254b == null) {
            this.f1254b = new C0049a();
        }
        return this.f1254b;
    }
}
