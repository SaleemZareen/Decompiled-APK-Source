package jxl.k;

/* JADX INFO: compiled from: VerticalAlignment.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static n[] f11981b = new n[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static n f11982c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11983a;

    static {
        new n(0, "top");
        new n(1, "centre");
        f11982c = new n(2, "bottom");
        new n(3, "Justify");
    }

    protected n(int i, String str) {
        this.f11983a = i;
        n[] nVarArr = f11981b;
        n[] nVarArr2 = new n[nVarArr.length + 1];
        f11981b = nVarArr2;
        System.arraycopy(nVarArr, 0, nVarArr2, 0, nVarArr.length);
        f11981b[nVarArr.length] = this;
    }

    public int a() {
        return this.f11983a;
    }
}
