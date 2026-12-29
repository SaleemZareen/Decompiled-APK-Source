package com.google.android.gms.internal.measurement;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class z8 {
    public static final z8 g;
    public static final z8 h;
    public static final z8 i;
    public static final z8 j;
    public static final z8 k;
    public static final z8 l;
    public static final z8 m;
    public static final z8 n;
    public static final z8 o;
    public static final z8 p;
    public static final z8 q;
    public static final z8 r;
    public static final z8 s;
    public static final z8 t;
    public static final z8 u;
    public static final z8 v;
    public static final z8 w;
    public static final z8 x;
    private static final /* synthetic */ z8[] y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a9 f6525f;

    static {
        z8 z8Var = new z8("DOUBLE", 0, a9.DOUBLE, 1);
        g = z8Var;
        z8 z8Var2 = new z8("FLOAT", 1, a9.FLOAT, 5);
        h = z8Var2;
        a9 a9Var = a9.LONG;
        z8 z8Var3 = new z8("INT64", 2, a9Var, 0);
        i = z8Var3;
        z8 z8Var4 = new z8("UINT64", 3, a9Var, 0);
        j = z8Var4;
        a9 a9Var2 = a9.INT;
        z8 z8Var5 = new z8("INT32", 4, a9Var2, 0);
        k = z8Var5;
        z8 z8Var6 = new z8("FIXED64", 5, a9Var, 1);
        l = z8Var6;
        z8 z8Var7 = new z8("FIXED32", 6, a9Var2, 5);
        m = z8Var7;
        z8 z8Var8 = new z8("BOOL", 7, a9.BOOLEAN, 0);
        n = z8Var8;
        z8 z8Var9 = new z8("STRING", 8, a9.STRING, 2);
        o = z8Var9;
        a9 a9Var3 = a9.MESSAGE;
        z8 z8Var10 = new z8("GROUP", 9, a9Var3, 3);
        p = z8Var10;
        z8 z8Var11 = new z8("MESSAGE", 10, a9Var3, 2);
        q = z8Var11;
        z8 z8Var12 = new z8("BYTES", 11, a9.BYTE_STRING, 2);
        r = z8Var12;
        z8 z8Var13 = new z8("UINT32", 12, a9Var2, 0);
        s = z8Var13;
        z8 z8Var14 = new z8("ENUM", 13, a9.ENUM, 0);
        t = z8Var14;
        z8 z8Var15 = new z8("SFIXED32", 14, a9Var2, 5);
        u = z8Var15;
        z8 z8Var16 = new z8("SFIXED64", 15, a9Var, 1);
        v = z8Var16;
        z8 z8Var17 = new z8("SINT32", 16, a9Var2, 0);
        w = z8Var17;
        z8 z8Var18 = new z8("SINT64", 17, a9Var, 0);
        x = z8Var18;
        y = new z8[]{z8Var, z8Var2, z8Var3, z8Var4, z8Var5, z8Var6, z8Var7, z8Var8, z8Var9, z8Var10, z8Var11, z8Var12, z8Var13, z8Var14, z8Var15, z8Var16, z8Var17, z8Var18};
    }

    private z8(String str, int i2, a9 a9Var, int i3) {
        super(str, i2);
        this.f6525f = a9Var;
    }

    public static z8[] values() {
        return (z8[]) y.clone();
    }

    public final a9 a() {
        return this.f6525f;
    }
}
