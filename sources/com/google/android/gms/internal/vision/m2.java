package com.google.android.gms.internal.vision;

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
/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public final class m2 {
    public static final m2 h;
    public static final m2 i;
    public static final m2 j;
    public static final m2 k;
    public static final m2 l;
    public static final m2 m;
    public static final m2 n;
    public static final m2 o;
    public static final m2 p;
    public static final m2 q;
    private static final /* synthetic */ m2[] r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f6592f;
    private final Object g;

    static {
        m2 m2Var = new m2("VOID", 0, Void.class, Void.class, null);
        h = m2Var;
        Class cls = Integer.TYPE;
        m2 m2Var2 = new m2("INT", 1, cls, Integer.class, 0);
        i = m2Var2;
        m2 m2Var3 = new m2("LONG", 2, Long.TYPE, Long.class, 0L);
        j = m2Var3;
        m2 m2Var4 = new m2("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        k = m2Var4;
        m2 m2Var5 = new m2("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        l = m2Var5;
        m2 m2Var6 = new m2("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        m = m2Var6;
        m2 m2Var7 = new m2("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        n = m2Var7;
        m2 m2Var8 = new m2("BYTE_STRING", 7, x0.class, x0.class, x0.g);
        o = m2Var8;
        m2 m2Var9 = new m2("ENUM", 8, cls, Integer.class, null);
        p = m2Var9;
        m2 m2Var10 = new m2("MESSAGE", 9, Object.class, Object.class, null);
        q = m2Var10;
        r = new m2[]{m2Var, m2Var2, m2Var3, m2Var4, m2Var5, m2Var6, m2Var7, m2Var8, m2Var9, m2Var10};
    }

    private m2(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f6592f = cls2;
        this.g = obj;
    }

    public static m2[] values() {
        return (m2[]) r.clone();
    }

    public final Class<?> a() {
        return this.f6592f;
    }
}
