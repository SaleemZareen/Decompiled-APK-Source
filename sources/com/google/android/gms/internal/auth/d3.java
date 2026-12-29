package com.google.android.gms.internal.auth;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import me.zhanghai.android.materialprogressbar.R;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class d3<T> implements m3<T> {
    private static final int[] m = new int[0];
    private static final Unsafe n = n4.g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f5246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f5247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a3 f5250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5251f;
    private final int[] g;
    private final int h;
    private final int i;
    private final o2 j;
    private final c4 k;
    private final v2 l;

    private d3(int[] iArr, Object[] objArr, int i, int i2, a3 a3Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, g3 g3Var, o2 o2Var, c4 c4Var, s1 s1Var, v2 v2Var, byte[] bArr) {
        this.f5246a = iArr;
        this.f5247b = objArr;
        this.f5248c = i;
        this.f5249d = i2;
        this.f5251f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = o2Var;
        this.k = c4Var;
        this.f5250e = a3Var;
        this.l = v2Var;
    }

    private final int A(int i) {
        return this.f5246a[i + 2];
    }

    private final int B(int i, int i2) {
        int length = (this.f5246a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f5246a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private static int C(int i) {
        return (i >>> 20) & 255;
    }

    private final int D(int i) {
        return this.f5246a[i + 1];
    }

    private static long E(Object obj, long j) {
        return ((Long) n4.f(obj, j)).longValue();
    }

    private final d2 F(int i) {
        int i2 = i / 3;
        return (d2) this.f5247b[i2 + i2 + 1];
    }

    private final m3 G(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        m3 m3Var = (m3) this.f5247b[i3];
        if (m3Var != null) {
            return m3Var;
        }
        m3 m3VarB = j3.a().b((Class) this.f5247b[i3 + 1]);
        this.f5247b[i3] = m3VarB;
        return m3VarB;
    }

    private final Object H(int i) {
        int i2 = i / 3;
        return this.f5247b[i2 + i2];
    }

    private static Field f(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private final void g(Object obj, Object obj2, int i) {
        long jD = D(i) & 1048575;
        if (l(obj2, i)) {
            Object objF = n4.f(obj, jD);
            Object objF2 = n4.f(obj2, jD);
            if (objF != null && objF2 != null) {
                n4.p(obj, jD, f2.g(objF, objF2));
                i(obj, i);
            } else if (objF2 != null) {
                n4.p(obj, jD, objF2);
                i(obj, i);
            }
        }
    }

    private final void h(Object obj, Object obj2, int i) {
        int iD = D(i);
        int i2 = this.f5246a[i];
        long j = iD & 1048575;
        if (o(obj2, i2, i)) {
            Object objF = o(obj, i2, i) ? n4.f(obj, j) : null;
            Object objF2 = n4.f(obj2, j);
            if (objF != null && objF2 != null) {
                n4.p(obj, j, f2.g(objF, objF2));
                j(obj, i2, i);
            } else if (objF2 != null) {
                n4.p(obj, j, objF2);
                j(obj, i2, i);
            }
        }
    }

    private final void i(Object obj, int i) {
        int iA = A(i);
        long j = 1048575 & iA;
        if (j == 1048575) {
            return;
        }
        n4.n(obj, j, (1 << (iA >>> 20)) | n4.c(obj, j));
    }

    private final void j(Object obj, int i, int i2) {
        n4.n(obj, A(i2) & 1048575, i);
    }

    private final boolean k(Object obj, Object obj2, int i) {
        return l(obj, i) == l(obj2, i);
    }

    private final boolean l(Object obj, int i) {
        int iA = A(i);
        long j = iA & 1048575;
        if (j != 1048575) {
            return (n4.c(obj, j) & (1 << (iA >>> 20))) != 0;
        }
        int iD = D(i);
        long j2 = iD & 1048575;
        switch (C(iD)) {
            case 0:
                return Double.doubleToRawLongBits(n4.a(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(n4.b(obj, j2)) != 0;
            case 2:
                return n4.d(obj, j2) != 0;
            case 3:
                return n4.d(obj, j2) != 0;
            case 4:
                return n4.c(obj, j2) != 0;
            case 5:
                return n4.d(obj, j2) != 0;
            case 6:
                return n4.c(obj, j2) != 0;
            case 7:
                return n4.t(obj, j2);
            case 8:
                Object objF = n4.f(obj, j2);
                if (objF instanceof String) {
                    return !((String) objF).isEmpty();
                }
                if (objF instanceof l1) {
                    return !l1.g.equals(objF);
                }
                throw new IllegalArgumentException();
            case 9:
                return n4.f(obj, j2) != null;
            case 10:
                return !l1.g.equals(n4.f(obj, j2));
            case 11:
                return n4.c(obj, j2) != 0;
            case 12:
                return n4.c(obj, j2) != 0;
            case 13:
                return n4.c(obj, j2) != 0;
            case 14:
                return n4.d(obj, j2) != 0;
            case 15:
                return n4.c(obj, j2) != 0;
            case 16:
                return n4.d(obj, j2) != 0;
            case 17:
                return n4.f(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean m(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return l(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean n(Object obj, int i, m3 m3Var) {
        return m3Var.b(n4.f(obj, i & 1048575));
    }

    private final boolean o(Object obj, int i, int i2) {
        return n4.c(obj, (long) (A(i2) & 1048575)) == i;
    }

    static d4 q(Object obj) {
        b2 b2Var = (b2) obj;
        d4 d4Var = b2Var.zzc;
        if (d4Var != d4.a()) {
            return d4Var;
        }
        d4 d4VarC = d4.c();
        b2Var.zzc = d4VarC;
        return d4VarC;
    }

    static d3 r(Class cls, x2 x2Var, g3 g3Var, o2 o2Var, c4 c4Var, s1 s1Var, v2 v2Var) {
        if (x2Var instanceof l3) {
            return s((l3) x2Var, g3Var, o2Var, c4Var, s1Var, v2Var);
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0260  */
    /* JADX WARN: Code duplicated, block: B:127:0x0278  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:162:0x032b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0378  */
    /* JADX WARN: Code duplicated, block: B:180:0x0385  */
    static d3 s(l3 l3Var, g3 g3Var, o2 o2Var, c4 c4Var, s1 s1Var, v2 v2Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        char cCharAt5;
        int i11;
        char cCharAt6;
        int i12;
        char cCharAt7;
        int i13;
        char cCharAt8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        Field fieldF;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        int i24;
        Object obj;
        Field fieldF2;
        int i25;
        Object obj2;
        Field fieldF3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        boolean z = l3Var.zzc() == 2;
        String strA = l3Var.a();
        int length = strA.length();
        char c2 = 55296;
        if (strA.charAt(0) >= 55296) {
            int i30 = 1;
            while (true) {
                i = i30 + 1;
                if (strA.charAt(i30) < 55296) {
                    break;
                }
                i30 = i;
            }
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt4 = strA.charAt(i);
        if (iCharAt4 >= 55296) {
            int i32 = iCharAt4 & 8191;
            int i33 = 13;
            while (true) {
                i29 = i31 + 1;
                cCharAt13 = strA.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i29;
            }
            iCharAt4 = i32 | (cCharAt13 << i33);
            i31 = i29;
        }
        if (iCharAt4 == 0) {
            iArr = m;
            i3 = 0;
            iCharAt = 0;
            i5 = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
            i2 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt5 = strA.charAt(i31);
            if (iCharAt5 >= 55296) {
                int i35 = iCharAt5 & 8191;
                int i36 = 13;
                while (true) {
                    i13 = i34 + 1;
                    cCharAt8 = strA.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i13;
                }
                iCharAt5 = i35 | (cCharAt8 << i36);
                i34 = i13;
            }
            int i37 = i34 + 1;
            int iCharAt6 = strA.charAt(i34);
            if (iCharAt6 >= 55296) {
                int i38 = iCharAt6 & 8191;
                int i39 = 13;
                while (true) {
                    i12 = i37 + 1;
                    cCharAt7 = strA.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i12;
                }
                iCharAt6 = i38 | (cCharAt7 << i39);
                i37 = i12;
            }
            int i40 = i37 + 1;
            iCharAt = strA.charAt(i37);
            if (iCharAt >= 55296) {
                int i41 = iCharAt & 8191;
                int i42 = 13;
                while (true) {
                    i11 = i40 + 1;
                    cCharAt6 = strA.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i11;
                }
                iCharAt = i41 | (cCharAt6 << i42);
                i40 = i11;
            }
            int i43 = i40 + 1;
            int iCharAt7 = strA.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i10 = i43 + 1;
                    cCharAt5 = strA.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i10;
                }
                iCharAt7 = i44 | (cCharAt5 << i45);
                i43 = i10;
            }
            int i46 = i43 + 1;
            iCharAt2 = strA.charAt(i43);
            if (iCharAt2 >= 55296) {
                int i47 = iCharAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i9 = i46 + 1;
                    cCharAt4 = strA.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i9;
                }
                iCharAt2 = i47 | (cCharAt4 << i48);
                i46 = i9;
            }
            int i49 = i46 + 1;
            int iCharAt8 = strA.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i8 = i49 + 1;
                    cCharAt3 = strA.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i8;
                }
                iCharAt8 = i50 | (cCharAt3 << i51);
                i49 = i8;
            }
            int i52 = i49 + 1;
            int iCharAt9 = strA.charAt(i49);
            if (iCharAt9 >= 55296) {
                int i53 = iCharAt9 & 8191;
                int i54 = 13;
                while (true) {
                    i7 = i52 + 1;
                    cCharAt2 = strA.charAt(i52);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i54;
                    i54 += 13;
                    i52 = i7;
                }
                iCharAt9 = i53 | (cCharAt2 << i54);
                i52 = i7;
            }
            int i55 = i52 + 1;
            iCharAt3 = strA.charAt(i52);
            if (iCharAt3 >= 55296) {
                int i56 = iCharAt3 & 8191;
                int i57 = 13;
                while (true) {
                    i6 = i55 + 1;
                    cCharAt = strA.charAt(i55);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i56 |= (cCharAt & 8191) << i57;
                    i57 += 13;
                    i55 = i6;
                }
                iCharAt3 = i56 | (cCharAt << i57);
                i55 = i6;
            }
            iArr = new int[iCharAt3 + iCharAt8 + iCharAt9];
            i2 = iCharAt5 + iCharAt5 + iCharAt6;
            i3 = iCharAt5;
            i31 = i55;
            int i58 = iCharAt8;
            i4 = iCharAt7;
            i5 = i58;
        }
        Unsafe unsafe = n;
        Object[] objArrB = l3Var.b();
        Class<?> cls = l3Var.zza().getClass();
        int[] iArr2 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 + iCharAt2];
        int i59 = iCharAt3 + i5;
        int i60 = iCharAt3;
        int i61 = i59;
        int i62 = 0;
        int i63 = 0;
        while (i31 < length) {
            int i64 = i31 + 1;
            int iCharAt10 = strA.charAt(i31);
            if (iCharAt10 >= c2) {
                int i65 = iCharAt10 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i28 = i66 + 1;
                    cCharAt12 = strA.charAt(i66);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i65 |= (cCharAt12 & 8191) << i67;
                    i67 += 13;
                    i66 = i28;
                }
                iCharAt10 = i65 | (cCharAt12 << i67);
                i14 = i28;
            } else {
                i14 = i64;
            }
            int i68 = i14 + 1;
            int iCharAt11 = strA.charAt(i14);
            if (iCharAt11 >= c2) {
                int i69 = iCharAt11 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt11 = strA.charAt(i70);
                    i15 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i69 |= (cCharAt11 & 8191) << i71;
                    i71 += 13;
                    i70 = i27;
                    length = i15;
                }
                iCharAt11 = i69 | (cCharAt11 << i71);
                i16 = i27;
            } else {
                i15 = length;
                i16 = i68;
            }
            int i72 = iCharAt11 & 255;
            int i73 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i63] = i62;
                i63++;
            }
            if (i72 >= 51) {
                int i74 = i16 + 1;
                int iCharAt12 = strA.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i75 = iCharAt12 & 8191;
                    int i76 = i74;
                    int i77 = 13;
                    while (true) {
                        i26 = i76 + 1;
                        cCharAt10 = strA.charAt(i76);
                        i17 = i4;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i75 |= (cCharAt10 & 8191) << i77;
                        i77 += 13;
                        i76 = i26;
                        i4 = i17;
                    }
                    iCharAt12 = i75 | (cCharAt10 << i77);
                    i22 = i26;
                } else {
                    i17 = i4;
                    i22 = i74;
                }
                int i78 = i72 - 51;
                i19 = i22;
                if (i78 == 9 || i78 == 17) {
                    int i79 = i62 / 3;
                    i23 = i2 + 1;
                    objArr[i79 + i79 + 1] = objArrB[i2];
                } else {
                    if (i78 == 12 && !z) {
                        int i80 = i62 / 3;
                        i23 = i2 + 1;
                        objArr[i80 + i80 + 1] = objArrB[i2];
                    }
                    i24 = iCharAt12 + iCharAt12;
                    obj = objArrB[i24];
                    if (obj instanceof Field) {
                        fieldF2 = (Field) obj;
                    } else {
                        fieldF2 = f(cls, (String) obj);
                        objArrB[i24] = fieldF2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                    i25 = i24 + 1;
                    obj2 = objArrB[i25];
                    if (obj2 instanceof Field) {
                        fieldF3 = (Field) obj2;
                    } else {
                        fieldF3 = f(cls, (String) obj2);
                        objArrB[i25] = fieldF3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldF3);
                    strA = strA;
                    cls = cls;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = 0;
                }
                i2 = i23;
                i24 = iCharAt12 + iCharAt12;
                obj = objArrB[i24];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = f(cls, (String) obj);
                    objArrB[i24] = fieldF2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldF2);
                i25 = i24 + 1;
                obj2 = objArrB[i25];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = f(cls, (String) obj2);
                    objArrB[i25] = fieldF3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldF3);
                strA = strA;
                cls = cls;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                iObjectFieldOffset = iObjectFieldOffset5;
                i20 = 0;
            } else {
                i17 = i4;
                int i81 = i2 + 1;
                Field fieldF4 = f(cls, (String) objArrB[i2]);
                if (i72 == 9 || i72 == 17) {
                    int i82 = i62 / 3;
                    objArr[i82 + i82 + 1] = fieldF4.getType();
                } else {
                    if (i72 == 27 || i72 == 49) {
                        int i83 = i62 / 3;
                        i21 = i81 + 1;
                        objArr[i83 + i83 + 1] = objArrB[i81];
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        if (!z) {
                            int i84 = i62 / 3;
                            i21 = i81 + 1;
                            objArr[i84 + i84 + 1] = objArrB[i81];
                        }
                    } else if (i72 == 50) {
                        int i85 = i60 + 1;
                        iArr[i60] = i62;
                        int i86 = i62 / 3;
                        int i87 = i86 + i86;
                        int i88 = i81 + 1;
                        objArr[i87] = objArrB[i81];
                        if ((iCharAt11 & RecyclerView.l.FLAG_MOVED) != 0) {
                            i81 = i88 + 1;
                            objArr[i87 + 1] = objArrB[i88];
                            i60 = i85;
                        } else {
                            i60 = i85;
                            i18 = i88;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT) == 4096 || i72 > 17) {
                            i19 = i16;
                            iObjectFieldOffset2 = 1048575;
                            i20 = 0;
                        } else {
                            int i89 = i16 + 1;
                            int iCharAt13 = strA.charAt(i16);
                            if (iCharAt13 >= 55296) {
                                int i90 = iCharAt13 & 8191;
                                int i91 = 13;
                                while (true) {
                                    i19 = i89 + 1;
                                    cCharAt9 = strA.charAt(i89);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i90 |= (cCharAt9 & 8191) << i91;
                                    i91 += 13;
                                    i89 = i19;
                                }
                                iCharAt13 = i90 | (cCharAt9 << i91);
                            } else {
                                i19 = i89;
                            }
                            int i92 = i3 + i3 + (iCharAt13 / 32);
                            Object obj3 = objArrB[i92];
                            if (obj3 instanceof Field) {
                                fieldF = (Field) obj3;
                            } else {
                                fieldF = f(cls, (String) obj3);
                                objArrB[i92] = fieldF;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                            i20 = iCharAt13 % 32;
                        }
                        if (i72 >= 18 && i72 <= 49) {
                            iArr[i61] = iObjectFieldOffset;
                            i61++;
                        }
                        i2 = i18;
                    }
                    i18 = i21;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                    if ((iCharAt11 & RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT) == 4096) {
                        i19 = i16;
                        iObjectFieldOffset2 = 1048575;
                        i20 = 0;
                    } else {
                        i19 = i16;
                        iObjectFieldOffset2 = 1048575;
                        i20 = 0;
                    }
                    if (i72 >= 18) {
                        iArr[i61] = iObjectFieldOffset;
                        i61++;
                    }
                    i2 = i18;
                }
                i18 = i81;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT) == 4096) {
                    i19 = i16;
                    iObjectFieldOffset2 = 1048575;
                    i20 = 0;
                } else {
                    i19 = i16;
                    iObjectFieldOffset2 = 1048575;
                    i20 = 0;
                }
                if (i72 >= 18) {
                    iArr[i61] = iObjectFieldOffset;
                    i61++;
                }
                i2 = i18;
            }
            int i93 = i62 + 1;
            iArr2[i62] = iCharAt10;
            int i94 = i93 + 1;
            iArr2[i93] = ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | (i72 << 20) | iObjectFieldOffset;
            i62 = i94 + 1;
            iArr2[i94] = (i20 << 20) | iObjectFieldOffset2;
            cls = cls;
            iCharAt = iCharAt;
            iCharAt3 = i73;
            i31 = i19;
            length = i15;
            objArr = objArr;
            strA = strA;
            iArr2 = iArr2;
            i4 = i17;
            c2 = 55296;
        }
        return new d3(iArr2, objArr, iCharAt, i4, l3Var.zza(), z, false, iArr, iCharAt3, i59, g3Var, o2Var, c4Var, s1Var, v2Var, null);
    }

    private static int t(Object obj, long j) {
        return ((Integer) n4.f(obj, j)).intValue();
    }

    private final int u(Object obj, byte[] bArr, int i, int i2, int i3, long j, b1 b1Var) throws IOException {
        Unsafe unsafe = n;
        Object objH = H(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((u2) object).g()) {
            u2 u2VarC = u2.a().c();
            v2.a(u2VarC, object);
            unsafe.putObject(obj, j, u2VarC);
        }
        throw null;
    }

    private final int v(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, b1 b1Var) throws IOException {
        Unsafe unsafe = n;
        long j2 = this.f5246a[i8 + 2] & 1048575;
        switch (i7) {
            case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(c1.n(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(c1.b(bArr, i))));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
            case R.styleable.AppCompatTheme_colorError /* 54 */:
                if (i5 != 0) {
                    return i;
                }
                int iM = c1.m(bArr, i, b1Var);
                unsafe.putObject(obj, j, Long.valueOf(b1Var.f5243b));
                unsafe.putInt(obj, j2, i4);
                return iM;
            case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
            case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                if (i5 != 0) {
                    return i;
                }
                int iJ = c1.j(bArr, i, b1Var);
                unsafe.putObject(obj, j, Integer.valueOf(b1Var.f5242a));
                unsafe.putInt(obj, j2, i4);
                return iJ;
            case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
            case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(c1.n(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 8;
            case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
            case R.styleable.AppCompatTheme_dropDownListViewStyle /* 64 */:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(c1.b(bArr, i)));
                unsafe.putInt(obj, j2, i4);
                return i + 4;
            case R.styleable.AppCompatTheme_controlBackground /* 58 */:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = c1.m(bArr, i, b1Var);
                unsafe.putObject(obj, j, Boolean.valueOf(b1Var.f5243b != 0));
                unsafe.putInt(obj, j2, i4);
                return iM2;
            case R.styleable.AppCompatTheme_dialogCornerRadius /* 59 */:
                if (i5 != 2) {
                    return i;
                }
                int iJ2 = c1.j(bArr, i, b1Var);
                int i9 = b1Var.f5242a;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, BuildConfig.FLAVOR);
                } else {
                    if ((i6 & 536870912) != 0 && !r4.d(bArr, iJ2, iJ2 + i9)) {
                        throw zzfa.b();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iJ2, i9, f2.f5258a));
                    iJ2 += i9;
                }
                unsafe.putInt(obj, j2, i4);
                return iJ2;
            case R.styleable.AppCompatTheme_dialogPreferredPadding /* 60 */:
                if (i5 != 2) {
                    return i;
                }
                int iD = c1.d(G(i8), bArr, i, i2, b1Var);
                Object object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, b1Var.f5244c);
                } else {
                    unsafe.putObject(obj, j, f2.g(object, b1Var.f5244c));
                }
                unsafe.putInt(obj, j2, i4);
                return iD;
            case R.styleable.AppCompatTheme_dialogTheme /* 61 */:
                if (i5 != 2) {
                    return i;
                }
                int iA = c1.a(bArr, i, b1Var);
                unsafe.putObject(obj, j, b1Var.f5244c);
                unsafe.putInt(obj, j2, i4);
                return iA;
            case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                if (i5 != 0) {
                    return i;
                }
                int iJ3 = c1.j(bArr, i, b1Var);
                int i10 = b1Var.f5242a;
                d2 d2VarF = F(i8);
                if (d2VarF == null || d2VarF.zza()) {
                    unsafe.putObject(obj, j, Integer.valueOf(i10));
                    unsafe.putInt(obj, j2, i4);
                } else {
                    q(obj).f(i3, Long.valueOf(i10));
                }
                return iJ3;
            case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                if (i5 != 0) {
                    return i;
                }
                int iJ4 = c1.j(bArr, i, b1Var);
                unsafe.putObject(obj, j, Integer.valueOf(p1.a(b1Var.f5242a)));
                unsafe.putInt(obj, j2, i4);
                return iJ4;
            case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                if (i5 != 0) {
                    return i;
                }
                int iM3 = c1.m(bArr, i, b1Var);
                unsafe.putObject(obj, j, Long.valueOf(p1.b(b1Var.f5243b)));
                unsafe.putInt(obj, j2, i4);
                return iM3;
            case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                if (i5 != 3) {
                    return i;
                }
                int iC = c1.c(G(i8), bArr, i, i2, (i3 & (-8)) | 4, b1Var);
                Object object2 = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                if (object2 == null) {
                    unsafe.putObject(obj, j, b1Var.f5244c);
                } else {
                    unsafe.putObject(obj, j, f2.g(object2, b1Var.f5244c));
                }
                unsafe.putInt(obj, j2, i4);
                return iC;
            default:
                return i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e9 A[PHI: r0 r26 r27 r28
      0x02e9: PHI (r0v16 int) = (r0v11 int), (r0v18 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
      0x02e9: PHI (r26v3 int) = (r26v1 int), (r26v4 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
      0x02e9: PHI (r27v2 int) = (r27v0 int), (r27v3 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
      0x02e9: PHI (r28v3 sun.misc.Unsafe) = (r28v1 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:102:0x02fd A[PHI: r0 r26 r27 r28
      0x02fd: PHI (r0v15 int) = (r0v11 int), (r0v18 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
      0x02fd: PHI (r26v2 int) = (r26v1 int), (r26v4 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
      0x02fd: PHI (r27v1 int) = (r27v0 int), (r27v3 int) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]
      0x02fd: PHI (r28v2 sun.misc.Unsafe) = (r28v1 sun.misc.Unsafe), (r28v4 sun.misc.Unsafe) binds: [B:112:0x034f, B:100:0x02e7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0090. Please report as an issue. */
    private final int w(Object obj, byte[] bArr, int i, int i2, b1 b1Var) throws IOException {
        int i3;
        int iK;
        int i4;
        int i5;
        int i6;
        int i7;
        Unsafe unsafe;
        int i8;
        int i9;
        Unsafe unsafe2;
        int i10;
        int i11;
        int i12;
        Unsafe unsafe3;
        Unsafe unsafe4;
        this = this;
        obj = obj;
        bArr = bArr;
        i2 = i2;
        b1Var = b1Var;
        Unsafe unsafe5 = n;
        int i13 = -1;
        int i14 = 1048575;
        int iV = i;
        int i15 = -1;
        int i16 = 0;
        int i17 = 0;
        int i18 = 1048575;
        while (iV < i2) {
            int i19 = iV + 1;
            byte b2 = bArr[iV];
            if (b2 < 0) {
                iK = c1.k(b2, bArr, i19, b1Var);
                i3 = b1Var.f5242a;
            } else {
                i3 = b2;
                iK = i19;
            }
            int i20 = i3 >>> 3;
            int i21 = i3 & 7;
            int iZ = i20 > i15 ? this.z(i20, i16 / 3) : this.y(i20);
            if (iZ == i13) {
                i9 = iK;
                i4 = i20;
                unsafe = unsafe5;
                i5 = 0;
            } else {
                int[] iArr = this.f5246a;
                int i22 = iArr[iZ + 1];
                int iC = C(i22);
                Unsafe unsafe6 = unsafe5;
                long j = i22 & i14;
                if (iC <= 17) {
                    int i23 = iArr[iZ + 2];
                    int i24 = 1 << (i23 >>> 20);
                    int i25 = i23 & 1048575;
                    if (i25 != i18) {
                        if (i18 != 1048575) {
                            long j2 = i18;
                            unsafe4 = unsafe6;
                            unsafe4.putInt(obj, j2, i17);
                        } else {
                            unsafe4 = unsafe6;
                        }
                        if (i25 != 1048575) {
                            i17 = unsafe4.getInt(obj, i25);
                        }
                        unsafe2 = unsafe4;
                        i18 = i25;
                    } else {
                        unsafe2 = unsafe6;
                    }
                    switch (iC) {
                        case 0:
                            i10 = iK;
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 1) {
                                n4.l(obj, j, Double.longBitsToDouble(c1.n(bArr, i10)));
                                iV = i10 + 8;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 1:
                            i10 = iK;
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 5) {
                                n4.m(obj, j, Float.intBitsToFloat(c1.b(bArr, i10)));
                                iV = i10 + 4;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 2:
                        case 3:
                            i10 = iK;
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                int iM = c1.m(bArr, i10, b1Var);
                                unsafe3.putLong(obj, j, b1Var.f5243b);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                iV = iM;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 4:
                        case 11:
                            i10 = iK;
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iV = c1.j(bArr, i10, b1Var);
                                unsafe3.putInt(obj, j, b1Var.f5242a);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 5:
                        case 14:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 1) {
                                unsafe3.putLong(obj, j, c1.n(bArr, iK));
                                iV = iK + 8;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 6:
                        case 13:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 5) {
                                unsafe3.putInt(obj, j, c1.b(bArr, iK));
                                iV = iK + 4;
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 7:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iV = c1.m(bArr, iK, b1Var);
                                n4.k(obj, j, b1Var.f5243b != 0);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 8:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 2) {
                                iV = (i22 & 536870912) == 0 ? c1.g(bArr, iK, b1Var) : c1.h(bArr, iK, b1Var);
                                unsafe3.putObject(obj, j, b1Var.f5244c);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 9:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 2) {
                                iV = c1.d(this.G(i12), bArr, iK, i2, b1Var);
                                Object object = unsafe3.getObject(obj, j);
                                if (object == null) {
                                    unsafe3.putObject(obj, j, b1Var.f5244c);
                                } else {
                                    unsafe3.putObject(obj, j, f2.g(object, b1Var.f5244c));
                                }
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 10:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 2) {
                                iV = c1.a(bArr, iK, b1Var);
                                unsafe3.putObject(obj, j, b1Var.f5244c);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 12:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iV = c1.j(bArr, iK, b1Var);
                                unsafe3.putInt(obj, j, b1Var.f5242a);
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 15:
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            if (i21 == 0) {
                                iV = c1.j(bArr, iK, b1Var);
                                unsafe3.putInt(obj, j, p1.a(b1Var.f5242a));
                                i17 |= i24;
                                unsafe5 = unsafe3;
                                i16 = i12;
                                i18 = i11;
                                i15 = i4;
                            }
                            i10 = iK;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                        case 16:
                            if (i21 != 0) {
                                i11 = i18;
                                i4 = i20;
                                unsafe3 = unsafe2;
                                i10 = iK;
                                i12 = iZ;
                                i9 = i10;
                                unsafe = unsafe3;
                                i5 = i12;
                                i18 = i11;
                            } else {
                                int iM2 = c1.m(bArr, iK, b1Var);
                                i11 = i18;
                                i4 = i20;
                                unsafe2.putLong(obj, j, p1.b(b1Var.f5243b));
                                i17 |= i24;
                                unsafe5 = unsafe2;
                                i16 = iZ;
                                iV = iM2;
                                i18 = i11;
                                i15 = i4;
                            }
                            break;
                        default:
                            i10 = iK;
                            i11 = i18;
                            i12 = iZ;
                            i4 = i20;
                            unsafe3 = unsafe2;
                            i9 = i10;
                            unsafe = unsafe3;
                            i5 = i12;
                            i18 = i11;
                            break;
                    }
                } else {
                    i4 = i20;
                    int i26 = iK;
                    int i27 = i18;
                    if (iC != 27) {
                        i5 = iZ;
                        if (iC <= 49) {
                            i7 = i17;
                            i8 = i27;
                            unsafe = unsafe6;
                            iV = x(obj, bArr, i26, i2, i3, i4, i21, i5, i22, iC, j, b1Var);
                            if (iV != i26) {
                                i15 = i4;
                                i16 = i5;
                                i17 = i7;
                                i18 = i8;
                            } else {
                                i9 = iV;
                                i17 = i7;
                                i18 = i8;
                            }
                        } else {
                            i6 = i26;
                            i7 = i17;
                            unsafe = unsafe6;
                            i8 = i27;
                            if (iC != 50) {
                                iV = v(obj, bArr, i6, i2, i3, i4, i21, i22, iC, j, i5, b1Var);
                                if (iV != i6) {
                                    i15 = i4;
                                    i16 = i5;
                                    i17 = i7;
                                    i18 = i8;
                                } else {
                                    i9 = iV;
                                    i17 = i7;
                                    i18 = i8;
                                }
                            } else if (i21 == 2) {
                                u(obj, bArr, i6, i2, i5, j, b1Var);
                                throw null;
                            }
                        }
                        unsafe5 = unsafe;
                    } else if (i21 == 2) {
                        e2 e2VarG = (e2) unsafe6.getObject(obj, j);
                        if (!e2VarG.zzc()) {
                            int size = e2VarG.size();
                            e2VarG = e2VarG.g(size == 0 ? 10 : size + size);
                            unsafe6.putObject(obj, j, e2VarG);
                        }
                        iV = c1.e(this.G(iZ), i3, bArr, i26, i2, e2VarG, b1Var);
                        unsafe5 = unsafe6;
                        i17 = i17;
                        i18 = i27;
                        i15 = i4;
                        i16 = iZ;
                    } else {
                        i5 = iZ;
                        i6 = i26;
                        i7 = i17;
                        unsafe = unsafe6;
                        i8 = i27;
                    }
                    i9 = i6;
                    i17 = i7;
                    i18 = i8;
                }
                i14 = 1048575;
                i13 = -1;
            }
            iV = c1.i(i3, bArr, i9, i2, q(obj), b1Var);
            i15 = i4;
            i16 = i5;
            unsafe5 = unsafe;
            i14 = 1048575;
            i13 = -1;
        }
        int i28 = i17;
        Unsafe unsafe7 = unsafe5;
        if (i18 != 1048575) {
            unsafe7.putInt(obj, i18, i28);
        }
        if (iV == i2) {
            return iV;
        }
        throw zzfa.d();
    }

    private final int x(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, b1 b1Var) throws IOException {
        int i8;
        int i9;
        int i10;
        int i11;
        int iJ;
        int iJ2 = i;
        Unsafe unsafe = n;
        e2 e2VarG = (e2) unsafe.getObject(obj, j2);
        if (!e2VarG.zzc()) {
            int size = e2VarG.size();
            e2VarG = e2VarG.g(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j2, e2VarG);
        }
        switch (i7) {
            case 18:
            case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                if (i5 == 2) {
                    q1 q1Var = (q1) e2VarG;
                    int iJ3 = c1.j(bArr, iJ2, b1Var);
                    int i12 = b1Var.f5242a + iJ3;
                    while (iJ3 < i12) {
                        q1Var.c(Double.longBitsToDouble(c1.n(bArr, iJ3)));
                        iJ3 += 8;
                    }
                    if (iJ3 == i12) {
                        return iJ3;
                    }
                    throw zzfa.f();
                }
                if (i5 == 1) {
                    q1 q1Var2 = (q1) e2VarG;
                    q1Var2.c(Double.longBitsToDouble(c1.n(bArr, i)));
                    while (true) {
                        i8 = iJ2 + 8;
                        if (i8 >= i2) {
                            break;
                        }
                        iJ2 = c1.j(bArr, i8, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        q1Var2.c(Double.longBitsToDouble(c1.n(bArr, iJ2)));
                    }
                    return i8;
                }
                return iJ2;
            case 19:
            case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                if (i5 == 2) {
                    x1 x1Var = (x1) e2VarG;
                    int iJ4 = c1.j(bArr, iJ2, b1Var);
                    int i13 = b1Var.f5242a + iJ4;
                    while (iJ4 < i13) {
                        x1Var.c(Float.intBitsToFloat(c1.b(bArr, iJ4)));
                        iJ4 += 4;
                    }
                    if (iJ4 == i13) {
                        return iJ4;
                    }
                    throw zzfa.f();
                }
                if (i5 == 5) {
                    x1 x1Var2 = (x1) e2VarG;
                    x1Var2.c(Float.intBitsToFloat(c1.b(bArr, i)));
                    while (true) {
                        i9 = iJ2 + 4;
                        if (i9 >= i2) {
                            break;
                        }
                        iJ2 = c1.j(bArr, i9, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        x1Var2.c(Float.intBitsToFloat(c1.b(bArr, iJ2)));
                    }
                    return i9;
                }
                return iJ2;
            case 20:
            case 21:
            case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
            case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                if (i5 == 2) {
                    p2 p2Var = (p2) e2VarG;
                    int iJ5 = c1.j(bArr, iJ2, b1Var);
                    int i14 = b1Var.f5242a + iJ5;
                    while (iJ5 < i14) {
                        iJ5 = c1.m(bArr, iJ5, b1Var);
                        p2Var.c(b1Var.f5243b);
                    }
                    if (iJ5 == i14) {
                        return iJ5;
                    }
                    throw zzfa.f();
                }
                if (i5 == 0) {
                    p2 p2Var2 = (p2) e2VarG;
                    int iM = c1.m(bArr, iJ2, b1Var);
                    p2Var2.c(b1Var.f5243b);
                    while (iM < i2) {
                        int iJ6 = c1.j(bArr, iM, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        iM = c1.m(bArr, iJ6, b1Var);
                        p2Var2.c(b1Var.f5243b);
                    }
                    return iM;
                }
                return iJ2;
            case 22:
            case 29:
            case R.styleable.AppCompatTheme_buttonBarButtonStyle /* 39 */:
            case R.styleable.AppCompatTheme_buttonBarStyle /* 43 */:
                if (i5 == 2) {
                    return c1.f(bArr, iJ2, e2VarG, b1Var);
                }
                if (i5 == 0) {
                    return c1.l(i3, bArr, i, i2, e2VarG, b1Var);
                }
                return iJ2;
            case 23:
            case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
            case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 40 */:
            case 46:
                if (i5 == 2) {
                    p2 p2Var3 = (p2) e2VarG;
                    int iJ7 = c1.j(bArr, iJ2, b1Var);
                    int i15 = b1Var.f5242a + iJ7;
                    while (iJ7 < i15) {
                        p2Var3.c(c1.n(bArr, iJ7));
                        iJ7 += 8;
                    }
                    if (iJ7 == i15) {
                        return iJ7;
                    }
                    throw zzfa.f();
                }
                if (i5 == 1) {
                    p2 p2Var4 = (p2) e2VarG;
                    p2Var4.c(c1.n(bArr, i));
                    while (true) {
                        i10 = iJ2 + 8;
                        if (i10 >= i2) {
                            break;
                        }
                        iJ2 = c1.j(bArr, i10, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        p2Var4.c(c1.n(bArr, iJ2));
                    }
                    return i10;
                }
                return iJ2;
            case 24:
            case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
            case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 41 */:
            case R.styleable.AppCompatTheme_buttonStyleSmall /* 45 */:
                if (i5 == 2) {
                    c2 c2Var = (c2) e2VarG;
                    int iJ8 = c1.j(bArr, iJ2, b1Var);
                    int i16 = b1Var.f5242a + iJ8;
                    while (iJ8 < i16) {
                        c2Var.c(c1.b(bArr, iJ8));
                        iJ8 += 4;
                    }
                    if (iJ8 == i16) {
                        return iJ8;
                    }
                    throw zzfa.f();
                }
                if (i5 == 5) {
                    c2 c2Var2 = (c2) e2VarG;
                    c2Var2.c(c1.b(bArr, i));
                    while (true) {
                        i11 = iJ2 + 4;
                        if (i11 >= i2) {
                            break;
                        }
                        iJ2 = c1.j(bArr, i11, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        c2Var2.c(c1.b(bArr, iJ2));
                    }
                    return i11;
                }
                return iJ2;
            case 25:
            case R.styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 42 */:
                if (i5 == 2) {
                    d1 d1Var = (d1) e2VarG;
                    iJ = c1.j(bArr, iJ2, b1Var);
                    int i17 = b1Var.f5242a + iJ;
                    while (iJ < i17) {
                        iJ = c1.m(bArr, iJ, b1Var);
                        d1Var.c(b1Var.f5243b != 0);
                    }
                    if (iJ != i17) {
                        throw zzfa.f();
                    }
                    return iJ;
                }
                if (i5 == 0) {
                    d1 d1Var2 = (d1) e2VarG;
                    int iM2 = c1.m(bArr, iJ2, b1Var);
                    d1Var2.c(b1Var.f5243b != 0);
                    while (iM2 < i2) {
                        int iJ9 = c1.j(bArr, iM2, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        iM2 = c1.m(bArr, iJ9, b1Var);
                        d1Var2.c(b1Var.f5243b != 0);
                    }
                    return iM2;
                }
                return iJ2;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iJ2 = c1.j(bArr, iJ2, b1Var);
                        int i18 = b1Var.f5242a;
                        if (i18 < 0) {
                            throw zzfa.c();
                        }
                        if (i18 == 0) {
                            e2VarG.add(BuildConfig.FLAVOR);
                        } else {
                            e2VarG.add(new String(bArr, iJ2, i18, f2.f5258a));
                            iJ2 += i18;
                        }
                        while (true) {
                            if (iJ2 >= i2) {
                                break;
                            }
                            int iJ10 = c1.j(bArr, iJ2, b1Var);
                            if (i3 != b1Var.f5242a) {
                                break;
                            }
                            iJ2 = c1.j(bArr, iJ10, b1Var);
                            int i19 = b1Var.f5242a;
                            if (i19 < 0) {
                                throw zzfa.c();
                            }
                            if (i19 == 0) {
                                e2VarG.add(BuildConfig.FLAVOR);
                            } else {
                                e2VarG.add(new String(bArr, iJ2, i19, f2.f5258a));
                                iJ2 += i19;
                            }
                        }
                    } else {
                        iJ2 = c1.j(bArr, iJ2, b1Var);
                        int i20 = b1Var.f5242a;
                        if (i20 < 0) {
                            throw zzfa.c();
                        }
                        if (i20 == 0) {
                            e2VarG.add(BuildConfig.FLAVOR);
                        } else {
                            int i21 = iJ2 + i20;
                            if (!r4.d(bArr, iJ2, i21)) {
                                throw zzfa.b();
                            }
                            e2VarG.add(new String(bArr, iJ2, i20, f2.f5258a));
                            iJ2 = i21;
                        }
                        while (true) {
                            if (iJ2 < i2) {
                                int iJ11 = c1.j(bArr, iJ2, b1Var);
                                if (i3 == b1Var.f5242a) {
                                    iJ2 = c1.j(bArr, iJ11, b1Var);
                                    int i22 = b1Var.f5242a;
                                    if (i22 < 0) {
                                        throw zzfa.c();
                                    }
                                    if (i22 == 0) {
                                        e2VarG.add(BuildConfig.FLAVOR);
                                    } else {
                                        int i23 = iJ2 + i22;
                                        if (!r4.d(bArr, iJ2, i23)) {
                                            throw zzfa.b();
                                        }
                                        e2VarG.add(new String(bArr, iJ2, i22, f2.f5258a));
                                        iJ2 = i23;
                                    }
                                }
                            }
                        }
                    }
                }
                return iJ2;
            case 27:
                if (i5 == 2) {
                    return c1.e(G(i6), i3, bArr, i, i2, e2VarG, b1Var);
                }
                return iJ2;
            case 28:
                if (i5 == 2) {
                    int iJ12 = c1.j(bArr, iJ2, b1Var);
                    int i24 = b1Var.f5242a;
                    if (i24 < 0) {
                        throw zzfa.c();
                    }
                    if (i24 > bArr.length - iJ12) {
                        throw zzfa.f();
                    }
                    if (i24 == 0) {
                        e2VarG.add(l1.g);
                    } else {
                        e2VarG.add(l1.q(bArr, iJ12, i24));
                        iJ12 += i24;
                    }
                    while (true) {
                        if (iJ12 >= i2) {
                            break;
                        }
                        int iJ13 = c1.j(bArr, iJ12, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        iJ12 = c1.j(bArr, iJ13, b1Var);
                        int i25 = b1Var.f5242a;
                        if (i25 < 0) {
                            throw zzfa.c();
                        }
                        if (i25 > bArr.length - iJ12) {
                            throw zzfa.f();
                        }
                        if (i25 == 0) {
                            e2VarG.add(l1.g);
                        } else {
                            e2VarG.add(l1.q(bArr, iJ12, i25));
                            iJ12 += i25;
                        }
                    }
                    return iJ12;
                }
                return iJ2;
            case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
            case R.styleable.AppCompatTheme_buttonStyle /* 44 */:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iJ = c1.l(i3, bArr, i, i2, e2VarG, b1Var);
                    }
                    return iJ2;
                }
                iJ = c1.f(bArr, iJ2, e2VarG, b1Var);
                b2 b2Var = (b2) obj;
                d4 d4Var = b2Var.zzc;
                if (d4Var == d4.a()) {
                    d4Var = null;
                }
                Object objD = o3.d(i4, e2VarG, F(i6), d4Var, this.k);
                if (objD != null) {
                    b2Var.zzc = (d4) objD;
                    return iJ;
                }
                return iJ;
            case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
            case R.styleable.AppCompatTheme_checkedTextViewStyle /* 47 */:
                if (i5 == 2) {
                    c2 c2Var3 = (c2) e2VarG;
                    int iJ14 = c1.j(bArr, iJ2, b1Var);
                    int i26 = b1Var.f5242a + iJ14;
                    while (iJ14 < i26) {
                        iJ14 = c1.j(bArr, iJ14, b1Var);
                        c2Var3.c(p1.a(b1Var.f5242a));
                    }
                    if (iJ14 == i26) {
                        return iJ14;
                    }
                    throw zzfa.f();
                }
                if (i5 == 0) {
                    c2 c2Var4 = (c2) e2VarG;
                    int iJ15 = c1.j(bArr, iJ2, b1Var);
                    c2Var4.c(p1.a(b1Var.f5242a));
                    while (iJ15 < i2) {
                        int iJ16 = c1.j(bArr, iJ15, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        iJ15 = c1.j(bArr, iJ16, b1Var);
                        c2Var4.c(p1.a(b1Var.f5242a));
                    }
                    return iJ15;
                }
                return iJ2;
            case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
            case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                if (i5 == 2) {
                    p2 p2Var5 = (p2) e2VarG;
                    int iJ17 = c1.j(bArr, iJ2, b1Var);
                    int i27 = b1Var.f5242a + iJ17;
                    while (iJ17 < i27) {
                        iJ17 = c1.m(bArr, iJ17, b1Var);
                        p2Var5.c(p1.b(b1Var.f5243b));
                    }
                    if (iJ17 == i27) {
                        return iJ17;
                    }
                    throw zzfa.f();
                }
                if (i5 == 0) {
                    p2 p2Var6 = (p2) e2VarG;
                    int iM3 = c1.m(bArr, iJ2, b1Var);
                    p2Var6.c(p1.b(b1Var.f5243b));
                    while (iM3 < i2) {
                        int iJ18 = c1.j(bArr, iM3, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        iM3 = c1.m(bArr, iJ18, b1Var);
                        p2Var6.c(p1.b(b1Var.f5243b));
                    }
                    return iM3;
                }
                return iJ2;
            default:
                if (i5 == 3) {
                    m3 m3VarG = G(i6);
                    int i28 = (i3 & (-8)) | 4;
                    int iC = c1.c(m3VarG, bArr, i, i2, i28, b1Var);
                    e2VarG.add(b1Var.f5244c);
                    while (iC < i2) {
                        int iJ19 = c1.j(bArr, iC, b1Var);
                        if (i3 != b1Var.f5242a) {
                            break;
                        }
                        iC = c1.c(m3VarG, bArr, iJ19, i2, i28, b1Var);
                        e2VarG.add(b1Var.f5244c);
                    }
                    return iC;
                }
                return iJ2;
        }
    }

    private final int y(int i) {
        if (i < this.f5248c || i > this.f5249d) {
            return -1;
        }
        return B(i, 0);
    }

    private final int z(int i, int i2) {
        if (i < this.f5248c || i > this.f5249d) {
            return -1;
        }
        return B(i, i2);
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final void a(Object obj) {
        int i;
        int i2 = this.h;
        while (true) {
            i = this.i;
            if (i2 >= i) {
                break;
            }
            long jD = D(this.g[i2]) & 1048575;
            Object objF = n4.f(obj, jD);
            if (objF != null) {
                ((u2) objF).d();
                n4.p(obj, jD, objF);
            }
            i2++;
        }
        int length = this.g.length;
        while (i < length) {
            this.j.a(obj, this.g[i]);
            i++;
        }
        this.k.e(obj);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c2 A[LOOP:1: B:45:0x00b1->B:50:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00df A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.m3
    public final boolean b(Object obj) {
        int i;
        int i2;
        List list;
        m3 m3VarG;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int i8 = this.f5246a[i7];
            int iD = D(i7);
            int i9 = this.f5246a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = n.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iD) != 0 && !m(obj, i7, i, i2, i11)) {
                return false;
            }
            int iC = C(iD);
            if (iC == 9 || iC == 17) {
                if (m(obj, i7, i, i2, i11) && !n(obj, iD, G(i7))) {
                    return false;
                }
            } else if (iC == 27) {
                list = (List) n4.f(obj, iD & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    m3VarG = G(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!m3VarG.b(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iC == 60 || iC == 68) {
                if (o(obj, i8, i7) && !n(obj, iD, G(i7))) {
                    return false;
                }
            } else if (iC == 49) {
                list = (List) n4.f(obj, iD & 1048575);
                if (list.isEmpty()) {
                    m3VarG = G(i7);
                    while (i3 < list.size()) {
                        if (!m3VarG.b(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iC == 50 && !((u2) n4.f(obj, iD & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final void c(Object obj, byte[] bArr, int i, int i2, b1 b1Var) throws IOException {
        if (this.f5251f) {
            w(obj, bArr, i, i2, b1Var);
        } else {
            p(obj, bArr, i, i2, 0, b1Var);
        }
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final boolean d(Object obj, Object obj2) {
        boolean zH;
        int length = this.f5246a.length;
        for (int i = 0; i < length; i += 3) {
            int iD = D(i);
            long j = iD & 1048575;
            switch (C(iD)) {
                case 0:
                    if (!k(obj, obj2, i) || Double.doubleToLongBits(n4.a(obj, j)) != Double.doubleToLongBits(n4.a(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!k(obj, obj2, i) || Float.floatToIntBits(n4.b(obj, j)) != Float.floatToIntBits(n4.b(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!k(obj, obj2, i) || n4.d(obj, j) != n4.d(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!k(obj, obj2, i) || n4.d(obj, j) != n4.d(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!k(obj, obj2, i) || n4.c(obj, j) != n4.c(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!k(obj, obj2, i) || n4.d(obj, j) != n4.d(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!k(obj, obj2, i) || n4.c(obj, j) != n4.c(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!k(obj, obj2, i) || n4.t(obj, j) != n4.t(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!k(obj, obj2, i) || !o3.h(n4.f(obj, j), n4.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!k(obj, obj2, i) || !o3.h(n4.f(obj, j), n4.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!k(obj, obj2, i) || !o3.h(n4.f(obj, j), n4.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!k(obj, obj2, i) || n4.c(obj, j) != n4.c(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!k(obj, obj2, i) || n4.c(obj, j) != n4.c(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!k(obj, obj2, i) || n4.c(obj, j) != n4.c(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!k(obj, obj2, i) || n4.d(obj, j) != n4.d(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!k(obj, obj2, i) || n4.c(obj, j) != n4.c(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!k(obj, obj2, i) || n4.d(obj, j) != n4.d(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!k(obj, obj2, i) || !o3.h(n4.f(obj, j), n4.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
                case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
                case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
                case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
                case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
                case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
                case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                case R.styleable.AppCompatTheme_buttonBarButtonStyle /* 39 */:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 40 */:
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 41 */:
                case R.styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 42 */:
                case R.styleable.AppCompatTheme_buttonBarStyle /* 43 */:
                case R.styleable.AppCompatTheme_buttonStyle /* 44 */:
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 45 */:
                case 46:
                case R.styleable.AppCompatTheme_checkedTextViewStyle /* 47 */:
                case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
                    zH = o3.h(n4.f(obj, j), n4.f(obj2, j));
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
                    zH = o3.h(n4.f(obj, j), n4.f(obj2, j));
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
                case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
                case R.styleable.AppCompatTheme_colorError /* 54 */:
                case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                case R.styleable.AppCompatTheme_controlBackground /* 58 */:
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 59 */:
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 60 */:
                case R.styleable.AppCompatTheme_dialogTheme /* 61 */:
                case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 64 */:
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                    long jA = A(i) & 1048575;
                    if (n4.c(obj, jA) != n4.c(obj2, jA) || !o3.h(n4.f(obj, j), n4.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zH) {
                return false;
            }
        }
        return this.k.a(obj).equals(this.k.a(obj2));
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final void e(Object obj, Object obj2) {
        Objects.requireNonNull(obj2);
        for (int i = 0; i < this.f5246a.length; i += 3) {
            int iD = D(i);
            long j = 1048575 & iD;
            int i2 = this.f5246a[i];
            switch (C(iD)) {
                case 0:
                    if (l(obj2, i)) {
                        n4.l(obj, j, n4.a(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 1:
                    if (l(obj2, i)) {
                        n4.m(obj, j, n4.b(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 2:
                    if (l(obj2, i)) {
                        n4.o(obj, j, n4.d(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 3:
                    if (l(obj2, i)) {
                        n4.o(obj, j, n4.d(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 4:
                    if (l(obj2, i)) {
                        n4.n(obj, j, n4.c(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 5:
                    if (l(obj2, i)) {
                        n4.o(obj, j, n4.d(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 6:
                    if (l(obj2, i)) {
                        n4.n(obj, j, n4.c(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 7:
                    if (l(obj2, i)) {
                        n4.k(obj, j, n4.t(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 8:
                    if (l(obj2, i)) {
                        n4.p(obj, j, n4.f(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 9:
                    g(obj, obj2, i);
                    break;
                case 10:
                    if (l(obj2, i)) {
                        n4.p(obj, j, n4.f(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 11:
                    if (l(obj2, i)) {
                        n4.n(obj, j, n4.c(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 12:
                    if (l(obj2, i)) {
                        n4.n(obj, j, n4.c(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 13:
                    if (l(obj2, i)) {
                        n4.n(obj, j, n4.c(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 14:
                    if (l(obj2, i)) {
                        n4.o(obj, j, n4.d(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 15:
                    if (l(obj2, i)) {
                        n4.n(obj, j, n4.c(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 16:
                    if (l(obj2, i)) {
                        n4.o(obj, j, n4.d(obj2, j));
                        i(obj, i);
                    }
                    break;
                case 17:
                    g(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
                case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
                case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
                case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
                case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
                case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
                case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                case R.styleable.AppCompatTheme_buttonBarButtonStyle /* 39 */:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 40 */:
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 41 */:
                case R.styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 42 */:
                case R.styleable.AppCompatTheme_buttonBarStyle /* 43 */:
                case R.styleable.AppCompatTheme_buttonStyle /* 44 */:
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 45 */:
                case 46:
                case R.styleable.AppCompatTheme_checkedTextViewStyle /* 47 */:
                case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
                    this.j.b(obj, obj2, j);
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
                    o3.i(this.l, obj, obj2, j);
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
                case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
                case R.styleable.AppCompatTheme_colorError /* 54 */:
                case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                case R.styleable.AppCompatTheme_controlBackground /* 58 */:
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 59 */:
                    if (o(obj2, i2, i)) {
                        n4.p(obj, j, n4.f(obj2, j));
                        j(obj, i2, i);
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 60 */:
                    h(obj, obj2, i);
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 61 */:
                case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 64 */:
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                    if (o(obj2, i2, i)) {
                        n4.p(obj, j, n4.f(obj2, j));
                        j(obj, i2, i);
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                    h(obj, obj2, i);
                    break;
            }
        }
        o3.f(this.k, obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0349 A[PHI: r0 r28
      0x0349: PHI (r0v69 int) = (r0v65 int), (r0v71 int) binds: [B:133:0x03a1, B:120:0x0347] A[DONT_GENERATE, DONT_INLINE]
      0x0349: PHI (r28v9 sun.misc.Unsafe) = (r28v7 sun.misc.Unsafe), (r28v10 sun.misc.Unsafe) binds: [B:133:0x03a1, B:120:0x0347] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x0361 A[PHI: r0 r28
      0x0361: PHI (r0v68 int) = (r0v65 int), (r0v71 int) binds: [B:133:0x03a1, B:120:0x0347] A[DONT_GENERATE, DONT_INLINE]
      0x0361: PHI (r28v8 sun.misc.Unsafe) = (r28v7 sun.misc.Unsafe), (r28v10 sun.misc.Unsafe) binds: [B:133:0x03a1, B:120:0x0347] A[DONT_GENERATE, DONT_INLINE]] */
    final int p(Object obj, byte[] bArr, int i, int i2, int i3, b1 b1Var) throws IOException {
        Unsafe unsafe;
        Object obj2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        this = this;
        obj = obj;
        bArr = bArr;
        i2 = i2;
        int i19 = i3;
        b1Var = b1Var;
        Unsafe unsafe2 = n;
        int i20 = i;
        int i21 = 0;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        while (true) {
            if (i20 >= i2) {
                unsafe = unsafe2;
                i3 = i19;
                break;
            }
            int i26 = i20 + 1;
            byte b2 = bArr[i20];
            if (b2 < 0) {
                int iK = c1.k(b2, bArr, i26, b1Var);
                i4 = b1Var.f5242a;
                i26 = iK;
            } else {
                i4 = b2;
            }
            int i27 = i4 >>> 3;
            int i28 = i4 & 7;
            int iZ = i27 > i22 ? this.z(i27, i23 / 3) : this.y(i27);
            if (iZ == -1) {
                i5 = i27;
                i6 = i26;
                i7 = i4;
                i8 = i24;
                unsafe = unsafe2;
                i3 = i19;
                i9 = 0;
            } else {
                int[] iArr = this.f5246a;
                int i29 = iArr[iZ + 1];
                int iC = C(i29);
                i5 = i27;
                int i30 = i26;
                long j = i29 & 1048575;
                if (iC <= 17) {
                    int i31 = iArr[iZ + 2];
                    int i32 = 1 << (i31 >>> 20);
                    int i33 = i31 & 1048575;
                    if (i33 != i25) {
                        if (i25 != 1048575) {
                            unsafe2.putInt(obj, i25, i24);
                        }
                        i24 = unsafe2.getInt(obj, i33);
                        i10 = i33;
                    } else {
                        i10 = i25;
                    }
                    int i34 = i24;
                    switch (iC) {
                        case 0:
                            i11 = iZ;
                            i12 = i30;
                            if (i28 == 1) {
                                n4.l(obj, j, Double.longBitsToDouble(c1.n(bArr, i12)));
                                i20 = i12 + 8;
                                i24 = i34 | i32;
                                i23 = i11;
                                i21 = i4;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i12;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 1:
                            i11 = iZ;
                            i12 = i30;
                            if (i28 == 5) {
                                n4.m(obj, j, Float.intBitsToFloat(c1.b(bArr, i12)));
                                i20 = i12 + 4;
                                i24 = i34 | i32;
                                i23 = i11;
                                i21 = i4;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i12;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 2:
                        case 3:
                            i11 = iZ;
                            i12 = i30;
                            if (i28 == 0) {
                                int iM = c1.m(bArr, i12, b1Var);
                                unsafe2.putLong(obj, j, b1Var.f5243b);
                                i24 = i34 | i32;
                                i20 = iM;
                                i23 = i11;
                                i21 = i4;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i12;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 4:
                        case 11:
                            i11 = iZ;
                            i12 = i30;
                            if (i28 == 0) {
                                i20 = c1.j(bArr, i12, b1Var);
                                unsafe2.putInt(obj, j, b1Var.f5242a);
                                i24 = i34 | i32;
                                i23 = i11;
                                i21 = i4;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i12;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 5:
                        case 14:
                            i11 = iZ;
                            i13 = i4;
                            i14 = i30;
                            if (i28 == 1) {
                                i4 = i13;
                                i12 = i14;
                                unsafe2.putLong(obj, j, c1.n(bArr, i14));
                                i20 = i12 + 8;
                                i24 = i34 | i32;
                                i23 = i11;
                                i21 = i4;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i4 = i13;
                                i17 = i14;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 6:
                        case 13:
                            i11 = iZ;
                            i13 = i4;
                            i14 = i30;
                            if (i28 == 5) {
                                unsafe2.putInt(obj, j, c1.b(bArr, i14));
                                i20 = i14 + 4;
                                i24 = i34 | i32;
                                i21 = i13;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i4 = i13;
                                i17 = i14;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 7:
                            i11 = iZ;
                            i13 = i4;
                            i14 = i30;
                            if (i28 == 0) {
                                i20 = c1.m(bArr, i14, b1Var);
                                n4.k(obj, j, b1Var.f5243b != 0);
                                i24 = i34 | i32;
                                i21 = i13;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i4 = i13;
                                i17 = i14;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 8:
                            i11 = iZ;
                            i13 = i4;
                            i14 = i30;
                            if (i28 == 2) {
                                i20 = (536870912 & i29) == 0 ? c1.g(bArr, i14, b1Var) : c1.h(bArr, i14, b1Var);
                                unsafe2.putObject(obj, j, b1Var.f5244c);
                                i24 = i34 | i32;
                                i21 = i13;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i4 = i13;
                                i17 = i14;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 9:
                            i11 = iZ;
                            i15 = i4;
                            i16 = i30;
                            if (i28 == 2) {
                                i20 = c1.d(this.G(i11), bArr, i16, i2, b1Var);
                                if ((i34 & i32) == 0) {
                                    unsafe2.putObject(obj, j, b1Var.f5244c);
                                } else {
                                    unsafe2.putObject(obj, j, f2.g(unsafe2.getObject(obj, j), b1Var.f5244c));
                                }
                                i24 = i34 | i32;
                                i21 = i15;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i16;
                                i4 = i15;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 10:
                            i11 = iZ;
                            i15 = i4;
                            i16 = i30;
                            if (i28 == 2) {
                                i20 = c1.a(bArr, i16, b1Var);
                                unsafe2.putObject(obj, j, b1Var.f5244c);
                                i24 = i34 | i32;
                                i21 = i15;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i16;
                                i4 = i15;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 12:
                            i11 = iZ;
                            i15 = i4;
                            i16 = i30;
                            if (i28 == 0) {
                                i20 = c1.j(bArr, i16, b1Var);
                                int i35 = b1Var.f5242a;
                                d2 d2VarF = this.F(i11);
                                if (d2VarF == null || d2VarF.zza()) {
                                    unsafe2.putInt(obj, j, i35);
                                    i24 = i34 | i32;
                                } else {
                                    q(obj).f(i15, Long.valueOf(i35));
                                    i24 = i34;
                                }
                                i21 = i15;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i16;
                                i4 = i15;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 15:
                            i11 = iZ;
                            i15 = i4;
                            i16 = i30;
                            if (i28 == 0) {
                                i20 = c1.j(bArr, i16, b1Var);
                                unsafe2.putInt(obj, j, p1.a(b1Var.f5242a));
                                i24 = i34 | i32;
                                i21 = i15;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i16;
                                i4 = i15;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        case 16:
                            if (i28 == 0) {
                                int iM2 = c1.m(bArr, i30, b1Var);
                                i11 = iZ;
                                i15 = i4;
                                unsafe2.putLong(obj, j, p1.b(b1Var.f5243b));
                                i24 = i34 | i32;
                                i20 = iM2;
                                i21 = i15;
                                i23 = i11;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i11 = iZ;
                                i14 = i30;
                                i17 = i14;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                        default:
                            i11 = iZ;
                            i12 = i30;
                            if (i28 == 3) {
                                i20 = c1.c(this.G(i11), bArr, i12, i2, (i5 << 3) | 4, b1Var);
                                if ((i34 & i32) == 0) {
                                    unsafe2.putObject(obj, j, b1Var.f5244c);
                                } else {
                                    unsafe2.putObject(obj, j, f2.g(unsafe2.getObject(obj, j), b1Var.f5244c));
                                }
                                i24 = i34 | i32;
                                bArr = bArr;
                                i23 = i11;
                                i21 = i4;
                                i22 = i5;
                                i25 = i10;
                                i19 = i3;
                            } else {
                                i17 = i12;
                                i3 = i3;
                                i8 = i34;
                                unsafe = unsafe2;
                                i9 = i11;
                                i7 = i4;
                                i6 = i17;
                                i25 = i10;
                            }
                            break;
                    }
                } else {
                    int i36 = i4;
                    int i37 = iZ;
                    if (iC != 27) {
                        i9 = i37;
                        i8 = i24;
                        i10 = i25;
                        if (iC <= 49) {
                            unsafe = unsafe2;
                            i20 = x(obj, bArr, i30, i2, i36, i5, i28, i9, i29, iC, j, b1Var);
                            if (i20 != i30) {
                                i19 = i3;
                                i21 = i36;
                                i22 = i5;
                                i23 = i9;
                                i24 = i8;
                                i25 = i10;
                            } else {
                                i6 = i20;
                                i7 = i36;
                                i25 = i10;
                            }
                            unsafe2 = unsafe;
                        } else {
                            unsafe = unsafe2;
                            i18 = i30;
                            if (iC != 50) {
                                i20 = v(obj, bArr, i18, i2, i36, i5, i28, i29, iC, j, i9, b1Var);
                                if (i20 != i18) {
                                    i19 = i3;
                                    i21 = i36;
                                    i22 = i5;
                                    i23 = i9;
                                    i24 = i8;
                                    i25 = i10;
                                } else {
                                    i6 = i20;
                                    i7 = i36;
                                    i25 = i10;
                                }
                                unsafe2 = unsafe;
                            } else if (i28 == 2) {
                                u(obj, bArr, i18, i2, i9, j, b1Var);
                                throw null;
                            }
                        }
                    } else if (i28 == 2) {
                        e2 e2VarG = (e2) unsafe2.getObject(obj, j);
                        if (!e2VarG.zzc()) {
                            int size = e2VarG.size();
                            e2VarG = e2VarG.g(size == 0 ? 10 : size + size);
                            unsafe2.putObject(obj, j, e2VarG);
                        }
                        i21 = i36;
                        i20 = c1.e(this.G(i37), i21, bArr, i30, i2, e2VarG, b1Var);
                        bArr = bArr;
                        i2 = i2;
                        i19 = i3;
                        i22 = i5;
                        i23 = i37;
                        i24 = i24;
                        i25 = i25;
                    } else {
                        i9 = i37;
                        i8 = i24;
                        i10 = i25;
                        unsafe = unsafe2;
                        i18 = i30;
                    }
                    i6 = i18;
                    i7 = i36;
                    i25 = i10;
                }
            }
            if (i7 != i3 || i3 == 0) {
                i20 = c1.i(i7, bArr, i6, i2, q(obj), b1Var);
                i19 = i3;
                i21 = i7;
                i22 = i5;
                i23 = i9;
                i24 = i8;
                unsafe2 = unsafe;
            } else {
                i20 = i6;
                i21 = i7;
                i24 = i8;
            }
        }
        if (i25 != 1048575) {
            long j2 = i25;
            obj2 = obj;
            unsafe.putInt(obj2, j2, i24);
        } else {
            obj2 = obj;
        }
        for (int i38 = this.h; i38 < this.i; i38++) {
            int i39 = this.g[i38];
            int i40 = this.f5246a[i39];
            Object objF = n4.f(obj2, D(i39) & 1048575);
            if (objF != null && F(i39) != null) {
                throw null;
            }
        }
        if (i3 == 0) {
            if (i20 != i2) {
                throw zzfa.d();
            }
        } else if (i20 > i2 || i21 != i3) {
            throw zzfa.d();
        }
        return i20;
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final int zza(Object obj) {
        int i;
        int iC;
        int length = this.f5246a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iD = D(i3);
            int i4 = this.f5246a[i3];
            long j = 1048575 & iD;
            int iHashCode = 37;
            switch (C(iD)) {
                case 0:
                    i = i2 * 53;
                    iC = f2.c(Double.doubleToLongBits(n4.a(obj, j)));
                    i2 = i + iC;
                    break;
                case 1:
                    i = i2 * 53;
                    iC = Float.floatToIntBits(n4.b(obj, j));
                    i2 = i + iC;
                    break;
                case 2:
                    i = i2 * 53;
                    iC = f2.c(n4.d(obj, j));
                    i2 = i + iC;
                    break;
                case 3:
                    i = i2 * 53;
                    iC = f2.c(n4.d(obj, j));
                    i2 = i + iC;
                    break;
                case 4:
                    i = i2 * 53;
                    iC = n4.c(obj, j);
                    i2 = i + iC;
                    break;
                case 5:
                    i = i2 * 53;
                    iC = f2.c(n4.d(obj, j));
                    i2 = i + iC;
                    break;
                case 6:
                    i = i2 * 53;
                    iC = n4.c(obj, j);
                    i2 = i + iC;
                    break;
                case 7:
                    i = i2 * 53;
                    iC = f2.a(n4.t(obj, j));
                    i2 = i + iC;
                    break;
                case 8:
                    i = i2 * 53;
                    iC = ((String) n4.f(obj, j)).hashCode();
                    i2 = i + iC;
                    break;
                case 9:
                    Object objF = n4.f(obj, j);
                    if (objF != null) {
                        iHashCode = objF.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iC = n4.f(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 11:
                    i = i2 * 53;
                    iC = n4.c(obj, j);
                    i2 = i + iC;
                    break;
                case 12:
                    i = i2 * 53;
                    iC = n4.c(obj, j);
                    i2 = i + iC;
                    break;
                case 13:
                    i = i2 * 53;
                    iC = n4.c(obj, j);
                    i2 = i + iC;
                    break;
                case 14:
                    i = i2 * 53;
                    iC = f2.c(n4.d(obj, j));
                    i2 = i + iC;
                    break;
                case 15:
                    i = i2 * 53;
                    iC = n4.c(obj, j);
                    i2 = i + iC;
                    break;
                case 16:
                    i = i2 * 53;
                    iC = f2.c(n4.d(obj, j));
                    i2 = i + iC;
                    break;
                case 17:
                    Object objF2 = n4.f(obj, j);
                    if (objF2 != null) {
                        iHashCode = objF2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
                case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
                case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
                case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
                case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
                case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
                case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                case R.styleable.AppCompatTheme_buttonBarButtonStyle /* 39 */:
                case R.styleable.AppCompatTheme_buttonBarNegativeButtonStyle /* 40 */:
                case R.styleable.AppCompatTheme_buttonBarNeutralButtonStyle /* 41 */:
                case R.styleable.AppCompatTheme_buttonBarPositiveButtonStyle /* 42 */:
                case R.styleable.AppCompatTheme_buttonBarStyle /* 43 */:
                case R.styleable.AppCompatTheme_buttonStyle /* 44 */:
                case R.styleable.AppCompatTheme_buttonStyleSmall /* 45 */:
                case 46:
                case R.styleable.AppCompatTheme_checkedTextViewStyle /* 47 */:
                case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
                    i = i2 * 53;
                    iC = n4.f(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
                    i = i2 * 53;
                    iC = n4.f(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = f2.c(Double.doubleToLongBits(((Double) n4.f(obj, j)).doubleValue()));
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Float.floatToIntBits(((Float) n4.f(obj, j)).floatValue());
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = f2.c(E(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorError /* 54 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = f2.c(E(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = t(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = f2.c(E(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = t(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_controlBackground /* 58 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = f2.a(((Boolean) n4.f(obj, j)).booleanValue());
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogCornerRadius /* 59 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = ((String) n4.f(obj, j)).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogPreferredPadding /* 60 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = n4.f(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_dialogTheme /* 61 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = n4.f(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerHorizontal /* 62 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = t(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_dividerVertical /* 63 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = t(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropDownListViewStyle /* 64 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = t(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight /* 65 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = f2.c(E(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextBackground /* 66 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = t(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextColor /* 67 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = f2.c(E(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case R.styleable.AppCompatTheme_editTextStyle /* 68 */:
                    if (o(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = n4.f(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
            }
        }
        return (i2 * 53) + this.k.a(obj).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.m3
    public final Object zzd() {
        return ((b2) this.f5250e).g(4, null, null);
    }
}
