package jxl.biff;

/* JADX INFO: compiled from: IntegerHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {
    public static void a(int i, byte[] bArr, int i2) {
        byte[] bArrB = b(i);
        bArr[i2] = bArrB[0];
        bArr[i2 + 1] = bArrB[1];
        bArr[i2 + 2] = bArrB[2];
        bArr[i2 + 3] = bArrB[3];
    }

    public static byte[] b(int i) {
        byte[] bArr = new byte[4];
        f(65535 & i, bArr, 0);
        f((i & (-65536)) >> 16, bArr, 2);
        return bArr;
    }

    public static int c(byte b2, byte b3) {
        return (b2 & 255) | ((b3 & 255) << 8);
    }

    public static int d(byte b2, byte b3, byte b4, byte b5) {
        return c(b2, b3) | (c(b4, b5) << 16);
    }

    public static short e(byte b2, byte b3) {
        return (short) (((short) (b2 & 255)) | (((short) (b3 & 255)) << 8));
    }

    public static void f(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i & 255);
        bArr[i2 + 1] = (byte) ((i & 65280) >> 8);
    }
}
