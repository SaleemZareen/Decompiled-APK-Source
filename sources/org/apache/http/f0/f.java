package org.apache.http.f0;

import java.util.ArrayList;
import java.util.BitSet;
import org.apache.http.ParseException;

/* JADX INFO: compiled from: BasicHeaderValueParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f12599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BitSet f12600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BitSet f12601d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f12602a = v.f12616a;

    static {
        new f();
        f12599b = new f();
        f12600c = v.a(61, 59, 44);
        f12601d = v.a(59, 44);
    }

    public static org.apache.http.e[] e(String str, r rVar) throws ParseException {
        org.apache.http.j0.a.i(str, "Value");
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(str.length());
        dVar.b(str);
        u uVar = new u(0, str.length());
        if (rVar == null) {
            rVar = f12599b;
        }
        return rVar.a(dVar, uVar);
    }

    @Override // org.apache.http.f0.r
    public org.apache.http.e[] a(org.apache.http.j0.d dVar, u uVar) {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        ArrayList arrayList = new ArrayList();
        while (!uVar.a()) {
            org.apache.http.e eVarB = b(dVar, uVar);
            if (eVarB.getName().length() != 0 || eVarB.getValue() != null) {
                arrayList.add(eVarB);
            }
        }
        return (org.apache.http.e[]) arrayList.toArray(new org.apache.http.e[arrayList.size()]);
    }

    @Override // org.apache.http.f0.r
    public org.apache.http.e b(org.apache.http.j0.d dVar, u uVar) {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        org.apache.http.u uVarF = f(dVar, uVar);
        return c(uVarF.getName(), uVarF.getValue(), (uVar.a() || dVar.charAt(uVar.b() + (-1)) == ',') ? null : g(dVar, uVar));
    }

    protected org.apache.http.e c(String str, String str2, org.apache.http.u[] uVarArr) {
        return new c(str, str2, uVarArr);
    }

    protected org.apache.http.u d(String str, String str2) {
        return new l(str, str2);
    }

    public org.apache.http.u f(org.apache.http.j0.d dVar, u uVar) {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        String strF = this.f12602a.f(dVar, uVar, f12600c);
        if (uVar.a()) {
            return new l(strF, null);
        }
        char cCharAt = dVar.charAt(uVar.b());
        uVar.d(uVar.b() + 1);
        if (cCharAt != '=') {
            return d(strF, null);
        }
        String strG = this.f12602a.g(dVar, uVar, f12601d);
        if (!uVar.a()) {
            uVar.d(uVar.b() + 1);
        }
        return d(strF, strG);
    }

    public org.apache.http.u[] g(org.apache.http.j0.d dVar, u uVar) {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        org.apache.http.j0.a.i(uVar, "Parser cursor");
        this.f12602a.h(dVar, uVar);
        ArrayList arrayList = new ArrayList();
        while (!uVar.a()) {
            arrayList.add(f(dVar, uVar));
            if (dVar.charAt(uVar.b() - 1) == ',') {
                break;
            }
        }
        return (org.apache.http.u[]) arrayList.toArray(new org.apache.http.u[arrayList.size()]);
    }
}
