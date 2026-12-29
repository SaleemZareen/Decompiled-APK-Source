package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.apache.http.cookie.MalformedCookieException;

/* JADX INFO: compiled from: CookieSpecBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends b {
    public p() {
    }

    protected static String i(org.apache.http.cookie.f fVar) {
        return fVar.a();
    }

    protected static String j(org.apache.http.cookie.f fVar) {
        String strB = fVar.b();
        int iLastIndexOf = strB.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            return strB;
        }
        if (iLastIndexOf == 0) {
            iLastIndexOf = 1;
        }
        return strB.substring(0, iLastIndexOf);
    }

    @Override // org.apache.http.cookie.h
    public void a(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        Iterator<org.apache.http.cookie.d> it = h().iterator();
        while (it.hasNext()) {
            it.next().a(cVar, fVar);
        }
    }

    @Override // org.apache.http.cookie.h
    public boolean b(org.apache.http.cookie.c cVar, org.apache.http.cookie.f fVar) {
        org.apache.http.j0.a.i(cVar, "Cookie");
        org.apache.http.j0.a.i(fVar, "Cookie origin");
        Iterator<org.apache.http.cookie.d> it = h().iterator();
        while (it.hasNext()) {
            if (!it.next().b(cVar, fVar)) {
                return false;
            }
        }
        return true;
    }

    protected List<org.apache.http.cookie.c> k(org.apache.http.e[] eVarArr, org.apache.http.cookie.f fVar) throws MalformedCookieException {
        ArrayList arrayList = new ArrayList(eVarArr.length);
        for (org.apache.http.e eVar : eVarArr) {
            String name = eVar.getName();
            String value = eVar.getValue();
            if (name != null && !name.isEmpty()) {
                d dVar = new d(name, value);
                dVar.i(j(fVar));
                dVar.e(i(fVar));
                org.apache.http.u[] uVarArrE = eVar.e();
                for (int length = uVarArrE.length - 1; length >= 0; length--) {
                    org.apache.http.u uVar = uVarArrE[length];
                    String lowerCase = uVar.getName().toLowerCase(Locale.ROOT);
                    dVar.y(lowerCase, uVar.getValue());
                    org.apache.http.cookie.d dVarG = g(lowerCase);
                    if (dVarG != null) {
                        dVarG.c(dVar, uVar.getValue());
                    }
                }
                arrayList.add(dVar);
            }
        }
        return arrayList;
    }

    protected p(org.apache.http.cookie.b... bVarArr) {
        super(bVarArr);
    }
}
