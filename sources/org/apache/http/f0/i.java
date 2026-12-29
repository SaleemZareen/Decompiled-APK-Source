package org.apache.http.f0;

import org.apache.http.x;
import org.apache.http.y;

/* JADX INFO: compiled from: BasicLineFormatter.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f12603a = new i();

    @Override // org.apache.http.f0.s
    public org.apache.http.j0.d a(org.apache.http.j0.d dVar, x xVar) {
        org.apache.http.j0.a.i(xVar, "Request line");
        org.apache.http.j0.d dVarI = i(dVar);
        e(dVarI, xVar);
        return dVarI;
    }

    @Override // org.apache.http.f0.s
    public org.apache.http.j0.d b(org.apache.http.j0.d dVar, org.apache.http.d dVar2) {
        org.apache.http.j0.a.i(dVar2, "Header");
        if (dVar2 instanceof org.apache.http.c) {
            return ((org.apache.http.c) dVar2).q();
        }
        org.apache.http.j0.d dVarI = i(dVar);
        d(dVarI, dVar2);
        return dVarI;
    }

    public org.apache.http.j0.d c(org.apache.http.j0.d dVar, org.apache.http.v vVar) {
        org.apache.http.j0.a.i(vVar, "Protocol version");
        int iG = g(vVar);
        if (dVar == null) {
            dVar = new org.apache.http.j0.d(iG);
        } else {
            dVar.i(iG);
        }
        dVar.b(vVar.g());
        dVar.a('/');
        dVar.b(Integer.toString(vVar.d()));
        dVar.a('.');
        dVar.b(Integer.toString(vVar.e()));
        return dVar;
    }

    protected void d(org.apache.http.j0.d dVar, org.apache.http.d dVar2) {
        String name = dVar2.getName();
        String value = dVar2.getValue();
        int length = name.length() + 2;
        if (value != null) {
            length += value.length();
        }
        dVar.i(length);
        dVar.b(name);
        dVar.b(": ");
        if (value != null) {
            dVar.i(dVar.length() + value.length());
            for (int i = 0; i < value.length(); i++) {
                char cCharAt = value.charAt(i);
                if (cCharAt == '\r' || cCharAt == '\n' || cCharAt == '\f' || cCharAt == 11) {
                    cCharAt = ' ';
                }
                dVar.a(cCharAt);
            }
        }
    }

    protected void e(org.apache.http.j0.d dVar, x xVar) {
        String strE = xVar.e();
        String strG = xVar.g();
        dVar.i(strE.length() + 1 + strG.length() + 1 + g(xVar.a()));
        dVar.b(strE);
        dVar.a(' ');
        dVar.b(strG);
        dVar.a(' ');
        c(dVar, xVar.a());
    }

    protected void f(org.apache.http.j0.d dVar, y yVar) {
        int iG = g(yVar.a()) + 1 + 3 + 1;
        String strD = yVar.d();
        if (strD != null) {
            iG += strD.length();
        }
        dVar.i(iG);
        c(dVar, yVar.a());
        dVar.a(' ');
        dVar.b(Integer.toString(yVar.c()));
        dVar.a(' ');
        if (strD != null) {
            dVar.b(strD);
        }
    }

    protected int g(org.apache.http.v vVar) {
        return vVar.g().length() + 4;
    }

    public org.apache.http.j0.d h(org.apache.http.j0.d dVar, y yVar) {
        org.apache.http.j0.a.i(yVar, "Status line");
        org.apache.http.j0.d dVarI = i(dVar);
        f(dVarI, yVar);
        return dVarI;
    }

    protected org.apache.http.j0.d i(org.apache.http.j0.d dVar) {
        if (dVar == null) {
            return new org.apache.http.j0.d(64);
        }
        dVar.h();
        return dVar;
    }
}
