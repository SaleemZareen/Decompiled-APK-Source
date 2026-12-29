package jxl.write.biff;

/* JADX INFO: compiled from: PasswordRecord.java */
/* JADX INFO: loaded from: classes2.dex */
class h1 extends jxl.biff.l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f12057c;

    public h1(String str) {
        super(jxl.biff.i0.Y);
        if (str == null) {
            byte[] bArr = new byte[2];
            this.f12057c = bArr;
            jxl.biff.d0.f(0, bArr, 0);
            return;
        }
        byte[] bytes = str.getBytes();
        int i = 0;
        int iA = 0;
        while (i < bytes.length) {
            byte b2 = bytes[i];
            i++;
            iA ^= A(b2, i);
        }
        int length = (bytes.length ^ iA) ^ 52811;
        byte[] bArr2 = new byte[2];
        this.f12057c = bArr2;
        jxl.biff.d0.f(length, bArr2, 0);
    }

    private int A(int i, int i2) {
        int i3 = i & 32767;
        while (i2 > 0) {
            i3 = (i3 & 16384) != 0 ? ((i3 << 1) & 32767) + 1 : (i3 << 1) & 32767;
            i2--;
        }
        return i3;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        return this.f12057c;
    }

    public h1(int i) {
        super(jxl.biff.i0.Y);
        byte[] bArr = new byte[2];
        this.f12057c = bArr;
        jxl.biff.d0.f(i, bArr, 0);
    }
}
