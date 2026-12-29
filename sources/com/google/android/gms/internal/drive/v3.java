package com.google.android.gms.internal.drive;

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
public final class v3 {
    private static final v3 A;
    private static final v3 B;
    private static final v3 C;
    private static final v3 D;
    private static final v3 E;
    private static final v3 F;
    private static final v3 G;
    private static final v3 H;
    private static final v3 I;
    private static final v3 J;
    private static final v3 K;
    private static final v3 L;
    private static final v3 M;
    private static final v3 N;
    private static final v3 O;
    public static final v3 P;
    private static final v3 Q;
    private static final v3 R;
    private static final v3 S;
    private static final v3 T;
    private static final v3 U;
    private static final v3 V;
    private static final v3 W;
    private static final v3 X;
    private static final v3 Y;
    private static final v3 Z;
    private static final v3 a0;
    private static final v3 b0;
    public static final v3 c0;
    private static final v3 d0;
    private static final v3 e0;
    private static final v3[] f0;
    private static final v3 g;
    private static final /* synthetic */ v3[] g0;
    private static final v3 h;
    private static final v3 i;
    private static final v3 j;
    private static final v3 k;
    private static final v3 l;
    private static final v3 m;
    private static final v3 n;
    private static final v3 o;
    private static final v3 p;
    private static final v3 q;
    private static final v3 r;
    private static final v3 s;
    private static final v3 t;
    private static final v3 u;
    private static final v3 v;
    private static final v3 w;
    private static final v3 x;
    private static final v3 y;
    private static final v3 z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5683f;

    static {
        x3 x3Var = x3.SCALAR;
        e4 e4Var = e4.l;
        g = new v3("DOUBLE", 0, 0, x3Var, e4Var);
        e4 e4Var2 = e4.k;
        h = new v3("FLOAT", 1, 1, x3Var, e4Var2);
        e4 e4Var3 = e4.j;
        i = new v3("INT64", 2, 2, x3Var, e4Var3);
        j = new v3("UINT64", 3, 3, x3Var, e4Var3);
        e4 e4Var4 = e4.i;
        k = new v3("INT32", 4, 4, x3Var, e4Var4);
        l = new v3("FIXED64", 5, 5, x3Var, e4Var3);
        m = new v3("FIXED32", 6, 6, x3Var, e4Var4);
        e4 e4Var5 = e4.m;
        n = new v3("BOOL", 7, 7, x3Var, e4Var5);
        e4 e4Var6 = e4.n;
        o = new v3("STRING", 8, 8, x3Var, e4Var6);
        e4 e4Var7 = e4.q;
        p = new v3("MESSAGE", 9, 9, x3Var, e4Var7);
        e4 e4Var8 = e4.o;
        q = new v3("BYTES", 10, 10, x3Var, e4Var8);
        r = new v3("UINT32", 11, 11, x3Var, e4Var4);
        e4 e4Var9 = e4.p;
        s = new v3("ENUM", 12, 12, x3Var, e4Var9);
        t = new v3("SFIXED32", 13, 13, x3Var, e4Var4);
        u = new v3("SFIXED64", 14, 14, x3Var, e4Var3);
        v = new v3("SINT32", 15, 15, x3Var, e4Var4);
        w = new v3("SINT64", 16, 16, x3Var, e4Var3);
        x = new v3("GROUP", 17, 17, x3Var, e4Var7);
        x3 x3Var2 = x3.VECTOR;
        y = new v3("DOUBLE_LIST", 18, 18, x3Var2, e4Var);
        z = new v3("FLOAT_LIST", 19, 19, x3Var2, e4Var2);
        A = new v3("INT64_LIST", 20, 20, x3Var2, e4Var3);
        B = new v3("UINT64_LIST", 21, 21, x3Var2, e4Var3);
        C = new v3("INT32_LIST", 22, 22, x3Var2, e4Var4);
        D = new v3("FIXED64_LIST", 23, 23, x3Var2, e4Var3);
        E = new v3("FIXED32_LIST", 24, 24, x3Var2, e4Var4);
        F = new v3("BOOL_LIST", 25, 25, x3Var2, e4Var5);
        G = new v3("STRING_LIST", 26, 26, x3Var2, e4Var6);
        H = new v3("MESSAGE_LIST", 27, 27, x3Var2, e4Var7);
        I = new v3("BYTES_LIST", 28, 28, x3Var2, e4Var8);
        J = new v3("UINT32_LIST", 29, 29, x3Var2, e4Var4);
        K = new v3("ENUM_LIST", 30, 30, x3Var2, e4Var9);
        L = new v3("SFIXED32_LIST", 31, 31, x3Var2, e4Var4);
        M = new v3("SFIXED64_LIST", 32, 32, x3Var2, e4Var3);
        N = new v3("SINT32_LIST", 33, 33, x3Var2, e4Var4);
        O = new v3("SINT64_LIST", 34, 34, x3Var2, e4Var3);
        x3 x3Var3 = x3.PACKED_VECTOR;
        P = new v3("DOUBLE_LIST_PACKED", 35, 35, x3Var3, e4Var);
        Q = new v3("FLOAT_LIST_PACKED", 36, 36, x3Var3, e4Var2);
        R = new v3("INT64_LIST_PACKED", 37, 37, x3Var3, e4Var3);
        S = new v3("UINT64_LIST_PACKED", 38, 38, x3Var3, e4Var3);
        T = new v3("INT32_LIST_PACKED", 39, 39, x3Var3, e4Var4);
        U = new v3("FIXED64_LIST_PACKED", 40, 40, x3Var3, e4Var3);
        V = new v3("FIXED32_LIST_PACKED", 41, 41, x3Var3, e4Var4);
        W = new v3("BOOL_LIST_PACKED", 42, 42, x3Var3, e4Var5);
        X = new v3("UINT32_LIST_PACKED", 43, 43, x3Var3, e4Var4);
        Y = new v3("ENUM_LIST_PACKED", 44, 44, x3Var3, e4Var9);
        Z = new v3("SFIXED32_LIST_PACKED", 45, 45, x3Var3, e4Var4);
        e4 e4Var10 = e4.j;
        a0 = new v3("SFIXED64_LIST_PACKED", 46, 46, x3Var3, e4Var10);
        b0 = new v3("SINT32_LIST_PACKED", 47, 47, x3Var3, e4.i);
        c0 = new v3("SINT64_LIST_PACKED", 48, 48, x3Var3, e4Var10);
        d0 = new v3("GROUP_LIST", 49, 49, x3Var2, e4Var7);
        e0 = new v3("MAP", 50, 50, x3.MAP, e4.h);
        g0 = new v3[]{g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, a0, b0, c0, d0, e0};
        v3[] v3VarArrValues = values();
        f0 = new v3[v3VarArrValues.length];
        for (v3 v3Var : v3VarArrValues) {
            f0[v3Var.f5683f] = v3Var;
        }
    }

    private v3(String str, int i2, int i3, x3 x3Var, e4 e4Var) {
        int i4;
        super(str, i2);
        this.f5683f = i3;
        int i5 = w3.f5685a[x3Var.ordinal()];
        if (i5 == 1 || i5 == 2) {
            e4Var.a();
        }
        if (x3Var == x3.SCALAR && (i4 = w3.f5686b[e4Var.ordinal()]) != 1 && i4 == 2) {
        }
    }

    public static v3[] values() {
        return (v3[]) g0.clone();
    }

    public final int a() {
        return this.f5683f;
    }
}
