package com.google.android.gms.internal.clearcut;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'j' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class g4 {
    public static final g4 h;
    public static final g4 i;
    public static final g4 j;
    public static final g4 k;
    public static final g4 l;
    public static final g4 m;
    public static final g4 n;
    public static final g4 o;
    public static final g4 p;
    public static final g4 q;
    public static final g4 r;
    public static final g4 s;
    public static final g4 t;
    public static final g4 u;
    public static final g4 v;
    public static final g4 w;
    public static final g4 x;
    public static final g4 y;
    private static final /* synthetic */ g4[] z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l4 f5428f;
    private final int g;

    static {
        g4 g4Var = new g4("DOUBLE", 0, l4.DOUBLE, 1);
        h = g4Var;
        g4 g4Var2 = new g4("FLOAT", 1, l4.FLOAT, 5);
        i = g4Var2;
        l4 l4Var = l4.LONG;
        final int i2 = 2;
        g4 g4Var3 = new g4("INT64", 2, l4Var, 0);
        j = g4Var3;
        final int i3 = 3;
        g4 g4Var4 = new g4("UINT64", 3, l4Var, 0);
        k = g4Var4;
        l4 l4Var2 = l4.INT;
        g4 g4Var5 = new g4("INT32", 4, l4Var2, 0);
        l = g4Var5;
        g4 g4Var6 = new g4("FIXED64", 5, l4Var, 1);
        m = g4Var6;
        g4 g4Var7 = new g4("FIXED32", 6, l4Var2, 5);
        n = g4Var7;
        g4 g4Var8 = new g4("BOOL", 7, l4.BOOLEAN, 0);
        o = g4Var8;
        final l4 l4Var3 = l4.STRING;
        final String str = "STRING";
        final int i4 = 8;
        g4 g4Var9 = new g4(str, i4, l4Var3, i2) { // from class: com.google.android.gms.internal.clearcut.h4
            {
                int i5 = 8;
                int i6 = 2;
            }
        };
        p = g4Var9;
        final l4 l4Var4 = l4.MESSAGE;
        final String str2 = "GROUP";
        final int i5 = 9;
        g4 g4Var10 = new g4(str2, i5, l4Var4, i3) { // from class: com.google.android.gms.internal.clearcut.i4
            {
                int i6 = 9;
                int i7 = 3;
            }
        };
        q = g4Var10;
        final String str3 = "MESSAGE";
        final int i6 = 10;
        final int i7 = 2;
        g4 g4Var11 = new g4(str3, i6, l4Var4, i7) { // from class: com.google.android.gms.internal.clearcut.j4
            {
                int i8 = 10;
                int i9 = 2;
            }
        };
        r = g4Var11;
        final l4 l4Var5 = l4.BYTE_STRING;
        final String str4 = "BYTES";
        final int i8 = 11;
        g4 g4Var12 = new g4(str4, i8, l4Var5, i7) { // from class: com.google.android.gms.internal.clearcut.k4
            {
                int i9 = 11;
                int i10 = 2;
            }
        };
        s = g4Var12;
        g4 g4Var13 = new g4("UINT32", 12, l4Var2, 0);
        t = g4Var13;
        g4 g4Var14 = new g4("ENUM", 13, l4.ENUM, 0);
        u = g4Var14;
        g4 g4Var15 = new g4("SFIXED32", 14, l4Var2, 5);
        v = g4Var15;
        g4 g4Var16 = new g4("SFIXED64", 15, l4Var, 1);
        w = g4Var16;
        g4 g4Var17 = new g4("SINT32", 16, l4Var2, 0);
        x = g4Var17;
        g4 g4Var18 = new g4("SINT64", 17, l4Var, 0);
        y = g4Var18;
        z = new g4[]{g4Var, g4Var2, g4Var3, g4Var4, g4Var5, g4Var6, g4Var7, g4Var8, g4Var9, g4Var10, g4Var11, g4Var12, g4Var13, g4Var14, g4Var15, g4Var16, g4Var17, g4Var18};
    }

    private g4(String str, int i2, l4 l4Var, int i3) {
        super(str, i2);
        this.f5428f = l4Var;
        this.g = i3;
    }

    public static g4[] values() {
        return (g4[]) z.clone();
    }

    public final l4 a() {
        return this.f5428f;
    }

    public final int g() {
        return this.g;
    }
}
