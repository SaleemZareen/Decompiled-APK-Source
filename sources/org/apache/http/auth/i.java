package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;

/* JADX INFO: compiled from: BasicUserPrincipal.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements Principal, Serializable {
    private static final long serialVersionUID = -2266305184969850467L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12431f;

    public i(String str) {
        org.apache.http.j0.a.i(str, "User name");
        this.f12431f = str;
    }

    @Override // java.security.Principal
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && org.apache.http.j0.h.a(this.f12431f, ((i) obj).f12431f);
    }

    @Override // java.security.Principal
    public String getName() {
        return this.f12431f;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return org.apache.http.j0.h.d(17, this.f12431f);
    }

    @Override // java.security.Principal
    public String toString() {
        return "[principal: " + this.f12431f + "]";
    }
}
