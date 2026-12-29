package org.apache.http.f0;

import java.io.Serializable;
import org.apache.http.x;

/* JADX INFO: compiled from: BasicRequestLine.java */
/* JADX INFO: loaded from: classes2.dex */
public class m implements x, Cloneable, Serializable {
    private static final long serialVersionUID = 2810581718468737193L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.v f12608f;
    private final String g;
    private final String h;

    public m(String str, String str2, org.apache.http.v vVar) {
        org.apache.http.j0.a.i(str, "Method");
        this.g = str;
        org.apache.http.j0.a.i(str2, "URI");
        this.h = str2;
        org.apache.http.j0.a.i(vVar, "Version");
        this.f12608f = vVar;
    }

    @Override // org.apache.http.x
    public org.apache.http.v a() {
        return this.f12608f;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.x
    public String e() {
        return this.g;
    }

    @Override // org.apache.http.x
    public String g() {
        return this.h;
    }

    public String toString() {
        return i.f12603a.a(null, this).toString();
    }
}
