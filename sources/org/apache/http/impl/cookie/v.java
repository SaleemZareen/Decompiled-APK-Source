package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.List;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: NetscapeDraftSpec.java */
/* JADX INFO: loaded from: classes2.dex */
public class v extends p {
    /* JADX WARN: Illegal instructions before constructor call */
    public v(String[] strArr) {
        org.apache.http.cookie.b[] bVarArr = new org.apache.http.cookie.b[5];
        bVarArr[0] = new i();
        bVarArr[1] = new t();
        bVarArr[2] = new j();
        bVarArr[3] = new e();
        bVarArr[4] = new g(strArr != null ? (String[]) strArr.clone() : new String[]{"EEE, dd-MMM-yy HH:mm:ss z"});
        super(bVarArr);
    }

    @Override // org.apache.http.cookie.h
    public List<org.apache.http.cookie.c> c(org.apache.http.d dVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.d dVar2;
        org.apache.http.f0.u uVar;
        org.apache.http.j0.a.i(dVar, "Header");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        if (!dVar.getName().equalsIgnoreCase("Set-Cookie")) {
            throw new MalformedCookieException("Unrecognized cookie header '" + dVar.toString() + "'");
        }
        u uVar2 = u.f12787b;
        if (dVar instanceof org.apache.http.c) {
            org.apache.http.c cVar = (org.apache.http.c) dVar;
            dVar2 = cVar.q();
            uVar = new org.apache.http.f0.u(cVar.c(), dVar2.length());
        } else {
            String value = dVar.getValue();
            if (value == null) {
                throw new MalformedCookieException("Header value is null");
            }
            dVar2 = new org.apache.http.j0.d(value.length());
            dVar2.b(value);
            uVar = new org.apache.http.f0.u(0, dVar2.length());
        }
        return k(new org.apache.http.e[]{uVar2.a(dVar2, uVar)}, fVar);
    }

    @Override // org.apache.http.cookie.h
    public int d() {
        return 0;
    }

    @Override // org.apache.http.cookie.h
    public org.apache.http.d e() {
        return null;
    }

    @Override // org.apache.http.cookie.h
    public List<org.apache.http.d> f(List<org.apache.http.cookie.c> list) {
        org.apache.http.j0.a.f(list, "List of cookies");
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(list.size() * 20);
        dVar.b("Cookie");
        dVar.b(": ");
        for (int i = 0; i < list.size(); i++) {
            org.apache.http.cookie.c cVar = list.get(i);
            if (i > 0) {
                dVar.b("; ");
            }
            dVar.b(cVar.getName());
            String value = cVar.getValue();
            if (value != null) {
                dVar.b("=");
                dVar.b(value);
            }
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new org.apache.http.f0.p(dVar));
        return arrayList;
    }

    public String toString() {
        return "netscape";
    }

    v(org.apache.http.cookie.b... bVarArr) {
        super(bVarArr);
    }

    public v() {
        this((String[]) null);
    }
}
