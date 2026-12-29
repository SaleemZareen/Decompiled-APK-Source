package jxl.biff.drawing;

/* JADX INFO: compiled from: EscherRecordType.java */
/* JADX INFO: loaded from: classes2.dex */
final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static v[] f11746b = new v[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final v f11747c = new v(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v f11748d = new v(61440);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v f11749e = new v(61441);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v f11750f = new v(61442);
    public static final v g = new v(61443);
    public static final v h = new v(61444);
    public static final v i = new v(61446);
    public static final v j = new v(61447);
    public static final v k = new v(61448);
    public static final v l = new v(61449);
    public static final v m = new v(61450);
    public static final v n = new v(61451);
    public static final v o = new v(61456);
    public static final v p = new v(61457);
    public static final v q = new v(61453);
    public static final v r = new v(61726);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11751a;

    private v(int i2) {
        this.f11751a = i2;
        v[] vVarArr = f11746b;
        v[] vVarArr2 = new v[vVarArr.length + 1];
        System.arraycopy(vVarArr, 0, vVarArr2, 0, vVarArr.length);
        vVarArr2[f11746b.length] = this;
        f11746b = vVarArr2;
    }

    public static v a(int i2) {
        v vVar = f11747c;
        int i3 = 0;
        while (true) {
            v[] vVarArr = f11746b;
            if (i3 >= vVarArr.length) {
                return vVar;
            }
            if (i2 == vVarArr[i3].f11751a) {
                return vVarArr[i3];
            }
            i3++;
        }
    }

    public int b() {
        return this.f11751a;
    }
}
