package org.apache.http.f0;

import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.apache.http.ParseException;
import org.apache.http.y;

/* JADX INFO: compiled from: BasicLineParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f12604b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final org.apache.http.v f12605a;

    static {
        new j();
        f12604b = new j();
    }

    public j(org.apache.http.v vVar) {
        this.f12605a = vVar == null ? org.apache.http.t.k : vVar;
    }

    @Override // org.apache.http.f0.t
    public y a(org.apache.http.j0.d dVar, u uVar) throws ParseException {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        int iB = uVar.b();
        int iC = uVar.c();
        try {
            org.apache.http.v vVarF = f(dVar, uVar);
            g(dVar, uVar);
            int iB2 = uVar.b();
            int iL = dVar.l(32, iB2, iC);
            if (iL < 0) {
                iL = iC;
            }
            String strO = dVar.o(iB2, iL);
            for (int i = 0; i < strO.length(); i++) {
                if (!Character.isDigit(strO.charAt(i))) {
                    throw new ParseException("Status line contains invalid status code: " + dVar.n(iB, iC));
                }
            }
            try {
                return e(vVarF, Integer.parseInt(strO), iL < iC ? dVar.o(iL, iC) : BuildConfig.FLAVOR);
            } catch (NumberFormatException unused) {
                throw new ParseException("Status line contains invalid status code: " + dVar.n(iB, iC));
            }
        } catch (IndexOutOfBoundsException unused2) {
            throw new ParseException("Invalid status line: " + dVar.n(iB, iC));
        }
    }

    @Override // org.apache.http.f0.t
    public boolean b(org.apache.http.j0.d dVar, u uVar) {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        int iB = uVar.b();
        String strG = this.f12605a.g();
        int length = strG.length();
        if (dVar.length() < length + 4) {
            return false;
        }
        if (iB < 0) {
            iB = (dVar.length() - 4) - length;
        } else if (iB == 0) {
            while (iB < dVar.length() && org.apache.http.i0.d.a(dVar.charAt(iB))) {
                iB++;
            }
        }
        int i = iB + length;
        if (i + 4 > dVar.length()) {
            return false;
        }
        boolean z = true;
        for (int i2 = 0; z && i2 < length; i2++) {
            z = dVar.charAt(iB + i2) == strG.charAt(i2);
        }
        if (z) {
            return dVar.charAt(i) == '/';
        }
        return z;
    }

    @Override // org.apache.http.f0.t
    public org.apache.http.d c(org.apache.http.j0.d dVar) throws ParseException {
        return new p(dVar);
    }

    protected org.apache.http.v d(int i, int i2) {
        return this.f12605a.c(i, i2);
    }

    protected y e(org.apache.http.v vVar, int i, String str) {
        return new n(vVar, i, str);
    }

    public org.apache.http.v f(org.apache.http.j0.d dVar, u uVar) throws ParseException {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        String strG = this.f12605a.g();
        int length = strG.length();
        int iB = uVar.b();
        int iC = uVar.c();
        g(dVar, uVar);
        int iB2 = uVar.b();
        int i = iB2 + length;
        if (i + 4 > iC) {
            throw new ParseException("Not a valid protocol version: " + dVar.n(iB, iC));
        }
        boolean z = true;
        for (int i2 = 0; z && i2 < length; i2++) {
            z = dVar.charAt(iB2 + i2) == strG.charAt(i2);
        }
        if (z) {
            z = dVar.charAt(i) == '/';
        }
        if (!z) {
            throw new ParseException("Not a valid protocol version: " + dVar.n(iB, iC));
        }
        int i3 = iB2 + length + 1;
        int iL = dVar.l(46, i3, iC);
        if (iL == -1) {
            throw new ParseException("Invalid protocol version number: " + dVar.n(iB, iC));
        }
        try {
            int i4 = Integer.parseInt(dVar.o(i3, iL));
            int i5 = iL + 1;
            int iL2 = dVar.l(32, i5, iC);
            if (iL2 == -1) {
                iL2 = iC;
            }
            try {
                int i6 = Integer.parseInt(dVar.o(i5, iL2));
                uVar.d(iL2);
                return d(i4, i6);
            } catch (NumberFormatException unused) {
                throw new ParseException("Invalid protocol minor version number: " + dVar.n(iB, iC));
            }
        } catch (NumberFormatException unused2) {
            throw new ParseException("Invalid protocol major version number: " + dVar.n(iB, iC));
        }
    }

    protected void g(org.apache.http.j0.d dVar, u uVar) {
        int iB = uVar.b();
        int iC = uVar.c();
        while (iB < iC && org.apache.http.i0.d.a(dVar.charAt(iB))) {
            iB++;
        }
        uVar.d(iB);
    }

    public j() {
        this(null);
    }
}
