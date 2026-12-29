package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.http.cookie.CookieRestrictionViolationException;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: RFC2109Spec.java */
/* JADX INFO: loaded from: classes2.dex */
public class y extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f12792c = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12793b;

    /* JADX INFO: compiled from: RFC2109Spec.java */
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

    /* JADX WARN: Illegal instructions before constructor call */
    public y(String[] strArr, boolean z) {
        org.apache.http.cookie.b[] bVarArr = new org.apache.http.cookie.b[7];
        bVarArr[0] = new a0();
        bVarArr[1] = new a();
        bVarArr[2] = new x();
        bVarArr[3] = new h();
        bVarArr[4] = new j();
        bVarArr[5] = new e();
        bVarArr[6] = new g(strArr != null ? (String[]) strArr.clone() : f12792c);
        super(bVarArr);
        this.f12793b = z;
    }

    private List<org.apache.http.d> l(List<org.apache.http.cookie.c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (org.apache.http.cookie.c cVar : list) {
            int iD = cVar.d();
            org.apache.http.j0.d dVar = new org.apache.http.j0.d(40);
            dVar.b("Cookie: ");
            dVar.b("$Version=");
            dVar.b(Integer.toString(iD));
            dVar.b("; ");
            n(dVar, cVar, iD);
            arrayList.add(new org.apache.http.f0.p(dVar));
        }
        return arrayList;
    }

    private List<org.apache.http.d> m(List<org.apache.http.cookie.c> list) {
        int iD = Integer.MAX_VALUE;
        for (org.apache.http.cookie.c cVar : list) {
            if (cVar.d() < iD) {
                iD = cVar.d();
            }
        }
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(list.size() * 40);
        dVar.b("Cookie");
        dVar.b(": ");
        dVar.b("$Version=");
        dVar.b(Integer.toString(iD));
        for (org.apache.http.cookie.c cVar2 : list) {
            dVar.b("; ");
            n(dVar, cVar2, iD);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new org.apache.http.f0.p(dVar));
        return arrayList;
    }

    @Override // org.apache.http.impl.cookie.p, org.apache.http.cookie.h
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(cVar, "Cookie");
        String name = cVar.getName();
        if (name.indexOf(32) != -1) {
            throw new CookieRestrictionViolationException("Cookie name may not contain blanks");
        }
        if (name.startsWith("$")) {
            throw new CookieRestrictionViolationException("Cookie name may not start with $");
        }
        super.a(cVar, fVar);
    }

    @Override // org.apache.http.cookie.h
    public List<org.apache.http.cookie.c> c(org.apache.http.d dVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(dVar, "Header");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        if (dVar.getName().equalsIgnoreCase("Set-Cookie")) {
            return k(dVar.a(), fVar);
        }
        throw new MalformedCookieException("Unrecognized cookie header '" + dVar.toString() + "'");
    }

    @Override // org.apache.http.cookie.h
    public int d() {
        return 1;
    }

    @Override // org.apache.http.cookie.h
    public org.apache.http.d e() {
        return null;
    }

    @Override // org.apache.http.cookie.h
    public List<org.apache.http.d> f(List<org.apache.http.cookie.c> list) {
        org.apache.http.j0.a.f(list, "List of cookies");
        if (list.size() > 1) {
            ArrayList arrayList = new ArrayList(list);
            Collections.sort(arrayList, org.apache.http.cookie.g.f12550f);
            list = arrayList;
        }
        return this.f12793b ? m(list) : l(list);
    }

    protected void n(org.apache.http.j0.d dVar, org.apache.http.cookie.c cVar, int i) {
        o(dVar, cVar.getName(), cVar.getValue(), i);
        if (cVar.m() != null && (cVar instanceof org.apache.http.cookie.a) && ((org.apache.http.cookie.a) cVar).k("path")) {
            dVar.b("; ");
            o(dVar, "$Path", cVar.m(), i);
        }
        if (cVar.p() != null && (cVar instanceof org.apache.http.cookie.a) && ((org.apache.http.cookie.a) cVar).k("domain")) {
            dVar.b("; ");
            o(dVar, "$Domain", cVar.p(), i);
        }
    }

    protected void o(org.apache.http.j0.d dVar, String str, String str2, int i) {
        dVar.b(str);
        dVar.b("=");
        if (str2 != null) {
            if (i <= 0) {
                dVar.b(str2);
                return;
            }
            dVar.a('\"');
            dVar.b(str2);
            dVar.a('\"');
        }
    }

    public String toString() {
        return "rfc2109";
    }

    public y() {
        this((String[]) null, false);
    }

    protected y(boolean z, org.apache.http.cookie.b... bVarArr) {
        super(bVarArr);
        this.f12793b = z;
    }
}
