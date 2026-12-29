package jxl.k;

/* JADX INFO: compiled from: UnderlineStyle.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static m[] f11977b = new m[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f11978c = new m(0, "none");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f11979d = new m(1, "single");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11980a;

    static {
        new m(2, "double");
        new m(33, "single accounting");
        new m(34, "double accounting");
    }

    protected m(int i, String str) {
        this.f11980a = i;
        m[] mVarArr = f11977b;
        m[] mVarArr2 = new m[mVarArr.length + 1];
        f11977b = mVarArr2;
        System.arraycopy(mVarArr, 0, mVarArr2, 0, mVarArr.length);
        f11977b[mVarArr.length] = this;
    }

    public static m a(int i) {
        int i2 = 0;
        while (true) {
            m[] mVarArr = f11977b;
            if (i2 >= mVarArr.length) {
                return f11978c;
            }
            if (mVarArr[i2].b() == i) {
                return f11977b[i2];
            }
            i2++;
        }
    }

    public int b() {
        return this.f11980a;
    }
}
