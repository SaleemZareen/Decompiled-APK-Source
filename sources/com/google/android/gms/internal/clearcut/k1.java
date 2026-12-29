package com.google.android.gms.internal.clearcut;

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
public final class k1 {
    public static final k1 h;
    public static final k1 i;
    public static final k1 j;
    public static final k1 k;
    public static final k1 l;
    public static final k1 m;
    public static final k1 n;
    public static final k1 o;
    public static final k1 p;
    public static final k1 q;
    private static final /* synthetic */ k1[] r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f5434f;
    private final Object g;

    static {
        k1 k1Var = new k1("VOID", 0, Void.class, Void.class, null);
        h = k1Var;
        Class cls = Integer.TYPE;
        k1 k1Var2 = new k1("INT", 1, cls, Integer.class, 0);
        i = k1Var2;
        k1 k1Var3 = new k1("LONG", 2, Long.TYPE, Long.class, 0L);
        j = k1Var3;
        k1 k1Var4 = new k1("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        k = k1Var4;
        k1 k1Var5 = new k1("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        l = k1Var5;
        k1 k1Var6 = new k1("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        m = k1Var6;
        k1 k1Var7 = new k1("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        n = k1Var7;
        k1 k1Var8 = new k1("BYTE_STRING", 7, a0.class, a0.class, a0.g);
        o = k1Var8;
        k1 k1Var9 = new k1("ENUM", 8, cls, Integer.class, null);
        p = k1Var9;
        k1 k1Var10 = new k1("MESSAGE", 9, Object.class, Object.class, null);
        q = k1Var10;
        r = new k1[]{k1Var, k1Var2, k1Var3, k1Var4, k1Var5, k1Var6, k1Var7, k1Var8, k1Var9, k1Var10};
    }

    private k1(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f5434f = cls2;
        this.g = obj;
    }

    public static k1[] values() {
        return (k1[]) r.clone();
    }

    public final Class<?> a() {
        return this.f5434f;
    }
}
