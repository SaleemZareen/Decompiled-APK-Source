package com.google.android.gms.internal.drive;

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
public class w6 {
    public static final w6 h;
    public static final w6 i;
    public static final w6 j;
    public static final w6 k;
    public static final w6 l;
    public static final w6 m;
    public static final w6 n;
    public static final w6 o;
    public static final w6 p;
    public static final w6 q;
    public static final w6 r;
    public static final w6 s;
    public static final w6 t;
    public static final w6 u;
    public static final w6 v;
    public static final w6 w;
    public static final w6 x;
    public static final w6 y;
    private static final /* synthetic */ w6[] z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b7 f5690f;
    private final int g;

    static {
        w6 w6Var = new w6("DOUBLE", 0, b7.DOUBLE, 1);
        h = w6Var;
        w6 w6Var2 = new w6("FLOAT", 1, b7.FLOAT, 5);
        i = w6Var2;
        b7 b7Var = b7.LONG;
        final int i2 = 2;
        w6 w6Var3 = new w6("INT64", 2, b7Var, 0);
        j = w6Var3;
        final int i3 = 3;
        w6 w6Var4 = new w6("UINT64", 3, b7Var, 0);
        k = w6Var4;
        b7 b7Var2 = b7.INT;
        w6 w6Var5 = new w6("INT32", 4, b7Var2, 0);
        l = w6Var5;
        w6 w6Var6 = new w6("FIXED64", 5, b7Var, 1);
        m = w6Var6;
        w6 w6Var7 = new w6("FIXED32", 6, b7Var2, 5);
        n = w6Var7;
        w6 w6Var8 = new w6("BOOL", 7, b7.BOOLEAN, 0);
        o = w6Var8;
        final b7 b7Var3 = b7.STRING;
        final String str = "STRING";
        final int i4 = 8;
        w6 w6Var9 = new w6(str, i4, b7Var3, i2) { // from class: com.google.android.gms.internal.drive.x6
            {
                int i5 = 8;
                int i6 = 2;
            }
        };
        p = w6Var9;
        final b7 b7Var4 = b7.MESSAGE;
        final String str2 = "GROUP";
        final int i5 = 9;
        w6 w6Var10 = new w6(str2, i5, b7Var4, i3) { // from class: com.google.android.gms.internal.drive.y6
            {
                int i6 = 9;
                int i7 = 3;
            }
        };
        q = w6Var10;
        final String str3 = "MESSAGE";
        final int i6 = 10;
        final int i7 = 2;
        w6 w6Var11 = new w6(str3, i6, b7Var4, i7) { // from class: com.google.android.gms.internal.drive.z6
            {
                int i8 = 10;
                int i9 = 2;
            }
        };
        r = w6Var11;
        final b7 b7Var5 = b7.BYTE_STRING;
        final String str4 = "BYTES";
        final int i8 = 11;
        w6 w6Var12 = new w6(str4, i8, b7Var5, i7) { // from class: com.google.android.gms.internal.drive.a7
            {
                int i9 = 11;
                int i10 = 2;
            }
        };
        s = w6Var12;
        w6 w6Var13 = new w6("UINT32", 12, b7Var2, 0);
        t = w6Var13;
        w6 w6Var14 = new w6("ENUM", 13, b7.ENUM, 0);
        u = w6Var14;
        w6 w6Var15 = new w6("SFIXED32", 14, b7Var2, 5);
        v = w6Var15;
        w6 w6Var16 = new w6("SFIXED64", 15, b7Var, 1);
        w = w6Var16;
        w6 w6Var17 = new w6("SINT32", 16, b7Var2, 0);
        x = w6Var17;
        w6 w6Var18 = new w6("SINT64", 17, b7Var, 0);
        y = w6Var18;
        z = new w6[]{w6Var, w6Var2, w6Var3, w6Var4, w6Var5, w6Var6, w6Var7, w6Var8, w6Var9, w6Var10, w6Var11, w6Var12, w6Var13, w6Var14, w6Var15, w6Var16, w6Var17, w6Var18};
    }

    private w6(String str, int i2, b7 b7Var, int i3) {
        super(str, i2);
        this.f5690f = b7Var;
        this.g = i3;
    }

    public static w6[] values() {
        return (w6[]) z.clone();
    }

    public final b7 a() {
        return this.f5690f;
    }

    public final int g() {
        return this.g;
    }
}
