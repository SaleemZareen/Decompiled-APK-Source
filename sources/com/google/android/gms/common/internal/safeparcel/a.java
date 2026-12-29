package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static void A(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    private static void B(Parcel parcel, Parcelable parcelable, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static int a(Parcel parcel) {
        return y(parcel, 20293);
    }

    public static void b(Parcel parcel, int i) {
        z(parcel, i);
    }

    public static void c(Parcel parcel, int i, boolean z) {
        A(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static void d(Parcel parcel, int i, Boolean bool, boolean z) {
        if (bool != null) {
            A(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z) {
            A(parcel, i, 0);
        }
    }

    public static void e(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcel.writeBundle(bundle);
            z(parcel, iY);
        }
    }

    public static void f(Parcel parcel, int i, byte b2) {
        A(parcel, i, 4);
        parcel.writeInt(b2);
    }

    public static void g(Parcel parcel, int i, byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcel.writeByteArray(bArr);
            z(parcel, iY);
        }
    }

    public static void h(Parcel parcel, int i, byte[][] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                A(parcel, i, 0);
                return;
            }
            return;
        }
        int iY = y(parcel, i);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        z(parcel, iY);
    }

    public static void i(Parcel parcel, int i, double d2) {
        A(parcel, i, 8);
        parcel.writeDouble(d2);
    }

    public static void j(Parcel parcel, int i, Double d2, boolean z) {
        if (d2 != null) {
            A(parcel, i, 8);
            parcel.writeDouble(d2.doubleValue());
        } else if (z) {
            A(parcel, i, 0);
        }
    }

    public static void k(Parcel parcel, int i, float f2) {
        A(parcel, i, 4);
        parcel.writeFloat(f2);
    }

    public static void l(Parcel parcel, int i, Float f2, boolean z) {
        if (f2 != null) {
            A(parcel, i, 4);
            parcel.writeFloat(f2.floatValue());
        } else if (z) {
            A(parcel, i, 0);
        }
    }

    public static void m(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcel.writeStrongBinder(iBinder);
            z(parcel, iY);
        }
    }

    public static void n(Parcel parcel, int i, int i2) {
        A(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void o(Parcel parcel, int i, int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcel.writeIntArray(iArr);
            z(parcel, iY);
        }
    }

    public static void p(Parcel parcel, int i, Integer num, boolean z) {
        if (num != null) {
            A(parcel, i, 4);
            parcel.writeInt(num.intValue());
        } else if (z) {
            A(parcel, i, 0);
        }
    }

    public static void q(Parcel parcel, int i, long j) {
        A(parcel, i, 8);
        parcel.writeLong(j);
    }

    public static void r(Parcel parcel, int i, Long l, boolean z) {
        if (l != null) {
            A(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            A(parcel, i, 0);
        }
    }

    public static void s(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            z(parcel, iY);
        }
    }

    public static void t(Parcel parcel, int i, String str, boolean z) {
        if (str == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcel.writeString(str);
            z(parcel, iY);
        }
    }

    public static void u(Parcel parcel, int i, String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcel.writeStringArray(strArr);
            z(parcel, iY);
        }
    }

    public static void v(Parcel parcel, int i, List<String> list, boolean z) {
        if (list == null) {
            if (z) {
                A(parcel, i, 0);
            }
        } else {
            int iY = y(parcel, i);
            parcel.writeStringList(list);
            z(parcel, iY);
        }
    }

    public static <T extends Parcelable> void w(Parcel parcel, int i, T[] tArr, int i2, boolean z) {
        if (tArr == null) {
            if (z) {
                A(parcel, i, 0);
                return;
            }
            return;
        }
        int iY = y(parcel, i);
        parcel.writeInt(tArr.length);
        for (T t : tArr) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                B(parcel, t, i2);
            }
        }
        z(parcel, iY);
    }

    public static <T extends Parcelable> void x(Parcel parcel, int i, List<T> list, boolean z) {
        if (list == null) {
            if (z) {
                A(parcel, i, 0);
                return;
            }
            return;
        }
        int iY = y(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            T t = list.get(i2);
            if (t == null) {
                parcel.writeInt(0);
            } else {
                B(parcel, t, 0);
            }
        }
        z(parcel, iY);
    }

    private static int y(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void z(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }
}
