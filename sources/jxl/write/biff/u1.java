package jxl.write.biff;

import java.util.ArrayList;

/* JADX INFO: compiled from: SSTRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class u1 extends jxl.biff.l0 {
    private static int i = 8216;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f12155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f12156f;
    private byte[] g;
    private int h;

    public u1(int i2, int i3) {
        super(jxl.biff.i0.p);
        this.f12153c = i2;
        this.f12154d = i3;
        this.h = 0;
        this.f12155e = new ArrayList(50);
        this.f12156f = new ArrayList(50);
    }

    public int A(String str) {
        int length = (str.length() * 2) + 3;
        if (this.h >= i - 5) {
            if (str.length() > 0) {
                return str.length();
            }
            return -1;
        }
        this.f12156f.add(new Integer(str.length()));
        int i2 = this.h;
        int i3 = length + i2;
        int i4 = i;
        if (i3 < i4) {
            this.f12155e.add(str);
            this.h += length;
            return 0;
        }
        int i5 = (i4 - 3) - i2;
        if (i5 % 2 != 0) {
            i5--;
        }
        int i6 = i5 / 2;
        this.f12155e.add(str.substring(0, i6));
        this.h += (i6 * 2) + 3;
        return str.length() - i6;
    }

    public int B() {
        return this.h + 8;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        int length = 8;
        byte[] bArr = new byte[this.h + 8];
        this.g = bArr;
        int i2 = 0;
        jxl.biff.d0.a(this.f12153c, bArr, 0);
        jxl.biff.d0.a(this.f12154d, this.g, 4);
        for (String str : this.f12155e) {
            jxl.biff.d0.f(((Integer) this.f12156f.get(i2)).intValue(), this.g, length);
            byte[] bArr2 = this.g;
            bArr2[length + 2] = 1;
            jxl.biff.h0.e(str, bArr2, length + 3);
            length += (str.length() * 2) + 3;
            i2++;
        }
        return this.g;
    }
}
