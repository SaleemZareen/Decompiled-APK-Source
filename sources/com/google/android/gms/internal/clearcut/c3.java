package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5397a = C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r3<?, ?> f5398b = w(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r3<?, ?> f5399c = w(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r3<?, ?> f5400d = new t3();

    public static r3<?, ?> A() {
        return f5399c;
    }

    public static r3<?, ?> B() {
        return f5400d;
    }

    private static Class<?> C() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> D() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int E(List<Integer> list) {
        int iD0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f1) {
            f1 f1Var = (f1) list;
            iD0 = 0;
            while (i < size) {
                iD0 += zzbn.D0(f1Var.getInt(i));
                i++;
            }
        } else {
            iD0 = 0;
            while (i < size) {
                iD0 += zzbn.D0(list.get(i).intValue());
                i++;
            }
        }
        return iD0;
    }

    public static void F(int i, List<Long> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzn(i, list, z);
    }

    static int G(List<Integer> list) {
        int iE0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f1) {
            f1 f1Var = (f1) list;
            iE0 = 0;
            while (i < size) {
                iE0 += zzbn.E0(f1Var.getInt(i));
                i++;
            }
        } else {
            iE0 = 0;
            while (i < size) {
                iE0 += zzbn.E0(list.get(i).intValue());
                i++;
            }
        }
        return iE0;
    }

    public static void H(int i, List<Long> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zze(i, list, z);
    }

    public static void I(Class<?> cls) {
        Class<?> cls2;
        if (!e1.class.isAssignableFrom(cls) && (cls2 = f5397a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static int J(List<Integer> list) {
        int iF0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f1) {
            f1 f1Var = (f1) list;
            iF0 = 0;
            while (i < size) {
                iF0 += zzbn.F0(f1Var.getInt(i));
                i++;
            }
        } else {
            iF0 = 0;
            while (i < size) {
                iF0 += zzbn.F0(list.get(i).intValue());
                i++;
            }
        }
        return iF0;
    }

    public static void K(int i, List<Long> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzl(i, list, z);
    }

    static int L(List<?> list) {
        return list.size() << 2;
    }

    public static void M(int i, List<Integer> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zza(i, list, z);
    }

    static int N(List<?> list) {
        return list.size() << 3;
    }

    public static void O(int i, List<Integer> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzj(i, list, z);
    }

    static int P(List<?> list) {
        return list.size();
    }

    public static void Q(int i, List<Integer> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzm(i, list, z);
    }

    public static void R(int i, List<Integer> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzb(i, list, z);
    }

    public static void S(int i, List<Integer> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzk(i, list, z);
    }

    public static void T(int i, List<Integer> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzh(i, list, z);
    }

    public static void U(int i, List<Boolean> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzi(i, list, z);
    }

    static int V(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return a(list) + (list.size() * zzbn.C0(i));
    }

    static int W(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return j(list) + (size * zzbn.C0(i));
    }

    static int X(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return q(list) + (size * zzbn.C0(i));
    }

    static int Y(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return v(list) + (size * zzbn.C0(i));
    }

    static int Z(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return E(list) + (size * zzbn.C0(i));
    }

    static int a(List<Long> list) {
        int iF0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w1) {
            w1 w1Var = (w1) list;
            iF0 = 0;
            while (i < size) {
                iF0 += zzbn.f0(w1Var.c(i));
                i++;
            }
        } else {
            iF0 = 0;
            while (i < size) {
                iF0 += zzbn.f0(list.get(i).longValue());
                i++;
            }
        }
        return iF0;
    }

    static int a0(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return G(list) + (size * zzbn.C0(i));
    }

    private static <UT, UB> UB b(int i, int i2, UB ub, r3<UT, UB> r3Var) {
        if (ub == null) {
            ub = r3Var.f();
        }
        r3Var.a(ub, i, i2);
        return ub;
    }

    static int b0(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return J(list) + (size * zzbn.C0(i));
    }

    static <UT, UB> UB c(int i, List<Integer> list, i1<?> i1Var, UB ub, r3<UT, UB> r3Var) {
        if (i1Var == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = list.get(i3).intValue();
                if (i1Var.zzb(iIntValue) != null) {
                    if (i3 != i2) {
                        list.set(i2, Integer.valueOf(iIntValue));
                    }
                    i2++;
                } else {
                    ub = (UB) b(i, iIntValue, ub, r3Var);
                }
            }
            if (i2 != size) {
                list.subList(i2, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (i1Var.zzb(iIntValue2) == null) {
                    ub = (UB) b(i, iIntValue2, ub, r3Var);
                    it.remove();
                }
            }
        }
        return ub;
    }

    static int c0(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbn.u0(i, 0);
    }

    public static void d(int i, List<String> list, m4 m4Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zza(i, list);
    }

    static int d0(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbn.l0(i, 0L);
    }

    public static void e(int i, List<?> list, m4 m4Var, a3 a3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.k(i, list, a3Var);
    }

    static int e0(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzbn.Q(i, true);
    }

    public static void f(int i, List<Double> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzg(i, list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends y0<FT>> void g(r0<FT> r0Var, T t, T t2) {
        v0<T> v0VarB = r0Var.b(t2);
        if (v0VarB.b()) {
            return;
        }
        r0Var.e(t).i(v0VarB);
    }

    static <T> void h(d2 d2Var, T t, T t2, long j) {
        y3.i(t, j, d2Var.zzb(y3.M(t, j), y3.M(t2, j)));
    }

    static <T, UT, UB> void i(r3<UT, UB> r3Var, T t, T t2) {
        r3Var.g(t, r3Var.i(r3Var.k(t), r3Var.k(t2)));
    }

    static int j(List<Long> list) {
        int iI0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w1) {
            w1 w1Var = (w1) list;
            iI0 = 0;
            while (i < size) {
                iI0 += zzbn.i0(w1Var.c(i));
                i++;
            }
        } else {
            iI0 = 0;
            while (i < size) {
                iI0 += zzbn.i0(list.get(i).longValue());
                i++;
            }
        }
        return iI0;
    }

    public static void k(int i, List<a0> list, m4 m4Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzb(i, list);
    }

    public static void l(int i, List<?> list, m4 m4Var, a3 a3Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.g(i, list, a3Var);
    }

    public static void m(int i, List<Float> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzf(i, list, z);
    }

    static int n(int i, Object obj, a3 a3Var) {
        return obj instanceof p1 ? zzbn.d(i, (p1) obj) : zzbn.B(i, (i2) obj, a3Var);
    }

    static int o(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iC0 = zzbn.C0(i) * size;
        if (list instanceof r1) {
            r1 r1Var = (r1) list;
            while (i2 < size) {
                Object objV = r1Var.v(i2);
                iC0 += objV instanceof a0 ? zzbn.D((a0) objV) : zzbn.r0((String) objV);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iC0 += obj instanceof a0 ? zzbn.D((a0) obj) : zzbn.r0((String) obj);
                i2++;
            }
        }
        return iC0;
    }

    static int p(int i, List<?> list, a3 a3Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC0 = zzbn.C0(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iC0 += obj instanceof p1 ? zzbn.e((p1) obj) : zzbn.E((i2) obj, a3Var);
        }
        return iC0;
    }

    static int q(List<Long> list) {
        int iM0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof w1) {
            w1 w1Var = (w1) list;
            iM0 = 0;
            while (i < size) {
                iM0 += zzbn.m0(w1Var.c(i));
                i++;
            }
        } else {
            iM0 = 0;
            while (i < size) {
                iM0 += zzbn.m0(list.get(i).longValue());
                i++;
            }
        }
        return iM0;
    }

    public static void r(int i, List<Long> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzc(i, list, z);
    }

    public static boolean s(int i, int i2, int i3) {
        if (i2 < 40) {
            return true;
        }
        long j = i3;
        return ((((long) i2) - ((long) i)) + 1) + 9 <= ((2 * j) + 3) + ((j + 3) * 3);
    }

    static int t(int i, List<a0> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iC0 = size * zzbn.C0(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iC0 += zzbn.D(list.get(i2));
        }
        return iC0;
    }

    static int u(int i, List<i2> list, a3 a3Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iP = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iP += zzbn.P(i, list.get(i2), a3Var);
        }
        return iP;
    }

    static int v(List<Integer> list) {
        int iI0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof f1) {
            f1 f1Var = (f1) list;
            iI0 = 0;
            while (i < size) {
                iI0 += zzbn.I0(f1Var.getInt(i));
                i++;
            }
        } else {
            iI0 = 0;
            while (i < size) {
                iI0 += zzbn.I0(list.get(i).intValue());
                i++;
            }
        }
        return iI0;
    }

    private static r3<?, ?> w(boolean z) {
        try {
            Class<?> clsD = D();
            if (clsD == null) {
                return null;
            }
            return (r3) clsD.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void x(int i, List<Long> list, m4 m4Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m4Var.zzd(i, list, z);
    }

    static boolean y(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static r3<?, ?> z() {
        return f5398b;
    }
}
