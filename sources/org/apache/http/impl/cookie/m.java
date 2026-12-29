package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: BrowserCompatSpec.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class m extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f12780b = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z"};

    /* JADX INFO: compiled from: BrowserCompatSpec.java */
    class a extends i {
        a() {
        }

        @Override // org.apache.http.impl.cookie.i, org.apache.http.cookie.d
        public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(String[] strArr, n.a aVar) {
        org.apache.http.cookie.b[] bVarArr = new org.apache.http.cookie.b[7];
        bVarArr[0] = new o();
        bVarArr[1] = new f();
        bVarArr[2] = aVar == n.a.SECURITYLEVEL_IE_MEDIUM ? new a() : new i();
        bVarArr[3] = new h();
        bVarArr[4] = new j();
        bVarArr[5] = new e();
        bVarArr[6] = new g(strArr != null ? (String[]) strArr.clone() : f12780b);
        super(bVarArr);
    }

    private static boolean l(String str) {
        return str != null && str.startsWith("\"") && str.endsWith("\"");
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
        org.apache.http.e[] eVarArrA = dVar.a();
        boolean z = false;
        boolean z2 = false;
        for (org.apache.http.e eVar : eVarArrA) {
            if (eVar.c("version") != null) {
                z2 = true;
            }
            if (eVar.c("expires") != null) {
                z = true;
            }
        }
        if (!z && z2) {
            return k(eVarArrA, fVar);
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
        org.apache.http.e eVarA = uVar2.a(dVar2, uVar);
        String name = eVarA.getName();
        String value2 = eVarA.getValue();
        if (name == null || name.isEmpty()) {
            throw new MalformedCookieException("Cookie name may not be empty");
        }
        d dVar3 = new d(name, value2);
        dVar3.i(p.j(fVar));
        dVar3.e(p.i(fVar));
        org.apache.http.u[] uVarArrE = eVarA.e();
        for (int length = uVarArrE.length - 1; length >= 0; length--) {
            org.apache.http.u uVar3 = uVarArrE[length];
            String lowerCase = uVar3.getName().toLowerCase(Locale.ROOT);
            dVar3.y(lowerCase, uVar3.getValue());
            org.apache.http.cookie.d dVarG = g(lowerCase);
            if (dVarG != null) {
                dVarG.c(dVar3, uVar3.getValue());
            }
        }
        if (z) {
            dVar3.g(0);
        }
        return Collections.singletonList(dVar3);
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
            String name = cVar.getName();
            String value = cVar.getValue();
            if (cVar.d() <= 0 || l(value)) {
                dVar.b(name);
                dVar.b("=");
                if (value != null) {
                    dVar.b(value);
                }
            } else {
                org.apache.http.f0.e.f12598a.e(dVar, new org.apache.http.f0.c(name, value), false);
            }
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new org.apache.http.f0.p(dVar));
        return arrayList;
    }

    public String toString() {
        return "compatibility";
    }
}
