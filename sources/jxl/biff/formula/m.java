package jxl.biff.formula;

/* JADX INFO: compiled from: ColumnRange3d.java */
/* JADX INFO: loaded from: classes2.dex */
class m extends b {
    private t o;
    private int p;

    static {
        jxl.common.b.a(m.class);
    }

    m(String str, t tVar) throws FormulaException {
        super(tVar);
        this.o = tVar;
        int iLastIndexOf = str.lastIndexOf(":");
        jxl.common.a.a(iLastIndexOf != -1);
        str.substring(0, iLastIndexOf);
        String strSubstring = str.substring(iLastIndexOf + 1);
        int iIndexOf = str.indexOf(33);
        int iF = jxl.biff.i.f(str.substring(iIndexOf + 1, iLastIndexOf));
        String strSubstring2 = str.substring(0, iIndexOf);
        strSubstring2.lastIndexOf(93);
        if (strSubstring2.charAt(0) == '\'' && strSubstring2.charAt(strSubstring2.length() - 1) == '\'') {
            strSubstring2 = strSubstring2.substring(1, strSubstring2.length() - 1);
        }
        int iE = tVar.e(strSubstring2);
        this.p = iE;
        if (iE < 0) {
            throw new FormulaException(FormulaException.k, strSubstring2);
        }
        m(this.p, iF, jxl.biff.i.f(strSubstring), 0, 65535, true, true, true, true);
    }

    @Override // jxl.biff.formula.b, jxl.biff.formula.r0
    public void c(StringBuffer stringBuffer) {
        stringBuffer.append('\'');
        stringBuffer.append(this.o.c(this.p));
        stringBuffer.append('\'');
        stringBuffer.append('!');
        jxl.biff.i.g(j(), stringBuffer);
        stringBuffer.append(':');
        jxl.biff.i.g(k(), stringBuffer);
    }
}
