package com.google.android.gms.internal.auth;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public final class s4 {
    public static final s4 g;
    public static final s4 h;
    public static final s4 i;
    public static final s4 j;
    public static final s4 k;
    public static final s4 l;
    public static final s4 m;
    public static final s4 n;
    public static final s4 o;
    public static final s4 p;
    public static final s4 q;
    public static final s4 r;
    public static final s4 s;
    public static final s4 t;
    public static final s4 u;
    public static final s4 v;
    public static final s4 w;
    public static final s4 x;
    private static final /* synthetic */ s4[] y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t4 f5343f;

    static {
        s4 s4Var = new s4("DOUBLE", 0, t4.DOUBLE, 1);
        g = s4Var;
        s4 s4Var2 = new s4("FLOAT", 1, t4.FLOAT, 5);
        h = s4Var2;
        t4 t4Var = t4.LONG;
        s4 s4Var3 = new s4("INT64", 2, t4Var, 0);
        i = s4Var3;
        s4 s4Var4 = new s4("UINT64", 3, t4Var, 0);
        j = s4Var4;
        t4 t4Var2 = t4.INT;
        s4 s4Var5 = new s4("INT32", 4, t4Var2, 0);
        k = s4Var5;
        s4 s4Var6 = new s4("FIXED64", 5, t4Var, 1);
        l = s4Var6;
        s4 s4Var7 = new s4("FIXED32", 6, t4Var2, 5);
        m = s4Var7;
        s4 s4Var8 = new s4("BOOL", 7, t4.BOOLEAN, 0);
        n = s4Var8;
        s4 s4Var9 = new s4("STRING", 8, t4.STRING, 2);
        o = s4Var9;
        t4 t4Var3 = t4.MESSAGE;
        s4 s4Var10 = new s4("GROUP", 9, t4Var3, 3);
        p = s4Var10;
        s4 s4Var11 = new s4("MESSAGE", 10, t4Var3, 2);
        q = s4Var11;
        s4 s4Var12 = new s4("BYTES", 11, t4.BYTE_STRING, 2);
        r = s4Var12;
        s4 s4Var13 = new s4("UINT32", 12, t4Var2, 0);
        s = s4Var13;
        s4 s4Var14 = new s4("ENUM", 13, t4.ENUM, 0);
        t = s4Var14;
        s4 s4Var15 = new s4("SFIXED32", 14, t4Var2, 5);
        u = s4Var15;
        s4 s4Var16 = new s4("SFIXED64", 15, t4Var, 1);
        v = s4Var16;
        s4 s4Var17 = new s4("SINT32", 16, t4Var2, 0);
        w = s4Var17;
        s4 s4Var18 = new s4("SINT64", 17, t4Var, 0);
        x = s4Var18;
        y = new s4[]{s4Var, s4Var2, s4Var3, s4Var4, s4Var5, s4Var6, s4Var7, s4Var8, s4Var9, s4Var10, s4Var11, s4Var12, s4Var13, s4Var14, s4Var15, s4Var16, s4Var17, s4Var18};
    }

    private s4(String str, int i2, t4 t4Var, int i3) {
        super(str, i2);
        this.f5343f = t4Var;
    }

    public static s4[] values() {
        return (s4[]) y.clone();
    }

    public final t4 a() {
        return this.f5343f;
    }
}
