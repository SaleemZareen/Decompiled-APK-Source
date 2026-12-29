package org.apache.http.f0;

import java.io.Serializable;

/* JADX INFO: compiled from: BasicNameValuePair.java */
/* JADX INFO: loaded from: classes2.dex */
public class l implements org.apache.http.u, Cloneable, Serializable {
    private static final long serialVersionUID = -6437800749411518984L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12607f;
    private final String g;

    public l(String str, String str2) {
        org.apache.http.j0.a.i(str, "Name");
        this.f12607f = str;
        this.g = str2;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof org.apache.http.u)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f12607f.equals(lVar.f12607f) && org.apache.http.j0.h.a(this.g, lVar.g);
    }

    @Override // org.apache.http.u
    public String getName() {
        return this.f12607f;
    }

    @Override // org.apache.http.u
    public String getValue() {
        return this.g;
    }

    public int hashCode() {
        return org.apache.http.j0.h.d(org.apache.http.j0.h.d(17, this.f12607f), this.g);
    }

    public String toString() {
        if (this.g == null) {
            return this.f12607f;
        }
        StringBuilder sb = new StringBuilder(this.f12607f.length() + 1 + this.g.length());
        sb.append(this.f12607f);
        sb.append("=");
        sb.append(this.g);
        return sb.toString();
    }
}
