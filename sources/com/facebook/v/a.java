package com.facebook.v;

import com.facebook.AccessToken;
import com.facebook.internal.x;
import java.io.Serializable;

/* JADX INFO: compiled from: AccessTokenAppIdPair.java */
/* JADX INFO: loaded from: classes.dex */
class a implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4038f;
    private final String g;

    /* JADX INFO: compiled from: AccessTokenAppIdPair.java */
    static class b implements Serializable {
        private static final long serialVersionUID = -2488473066578201069L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f4039f;
        private final String g;

        private Object readResolve() {
            return new a(this.f4039f, this.g);
        }

        private b(String str, String str2) {
            this.f4039f = str;
            this.g = str2;
        }
    }

    public a(AccessToken accessToken) {
        this(accessToken.q(), com.facebook.h.f());
    }

    private Object writeReplace() {
        return new b(this.f4038f, this.g);
    }

    public String a() {
        return this.f4038f;
    }

    public String b() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return x.b(aVar.f4038f, this.f4038f) && x.b(aVar.g, this.g);
    }

    public int hashCode() {
        String str = this.f4038f;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.g;
        return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
    }

    public a(String str, String str2) {
        this.f4038f = x.O(str) ? null : str;
        this.g = str2;
    }
}
