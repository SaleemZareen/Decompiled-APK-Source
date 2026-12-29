package com.google.android.gms.internal.measurement;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class y5 {
    public static final y5 A;
    public static final y5 B;
    public static final y5 C;
    public static final y5 D;
    public static final y5 E;
    public static final y5 F;
    public static final y5 G;
    public static final y5 H;
    public static final y5 I;
    public static final y5 J;
    public static final y5 K;
    public static final y5 L;
    public static final y5 M;
    public static final y5 N;
    public static final y5 O;
    public static final y5 P;
    public static final y5 Q;
    public static final y5 R;
    public static final y5 S;
    public static final y5 T;
    public static final y5 U;
    public static final y5 V;
    public static final y5 W;
    public static final y5 X;
    public static final y5 Y;
    public static final y5 Z;
    public static final y5 a0;
    public static final y5 b0;
    public static final y5 c0;
    public static final y5 d0;
    public static final y5 e0;
    private static final y5[] f0;
    public static final y5 g;
    private static final /* synthetic */ y5[] g0;
    public static final y5 h;
    public static final y5 i;
    public static final y5 j;
    public static final y5 k;
    public static final y5 l;
    public static final y5 m;
    public static final y5 n;
    public static final y5 o;
    public static final y5 p;
    public static final y5 q;
    public static final y5 r;
    public static final y5 s;
    public static final y5 t;
    public static final y5 u;
    public static final y5 v;
    public static final y5 w;
    public static final y5 x;
    public static final y5 y;
    public static final y5 z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6511f;

    static {
        o6 o6Var = o6.l;
        g = new y5("DOUBLE", 0, 0, 1, o6Var);
        o6 o6Var2 = o6.k;
        h = new y5("FLOAT", 1, 1, 1, o6Var2);
        o6 o6Var3 = o6.j;
        i = new y5("INT64", 2, 2, 1, o6Var3);
        j = new y5("UINT64", 3, 3, 1, o6Var3);
        o6 o6Var4 = o6.i;
        k = new y5("INT32", 4, 4, 1, o6Var4);
        l = new y5("FIXED64", 5, 5, 1, o6Var3);
        m = new y5("FIXED32", 6, 6, 1, o6Var4);
        o6 o6Var5 = o6.m;
        n = new y5("BOOL", 7, 7, 1, o6Var5);
        o6 o6Var6 = o6.n;
        o = new y5("STRING", 8, 8, 1, o6Var6);
        o6 o6Var7 = o6.q;
        p = new y5("MESSAGE", 9, 9, 1, o6Var7);
        o6 o6Var8 = o6.o;
        q = new y5("BYTES", 10, 10, 1, o6Var8);
        r = new y5("UINT32", 11, 11, 1, o6Var4);
        o6 o6Var9 = o6.p;
        s = new y5("ENUM", 12, 12, 1, o6Var9);
        t = new y5("SFIXED32", 13, 13, 1, o6Var4);
        u = new y5("SFIXED64", 14, 14, 1, o6Var3);
        v = new y5("SINT32", 15, 15, 1, o6Var4);
        w = new y5("SINT64", 16, 16, 1, o6Var3);
        x = new y5("GROUP", 17, 17, 1, o6Var7);
        y = new y5("DOUBLE_LIST", 18, 18, 2, o6Var);
        z = new y5("FLOAT_LIST", 19, 19, 2, o6Var2);
        A = new y5("INT64_LIST", 20, 20, 2, o6Var3);
        B = new y5("UINT64_LIST", 21, 21, 2, o6Var3);
        C = new y5("INT32_LIST", 22, 22, 2, o6Var4);
        D = new y5("FIXED64_LIST", 23, 23, 2, o6Var3);
        E = new y5("FIXED32_LIST", 24, 24, 2, o6Var4);
        F = new y5("BOOL_LIST", 25, 25, 2, o6Var5);
        G = new y5("STRING_LIST", 26, 26, 2, o6Var6);
        H = new y5("MESSAGE_LIST", 27, 27, 2, o6Var7);
        I = new y5("BYTES_LIST", 28, 28, 2, o6Var8);
        J = new y5("UINT32_LIST", 29, 29, 2, o6Var4);
        K = new y5("ENUM_LIST", 30, 30, 2, o6Var9);
        L = new y5("SFIXED32_LIST", 31, 31, 2, o6Var4);
        M = new y5("SFIXED64_LIST", 32, 32, 2, o6Var3);
        N = new y5("SINT32_LIST", 33, 33, 2, o6Var4);
        O = new y5("SINT64_LIST", 34, 34, 2, o6Var3);
        P = new y5("DOUBLE_LIST_PACKED", 35, 35, 3, o6Var);
        Q = new y5("FLOAT_LIST_PACKED", 36, 36, 3, o6Var2);
        R = new y5("INT64_LIST_PACKED", 37, 37, 3, o6Var3);
        S = new y5("UINT64_LIST_PACKED", 38, 38, 3, o6Var3);
        T = new y5("INT32_LIST_PACKED", 39, 39, 3, o6Var4);
        U = new y5("FIXED64_LIST_PACKED", 40, 40, 3, o6Var3);
        V = new y5("FIXED32_LIST_PACKED", 41, 41, 3, o6Var4);
        W = new y5("BOOL_LIST_PACKED", 42, 42, 3, o6Var5);
        X = new y5("UINT32_LIST_PACKED", 43, 43, 3, o6Var4);
        Y = new y5("ENUM_LIST_PACKED", 44, 44, 3, o6Var9);
        Z = new y5("SFIXED32_LIST_PACKED", 45, 45, 3, o6Var4);
        o6 o6Var10 = o6.j;
        a0 = new y5("SFIXED64_LIST_PACKED", 46, 46, 3, o6Var10);
        b0 = new y5("SINT32_LIST_PACKED", 47, 47, 3, o6Var4);
        c0 = new y5("SINT64_LIST_PACKED", 48, 48, 3, o6Var10);
        d0 = new y5("GROUP_LIST", 49, 49, 2, o6Var7);
        e0 = new y5("MAP", 50, 50, 4, o6.h);
        g0 = new y5[]{g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, a0, b0, c0, d0, e0};
        y5[] y5VarArrValues = values();
        f0 = new y5[y5VarArrValues.length];
        for (y5 y5Var : y5VarArrValues) {
            f0[y5Var.f6511f] = y5Var;
        }
    }

    private y5(String str, int i2, int i3, int i4, o6 o6Var) {
        super(str, i2);
        this.f6511f = i3;
        o6 o6Var2 = o6.h;
        int i5 = i4 - 1;
        if (i5 == 1 || i5 == 3) {
            o6Var.a();
        }
        if (i4 == 1) {
            o6Var.ordinal();
        }
    }

    public static y5[] values() {
        return (y5[]) g0.clone();
    }

    public final int zza() {
        return this.f6511f;
    }
}
