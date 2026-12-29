package org.apache.http.f0;

import java.io.Serializable;
import org.apache.http.ParseException;

/* JADX INFO: compiled from: BasicHeader.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements org.apache.http.d, Cloneable, Serializable {
    private static final org.apache.http.e[] h = new org.apache.http.e[0];
    private static final long serialVersionUID = -5427236326487562174L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12595f;
    private final String g;

    public b(String str, String str2) {
        org.apache.http.j0.a.i(str, "Name");
        this.f12595f = str;
        this.g = str2;
    }

    @Override // org.apache.http.d
    public org.apache.http.e[] a() throws ParseException {
        return getValue() != null ? f.e(getValue(), null) : h;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.u
    public String getName() {
        return this.f12595f;
    }

    @Override // org.apache.http.u
    public String getValue() {
        return this.g;
    }

    public String toString() {
        return i.f12603a.b(null, this).toString();
    }
}
