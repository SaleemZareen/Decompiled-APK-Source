package jxl.biff;

/* JADX INFO: compiled from: CountryCode.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static jxl.common.b f11868c = jxl.common.b.a(n.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static n[] f11869d = new n[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f11870e = new n(1, "US", "USA");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f11871f;
    public static final n g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f11873b;

    static {
        new n(2, "CA", "Canada");
        new n(30, "GR", "Greece");
        new n(31, "NE", "Netherlands");
        new n(32, "BE", "Belgium");
        new n(33, "FR", "France");
        new n(34, "ES", "Spain");
        new n(39, "IT", "Italy");
        new n(41, "CH", "Switzerland");
        f11871f = new n(44, "UK", "United Kingdowm");
        new n(45, "DK", "Denmark");
        new n(46, "SE", "Sweden");
        new n(47, "NO", "Norway");
        new n(49, "DE", "Germany");
        new n(63, "PH", "Philippines");
        new n(86, "CN", "China");
        new n(91, "IN", "India");
        g = new n(65535, "??", "Unknown");
    }

    private n(int i, String str, String str2) {
        this.f11872a = i;
        this.f11873b = str;
        n[] nVarArr = f11869d;
        n[] nVarArr2 = new n[nVarArr.length + 1];
        System.arraycopy(nVarArr, 0, nVarArr2, 0, nVarArr.length);
        nVarArr2[f11869d.length] = this;
        f11869d = nVarArr2;
    }

    public static n b(String str) {
        if (str == null || str.length() != 2) {
            f11868c.e("Please specify two character ISO 3166 country code");
            return f11870e;
        }
        n nVar = g;
        int i = 0;
        while (true) {
            n[] nVarArr = f11869d;
            if (i >= nVarArr.length || nVar != g) {
                break;
            }
            if (nVarArr[i].f11873b.equals(str)) {
                nVar = f11869d[i];
            }
            i++;
        }
        return nVar;
    }

    public String a() {
        return this.f11873b;
    }

    public int c() {
        return this.f11872a;
    }
}
