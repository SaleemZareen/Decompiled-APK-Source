package jxl.biff.drawing;

import jxl.biff.l0;

/* JADX INFO: compiled from: ObjRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class a0 extends l0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f11651f;
    public static final a g;
    public static final a h;
    public static final a i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f11652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11654e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ObjRecord.java */
    static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static a[] f11655c = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f11657b;

        a(int i, String str) {
            this.f11656a = i;
            this.f11657b = str;
            a[] aVarArr = f11655c;
            a[] aVarArr2 = new a[aVarArr.length + 1];
            f11655c = aVarArr2;
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            f11655c[aVarArr.length] = this;
        }

        public String toString() {
            return this.f11657b;
        }
    }

    static {
        jxl.common.b.a(a0.class);
        new a(0, "Group");
        new a(1, "Line");
        new a(2, "Rectangle");
        new a(3, "Oval");
        new a(4, "Arc");
        f11651f = new a(5, "Chart");
        new a(6, "Text");
        new a(7, "Button");
        g = new a(8, "Picture");
        new a(9, "Polygon");
        new a(11, "Checkbox");
        new a(12, "Option");
        new a(13, "Edit Box");
        new a(14, "Label");
        new a(15, "Dialogue Box");
        new a(16, "Spin Box");
        new a(17, "Scrollbar");
        new a(18, "List Box");
        new a(19, "Group Box");
        h = new a(20, "Combo Box");
        new a(30, "MS Office Drawing");
        new a(20, "Form Combo Box");
        i = new a(25, "Excel Note");
        new a(255, "Unknown");
    }

    a0(int i2, a aVar) {
        super(jxl.biff.i0.w0);
        this.f11654e = i2;
        this.f11652c = aVar;
    }

    private byte[] A() {
        byte[] bArr = new byte[70];
        jxl.biff.d0.f(21, bArr, 0);
        jxl.biff.d0.f(18, bArr, 2);
        jxl.biff.d0.f(this.f11652c.f11656a, bArr, 4);
        jxl.biff.d0.f(this.f11654e, bArr, 6);
        jxl.biff.d0.f(0, bArr, 8);
        jxl.biff.d0.f(12, bArr, 22);
        jxl.biff.d0.f(20, bArr, 24);
        bArr[36] = 1;
        bArr[38] = 4;
        bArr[42] = 16;
        bArr[46] = 19;
        bArr[48] = -18;
        bArr[49] = 31;
        bArr[52] = 4;
        bArr[56] = 1;
        bArr[57] = 6;
        bArr[60] = 2;
        bArr[62] = 8;
        bArr[64] = 64;
        jxl.biff.d0.f(0, bArr, 66);
        jxl.biff.d0.f(0, bArr, 68);
        return bArr;
    }

    private byte[] B() {
        byte[] bArr = new byte[52];
        jxl.biff.d0.f(21, bArr, 0);
        jxl.biff.d0.f(18, bArr, 2);
        jxl.biff.d0.f(this.f11652c.f11656a, bArr, 4);
        jxl.biff.d0.f(this.f11654e, bArr, 6);
        jxl.biff.d0.f(16401, bArr, 8);
        jxl.biff.d0.f(13, bArr, 22);
        jxl.biff.d0.f(22, bArr, 24);
        jxl.biff.d0.f(0, bArr, 48);
        jxl.biff.d0.f(0, bArr, 50);
        return bArr;
    }

    private byte[] C() {
        byte[] bArr = new byte[38];
        jxl.biff.d0.f(21, bArr, 0);
        jxl.biff.d0.f(18, bArr, 2);
        jxl.biff.d0.f(this.f11652c.f11656a, bArr, 4);
        jxl.biff.d0.f(this.f11654e, bArr, 6);
        jxl.biff.d0.f(24593, bArr, 8);
        jxl.biff.d0.f(7, bArr, 22);
        jxl.biff.d0.f(2, bArr, 24);
        jxl.biff.d0.f(65535, bArr, 26);
        jxl.biff.d0.f(8, bArr, 28);
        jxl.biff.d0.f(2, bArr, 30);
        jxl.biff.d0.f(1, bArr, 32);
        jxl.biff.d0.f(0, bArr, 34);
        jxl.biff.d0.f(0, bArr, 36);
        return bArr;
    }

    @Override // jxl.biff.f0
    public jxl.read.biff.c x() {
        return super.x();
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        if (this.f11653d) {
            x().a();
            throw null;
        }
        a aVar = this.f11652c;
        if (aVar == g || aVar == f11651f) {
            return C();
        }
        if (aVar == i) {
            return B();
        }
        if (aVar == h) {
            return A();
        }
        jxl.common.a.a(false);
        return null;
    }
}
