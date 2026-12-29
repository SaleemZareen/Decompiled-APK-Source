package jxl.k;

/* JADX INFO: compiled from: Alignment.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a[] f11944b = new a[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f11945c = new a(0, "general");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11946a;

    static {
        new a(1, "left");
        new a(2, "centre");
        new a(3, "right");
        new a(4, "fill");
        new a(5, "justify");
    }

    protected a(int i, String str) {
        this.f11946a = i;
        a[] aVarArr = f11944b;
        a[] aVarArr2 = new a[aVarArr.length + 1];
        f11944b = aVarArr2;
        System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
        f11944b[aVarArr.length] = this;
    }

    public int a() {
        return this.f11946a;
    }
}
