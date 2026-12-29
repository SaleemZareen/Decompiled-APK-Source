package jxl.k;

/* JADX INFO: compiled from: Pattern.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static k[] f11971b = new k[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f11972c = new k(0, "None");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11973a;

    static {
        new k(1, "Solid");
        new k(2, "Gray 50%");
        new k(3, "Gray 75%");
        new k(4, "Gray 25%");
        new k(5, "Pattern 1");
        new k(6, "Pattern 2");
        new k(7, "Pattern 3");
        new k(8, "Pattern 4");
        new k(9, "Pattern 5");
        new k(10, "Pattern 6");
        new k(11, "Pattern 7");
        new k(12, "Pattern 8");
        new k(13, "Pattern 9");
        new k(14, "Pattern 10");
        new k(15, "Pattern 11");
        new k(16, "Pattern 12");
        new k(17, "Pattern 13");
        new k(18, "Pattern 14");
    }

    protected k(int i, String str) {
        this.f11973a = i;
        k[] kVarArr = f11971b;
        k[] kVarArr2 = new k[kVarArr.length + 1];
        f11971b = kVarArr2;
        System.arraycopy(kVarArr, 0, kVarArr2, 0, kVarArr.length);
        f11971b[kVarArr.length] = this;
    }

    public int a() {
        return this.f11973a;
    }
}
