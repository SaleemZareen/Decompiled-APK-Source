package org.apache.http.f0;

/* JADX INFO: compiled from: BasicHeaderValueFormatter.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f12598a = new e();

    protected void a(org.apache.http.j0.d dVar, String str, boolean z) {
        if (!z) {
            for (int i = 0; i < str.length() && !z; i++) {
                z = h(str.charAt(i));
            }
        }
        if (z) {
            dVar.a('\"');
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (i(cCharAt)) {
                dVar.a('\\');
            }
            dVar.a(cCharAt);
        }
        if (z) {
            dVar.a('\"');
        }
    }

    protected int b(org.apache.http.e eVar) {
        if (eVar == null) {
            return 0;
        }
        int length = eVar.getName().length();
        String value = eVar.getValue();
        if (value != null) {
            length += value.length() + 3;
        }
        int iD = eVar.d();
        if (iD > 0) {
            for (int i = 0; i < iD; i++) {
                length += c(eVar.a(i)) + 2;
            }
        }
        return length;
    }

    protected int c(org.apache.http.u uVar) {
        if (uVar == null) {
            return 0;
        }
        int length = uVar.getName().length();
        String value = uVar.getValue();
        return value != null ? length + value.length() + 3 : length;
    }

    protected int d(org.apache.http.u[] uVarArr) {
        if (uVarArr == null || uVarArr.length < 1) {
            return 0;
        }
        int length = (uVarArr.length - 1) * 2;
        for (org.apache.http.u uVar : uVarArr) {
            length += c(uVar);
        }
        return length;
    }

    public org.apache.http.j0.d e(org.apache.http.j0.d dVar, org.apache.http.e eVar, boolean z) {
        org.apache.http.j0.a.i(eVar, "Header element");
        int iB = b(eVar);
        if (dVar == null) {
            dVar = new org.apache.http.j0.d(iB);
        } else {
            dVar.i(iB);
        }
        dVar.b(eVar.getName());
        String value = eVar.getValue();
        if (value != null) {
            dVar.a('=');
            a(dVar, value, z);
        }
        int iD = eVar.d();
        if (iD > 0) {
            for (int i = 0; i < iD; i++) {
                dVar.b("; ");
                f(dVar, eVar.a(i), z);
            }
        }
        return dVar;
    }

    public org.apache.http.j0.d f(org.apache.http.j0.d dVar, org.apache.http.u uVar, boolean z) {
        org.apache.http.j0.a.i(uVar, "Name / value pair");
        int iC = c(uVar);
        if (dVar == null) {
            dVar = new org.apache.http.j0.d(iC);
        } else {
            dVar.i(iC);
        }
        dVar.b(uVar.getName());
        String value = uVar.getValue();
        if (value != null) {
            dVar.a('=');
            a(dVar, value, z);
        }
        return dVar;
    }

    public org.apache.http.j0.d g(org.apache.http.j0.d dVar, org.apache.http.u[] uVarArr, boolean z) {
        org.apache.http.j0.a.i(uVarArr, "Header parameter array");
        int iD = d(uVarArr);
        if (dVar == null) {
            dVar = new org.apache.http.j0.d(iD);
        } else {
            dVar.i(iD);
        }
        for (int i = 0; i < uVarArr.length; i++) {
            if (i > 0) {
                dVar.b("; ");
            }
            f(dVar, uVarArr[i], z);
        }
        return dVar;
    }

    protected boolean h(char c2) {
        return " ;,:@()<>\\\"/[]?={}\t".indexOf(c2) >= 0;
    }

    protected boolean i(char c2) {
        return "\"\\".indexOf(c2) >= 0;
    }
}
