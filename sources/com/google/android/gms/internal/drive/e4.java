package com.google.android.gms.internal.drive;

import me.zhanghai.android.materialprogressbar.BuildConfig;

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
/* JADX INFO: loaded from: classes.dex */
public final class e4 {
    public static final e4 h;
    public static final e4 i;
    public static final e4 j;
    public static final e4 k;
    public static final e4 l;
    public static final e4 m;
    public static final e4 n;
    public static final e4 o;
    public static final e4 p;
    public static final e4 q;
    private static final /* synthetic */ e4[] r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f5580f;
    private final Object g;

    static {
        e4 e4Var = new e4("VOID", 0, Void.class, Void.class, null);
        h = e4Var;
        Class cls = Integer.TYPE;
        e4 e4Var2 = new e4("INT", 1, cls, Integer.class, 0);
        i = e4Var2;
        e4 e4Var3 = new e4("LONG", 2, Long.TYPE, Long.class, 0L);
        j = e4Var3;
        e4 e4Var4 = new e4("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        k = e4Var4;
        e4 e4Var5 = new e4("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        l = e4Var5;
        e4 e4Var6 = new e4("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        m = e4Var6;
        e4 e4Var7 = new e4("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        n = e4Var7;
        e4 e4Var8 = new e4("BYTE_STRING", 7, a3.class, a3.class, a3.g);
        o = e4Var8;
        e4 e4Var9 = new e4("ENUM", 8, cls, Integer.class, null);
        p = e4Var9;
        e4 e4Var10 = new e4("MESSAGE", 9, Object.class, Object.class, null);
        q = e4Var10;
        r = new e4[]{e4Var, e4Var2, e4Var3, e4Var4, e4Var5, e4Var6, e4Var7, e4Var8, e4Var9, e4Var10};
    }

    private e4(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f5580f = cls2;
        this.g = obj;
    }

    public static e4[] values() {
        return (e4[]) r.clone();
    }

    public final Class<?> a() {
        return this.f5580f;
    }
}
