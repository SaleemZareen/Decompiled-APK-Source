package com.google.android.gms.internal.measurement;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class o6 {
    public static final o6 h;
    public static final o6 i;
    public static final o6 j;
    public static final o6 k;
    public static final o6 l;
    public static final o6 m;
    public static final o6 n;
    public static final o6 o;
    public static final o6 p;
    public static final o6 q;
    private static final /* synthetic */ o6[] r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f6407f;
    private final Object g;

    static {
        o6 o6Var = new o6("VOID", 0, Void.class, Void.class, null);
        h = o6Var;
        Class cls = Integer.TYPE;
        o6 o6Var2 = new o6("INT", 1, cls, Integer.class, 0);
        i = o6Var2;
        o6 o6Var3 = new o6("LONG", 2, Long.TYPE, Long.class, 0L);
        j = o6Var3;
        o6 o6Var4 = new o6("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        k = o6Var4;
        o6 o6Var5 = new o6("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        l = o6Var5;
        o6 o6Var6 = new o6("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        m = o6Var6;
        o6 o6Var7 = new o6("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        n = o6Var7;
        o6 o6Var8 = new o6("BYTE_STRING", 7, g5.class, g5.class, g5.g);
        o = o6Var8;
        o6 o6Var9 = new o6("ENUM", 8, cls, Integer.class, null);
        p = o6Var9;
        o6 o6Var10 = new o6("MESSAGE", 9, Object.class, Object.class, null);
        q = o6Var10;
        r = new o6[]{o6Var, o6Var2, o6Var3, o6Var4, o6Var5, o6Var6, o6Var7, o6Var8, o6Var9, o6Var10};
    }

    private o6(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f6407f = cls2;
        this.g = obj;
    }

    public static o6[] values() {
        return (o6[]) r.clone();
    }

    public final Class<?> a() {
        return this.f6407f;
    }
}
