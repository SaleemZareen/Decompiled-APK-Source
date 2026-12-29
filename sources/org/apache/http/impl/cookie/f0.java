package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: RFC2965Spec.java */
/* JADX INFO: loaded from: classes2.dex */
public class f0 extends y {

    /* JADX INFO: compiled from: RFC2965Spec.java */
    class a extends i {
        a() {
        }

        @Override // org.apache.http.impl.cookie.i, org.apache.http.cookie.d
        public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
            if (b(cVar, fVar)) {
                return;
            }
            throw new CookieRestrictionViolationException("Illegal 'path' attribute \"" + cVar.m() + "\". Path of origin: \"" + fVar.b() + "\"");
        }
    }

    public f0() {
        this((String[]) null, false);
    }

    private static org.apache.http.cookie.f p(org.apache.http.cookie.f fVar) {
        String strA = fVar.a();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= strA.length()) {
                z = true;
                break;
            }
            char cCharAt = strA.charAt(i);
            if (cCharAt == '.' || cCharAt == ':') {
                break;
            }
            i++;
        }
        if (!z) {
            return fVar;
        }
        return new org.apache.http.cookie.f(strA + ".local", fVar.c(), fVar.b(), fVar.d());
    }

    private List<org.apache.http.cookie.c> q(org.apache.http.e[] eVarArr, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        ArrayList arrayList = new ArrayList(eVarArr.length);
        for (org.apache.http.e eVar : eVarArr) {
            String name = eVar.getName();
            String value = eVar.getValue();
            if (name == null || name.isEmpty()) {
                throw new MalformedCookieException("Cookie name may not be empty");
            }
            c cVar = new c(name, value);
            cVar.i(p.j(fVar));
            cVar.e(p.i(fVar));
            cVar.w(new int[]{fVar.c()});
            org.apache.http.u[] uVarArrE = eVar.e();
            HashMap map = new HashMap(uVarArrE.length);
            for (int length = uVarArrE.length - 1; length >= 0; length--) {
                org.apache.http.u uVar = uVarArrE[length];
                map.put(uVar.getName().toLowerCase(Locale.ROOT), uVar);
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                org.apache.http.u uVar2 = (org.apache.http.u) ((Map.Entry) it.next()).getValue();
                String lowerCase = uVar2.getName().toLowerCase(Locale.ROOT);
                cVar.y(lowerCase, uVar2.getValue());
                org.apache.http.cookie.d dVarG = g(lowerCase);
                if (dVarG != null) {
                    dVarG.c(cVar, uVar2.getValue());
                }
            }
            arrayList.add(cVar);
        }
        return arrayList;
    }

    @Override // org.apache.http.impl.cookie.y, org.apache.http.impl.cookie.p, org.apache.http.cookie.h
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        super.a(cVar, p(fVar));
    }

    @Override // org.apache.http.impl.cookie.p, org.apache.http.cookie.h
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        return super.b(cVar, p(fVar));
    }

    @Override // org.apache.http.impl.cookie.y, org.apache.http.cookie.h
    public List<org.apache.http.cookie.c> c(org.apache.http.d dVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(dVar, "Header");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        if (dVar.getName().equalsIgnoreCase("Set-Cookie2")) {
            return q(dVar.a(), p(fVar));
        }
        throw new MalformedCookieException("Unrecognized cookie header '" + dVar.toString() + "'");
    }

    @Override // org.apache.http.impl.cookie.y, org.apache.http.cookie.h
    public int d() {
        return 1;
    }

    @Override // org.apache.http.impl.cookie.y, org.apache.http.cookie.h
    public org.apache.http.d e() {
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(40);
        dVar.b("Cookie2");
        dVar.b(": ");
        dVar.b("$Version=");
        dVar.b(Integer.toString(d()));
        return new org.apache.http.f0.p(dVar);
    }

    @Override // org.apache.http.impl.cookie.p
    protected List<org.apache.http.cookie.c> k(org.apache.http.e[] eVarArr, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        return q(eVarArr, p(fVar));
    }

    @Override // org.apache.http.impl.cookie.y
    protected void n(org.apache.http.j0.d dVar, org.apache.http.cookie.c cVar, int i) {
        String strA;
        int[] iArrR;
        super.n(dVar, cVar, i);
        if (!(cVar instanceof org.apache.http.cookie.a) || (strA = ((org.apache.http.cookie.a) cVar).a("port")) == null) {
            return;
        }
        dVar.b("; $Port");
        dVar.b("=\"");
        if (!strA.trim().isEmpty() && (iArrR = cVar.r()) != null) {
            int length = iArrR.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 > 0) {
                    dVar.b(",");
                }
                dVar.b(Integer.toString(iArrR[i2]));
            }
        }
        dVar.b("\"");
    }

    @Override // org.apache.http.impl.cookie.y
    public String toString() {
        return "rfc2965";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(String[] strArr, boolean z) {
        org.apache.http.cookie.b[] bVarArr = new org.apache.http.cookie.b[10];
        bVarArr[0] = new h0();
        bVarArr[1] = new a();
        bVarArr[2] = new d0();
        bVarArr[3] = new e0();
        bVarArr[4] = new h();
        bVarArr[5] = new j();
        bVarArr[6] = new e();
        bVarArr[7] = new g(strArr != null ? (String[]) strArr.clone() : y.f12792c);
        bVarArr[8] = new b0();
        bVarArr[9] = new c0();
        super(z, bVarArr);
    }

    f0(boolean z, org.apache.http.cookie.b... bVarArr) {
        super(z, bVarArr);
    }
}
