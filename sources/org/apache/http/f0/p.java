package org.apache.http.f0;

import java.io.Serializable;
import org.apache.http.ParseException;

/* JADX INFO: compiled from: BufferedHeader.java */
/* JADX INFO: loaded from: classes2.dex */
public class p implements org.apache.http.c, Cloneable, Serializable {
    private static final long serialVersionUID = -2768352615787625448L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12611f;
    private final org.apache.http.j0.d g;
    private final int h;

    public p(org.apache.http.j0.d dVar) throws ParseException {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        int iK = dVar.k(58);
        if (iK == -1) {
            throw new ParseException("Invalid header: " + dVar.toString());
        }
        String strO = dVar.o(0, iK);
        if (strO.length() != 0) {
            this.g = dVar;
            this.f12611f = strO;
            this.h = iK + 1;
        } else {
            throw new ParseException("Invalid header: " + dVar.toString());
        }
    }

    @Override // org.apache.http.d
    public org.apache.http.e[] a() throws ParseException {
        u uVar = new u(0, this.g.length());
        uVar.d(this.h);
        return f.f12599b.a(this.g, uVar);
    }

    @Override // org.apache.http.c
    public int c() {
        return this.h;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.u
    public String getName() {
        return this.f12611f;
    }

    @Override // org.apache.http.u
    public String getValue() {
        org.apache.http.j0.d dVar = this.g;
        return dVar.o(this.h, dVar.length());
    }

    @Override // org.apache.http.c
    public org.apache.http.j0.d q() {
        return this.g;
    }

    public String toString() {
        return this.g.toString();
    }
}
