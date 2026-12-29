package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class k1 extends h1 {
    k1() {
    }

    private static int e(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return l1.j(i);
        }
        if (i2 == 1) {
            return l1.k(i, f1.y(bArr, j));
        }
        if (i2 == 2) {
            return l1.l(i, f1.y(bArr, j), f1.y(bArr, j + 1));
        }
        throw new AssertionError();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h1
    final int b(int i, byte[] bArr, int i2, int i3) {
        int i4;
        long j;
        int length = bArr.length;
        if ((i2 | i3 | (length - i3)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(length), Integer.valueOf(i2), Integer.valueOf(i3)));
        }
        long j2 = i2;
        int i5 = (int) (((long) i3) - j2);
        if (i5 >= 16) {
            long j3 = j2;
            i4 = 0;
            while (true) {
                if (i4 >= i5) {
                    i4 = i5;
                    break;
                }
                long j4 = j3 + 1;
                if (f1.y(bArr, j3) < 0) {
                    break;
                }
                i4++;
                j3 = j4;
            }
        } else {
            i4 = 0;
        }
        int i6 = i5 - i4;
        long j5 = j2 + ((long) i4);
        while (true) {
            byte bY = 0;
            while (i6 > 0) {
                long j6 = j5 + 1;
                bY = f1.y(bArr, j5);
                if (bY < 0) {
                    j5 = j6;
                    break;
                }
                i6--;
                j5 = j6;
            }
            if (i6 == 0) {
                return 0;
            }
            int i7 = i6 - 1;
            if (bY < -32) {
                if (i7 == 0) {
                    return bY;
                }
                i6 = i7 - 1;
                if (bY >= -62) {
                    j = j5 + 1;
                    if (f1.y(bArr, j5) > -65) {
                    }
                    j5 = j;
                }
                return -1;
            }
            if (bY < -16) {
                if (i7 < 2) {
                    return e(bArr, bY, j5, i7);
                }
                i6 = i7 - 2;
                long j7 = j5 + 1;
                byte bY2 = f1.y(bArr, j5);
                if (bY2 <= -65 && ((bY != -32 || bY2 >= -96) && (bY != -19 || bY2 < -96))) {
                    j5 = j7 + 1;
                    if (f1.y(bArr, j7) > -65) {
                    }
                }
            } else {
                if (i7 < 3) {
                    return e(bArr, bY, j5, i7);
                }
                i6 = i7 - 3;
                long j8 = j5 + 1;
                byte bY3 = f1.y(bArr, j5);
                if (bY3 <= -65 && (((bY << 28) + (bY3 + 112)) >> 30) == 0) {
                    long j9 = j8 + 1;
                    if (f1.y(bArr, j8) <= -65) {
                        j = j9 + 1;
                        if (f1.y(bArr, j9) > -65) {
                        }
                        j5 = j;
                    }
                }
            }
            return -1;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h1
    final String c(byte[] bArr, int i, int i2) throws zzzw {
        int length = bArr.length;
        if ((i | i2 | ((length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte bY = f1.y(bArr, i);
            if (!g1.a(bY)) {
                break;
            }
            i++;
            cArr[i4] = (char) bY;
            i4++;
        }
        while (i < i3) {
            int i5 = i + 1;
            byte bY2 = f1.y(bArr, i);
            if (g1.a(bY2)) {
                int i6 = i4 + 1;
                cArr[i4] = (char) bY2;
                i = i5;
                while (true) {
                    i4 = i6;
                    if (i >= i3) {
                        break;
                    }
                    byte bY3 = f1.y(bArr, i);
                    if (!g1.a(bY3)) {
                        break;
                    }
                    i++;
                    i6 = i4 + 1;
                    cArr[i4] = (char) bY3;
                }
            } else if (g1.b(bY2)) {
                if (i5 >= i3) {
                    throw zzzw.i();
                }
                g1.c(bY2, f1.y(bArr, i5), cArr, i4);
                i = i5 + 1;
                i4++;
            } else if (g1.d(bY2)) {
                if (i5 >= i3 - 1) {
                    throw zzzw.i();
                }
                int i7 = i5 + 1;
                g1.e(bY2, f1.y(bArr, i5), f1.y(bArr, i7), cArr, i4);
                i = i7 + 1;
                i4++;
            } else {
                if (i5 >= i3 - 2) {
                    throw zzzw.i();
                }
                int i8 = i5 + 1;
                int i9 = i8 + 1;
                g1.f(bY2, f1.y(bArr, i5), f1.y(bArr, i8), f1.y(bArr, i9), cArr, i4);
                i4 += 2;
                i = i9 + 1;
            }
        }
        return new String(cArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h1
    final int d(CharSequence charSequence, byte[] bArr, int i, int i2) {
        char c2;
        long j;
        long j2;
        long j3;
        int i3;
        char cCharAt;
        long j4 = i;
        long j5 = ((long) i2) + j4;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            char cCharAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(cCharAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            c2 = 128;
            j = 1;
            if (i4 >= length || (cCharAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            f1.z(bArr, j4, (byte) cCharAt);
            i4++;
            j4 = 1 + j4;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char cCharAt3 = charSequence.charAt(i4);
            if (cCharAt3 >= c2 || j4 >= j5) {
                if (cCharAt3 < 2048 && j4 <= (-2) + j5) {
                    long j6 = j4 + j;
                    f1.z(bArr, j4, (byte) ((cCharAt3 >>> 6) | 960));
                    f1.z(bArr, j6, (byte) ((cCharAt3 & '?') | 128));
                    j2 = j6 + j;
                    j3 = j;
                } else {
                    if ((cCharAt3 >= 55296 && cCharAt3 <= 57343) || j4 > (-3) + j5) {
                        if (j4 > (-4) + j5) {
                            if (cCharAt3 >= 55296 && cCharAt3 <= 57343 && ((i3 = i4 + 1) == length || !Character.isSurrogatePair(cCharAt3, charSequence.charAt(i3)))) {
                                throw new j1(i4, length);
                            }
                            StringBuilder sb2 = new StringBuilder(46);
                            sb2.append("Failed writing ");
                            sb2.append(cCharAt3);
                            sb2.append(" at index ");
                            sb2.append(j4);
                            throw new ArrayIndexOutOfBoundsException(sb2.toString());
                        }
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char cCharAt4 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                long j7 = j4 + 1;
                                f1.z(bArr, j4, (byte) ((codePoint >>> 18) | 240));
                                long j8 = j7 + 1;
                                f1.z(bArr, j7, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j9 = j8 + 1;
                                f1.z(bArr, j8, (byte) (((codePoint >>> 6) & 63) | 128));
                                j3 = 1;
                                j2 = j9 + 1;
                                f1.z(bArr, j9, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new j1(i4 - 1, length);
                    }
                    long j10 = j4 + j;
                    f1.z(bArr, j4, (byte) ((cCharAt3 >>> '\f') | 480));
                    long j11 = j10 + j;
                    f1.z(bArr, j10, (byte) (((cCharAt3 >>> 6) & 63) | 128));
                    f1.z(bArr, j11, (byte) ((cCharAt3 & '?') | 128));
                    j2 = j11 + 1;
                    j3 = 1;
                }
                i4++;
                c2 = 128;
                long j12 = j3;
                j4 = j2;
                j = j12;
            } else {
                long j13 = j4 + j;
                f1.z(bArr, j4, (byte) cCharAt3);
                j3 = j;
                j2 = j13;
            }
            i4++;
            c2 = 128;
            long j14 = j3;
            j4 = j2;
            j = j14;
        }
        return (int) j4;
    }
}
