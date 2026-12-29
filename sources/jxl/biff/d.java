package jxl.biff;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: BuiltInFormat.java */
/* JADX INFO: loaded from: classes2.dex */
final class d implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d[] f11647b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11648a;

    static {
        d[] dVarArr = new d[50];
        f11647b = dVarArr;
        dVarArr[0] = new d(BuildConfig.FLAVOR, 0);
        dVarArr[1] = new d("0", 1);
        dVarArr[2] = new d("0.00", 2);
        dVarArr[3] = new d("#,##0", 3);
        dVarArr[4] = new d("#,##0.00", 4);
        dVarArr[5] = new d("($#,##0_);($#,##0)", 5);
        dVarArr[6] = new d("($#,##0_);[Red]($#,##0)", 6);
        dVarArr[7] = new d("($#,##0_);[Red]($#,##0)", 7);
        dVarArr[8] = new d("($#,##0.00_);[Red]($#,##0.00)", 8);
        dVarArr[9] = new d("0%", 9);
        dVarArr[10] = new d("0.00%", 10);
        dVarArr[11] = new d("0.00E+00", 11);
        dVarArr[12] = new d("# ?/?", 12);
        dVarArr[13] = new d("# ??/??", 13);
        dVarArr[14] = new d("dd/mm/yyyy", 14);
        dVarArr[15] = new d("d-mmm-yy", 15);
        dVarArr[16] = new d("d-mmm", 16);
        dVarArr[17] = new d("mmm-yy", 17);
        dVarArr[18] = new d("h:mm AM/PM", 18);
        dVarArr[19] = new d("h:mm:ss AM/PM", 19);
        dVarArr[20] = new d("h:mm", 20);
        dVarArr[21] = new d("h:mm:ss", 21);
        dVarArr[22] = new d("m/d/yy h:mm", 22);
        dVarArr[37] = new d("(#,##0_);(#,##0)", 37);
        dVarArr[38] = new d("(#,##0_);[Red](#,##0)", 38);
        dVarArr[39] = new d("(#,##0.00_);(#,##0.00)", 39);
        dVarArr[40] = new d("(#,##0.00_);[Red](#,##0.00)", 40);
        dVarArr[41] = new d("_(*#,##0_);_(*(#,##0);_(*\"-\"_);(@_)", 41);
        dVarArr[42] = new d("_($*#,##0_);_($*(#,##0);_($*\"-\"_);(@_)", 42);
        dVarArr[43] = new d("_(* #,##0.00_);_(* (#,##0.00);_(* \"-\"??_);(@_)", 43);
        dVarArr[44] = new d("_($* #,##0.00_);_($* (#,##0.00);_($* \"-\"??_);(@_)", 44);
        dVarArr[45] = new d("mm:ss", 45);
        dVarArr[46] = new d("[h]mm:ss", 46);
        dVarArr[47] = new d("mm:ss.0", 47);
        dVarArr[48] = new d("##0.0E+0", 48);
        dVarArr[49] = new d("@", 49);
    }

    private d(String str, int i) {
        this.f11648a = i;
    }

    @Override // jxl.biff.t
    public boolean a() {
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof d) && this.f11648a == ((d) obj).f11648a;
    }

    @Override // jxl.biff.t
    public void g(int i) {
    }

    @Override // jxl.biff.t
    public boolean k() {
        return true;
    }

    @Override // jxl.biff.t
    public int n() {
        return this.f11648a;
    }
}
