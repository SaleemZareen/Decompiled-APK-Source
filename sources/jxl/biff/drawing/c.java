package jxl.biff.drawing;

/* JADX INFO: compiled from: BlipType.java */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c[] f11670b = new c[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f11671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f11672d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11673a;

    static {
        new c(0, "Error");
        f11671c = new c(1, "Unknown");
        new c(2, "EMF");
        new c(3, "WMF");
        new c(4, "PICT");
        new c(5, "JPEG");
        f11672d = new c(6, "PNG");
        new c(7, "DIB");
        new c(32, "FIRST");
        new c(255, "LAST");
    }

    private c(int i, String str) {
        this.f11673a = i;
        c[] cVarArr = f11670b;
        c[] cVarArr2 = new c[cVarArr.length + 1];
        System.arraycopy(cVarArr, 0, cVarArr2, 0, cVarArr.length);
        cVarArr2[f11670b.length] = this;
        f11670b = cVarArr2;
    }

    public static c a(int i) {
        c cVar = f11671c;
        int i2 = 0;
        while (true) {
            c[] cVarArr = f11670b;
            if (i2 >= cVarArr.length) {
                return cVar;
            }
            if (cVarArr[i2].f11673a == i) {
                return cVarArr[i2];
            }
            i2++;
        }
    }

    public int b() {
        return this.f11673a;
    }
}
