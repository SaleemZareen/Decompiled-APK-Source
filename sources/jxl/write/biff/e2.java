package jxl.write.biff;

/* JADX INFO: compiled from: SupbookRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class e2 extends jxl.biff.l0 {
    private static jxl.common.b i = jxl.common.b.a(e2.class);
    public static final b j;
    public static final b k;
    public static final b l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f12039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f12042f;
    private String[] g;
    private jxl.j h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SupbookRecord.java */
    static class b {
        private b() {
        }
    }

    static {
        j = new b();
        k = new b();
        l = new b();
    }

    public e2() {
        super(jxl.biff.i0.f11858f);
        this.f12039c = l;
    }

    private void G() {
        this.f12040d = new byte[]{1, 0, 1, 58};
    }

    private void H() {
        int i2 = 0;
        int length = 0;
        for (int i3 = 0; i3 < this.f12041e; i3++) {
            length += this.g[i3].length();
        }
        byte[] bArrA = jxl.biff.w.a(this.f12042f, this.h);
        int length2 = bArrA.length + 6;
        int i4 = this.f12041e;
        byte[] bArr = new byte[length2 + (i4 * 3) + (length * 2)];
        this.f12040d = bArr;
        jxl.biff.d0.f(i4, bArr, 0);
        jxl.biff.d0.f(bArrA.length + 1, this.f12040d, 2);
        byte[] bArr2 = this.f12040d;
        bArr2[4] = 0;
        bArr2[5] = 1;
        System.arraycopy(bArrA, 0, bArr2, 6, bArrA.length);
        int length3 = bArrA.length + 4 + 2;
        while (true) {
            String[] strArr = this.g;
            if (i2 >= strArr.length) {
                return;
            }
            jxl.biff.d0.f(strArr[i2].length(), this.f12040d, length3);
            byte[] bArr3 = this.f12040d;
            bArr3[length3 + 2] = 1;
            jxl.biff.h0.e(this.g[i2], bArr3, length3 + 3);
            length3 += (this.g[i2].length() * 2) + 3;
            i2++;
        }
    }

    private void I() {
        byte[] bArr = new byte[4];
        this.f12040d = bArr;
        jxl.biff.d0.f(this.f12041e, bArr, 0);
        byte[] bArr2 = this.f12040d;
        bArr2[2] = 1;
        bArr2[3] = 4;
        this.f12039c = j;
    }

    void A(int i2) {
        jxl.common.a.a(this.f12039c == j);
        this.f12041e = i2;
        I();
    }

    public String B() {
        return this.f12042f;
    }

    public int C() {
        return this.f12041e;
    }

    public int D(String str) {
        String[] strArr;
        int i2 = 0;
        boolean z = false;
        while (true) {
            strArr = this.g;
            if (i2 >= strArr.length || z) {
                break;
            }
            if (strArr[i2].equals(str)) {
                z = true;
            }
            i2++;
        }
        if (z) {
            return 0;
        }
        String[] strArr2 = new String[strArr.length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[this.g.length] = str;
        this.g = strArr2;
        return strArr2.length - 1;
    }

    public String E(int i2) {
        return this.g[i2];
    }

    public b F() {
        return this.f12039c;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        b bVar = this.f12039c;
        if (bVar == j) {
            I();
        } else if (bVar == k) {
            H();
        } else if (bVar == l) {
            G();
        } else {
            i.e("unsupported supbook type - defaulting to internal");
            I();
        }
        return this.f12040d;
    }

    public e2(int i2, jxl.j jVar) {
        super(jxl.biff.i0.f11858f);
        this.f12041e = i2;
        this.f12039c = j;
        this.h = jVar;
    }

    public e2(String str, jxl.j jVar) {
        super(jxl.biff.i0.f11858f);
        this.f12042f = str;
        this.f12041e = 1;
        this.g = new String[0];
        this.h = jVar;
        this.f12039c = k;
    }
}
