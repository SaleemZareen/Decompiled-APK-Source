package com.google.android.gms.common.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class u implements com.google.android.gms.common.api.a.d {
    public static final u g = a().a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f5079f;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5080a;

        /* synthetic */ a(y yVar) {
        }

        public u a() {
            return new u(this.f5080a, null);
        }
    }

    /* synthetic */ u(String str, z zVar) {
        this.f5079f = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f5079f;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            return n.b(this.f5079f, ((u) obj).f5079f);
        }
        return false;
    }

    public final int hashCode() {
        return n.c(this.f5079f);
    }
}
