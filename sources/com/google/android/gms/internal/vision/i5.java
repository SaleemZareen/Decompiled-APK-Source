package com.google.android.gms.internal.vision;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public class i5 {
    public static final i5 h;
    public static final i5 i;
    public static final i5 j;
    public static final i5 k;
    public static final i5 l;
    public static final i5 m;
    public static final i5 n;
    public static final i5 o;
    public static final i5 p;
    public static final i5 q;
    public static final i5 r;
    public static final i5 s;
    public static final i5 t;
    public static final i5 u;
    public static final i5 v;
    public static final i5 w;
    public static final i5 x;
    public static final i5 y;
    private static final /* synthetic */ i5[] z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l5 f6577f;
    private final int g;

    static {
        i5 i5Var = new i5("DOUBLE", 0, l5.DOUBLE, 1);
        h = i5Var;
        i5 i5Var2 = new i5("FLOAT", 1, l5.FLOAT, 5);
        i = i5Var2;
        l5 l5Var = l5.LONG;
        final int i2 = 2;
        i5 i5Var3 = new i5("INT64", 2, l5Var, 0);
        j = i5Var3;
        final int i3 = 3;
        i5 i5Var4 = new i5("UINT64", 3, l5Var, 0);
        k = i5Var4;
        l5 l5Var2 = l5.INT;
        i5 i5Var5 = new i5("INT32", 4, l5Var2, 0);
        l = i5Var5;
        i5 i5Var6 = new i5("FIXED64", 5, l5Var, 1);
        m = i5Var6;
        i5 i5Var7 = new i5("FIXED32", 6, l5Var2, 5);
        n = i5Var7;
        i5 i5Var8 = new i5("BOOL", 7, l5.BOOLEAN, 0);
        o = i5Var8;
        final l5 l5Var3 = l5.STRING;
        final String str = "STRING";
        final int i4 = 8;
        i5 i5Var9 = new i5(str, i4, l5Var3, i2) { // from class: com.google.android.gms.internal.vision.h5
            {
                int i5 = 8;
                int i6 = 2;
            }
        };
        p = i5Var9;
        final l5 l5Var4 = l5.MESSAGE;
        final String str2 = "GROUP";
        final int i5 = 9;
        i5 i5Var10 = new i5(str2, i5, l5Var4, i3) { // from class: com.google.android.gms.internal.vision.k5
            {
                int i6 = 9;
                int i7 = 3;
            }
        };
        q = i5Var10;
        final String str3 = "MESSAGE";
        final int i6 = 10;
        final int i7 = 2;
        i5 i5Var11 = new i5(str3, i6, l5Var4, i7) { // from class: com.google.android.gms.internal.vision.j5
            {
                int i8 = 10;
                int i9 = 2;
            }
        };
        r = i5Var11;
        final l5 l5Var5 = l5.BYTE_STRING;
        final String str4 = "BYTES";
        final int i8 = 11;
        i5 i5Var12 = new i5(str4, i8, l5Var5, i7) { // from class: com.google.android.gms.internal.vision.m5
            {
                int i9 = 11;
                int i10 = 2;
            }
        };
        s = i5Var12;
        i5 i5Var13 = new i5("UINT32", 12, l5Var2, 0);
        t = i5Var13;
        i5 i5Var14 = new i5("ENUM", 13, l5.ENUM, 0);
        u = i5Var14;
        i5 i5Var15 = new i5("SFIXED32", 14, l5Var2, 5);
        v = i5Var15;
        i5 i5Var16 = new i5("SFIXED64", 15, l5Var, 1);
        w = i5Var16;
        i5 i5Var17 = new i5("SINT32", 16, l5Var2, 0);
        x = i5Var17;
        i5 i5Var18 = new i5("SINT64", 17, l5Var, 0);
        y = i5Var18;
        z = new i5[]{i5Var, i5Var2, i5Var3, i5Var4, i5Var5, i5Var6, i5Var7, i5Var8, i5Var9, i5Var10, i5Var11, i5Var12, i5Var13, i5Var14, i5Var15, i5Var16, i5Var17, i5Var18};
    }

    private i5(String str, int i2, l5 l5Var, int i3) {
        super(str, i2);
        this.f6577f = l5Var;
        this.g = i3;
    }

    public static i5[] values() {
        return (i5[]) z.clone();
    }

    public final l5 a() {
        return this.f6577f;
    }

    public final int g() {
        return this.g;
    }
}
