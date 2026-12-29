package com.google.android.gms.auth.b;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.n;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<GoogleSignInOptions> f4663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.auth.api.signin.b f4664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g f4665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g f4666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0175a f4667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0175a f4668f;

    /* JADX INFO: renamed from: com.google.android.gms.auth.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
    @Deprecated
    public static class C0172a implements com.google.android.gms.common.api.a.d {
        public static final C0172a i = new C0172a(new C0173a());

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f4669f = null;
        private final boolean g;
        private final String h;

        /* JADX INFO: renamed from: com.google.android.gms.auth.b.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
        @Deprecated
        public static class C0173a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            protected Boolean f4670a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected String f4671b;

            public C0173a() {
                this.f4670a = Boolean.FALSE;
            }

            public final C0173a a(String str) {
                this.f4671b = str;
                return this;
            }

            public C0173a(C0172a c0172a) {
                this.f4670a = Boolean.FALSE;
                C0172a.b(c0172a);
                this.f4670a = Boolean.valueOf(c0172a.g);
                this.f4671b = c0172a.h;
            }
        }

        public C0172a(C0173a c0173a) {
            this.g = c0173a.f4670a.booleanValue();
            this.h = c0173a.f4671b;
        }

        static /* bridge */ /* synthetic */ String b(C0172a c0172a) {
            String str = c0172a.f4669f;
            return null;
        }

        public final Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", null);
            bundle.putBoolean("force_save_dialog", this.g);
            bundle.putString("log_session_id", this.h);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0172a)) {
                return false;
            }
            C0172a c0172a = (C0172a) obj;
            String str = c0172a.f4669f;
            return n.b(null, null) && this.g == c0172a.g && n.b(this.h, c0172a.h);
        }

        public int hashCode() {
            return n.c(null, Boolean.valueOf(this.g), this.h);
        }
    }

    static {
        com.google.android.gms.common.api.a.g gVar = new com.google.android.gms.common.api.a.g();
        f4665c = gVar;
        com.google.android.gms.common.api.a.g gVar2 = new com.google.android.gms.common.api.a.g();
        f4666d = gVar2;
        f fVar = new f();
        f4667e = fVar;
        g gVar3 = new g();
        f4668f = gVar3;
        com.google.android.gms.common.api.a<c> aVar = b.f4672a;
        new com.google.android.gms.common.api.a("Auth.CREDENTIALS_API", fVar, gVar);
        f4663a = new com.google.android.gms.common.api.a<>("Auth.GOOGLE_SIGN_IN_API", gVar3, gVar2);
        com.google.android.gms.auth.b.e.a aVar2 = b.f4673b;
        f4664b = new com.google.android.gms.auth.api.signin.internal.g();
    }
}
