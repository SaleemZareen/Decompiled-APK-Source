package jxl.biff.formula;

/* JADX INFO: compiled from: FormulaErrorCode.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static u[] f11819c = new u[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f11820d = new u(255, "?");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f11821e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11823b;

    static {
        new u(0, "#NULL!");
        new u(7, "#DIV/0!");
        new u(15, "#VALUE!");
        f11821e = new u(23, "#REF!");
        new u(29, "#NAME?");
        new u(36, "#NUM!");
        new u(42, "#N/A!");
    }

    u(int i, String str) {
        this.f11822a = i;
        this.f11823b = str;
        u[] uVarArr = f11819c;
        u[] uVarArr2 = new u[uVarArr.length + 1];
        System.arraycopy(uVarArr, 0, uVarArr2, 0, uVarArr.length);
        uVarArr2[f11819c.length] = this;
        f11819c = uVarArr2;
    }

    public static u c(int i) {
        u uVar = f11820d;
        int i2 = 0;
        boolean z = false;
        while (true) {
            u[] uVarArr = f11819c;
            if (i2 >= uVarArr.length || z) {
                break;
            }
            if (uVarArr[i2].f11822a == i) {
                uVar = uVarArr[i2];
                z = true;
            }
            i2++;
        }
        return uVar;
    }

    public static u d(String str) {
        u uVar = f11820d;
        if (str != null && str.length() != 0) {
            int i = 0;
            boolean z = false;
            while (true) {
                u[] uVarArr = f11819c;
                if (i >= uVarArr.length || z) {
                    break;
                }
                if (uVarArr[i].f11823b.equals(str)) {
                    uVar = f11819c[i];
                    z = true;
                }
                i++;
            }
        }
        return uVar;
    }

    public int a() {
        return this.f11822a;
    }

    public String b() {
        return this.f11823b;
    }
}
