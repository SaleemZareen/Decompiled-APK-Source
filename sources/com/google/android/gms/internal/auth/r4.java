package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p4 f5338a;

    static {
        if (n4.u() && n4.v()) {
            int i = a1.f5238a;
        }
        f5338a = new q4();
    }

    static /* bridge */ /* synthetic */ int a(byte[] bArr, int i, int i2) {
        byte b2 = bArr[i - 1];
        int i3 = i2 - i;
        if (i3 != 0) {
            if (i3 == 1) {
                byte b3 = bArr[i];
                if (b2 <= -12 && b3 <= -65) {
                    return b2 ^ (b3 << 8);
                }
            } else {
                if (i3 != 2) {
                    throw new AssertionError();
                }
                byte b4 = bArr[i];
                byte b5 = bArr[i + 1];
                if (b2 <= -12 && b4 <= -65 && b5 <= -65) {
                    return ((b4 << 8) ^ b2) ^ (b5 << 16);
                }
            }
        } else if (b2 <= -12) {
            return b2;
        }
        return -1;
    }

    static String b(byte[] bArr, int i, int i2) throws zzfa {
        int length = bArr.length;
        if ((i | i2 | ((length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte b2 = bArr[i];
            if (!o4.d(b2)) {
                break;
            }
            i++;
            cArr[i4] = (char) b2;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte b3 = bArr[i];
            if (o4.d(b3)) {
                int i6 = i4 + 1;
                cArr[i4] = (char) b3;
                i = i5;
                while (true) {
                    i4 = i6;
                    if (i >= i3) {
                        break;
                    }
                    byte b4 = bArr[i];
                    if (!o4.d(b4)) {
                        break;
                    }
                    i++;
                    i6 = i4 + 1;
                    cArr[i4] = (char) b4;
                }
            } else if (b3 < -32) {
                if (i5 >= i3) {
                    throw zzfa.b();
                }
                o4.c(b3, bArr[i5], cArr, i4);
                i = i5 + 1;
                i4++;
            } else if (b3 < -16) {
                if (i5 >= i3 - 1) {
                    throw zzfa.b();
                }
                int i7 = i5 + 1;
                o4.b(b3, bArr[i5], bArr[i7], cArr, i4);
                i = i7 + 1;
                i4++;
            } else {
                if (i5 >= i3 - 2) {
                    throw zzfa.b();
                }
                int i8 = i5 + 1;
                int i9 = i8 + 1;
                o4.a(b3, bArr[i5], bArr[i8], bArr[i9], cArr, i4);
                i4 += 2;
                i = i9 + 1;
            }
        }
        return new String(cArr, 0, i4);
    }

    static boolean c(byte[] bArr) {
        return f5338a.b(bArr, 0, bArr.length);
    }

    static boolean d(byte[] bArr, int i, int i2) {
        return f5338a.b(bArr, i, i2);
    }
}
