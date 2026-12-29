package com.google.firebase.j;

import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.dynamiclinks.internal.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f9250a;

    /* JADX INFO: renamed from: com.google.firebase.j.a$a, reason: collision with other inner class name */
    public static final class C0277a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f9251a;

        /* JADX INFO: renamed from: com.google.firebase.j.a$a$a, reason: collision with other inner class name */
        public static final class C0278a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Bundle f9252a;

            public C0278a() {
                if (com.google.firebase.c.j() == null) {
                    throw new IllegalStateException("FirebaseApp not initialized.");
                }
                Bundle bundle = new Bundle();
                this.f9252a = bundle;
                bundle.putString("apn", com.google.firebase.c.j().i().getPackageName());
            }

            public final C0277a a() {
                return new C0277a(this.f9252a);
            }
        }

        private C0277a(Bundle bundle) {
            this.f9251a = bundle;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f9253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f9254b;

        public b(e eVar) {
            Bundle bundle = new Bundle();
            this.f9253a = bundle;
            if (com.google.firebase.c.j() != null) {
                bundle.putString("apiKey", com.google.firebase.c.j().m().b());
            }
            Bundle bundle2 = new Bundle();
            this.f9254b = bundle2;
            bundle.putBundle("parameters", bundle2);
        }

        public final a a() {
            e.d(this.f9253a);
            return new a(this.f9253a);
        }

        public final b b(C0277a c0277a) {
            this.f9254b.putAll(c0277a.f9251a);
            return this;
        }

        @Deprecated
        public final b c(String str) {
            if (!str.matches("(https:\\/\\/)?[a-z0-9]{3,}\\.app\\.goo\\.gl$") && !str.matches("(https:\\/\\/)?[a-z0-9]{3,}\\.page\\.link$")) {
                throw new IllegalArgumentException("Use setDomainUriPrefix() instead, setDynamicLinkDomain() is only applicable for *.page.link and *.app.goo.gl domains.");
            }
            this.f9253a.putString("domain", str);
            Bundle bundle = this.f9253a;
            String strValueOf = String.valueOf(str);
            bundle.putString("domainUriPrefix", strValueOf.length() != 0 ? "https://".concat(strValueOf) : new String("https://"));
            return this;
        }

        public final b d(c cVar) {
            this.f9254b.putAll(cVar.f9255a);
            return this;
        }

        public final b e(Uri uri) {
            this.f9254b.putParcelable("link", uri);
            return this;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f9255a;

        /* JADX INFO: renamed from: com.google.firebase.j.a$c$a, reason: collision with other inner class name */
        public static final class C0279a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Bundle f9256a;

            public C0279a(String str) {
                Bundle bundle = new Bundle();
                this.f9256a = bundle;
                bundle.putString("ibi", str);
            }

            public final c a() {
                return new c(this.f9256a);
            }
        }

        private c(Bundle bundle) {
            this.f9255a = bundle;
        }
    }

    a(Bundle bundle) {
        this.f9250a = bundle;
    }

    public final Uri a() {
        Bundle bundle = this.f9250a;
        e.d(bundle);
        Uri uri = (Uri) bundle.getParcelable("dynamicLink");
        if (uri != null) {
            return uri;
        }
        Uri.Builder builder = new Uri.Builder();
        Uri uri2 = Uri.parse(bundle.getString("domainUriPrefix"));
        builder.scheme(uri2.getScheme());
        builder.authority(uri2.getAuthority());
        builder.path(uri2.getPath());
        Bundle bundle2 = bundle.getBundle("parameters");
        for (String str : bundle2.keySet()) {
            Object obj = bundle2.get(str);
            if (obj != null) {
                builder.appendQueryParameter(str, obj.toString());
            }
        }
        return builder.build();
    }
}
