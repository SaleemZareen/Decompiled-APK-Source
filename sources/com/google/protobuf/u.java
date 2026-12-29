package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'h' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: FieldType.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    public static final u A;
    public static final u B;
    public static final u C;
    public static final u D;
    public static final u E;
    public static final u F;
    public static final u G;
    public static final u H;
    public static final u I;
    public static final u J;
    public static final u K;
    public static final u L;
    public static final u M;
    public static final u N;
    public static final u O;
    public static final u P;
    public static final u Q;
    public static final u R;
    public static final u S;
    public static final u T;
    public static final u U;
    public static final u V;
    public static final u W;
    public static final u X;
    public static final u Y;
    public static final u Z;
    public static final u a0;
    public static final u b0;
    public static final u c0;
    public static final u d0;
    public static final u e0;
    public static final u f0;
    private static final u[] g0;
    public static final u h;
    private static final /* synthetic */ u[] h0;
    public static final u i;
    public static final u j;
    public static final u k;
    public static final u l;
    public static final u m;
    public static final u n;
    public static final u o;
    public static final u p;
    public static final u q;
    public static final u r;
    public static final u s;
    public static final u t;
    public static final u u;
    public static final u v;
    public static final u w;
    public static final u x;
    public static final u y;
    public static final u z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9861f;
    private final b g;

    /* JADX INFO: compiled from: FieldType.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9863b;

        static {
            int[] iArr = new int[b0.values().length];
            f9863b = iArr;
            try {
                iArr[b0.o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9863b[b0.q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9863b[b0.n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f9862a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9862a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9862a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldType.java */
    enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f9864f;

        b(boolean z) {
            this.f9864f = z;
        }
    }

    static {
        b bVar = b.SCALAR;
        b0 b0Var = b0.l;
        h = new u("DOUBLE", 0, 0, bVar, b0Var);
        b0 b0Var2 = b0.k;
        i = new u("FLOAT", 1, 1, bVar, b0Var2);
        b0 b0Var3 = b0.j;
        j = new u("INT64", 2, 2, bVar, b0Var3);
        k = new u("UINT64", 3, 3, bVar, b0Var3);
        b0 b0Var4 = b0.i;
        l = new u("INT32", 4, 4, bVar, b0Var4);
        m = new u("FIXED64", 5, 5, bVar, b0Var3);
        n = new u("FIXED32", 6, 6, bVar, b0Var4);
        b0 b0Var5 = b0.m;
        o = new u("BOOL", 7, 7, bVar, b0Var5);
        b0 b0Var6 = b0.n;
        p = new u("STRING", 8, 8, bVar, b0Var6);
        b0 b0Var7 = b0.q;
        q = new u("MESSAGE", 9, 9, bVar, b0Var7);
        b0 b0Var8 = b0.o;
        r = new u("BYTES", 10, 10, bVar, b0Var8);
        s = new u("UINT32", 11, 11, bVar, b0Var4);
        b0 b0Var9 = b0.p;
        t = new u("ENUM", 12, 12, bVar, b0Var9);
        u = new u("SFIXED32", 13, 13, bVar, b0Var4);
        v = new u("SFIXED64", 14, 14, bVar, b0Var3);
        w = new u("SINT32", 15, 15, bVar, b0Var4);
        x = new u("SINT64", 16, 16, bVar, b0Var3);
        y = new u("GROUP", 17, 17, bVar, b0Var7);
        b bVar2 = b.VECTOR;
        z = new u("DOUBLE_LIST", 18, 18, bVar2, b0Var);
        A = new u("FLOAT_LIST", 19, 19, bVar2, b0Var2);
        B = new u("INT64_LIST", 20, 20, bVar2, b0Var3);
        C = new u("UINT64_LIST", 21, 21, bVar2, b0Var3);
        D = new u("INT32_LIST", 22, 22, bVar2, b0Var4);
        E = new u("FIXED64_LIST", 23, 23, bVar2, b0Var3);
        F = new u("FIXED32_LIST", 24, 24, bVar2, b0Var4);
        G = new u("BOOL_LIST", 25, 25, bVar2, b0Var5);
        H = new u("STRING_LIST", 26, 26, bVar2, b0Var6);
        I = new u("MESSAGE_LIST", 27, 27, bVar2, b0Var7);
        J = new u("BYTES_LIST", 28, 28, bVar2, b0Var8);
        K = new u("UINT32_LIST", 29, 29, bVar2, b0Var4);
        L = new u("ENUM_LIST", 30, 30, bVar2, b0Var9);
        M = new u("SFIXED32_LIST", 31, 31, bVar2, b0Var4);
        N = new u("SFIXED64_LIST", 32, 32, bVar2, b0Var3);
        O = new u("SINT32_LIST", 33, 33, bVar2, b0Var4);
        P = new u("SINT64_LIST", 34, 34, bVar2, b0Var3);
        b bVar3 = b.PACKED_VECTOR;
        Q = new u("DOUBLE_LIST_PACKED", 35, 35, bVar3, b0Var);
        R = new u("FLOAT_LIST_PACKED", 36, 36, bVar3, b0Var2);
        S = new u("INT64_LIST_PACKED", 37, 37, bVar3, b0Var3);
        T = new u("UINT64_LIST_PACKED", 38, 38, bVar3, b0Var3);
        U = new u("INT32_LIST_PACKED", 39, 39, bVar3, b0Var4);
        V = new u("FIXED64_LIST_PACKED", 40, 40, bVar3, b0Var3);
        W = new u("FIXED32_LIST_PACKED", 41, 41, bVar3, b0Var4);
        X = new u("BOOL_LIST_PACKED", 42, 42, bVar3, b0Var5);
        Y = new u("UINT32_LIST_PACKED", 43, 43, bVar3, b0Var4);
        Z = new u("ENUM_LIST_PACKED", 44, 44, bVar3, b0Var9);
        a0 = new u("SFIXED32_LIST_PACKED", 45, 45, bVar3, b0Var4);
        b0 b0Var10 = b0.j;
        b0 = new u("SFIXED64_LIST_PACKED", 46, 46, bVar3, b0Var10);
        c0 = new u("SINT32_LIST_PACKED", 47, 47, bVar3, b0.i);
        d0 = new u("SINT64_LIST_PACKED", 48, 48, bVar3, b0Var10);
        e0 = new u("GROUP_LIST", 49, 49, bVar2, b0Var7);
        f0 = new u("MAP", 50, 50, b.MAP, b0.h);
        h0 = new u[]{h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w, x, y, z, A, B, C, D, E, F, G, H, I, J, K, L, M, N, O, P, Q, R, S, T, U, V, W, X, Y, Z, a0, b0, c0, d0, e0, f0};
        u[] uVarArrValues = values();
        g0 = new u[uVarArrValues.length];
        for (u uVar : uVarArrValues) {
            g0[uVar.f9861f] = uVar;
        }
    }

    private u(String str, int i2, int i3, b bVar, b0 b0Var) {
        int i4;
        super(str, i2);
        this.f9861f = i3;
        this.g = bVar;
        int i5 = a.f9862a[bVar.ordinal()];
        if (i5 == 1 || i5 == 2) {
            b0Var.a();
        }
        if (bVar == b.SCALAR && (i4 = a.f9863b[b0Var.ordinal()]) != 1 && i4 == 2) {
        }
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) h0.clone();
    }

    public int a() {
        return this.f9861f;
    }
}
