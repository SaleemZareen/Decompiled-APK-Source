package org.apache.http.f0;

import java.io.Serializable;
import org.apache.http.y;

/* JADX INFO: compiled from: BasicStatusLine.java */
/* JADX INFO: loaded from: classes2.dex */
public class n implements y, Cloneable, Serializable {
    private static final long serialVersionUID = -2443303766890459269L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.v f12609f;
    private final int g;
    private final String h;

    public n(org.apache.http.v vVar, int i, String str) {
        org.apache.http.j0.a.i(vVar, "Version");
        this.f12609f = vVar;
        org.apache.http.j0.a.g(i, "Status code");
        this.g = i;
        this.h = str;
    }

    @Override // org.apache.http.y
    public org.apache.http.v a() {
        return this.f12609f;
    }

    @Override // org.apache.http.y
    public int c() {
        return this.g;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.y
    public String d() {
        return this.h;
    }

    public String toString() {
        return i.f12603a.h(null, this).toString();
    }
}
