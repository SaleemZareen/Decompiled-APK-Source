package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: UnknownFieldSetLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m1 f9813f = new m1(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f9815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f9816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9818e;

    private m1() {
        this(0, new int[8], new Object[8], true);
    }

    private void b() {
        int i = this.f9814a;
        int[] iArr = this.f9815b;
        if (i == iArr.length) {
            int i2 = i + (i < 4 ? 8 : i >> 1);
            this.f9815b = Arrays.copyOf(iArr, i2);
            this.f9816c = Arrays.copyOf(this.f9816c, i2);
        }
    }

    public static m1 c() {
        return f9813f;
    }

    private static int f(int[] iArr, int i) {
        int i2 = 17;
        for (int i3 = 0; i3 < i; i3++) {
            i2 = (i2 * 31) + iArr[i3];
        }
        return i2;
    }

    private static int g(Object[] objArr, int i) {
        int iHashCode = 17;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + objArr[i2].hashCode();
        }
        return iHashCode;
    }

    static m1 i(m1 m1Var, m1 m1Var2) {
        int i = m1Var.f9814a + m1Var2.f9814a;
        int[] iArrCopyOf = Arrays.copyOf(m1Var.f9815b, i);
        System.arraycopy(m1Var2.f9815b, 0, iArrCopyOf, m1Var.f9814a, m1Var2.f9814a);
        Object[] objArrCopyOf = Arrays.copyOf(m1Var.f9816c, i);
        System.arraycopy(m1Var2.f9816c, 0, objArrCopyOf, m1Var.f9814a, m1Var2.f9814a);
        return new m1(i, iArrCopyOf, objArrCopyOf, true);
    }

    static m1 j() {
        return new m1();
    }

    private static boolean k(Object[] objArr, Object[] objArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    private static boolean n(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static void p(int i, Object obj, s1 s1Var) throws IOException {
        int iA = r1.a(i);
        int iB = r1.b(i);
        if (iB == 0) {
            s1Var.e(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            s1Var.A(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            s1Var.l(iA, (h) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.d());
            }
            s1Var.p(iA, ((Integer) obj).intValue());
        } else if (s1Var.B() == s1.a.ASCENDING) {
            s1Var.k(iA);
            ((m1) obj).q(s1Var);
            s1Var.F(iA);
        } else {
            s1Var.F(iA);
            ((m1) obj).q(s1Var);
            s1Var.k(iA);
        }
    }

    void a() {
        if (!this.f9818e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iX;
        int i = this.f9817d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f9814a; i3++) {
            int i4 = this.f9815b[i3];
            int iA = r1.a(i4);
            int iB = r1.b(i4);
            if (iB == 0) {
                iX = CodedOutputStream.X(iA, ((Long) this.f9816c[i3]).longValue());
            } else if (iB == 1) {
                iX = CodedOutputStream.o(iA, ((Long) this.f9816c[i3]).longValue());
            } else if (iB == 2) {
                iX = CodedOutputStream.g(iA, (h) this.f9816c[i3]);
            } else if (iB == 3) {
                iX = (CodedOutputStream.U(iA) * 2) + ((m1) this.f9816c[i3]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.d());
                }
                iX = CodedOutputStream.m(iA, ((Integer) this.f9816c[i3]).intValue());
            }
            i2 += iX;
        }
        this.f9817d = i2;
        return i2;
    }

    public int e() {
        int i = this.f9817d;
        if (i != -1) {
            return i;
        }
        int I = 0;
        for (int i2 = 0; i2 < this.f9814a; i2++) {
            I += CodedOutputStream.I(r1.a(this.f9815b[i2]), (h) this.f9816c[i2]);
        }
        this.f9817d = I;
        return I;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        int i = this.f9814a;
        return i == m1Var.f9814a && n(this.f9815b, m1Var.f9815b, i) && k(this.f9816c, m1Var.f9816c, this.f9814a);
    }

    public void h() {
        this.f9818e = false;
    }

    public int hashCode() {
        int i = this.f9814a;
        return ((((527 + i) * 31) + f(this.f9815b, i)) * 31) + g(this.f9816c, this.f9814a);
    }

    final void l(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f9814a; i2++) {
            s0.c(sb, i, String.valueOf(r1.a(this.f9815b[i2])), this.f9816c[i2]);
        }
    }

    void m(int i, Object obj) {
        a();
        b();
        int[] iArr = this.f9815b;
        int i2 = this.f9814a;
        iArr[i2] = i;
        this.f9816c[i2] = obj;
        this.f9814a = i2 + 1;
    }

    void o(s1 s1Var) throws IOException {
        if (s1Var.B() == s1.a.DESCENDING) {
            for (int i = this.f9814a - 1; i >= 0; i--) {
                s1Var.h(r1.a(this.f9815b[i]), this.f9816c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f9814a; i2++) {
            s1Var.h(r1.a(this.f9815b[i2]), this.f9816c[i2]);
        }
    }

    public void q(s1 s1Var) throws IOException {
        if (this.f9814a == 0) {
            return;
        }
        if (s1Var.B() == s1.a.ASCENDING) {
            for (int i = 0; i < this.f9814a; i++) {
                p(this.f9815b[i], this.f9816c[i], s1Var);
            }
            return;
        }
        for (int i2 = this.f9814a - 1; i2 >= 0; i2--) {
            p(this.f9815b[i2], this.f9816c[i2], s1Var);
        }
    }

    private m1(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f9817d = -1;
        this.f9814a = i;
        this.f9815b = iArr;
        this.f9816c = objArr;
        this.f9818e = z;
    }
}
