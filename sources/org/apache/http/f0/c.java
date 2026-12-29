package org.apache.http.f0;

/* JADX INFO: compiled from: BasicHeaderElement.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements org.apache.http.e, Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12596f;
    private final String g;
    private final org.apache.http.u[] h;

    public c(String str, String str2, org.apache.http.u[] uVarArr) {
        org.apache.http.j0.a.i(str, "Name");
        this.f12596f = str;
        this.g = str2;
        if (uVarArr != null) {
            this.h = uVarArr;
        } else {
            this.h = new org.apache.http.u[0];
        }
    }

    @Override // org.apache.http.e
    public org.apache.http.u a(int i) {
        return this.h[i];
    }

    @Override // org.apache.http.e
    public org.apache.http.u c(String str) {
        org.apache.http.j0.a.i(str, "Name");
        for (org.apache.http.u uVar : this.h) {
            if (uVar.getName().equalsIgnoreCase(str)) {
                return uVar;
            }
        }
        return null;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.e
    public int d() {
        return this.h.length;
    }

    @Override // org.apache.http.e
    public org.apache.http.u[] e() {
        return (org.apache.http.u[]) this.h.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof org.apache.http.e)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f12596f.equals(cVar.f12596f) && org.apache.http.j0.h.a(this.g, cVar.g) && org.apache.http.j0.h.b(this.h, cVar.h);
    }

    @Override // org.apache.http.e
    public String getName() {
        return this.f12596f;
    }

    @Override // org.apache.http.e
    public String getValue() {
        return this.g;
    }

    public int hashCode() {
        int iD = org.apache.http.j0.h.d(org.apache.http.j0.h.d(17, this.f12596f), this.g);
        for (org.apache.http.u uVar : this.h) {
            iD = org.apache.http.j0.h.d(iD, uVar);
        }
        return iD;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f12596f);
        if (this.g != null) {
            sb.append("=");
            sb.append(this.g);
        }
        for (org.apache.http.u uVar : this.h) {
            sb.append("; ");
            sb.append(uVar);
        }
        return sb.toString();
    }

    public c(String str, String str2) {
        this(str, str2, null);
    }
}
