package com.google.android.gms.internal.drive;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f5666a = A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i6<?, ?> f5667b = D(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i6<?, ?> f5668c = D(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final i6<?, ?> f5669d = new k6();

    private static Class<?> A() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> B() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static int C(List<Integer> list) {
        int iS;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof a4) {
            a4 a4Var = (a4) list;
            iS = 0;
            while (i < size) {
                iS += zzjr.s(a4Var.getInt(i));
                i++;
            }
        } else {
            iS = 0;
            while (i < size) {
                iS += zzjr.s(list.get(i).intValue());
                i++;
            }
        }
        return iS;
    }

    private static i6<?, ?> D(boolean z) {
        try {
            Class<?> clsB = B();
            if (clsB == null) {
                return null;
            }
            return (i6) clsB.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void E(int i, List<Long> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zze(i, list, z);
    }

    static int F(List<Integer> list) {
        int iT;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof a4) {
            a4 a4Var = (a4) list;
            iT = 0;
            while (i < size) {
                iT += zzjr.t(a4Var.getInt(i));
                i++;
            }
        } else {
            iT = 0;
            while (i < size) {
                iT += zzjr.t(list.get(i).intValue());
                i++;
            }
        }
        return iT;
    }

    public static void G(int i, List<Long> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzl(i, list, z);
    }

    public static void H(Class<?> cls) {
        Class<?> cls2;
        if (!z3.class.isAssignableFrom(cls) && (cls2 = f5666a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static int I(List<?> list) {
        return list.size() << 2;
    }

    public static void J(int i, List<Integer> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zza(i, list, z);
    }

    static int K(List<?> list) {
        return list.size() << 3;
    }

    public static void L(int i, List<Integer> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzj(i, list, z);
    }

    static int M(List<?> list) {
        return list.size();
    }

    public static void N(int i, List<Integer> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzm(i, list, z);
    }

    public static void O(int i, List<Integer> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzb(i, list, z);
    }

    public static void P(int i, List<Integer> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzk(i, list, z);
    }

    public static void Q(int i, List<Integer> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzh(i, list, z);
    }

    public static void R(int i, List<Boolean> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzi(i, list, z);
    }

    static int S(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return a(list) + (list.size() * zzjr.q(i));
    }

    static int T(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return h(list) + (size * zzjr.q(i));
    }

    static int U(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return o(list) + (size * zzjr.q(i));
    }

    static int V(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return s(list) + (size * zzjr.q(i));
    }

    static int W(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return v(list) + (size * zzjr.q(i));
    }

    static int X(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C(list) + (size * zzjr.q(i));
    }

    static int Y(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return F(list) + (size * zzjr.q(i));
    }

    static int Z(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.p0(i, 0);
    }

    static int a(List<Long> list) {
        int iX0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof r4) {
            r4 r4Var = (r4) list;
            iX0 = 0;
            while (i < size) {
                iX0 += zzjr.x0(r4Var.c(i));
                i++;
            }
        } else {
            iX0 = 0;
            while (i < size) {
                iX0 += zzjr.x0(list.get(i).longValue());
                i++;
            }
        }
        return iX0;
    }

    static int a0(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.l0(i, 0L);
    }

    public static void b(int i, List<String> list, c7 c7Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zza(i, list);
    }

    static int b0(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzjr.Q(i, true);
    }

    public static void c(int i, List<?> list, c7 c7Var, r5 r5Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.i(i, list, r5Var);
    }

    public static void d(int i, List<Double> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzg(i, list, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T, FT extends u3<FT>> void e(p3<FT> p3Var, T t, T t2) {
        s3<T> s3VarC = p3Var.c(t2);
        if (s3VarC.f5659a.isEmpty()) {
            return;
        }
        p3Var.d(t).h(s3VarC);
    }

    static <T> void f(y4 y4Var, T t, T t2, long j) {
        o6.g(t, j, y4Var.zzb(o6.G(t, j), o6.G(t2, j)));
    }

    static <T, UT, UB> void g(i6<UT, UB> i6Var, T t, T t2) {
        i6Var.d(t, i6Var.e(i6Var.g(t), i6Var.g(t2)));
    }

    static int h(List<Long> list) {
        int iY0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof r4) {
            r4 r4Var = (r4) list;
            iY0 = 0;
            while (i < size) {
                iY0 += zzjr.y0(r4Var.c(i));
                i++;
            }
        } else {
            iY0 = 0;
            while (i < size) {
                iY0 += zzjr.y0(list.get(i).longValue());
                i++;
            }
        }
        return iY0;
    }

    public static void i(int i, List<a3> list, c7 c7Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzb(i, list);
    }

    public static void j(int i, List<?> list, c7 c7Var, r5 r5Var) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.k(i, list, r5Var);
    }

    public static void k(int i, List<Float> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzf(i, list, z);
    }

    static int l(int i, Object obj, r5 r5Var) {
        return obj instanceof j4 ? zzjr.b(i, (j4) obj) : zzjr.F(i, (d5) obj, r5Var);
    }

    static int m(int i, List<?> list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iQ = zzjr.q(i) * size;
        if (list instanceof l4) {
            l4 l4Var = (l4) list;
            while (i2 < size) {
                Object objN0 = l4Var.N0(i2);
                iQ += objN0 instanceof a3 ? zzjr.H((a3) objN0) : zzjr.u0((String) objN0);
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                iQ += obj instanceof a3 ? zzjr.H((a3) obj) : zzjr.u0((String) obj);
                i2++;
            }
        }
        return iQ;
    }

    static int n(int i, List<?> list, r5 r5Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = zzjr.q(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            iQ += obj instanceof j4 ? zzjr.c((j4) obj) : zzjr.d((d5) obj, r5Var);
        }
        return iQ;
    }

    static int o(List<Long> list) {
        int iZ0;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof r4) {
            r4 r4Var = (r4) list;
            iZ0 = 0;
            while (i < size) {
                iZ0 += zzjr.z0(r4Var.c(i));
                i++;
            }
        } else {
            iZ0 = 0;
            while (i < size) {
                iZ0 += zzjr.z0(list.get(i).longValue());
                i++;
            }
        }
        return iZ0;
    }

    public static void p(int i, List<Long> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzc(i, list, z);
    }

    static int q(int i, List<a3> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = size * zzjr.q(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iQ += zzjr.H(list.get(i2));
        }
        return iQ;
    }

    static int r(int i, List<d5> list, r5 r5Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iP = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iP += zzjr.P(i, list.get(i2), r5Var);
        }
        return iP;
    }

    static int s(List<Integer> list) {
        int iW;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof a4) {
            a4 a4Var = (a4) list;
            iW = 0;
            while (i < size) {
                iW += zzjr.w(a4Var.getInt(i));
                i++;
            }
        } else {
            iW = 0;
            while (i < size) {
                iW += zzjr.w(list.get(i).intValue());
                i++;
            }
        }
        return iW;
    }

    public static void t(int i, List<Long> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzd(i, list, z);
    }

    static boolean u(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int v(List<Integer> list) {
        int iR;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof a4) {
            a4 a4Var = (a4) list;
            iR = 0;
            while (i < size) {
                iR += zzjr.r(a4Var.getInt(i));
                i++;
            }
        } else {
            iR = 0;
            while (i < size) {
                iR += zzjr.r(list.get(i).intValue());
                i++;
            }
        }
        return iR;
    }

    public static void w(int i, List<Long> list, c7 c7Var, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        c7Var.zzn(i, list, z);
    }

    public static i6<?, ?> x() {
        return f5667b;
    }

    public static i6<?, ?> y() {
        return f5668c;
    }

    public static i6<?, ?> z() {
        return f5669d;
    }
}
