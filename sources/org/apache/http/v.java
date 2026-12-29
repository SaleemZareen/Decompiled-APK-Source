package org.apache.http;

import java.io.Serializable;

/* JADX INFO: compiled from: ProtocolVersion.java */
/* JADX INFO: loaded from: classes2.dex */
public class v implements Serializable, Cloneable {
    private static final long serialVersionUID = 8950662842175091068L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f12803f;
    protected final int g;
    protected final int h;

    public v(String str, int i, int i2) {
        org.apache.http.j0.a.i(str, "Protocol name");
        this.f12803f = str;
        org.apache.http.j0.a.g(i, "Protocol minor version");
        this.g = i;
        org.apache.http.j0.a.g(i2, "Protocol minor version");
        this.h = i2;
    }

    public int a(v vVar) {
        org.apache.http.j0.a.i(vVar, "Protocol version");
        org.apache.http.j0.a.b(this.f12803f.equals(vVar.f12803f), "Versions for different protocols cannot be compared: %s %s", this, vVar);
        int iD = d() - vVar.d();
        return iD == 0 ? e() - vVar.e() : iD;
    }

    public v c(int i, int i2) {
        return (i == this.g && i2 == this.h) ? this : new v(this.f12803f, i, i2);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public final int d() {
        return this.g;
    }

    public final int e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f12803f.equals(vVar.f12803f) && this.g == vVar.g && this.h == vVar.h;
    }

    public final String g() {
        return this.f12803f;
    }

    public boolean h(v vVar) {
        return vVar != null && this.f12803f.equals(vVar.f12803f);
    }

    public final int hashCode() {
        return (this.f12803f.hashCode() ^ (this.g * 100000)) ^ this.h;
    }

    public final boolean i(v vVar) {
        return h(vVar) && a(vVar) <= 0;
    }

    public String toString() {
        return this.f12803f + '/' + Integer.toString(this.g) + '.' + Integer.toString(this.h);
    }
}
