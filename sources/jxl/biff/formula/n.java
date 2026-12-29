package jxl.biff.formula;

/* JADX INFO: compiled from: ColumnRange.java */
/* JADX INFO: loaded from: classes2.dex */
class n extends c {
    static {
        jxl.common.b.a(n.class);
    }

    n() {
    }

    @Override // jxl.biff.formula.c, jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        jxl.biff.i.g(j(), stringBuffer);
        stringBuffer.append(':');
        jxl.biff.i.g(k(), stringBuffer);
    }

    n(String str) {
        int iIndexOf = str.indexOf(":");
        jxl.common.a.a(iIndexOf != -1);
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        m(jxl.biff.i.f(strSubstring), jxl.biff.i.f(strSubstring2), 0, 65535, jxl.biff.i.j(strSubstring), jxl.biff.i.j(strSubstring2), false, false);
    }
}
