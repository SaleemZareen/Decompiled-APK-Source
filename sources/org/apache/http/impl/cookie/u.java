package org.apache.http.impl.cookie;

import java.util.ArrayList;
import java.util.BitSet;
import org.apache.http.ParseException;

/* JADX INFO: compiled from: NetscapeDraftHeaderParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f12787b = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BitSet f12788c = org.apache.http.f0.v.a(61, 59);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BitSet f12789d = org.apache.http.f0.v.a(59);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.http.f0.v f12790a = org.apache.http.f0.v.f12616a;

    private org.apache.http.u b(org.apache.http.j0.d dVar, org.apache.http.f0.u uVar) {
        String strF = this.f12790a.f(dVar, uVar, f12788c);
        if (uVar.a()) {
            return new org.apache.http.f0.l(strF, null);
        }
        char cCharAt = dVar.charAt(uVar.b());
        uVar.d(uVar.b() + 1);
        if (cCharAt != '=') {
            return new org.apache.http.f0.l(strF, null);
        }
        String strF2 = this.f12790a.f(dVar, uVar, f12789d);
        if (!uVar.a()) {
            uVar.d(uVar.b() + 1);
        }
        return new org.apache.http.f0.l(strF, strF2);
    }

    public org.apache.http.e a(org.apache.http.j0.d dVar, org.apache.http.f0.u uVar) throws ParseException {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        org.apache.http.u uVarB = b(dVar, uVar);
        ArrayList arrayList = new ArrayList();
        while (!uVar.a()) {
            arrayList.add(b(dVar, uVar));
        }
        return new org.apache.http.f0.c(uVarB.getName(), uVarB.getValue(), (org.apache.http.u[]) arrayList.toArray(new org.apache.http.u[arrayList.size()]));
    }
}
