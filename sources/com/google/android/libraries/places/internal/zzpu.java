package com.google.android.libraries.places.internal;

import com.android.volley.o.k;
import java.math.RoundingMode;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpu {
    private static final byte[] zza = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
    private static final int[] zzb = {1, 10, 100, k.DEFAULT_IMAGE_TIMEOUT_MS, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};
    private static final int[] zzc = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
    private static final int[] zzd = {1, 1, 2, 6, 24, R.styleable.AppCompatTheme_windowFixedWidthMajor, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};
    private static int[] zze = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, R.styleable.AppCompatTheme_toolbarNavigationButtonStyle, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    public static int zza(int i, RoundingMode roundingMode) {
        if (i <= 0) {
            StringBuilder sb = new StringBuilder("x".length() + 26);
            sb.append("x");
            sb.append(" (");
            sb.append(i);
            sb.append(") must be > 0");
            throw new IllegalArgumentException(sb.toString());
        }
        switch (zzpw.zza[roundingMode.ordinal()]) {
            case 1:
                zzpv.zza((i > 0) & (((i + (-1)) & i) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + ((((((-1257966797) >>> iNumberOfLeadingZeros) - i) ^ (-1)) ^ (-1)) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x0057  */
    /* JADX WARN: Code duplicated, block: B:38:0x005a  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public static int zza(int i, int i2, RoundingMode roundingMode) {
        zzft.zza(roundingMode);
        if (i2 != 0) {
            int i3 = i / i2;
            int i4 = i - (i2 * i3);
            if (i4 == 0) {
                return i3;
            }
            boolean z = true;
            int i5 = ((i ^ i2) >> 31) | 1;
            switch (zzpw.zza[roundingMode.ordinal()]) {
                case 1:
                    zzpv.zza(i4 == 0);
                    z = false;
                    if (z) {
                        return i3 + i5;
                    }
                    return i3;
                case 2:
                    z = false;
                    if (z) {
                        return i3 + i5;
                    }
                    return i3;
                case 3:
                    if (i5 >= 0) {
                        z = false;
                    }
                    if (z) {
                        return i3 + i5;
                    }
                    return i3;
                case 4:
                    if (z) {
                        return i3 + i5;
                    }
                    return i3;
                case 5:
                    if (i5 <= 0) {
                        z = false;
                    }
                    if (z) {
                        return i3 + i5;
                    }
                    return i3;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i4);
                    int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                    if (iAbs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i3 & 1) != 0))) {
                                z = false;
                            }
                        }
                    } else if (iAbs2 <= 0) {
                        z = false;
                    }
                    if (z) {
                        return i3 + i5;
                    }
                    return i3;
                default:
                    throw new AssertionError();
            }
        }
        throw new ArithmeticException("/ by zero");
    }
}
