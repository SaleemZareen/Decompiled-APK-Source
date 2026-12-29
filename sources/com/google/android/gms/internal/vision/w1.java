package com.google.android.gms.internal.vision;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'g' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class w1 {
    private static final w1 A;
    private static final w1 B;
    private static final w1 C;
    private static final w1 D;
    private static final w1 E;
    private static final w1 F;
    private static final w1 G;
    private static final w1 H;
    private static final w1 I;
    private static final w1 J;
    private static final w1 K;
    private static final w1 L;
    private static final w1 M;
    private static final w1 N;
    private static final w1 O;
    public static final w1 P;
    private static final w1 Q;
    private static final w1 R;
    private static final w1 S;
    private static final w1 T;
    private static final w1 U;
    private static final w1 V;
    private static final w1 W;
    private static final w1 X;
    private static final w1 Y;
    private static final w1 Z;
    private static final w1 a0;
    private static final w1 b0;
    public static final w1 c0;
    private static final w1 d0;
    private static final w1 e0;
    private static final w1[] f0;
    private static final w1 g;
    private static final /* synthetic */ w1[] g0;
    private static final w1 h;
    private static final w1 i;
    private static final w1 j;
    private static final w1 k;
    private static final w1 l;
    private static final w1 m;
    private static final w1 n;
    private static final w1 o;
    private static final w1 p;
    private static final w1 q;
    private static final w1 r;
    private static final w1 s;
    private static final w1 t;
    private static final w1 u;
    private static final w1 v;
    private static final w1 w;
    private static final w1 x;
    private static final w1 y;
    private static final w1 z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6653f;

    static {
        y1 y1Var = y1.SCALAR;
        m2 m2Var = m2.l;
        g = new w1("DOUBLE", 0, 0, y1Var, m2Var);
        m2 m2Var2 = m2.k;
        h = new w1("FLOAT", 1, 1, y1Var, m2Var2);
        m2 m2Var3 = m2.j;
        i = new w1("INT64", 2, 2, y1Var, m2Var3);
        j = new w1("UINT64", 3, 3, y1Var, m2Var3);
        m2 m2Var4 = m2.i;
        k = new w1("INT32", 4, 4, y1Var, m2Var4);
        l = new w1("FIXED64", 5, 5, y1Var, m2Var3);
        m = new w1("FIXED32", 6, 6, y1Var, m2Var4);
        m2 m2Var5 = m2.m;
        n = new w1("BOOL", 7, 7, y1Var, m2Var5);
        m2 m2Var6 = m2.n;
        o = new w1("STRING", 8, 8, y1Var, m2Var6);
        m2 m2Var7 = m2.q;
        p = new w1("MESSAGE", 9, 9, y1Var, m2Var7);
        m2 m2Var8 = m2.o;
        q = new w1("BYTES", 10, 10, y1Var, m2Var8);
        r = new w1("UINT32", 11, 11, y1Var, m2Var4);
        m2 m2Var9 = m2.p;
        s = new w1("ENUM", 12, 12, y1Var, m2Var9);
        t = new w1("SFIXED32", 13, 13, y1Var, m2Var4);
        u = new w1("SFIXED64", 14, 14, y1Var, m2Var3);
        v = new w1("SINT32", 15, 15, y1Var, m2Var4);
        w = new w1("SINT64", 16, 16, y1Var, m2Var3);
        x = new w1("GROUP", 17, 17, y1Var, m2Var7);
        y1 y1Var2 = y1.VECTOR;
        y = new w1("DOUBLE_LIST", 18, 18, y1Var2, m2Var);
        z = new w1("FLOAT_LIST", 19, 19, y1Var2, m2Var2);
        A = new w1("INT64_LIST", 20, 20, y1Var2, m2Var3);
        B = new w1("UINT64_LIST", 21, 21, y1Var2, m2Var3);
        C = new w1("INT32_LIST", 22, 22, y1Var2, m2Var4);
        D = new w1("FIXED64_LIST", 23, 23, y1Var2, m2Var3);
        E = new w1("FIXED32_LIST", 24, 24, y1Var2, m2Var4);
        F = new w1("BOOL_LIST", 25, 25, y1Var2, m2Var5);
        G = new w1("STRING_LIST", 26, 26, y1Var2, m2Var6);
        H = new w1("MESSAGE_LIST", 27, 27, y1Var2, m2Var7);
        I = new w1("BYTES_LIST", 28, 28, y1Var2, m2Var8);
        J = new w1("UINT32_LIST", 29, 29, y1Var2, m2Var4);
        K = new w1("ENUM_LIST", 30, 30, y1Var2, m2Var9);
        L = new w1("SFIXED32_LIST", 31, 31, y1Var2, m2Var4);
        M = new w1("SFIXED64_LIST", 32, 32, y1Var2, m2Var3);
        N = new w1("SINT32_LIST", 33, 33, y1Var2, m2Var4);
        O = new w1("SINT64_LIST", 34, 34, y1Var2, m2Var3);
        y1 y1Var3 = y1.PACKED_VECTOR;
        P = new w1("DOUBLE_LIST_PACKED", 35, 35, y1Var3, m2Var);
        Q = new w1("FLOAT_LIST_PACKED", 36, 36, y1Var3, m2Var2);
        R = new w1("INT64_LIST_PACKED", 37, 37, y1Var3, m2Var3);
        S = new w1("UINT64_LIST_PACKED", 38, 38, y1Var3, m2Var3);
        T = new w1("INT32_LIST_PACKED", 39, 39, y1Var3, m2Var4);
        U = new w1("FIXED64_LIST_PACKED", 40, 40, y1Var3, m2Var3);
        V = new w1("FIXED32_LIST_PACKED", 41, 41, y1Var3, m2Var4);
        W = new w1("BOOL_LIST_PACKED", 42, 42, y1Var3, m2Var5);
        X = new w1("UINT32_LIST_PACKED", 43, 43, y1Var3, m2Var4);
        Y = new w1("ENUM_LIST_PACKED", 44, 44, y1Var3, m2Var9);
        Z = new w1("SFIXED32_LIST_PACKED", 45, 45, y1Var3, m2Var4);
        m2 m2Var10 = m2.j;
        a0 = new w1("SFIXED64_LIST_PACKED", 46, 46, y1Var3, m2Var10);
        b0 = new w1("SINT32_LIST_PACKED", 47, 47, y1Var3, m2.i);
        c0 = new w1("SINT64_LIST_PACKED", 48, 48, y1Var3, m2Var10);
        d0 = new w1("GROUP_LIST", 49, 49, y1Var2, m2Var7);
        e0 = new w1("MAP", 50, 50, y1.MAP, m2.h);
        g0 = new w1[]{g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, a0, b0, c0, d0, e0};
        w1[] w1VarArrValues = values();
        f0 = new w1[w1VarArrValues.length];
        for (w1 w1Var : w1VarArrValues) {
            f0[w1Var.f6653f] = w1Var;
        }
    }

    private w1(String str, int i2, int i3, y1 y1Var, m2 m2Var) {
        int i4;
        super(str, i2);
        this.f6653f = i3;
        int i5 = z1.f6672a[y1Var.ordinal()];
        if (i5 == 1 || i5 == 2) {
            m2Var.a();
        }
        if (y1Var == y1.SCALAR && (i4 = z1.f6673b[m2Var.ordinal()]) != 1 && i4 == 2) {
        }
    }

    public static w1[] values() {
        return (w1[]) g0.clone();
    }

    public final int zza() {
        return this.f6653f;
    }
}
