package jxl.biff;

/* JADX INFO: compiled from: DoubleHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {
    public static void a(double d2, byte[] bArr, int i) {
        long jDoubleToLongBits = Double.doubleToLongBits(d2);
        bArr[i] = (byte) (255 & jDoubleToLongBits);
        bArr[i + 1] = (byte) ((65280 & jDoubleToLongBits) >> 8);
        bArr[i + 2] = (byte) ((16711680 & jDoubleToLongBits) >> 16);
        bArr[i + 3] = (byte) (((-16777216) & jDoubleToLongBits) >> 24);
        bArr[i + 4] = (byte) ((1095216660480L & jDoubleToLongBits) >> 32);
        bArr[i + 5] = (byte) ((280375465082880L & jDoubleToLongBits) >> 40);
        bArr[i + 6] = (byte) ((71776119061217280L & jDoubleToLongBits) >> 48);
        bArr[i + 7] = (byte) ((jDoubleToLongBits & (-72057594037927936L)) >> 56);
    }

    public static double b(byte[] bArr, int i) {
        int iD = d0.d(bArr[i], bArr[i + 1], bArr[i + 2], bArr[i + 3]);
        int iD2 = d0.d(bArr[i + 4], bArr[i + 5], bArr[i + 6], bArr[i + 7]);
        boolean z = (Integer.MIN_VALUE & iD2) != 0;
        long j = ((long) (iD2 & Integer.MAX_VALUE)) * 4294967296L;
        long j2 = iD;
        if (iD < 0) {
            j2 += 4294967296L;
        }
        double dLongBitsToDouble = Double.longBitsToDouble(j + j2);
        return z ? -dLongBitsToDouble : dLongBitsToDouble;
    }
}
