package com.google.android.gms.internal.clearcut;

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
/* JADX INFO: loaded from: classes.dex */
public final class z0 {
    private static final z0 A;
    private static final z0 B;
    private static final z0 C;
    private static final z0 D;
    private static final z0 E;
    private static final z0 F;
    private static final z0 G;
    public static final z0 H;
    private static final z0 I;
    private static final z0 J;
    public static final z0 K;
    private static final z0 L;
    private static final z0 M;
    private static final z0 N;
    private static final z0 O;
    public static final z0 P;
    private static final z0 Q;
    private static final z0 R;
    private static final z0 S;
    private static final z0 T;
    private static final z0 U;
    private static final z0 V;
    private static final z0 W;
    private static final z0 X;
    public static final z0 Y;
    private static final z0 Z;
    private static final z0 a0;
    private static final z0 b0;
    public static final z0 c0;
    public static final z0 d0;
    public static final z0 e0;
    private static final z0[] f0;
    private static final z0 g;
    private static final /* synthetic */ z0[] g0;
    private static final z0 h;
    private static final z0 i;
    private static final z0 j;
    private static final z0 k;
    private static final z0 l;
    private static final z0 m;
    private static final z0 n;
    private static final z0 o;
    public static final z0 p;
    private static final z0 q;
    private static final z0 r;
    public static final z0 s;
    private static final z0 t;
    private static final z0 u;
    private static final z0 v;
    private static final z0 w;
    public static final z0 x;
    public static final z0 y;
    private static final z0 z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5547f;

    static {
        b1 b1Var = b1.SCALAR;
        k1 k1Var = k1.l;
        g = new z0("DOUBLE", 0, 0, b1Var, k1Var);
        k1 k1Var2 = k1.k;
        h = new z0("FLOAT", 1, 1, b1Var, k1Var2);
        k1 k1Var3 = k1.j;
        i = new z0("INT64", 2, 2, b1Var, k1Var3);
        j = new z0("UINT64", 3, 3, b1Var, k1Var3);
        k1 k1Var4 = k1.i;
        k = new z0("INT32", 4, 4, b1Var, k1Var4);
        l = new z0("FIXED64", 5, 5, b1Var, k1Var3);
        m = new z0("FIXED32", 6, 6, b1Var, k1Var4);
        k1 k1Var5 = k1.m;
        n = new z0("BOOL", 7, 7, b1Var, k1Var5);
        k1 k1Var6 = k1.n;
        o = new z0("STRING", 8, 8, b1Var, k1Var6);
        k1 k1Var7 = k1.q;
        p = new z0("MESSAGE", 9, 9, b1Var, k1Var7);
        k1 k1Var8 = k1.o;
        q = new z0("BYTES", 10, 10, b1Var, k1Var8);
        r = new z0("UINT32", 11, 11, b1Var, k1Var4);
        k1 k1Var9 = k1.p;
        s = new z0("ENUM", 12, 12, b1Var, k1Var9);
        t = new z0("SFIXED32", 13, 13, b1Var, k1Var4);
        u = new z0("SFIXED64", 14, 14, b1Var, k1Var3);
        v = new z0("SINT32", 15, 15, b1Var, k1Var4);
        w = new z0("SINT64", 16, 16, b1Var, k1Var3);
        x = new z0("GROUP", 17, 17, b1Var, k1Var7);
        b1 b1Var2 = b1.VECTOR;
        y = new z0("DOUBLE_LIST", 18, 18, b1Var2, k1Var);
        z = new z0("FLOAT_LIST", 19, 19, b1Var2, k1Var2);
        A = new z0("INT64_LIST", 20, 20, b1Var2, k1Var3);
        B = new z0("UINT64_LIST", 21, 21, b1Var2, k1Var3);
        C = new z0("INT32_LIST", 22, 22, b1Var2, k1Var4);
        D = new z0("FIXED64_LIST", 23, 23, b1Var2, k1Var3);
        E = new z0("FIXED32_LIST", 24, 24, b1Var2, k1Var4);
        F = new z0("BOOL_LIST", 25, 25, b1Var2, k1Var5);
        G = new z0("STRING_LIST", 26, 26, b1Var2, k1Var6);
        H = new z0("MESSAGE_LIST", 27, 27, b1Var2, k1Var7);
        I = new z0("BYTES_LIST", 28, 28, b1Var2, k1Var8);
        J = new z0("UINT32_LIST", 29, 29, b1Var2, k1Var4);
        K = new z0("ENUM_LIST", 30, 30, b1Var2, k1Var9);
        L = new z0("SFIXED32_LIST", 31, 31, b1Var2, k1Var4);
        M = new z0("SFIXED64_LIST", 32, 32, b1Var2, k1Var3);
        N = new z0("SINT32_LIST", 33, 33, b1Var2, k1Var4);
        O = new z0("SINT64_LIST", 34, 34, b1Var2, k1Var3);
        b1 b1Var3 = b1.PACKED_VECTOR;
        P = new z0("DOUBLE_LIST_PACKED", 35, 35, b1Var3, k1Var);
        Q = new z0("FLOAT_LIST_PACKED", 36, 36, b1Var3, k1Var2);
        R = new z0("INT64_LIST_PACKED", 37, 37, b1Var3, k1Var3);
        S = new z0("UINT64_LIST_PACKED", 38, 38, b1Var3, k1Var3);
        T = new z0("INT32_LIST_PACKED", 39, 39, b1Var3, k1Var4);
        U = new z0("FIXED64_LIST_PACKED", 40, 40, b1Var3, k1Var3);
        V = new z0("FIXED32_LIST_PACKED", 41, 41, b1Var3, k1Var4);
        W = new z0("BOOL_LIST_PACKED", 42, 42, b1Var3, k1Var5);
        X = new z0("UINT32_LIST_PACKED", 43, 43, b1Var3, k1Var4);
        Y = new z0("ENUM_LIST_PACKED", 44, 44, b1Var3, k1Var9);
        Z = new z0("SFIXED32_LIST_PACKED", 45, 45, b1Var3, k1Var4);
        k1 k1Var10 = k1.j;
        a0 = new z0("SFIXED64_LIST_PACKED", 46, 46, b1Var3, k1Var10);
        b0 = new z0("SINT32_LIST_PACKED", 47, 47, b1Var3, k1.i);
        c0 = new z0("SINT64_LIST_PACKED", 48, 48, b1Var3, k1Var10);
        d0 = new z0("GROUP_LIST", 49, 49, b1Var2, k1Var7);
        e0 = new z0("MAP", 50, 50, b1.MAP, k1.h);
        g0 = new z0[]{g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, a0, b0, c0, d0, e0};
        z0[] z0VarArrValues = values();
        f0 = new z0[z0VarArrValues.length];
        for (z0 z0Var : z0VarArrValues) {
            f0[z0Var.f5547f] = z0Var;
        }
    }

    private z0(String str, int i2, int i3, b1 b1Var, k1 k1Var) {
        int i4;
        super(str, i2);
        this.f5547f = i3;
        int i5 = a1.f5378a[b1Var.ordinal()];
        if (i5 == 1 || i5 == 2) {
            k1Var.a();
        }
        if (b1Var == b1.SCALAR && (i4 = a1.f5379b[k1Var.ordinal()]) != 1 && i4 == 2) {
        }
    }

    public static z0[] values() {
        return (z0[]) g0.clone();
    }

    public final int a() {
        return this.f5547f;
    }
}
