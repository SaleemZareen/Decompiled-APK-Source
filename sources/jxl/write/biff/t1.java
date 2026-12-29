package jxl.write.biff;

import java.util.ArrayList;

/* JADX INFO: compiled from: SSTContinueRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class t1 extends jxl.biff.l0 {
    private static int j = 8224;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f12145f;
    private ArrayList g;
    private byte[] h;
    private int i;

    public t1() {
        super(jxl.biff.i0.r);
        this.i = 0;
        this.f12145f = new ArrayList(50);
        this.g = new ArrayList(50);
    }

    public int A(String str) {
        int length = (str.length() * 2) + 3;
        if (this.i >= j - 5) {
            return str.length();
        }
        this.g.add(new Integer(str.length()));
        int i = this.i;
        int i2 = length + i;
        int i3 = j;
        if (i2 < i3) {
            this.f12145f.add(str);
            this.i += length;
            return 0;
        }
        int i4 = (i3 - 3) - i;
        if (i4 % 2 != 0) {
            i4--;
        }
        int i5 = i4 / 2;
        this.f12145f.add(str.substring(0, i5));
        this.i += (i5 * 2) + 3;
        return str.length() - i5;
    }

    public int B() {
        return this.i;
    }

    public int C(String str, boolean z) {
        this.f12143d = z;
        this.f12144e = str.length();
        int length = !this.f12143d ? (str.length() * 2) + 1 : (str.length() * 2) + 3;
        int i = j;
        if (length <= i) {
            this.f12142c = str;
            this.i += length;
            return 0;
        }
        int i2 = (this.f12143d ? i - 4 : i - 2) / 2;
        this.f12142c = str.substring(0, i2);
        this.i = j - 1;
        return str.length() - i2;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        int i;
        byte[] bArr = new byte[this.i];
        this.h = bArr;
        int i2 = 0;
        if (this.f12143d) {
            jxl.biff.d0.f(this.f12144e, bArr, 0);
            this.h[2] = 1;
            i = 3;
        } else {
            bArr[0] = 1;
            i = 1;
        }
        jxl.biff.h0.e(this.f12142c, this.h, i);
        int length = i + (this.f12142c.length() * 2);
        for (String str : this.f12145f) {
            jxl.biff.d0.f(((Integer) this.g.get(i2)).intValue(), this.h, length);
            byte[] bArr2 = this.h;
            bArr2[length + 2] = 1;
            jxl.biff.h0.e(str, bArr2, length + 3);
            length += (str.length() * 2) + 3;
            i2++;
        }
        return this.h;
    }
}
