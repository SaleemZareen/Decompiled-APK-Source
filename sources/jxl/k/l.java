package jxl.k;

/* JADX INFO: compiled from: ScriptStyle.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l[] f11974b = new l[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f11975c = new l(0, "normal");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11976a;

    static {
        new l(1, "super");
        new l(2, "sub");
    }

    protected l(int i, String str) {
        this.f11976a = i;
        l[] lVarArr = f11974b;
        l[] lVarArr2 = new l[lVarArr.length + 1];
        f11974b = lVarArr2;
        System.arraycopy(lVarArr, 0, lVarArr2, 0, lVarArr.length);
        f11974b[lVarArr.length] = this;
    }

    public static l a(int i) {
        int i2 = 0;
        while (true) {
            l[] lVarArr = f11974b;
            if (i2 >= lVarArr.length) {
                return f11975c;
            }
            if (lVarArr[i2].b() == i) {
                return f11974b[i2];
            }
            i2++;
        }
    }

    public int b() {
        return this.f11976a;
    }
}
