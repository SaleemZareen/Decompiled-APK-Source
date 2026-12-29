package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'i' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {
    public static final m1 g;
    public static final m1 h;
    public static final m1 i;
    public static final m1 j;
    public static final m1 k;
    public static final m1 l;
    public static final m1 m;
    public static final m1 n;
    public static final m1 o;
    public static final m1 p;
    public static final m1 q;
    public static final m1 r;
    public static final m1 s;
    public static final m1 t;
    public static final m1 u;
    public static final m1 v;
    public static final m1 w;
    public static final m1 x;
    private static final /* synthetic */ m1[] y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final n1 f5971f;

    static {
        m1 m1Var = new m1("DOUBLE", 0, n1.DOUBLE, 1);
        g = m1Var;
        m1 m1Var2 = new m1("FLOAT", 1, n1.FLOAT, 5);
        h = m1Var2;
        n1 n1Var = n1.LONG;
        m1 m1Var3 = new m1("INT64", 2, n1Var, 0);
        i = m1Var3;
        m1 m1Var4 = new m1("UINT64", 3, n1Var, 0);
        j = m1Var4;
        n1 n1Var2 = n1.INT;
        m1 m1Var5 = new m1("INT32", 4, n1Var2, 0);
        k = m1Var5;
        m1 m1Var6 = new m1("FIXED64", 5, n1Var, 1);
        l = m1Var6;
        m1 m1Var7 = new m1("FIXED32", 6, n1Var2, 5);
        m = m1Var7;
        m1 m1Var8 = new m1("BOOL", 7, n1.BOOLEAN, 0);
        n = m1Var8;
        m1 m1Var9 = new m1("STRING", 8, n1.STRING, 2);
        o = m1Var9;
        n1 n1Var3 = n1.MESSAGE;
        m1 m1Var10 = new m1("GROUP", 9, n1Var3, 3);
        p = m1Var10;
        m1 m1Var11 = new m1("MESSAGE", 10, n1Var3, 2);
        q = m1Var11;
        m1 m1Var12 = new m1("BYTES", 11, n1.BYTE_STRING, 2);
        r = m1Var12;
        m1 m1Var13 = new m1("UINT32", 12, n1Var2, 0);
        s = m1Var13;
        m1 m1Var14 = new m1("ENUM", 13, n1.ENUM, 0);
        t = m1Var14;
        m1 m1Var15 = new m1("SFIXED32", 14, n1Var2, 5);
        u = m1Var15;
        m1 m1Var16 = new m1("SFIXED64", 15, n1Var, 1);
        v = m1Var16;
        m1 m1Var17 = new m1("SINT32", 16, n1Var2, 0);
        w = m1Var17;
        m1 m1Var18 = new m1("SINT64", 17, n1Var, 0);
        x = m1Var18;
        y = new m1[]{m1Var, m1Var2, m1Var3, m1Var4, m1Var5, m1Var6, m1Var7, m1Var8, m1Var9, m1Var10, m1Var11, m1Var12, m1Var13, m1Var14, m1Var15, m1Var16, m1Var17, m1Var18};
    }

    private m1(String str, int i2, n1 n1Var, int i3) {
        super(str, i2);
        this.f5971f = n1Var;
    }

    public static m1[] values() {
        return (m1[]) y.clone();
    }

    public final n1 a() {
        return this.f5971f;
    }
}
