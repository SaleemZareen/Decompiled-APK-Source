package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;

/* JADX INFO: compiled from: NTCredentials.java */
/* JADX INFO: loaded from: classes2.dex */
public class n implements l, Serializable {
    private static final long serialVersionUID = -7385699315228907265L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o f12434f;
    private final String g;
    private final String h;

    @Override // org.apache.http.auth.l
    public String a() {
        return this.g;
    }

    @Override // org.apache.http.auth.l
    public Principal b() {
        return this.f12434f;
    }

    public String c() {
        return this.f12434f.a();
    }

    public String d() {
        return this.f12434f.b();
    }

    public String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return org.apache.http.j0.h.a(this.f12434f, nVar.f12434f) && org.apache.http.j0.h.a(this.h, nVar.h);
    }

    public int hashCode() {
        return org.apache.http.j0.h.d(org.apache.http.j0.h.d(17, this.f12434f), this.h);
    }

    public String toString() {
        return "[principal: " + this.f12434f + "][workstation: " + this.h + "]";
    }
}
