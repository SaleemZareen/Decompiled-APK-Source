package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;

/* JADX INFO: compiled from: UsernamePasswordCredentials.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements l, Serializable {
    private static final long serialVersionUID = 243343858802739403L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f12435f;
    private final String g;

    @Deprecated
    public p(String str) {
        org.apache.http.j0.a.i(str, "Username:password string");
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            this.f12435f = new i(str.substring(0, iIndexOf));
            this.g = str.substring(iIndexOf + 1);
        } else {
            this.f12435f = new i(str);
            this.g = null;
        }
    }

    @Override // org.apache.http.auth.l
    public String a() {
        return this.g;
    }

    @Override // org.apache.http.auth.l
    public Principal b() {
        return this.f12435f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && org.apache.http.j0.h.a(this.f12435f, ((p) obj).f12435f);
    }

    public int hashCode() {
        return this.f12435f.hashCode();
    }

    public String toString() {
        return this.f12435f.toString();
    }
}
