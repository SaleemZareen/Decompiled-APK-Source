package jxl.write.biff;

/* JADX INFO: compiled from: NameRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class a1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f11995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jxl.biff.e f11997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11998f;
    private int g;
    private boolean h;
    private a[] i;

    /* JADX INFO: compiled from: NameRecord.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f12001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f12002d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f12003e;

        a(int i, int i2, int i3, int i4, int i5) {
            this.f11999a = i4;
            this.f12000b = i2;
            this.f12001c = i5;
            this.f12002d = i3;
            this.f12003e = i;
        }

        byte[] a() {
            byte[] bArr = new byte[10];
            jxl.biff.d0.f(this.f12003e, bArr, 0);
            jxl.biff.d0.f(this.f12000b, bArr, 2);
            jxl.biff.d0.f(this.f12002d, bArr, 4);
            jxl.biff.d0.f(this.f11999a & 255, bArr, 6);
            jxl.biff.d0.f(this.f12001c & 255, bArr, 8);
            return bArr;
        }
    }

    static {
        jxl.common.b.a(a1.class);
    }

    a1(jxl.biff.e eVar, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(jxl.biff.i0.t);
        this.g = 0;
        this.f11997e = eVar;
        this.f11998f = i;
        this.g = z ? 0 : i + 1;
        this.i = new a[]{new a(i2, i3, i4, i5, i6)};
    }

    public int A() {
        return this.f11998f;
    }

    public String getName() {
        return this.f11996d;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        byte[] bArr = this.f11995c;
        if (bArr != null && !this.h) {
            return bArr;
        }
        a[] aVarArr = this.i;
        int length = aVarArr.length > 1 ? (aVarArr.length * 11) + 4 : 11;
        byte[] bArr2 = new byte[length + 15 + (this.f11997e != null ? 1 : this.f11996d.length())];
        this.f11995c = bArr2;
        jxl.biff.d0.f(this.f11997e != null ? 32 : 0, bArr2, 0);
        byte[] bArr3 = this.f11995c;
        bArr3[2] = 0;
        if (this.f11997e != null) {
            bArr3[3] = 1;
        } else {
            bArr3[3] = (byte) this.f11996d.length();
        }
        jxl.biff.d0.f(length, this.f11995c, 4);
        jxl.biff.d0.f(this.g, this.f11995c, 6);
        jxl.biff.d0.f(this.g, this.f11995c, 8);
        jxl.biff.e eVar = this.f11997e;
        if (eVar != null) {
            this.f11995c[15] = (byte) eVar.a();
        } else {
            jxl.biff.h0.a(this.f11996d, this.f11995c, 15);
        }
        int length2 = this.f11997e != null ? 16 : this.f11996d.length() + 15;
        a[] aVarArr2 = this.i;
        if (aVarArr2.length > 1) {
            byte[] bArr4 = this.f11995c;
            int i = length2 + 1;
            bArr4[length2] = 41;
            jxl.biff.d0.f(length - 3, bArr4, i);
            int length3 = i + 2;
            int i2 = 0;
            while (true) {
                a[] aVarArr3 = this.i;
                if (i2 >= aVarArr3.length) {
                    break;
                }
                int i3 = length3 + 1;
                this.f11995c[length3] = 59;
                byte[] bArrA = aVarArr3[i2].a();
                System.arraycopy(bArrA, 0, this.f11995c, i3, bArrA.length);
                length3 = i3 + bArrA.length;
                i2++;
            }
            this.f11995c[length3] = 16;
        } else {
            this.f11995c[length2] = 59;
            byte[] bArrA2 = aVarArr2[0].a();
            System.arraycopy(bArrA2, 0, this.f11995c, length2 + 1, bArrA2.length);
        }
        return this.f11995c;
    }

    a1(jxl.biff.e eVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z) {
        super(jxl.biff.i0.t);
        this.g = 0;
        this.f11997e = eVar;
        this.f11998f = i;
        this.g = z ? 0 : i + 1;
        this.i = new a[]{new a(i2, i3, i4, i5, i6), new a(i2, i7, i8, i9, i10)};
    }
}
