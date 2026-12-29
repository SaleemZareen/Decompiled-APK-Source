package com.google.android.gms.internal.p000firebaseauthapi;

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
/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class in {
    public static final in h;
    public static final in i;
    public static final in j;
    public static final in k;
    public static final in l;
    public static final in m;
    public static final in n;
    public static final in o;
    public static final in p;
    public static final in q;
    private static final /* synthetic */ in[] r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f5919f;
    private final Object g;

    static {
        in inVar = new in("VOID", 0, Void.class, Void.class, null);
        h = inVar;
        Class cls = Integer.TYPE;
        in inVar2 = new in("INT", 1, cls, Integer.class, 0);
        i = inVar2;
        in inVar3 = new in("LONG", 2, Long.TYPE, Long.class, 0L);
        j = inVar3;
        in inVar4 = new in("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        k = inVar4;
        in inVar5 = new in("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        l = inVar5;
        in inVar6 = new in("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        m = inVar6;
        in inVar7 = new in("STRING", 6, String.class, String.class, BuildConfig.FLAVOR);
        n = inVar7;
        in inVar8 = new in("BYTE_STRING", 7, bm.class, bm.class, bm.g);
        o = inVar8;
        in inVar9 = new in("ENUM", 8, cls, Integer.class, null);
        p = inVar9;
        in inVar10 = new in("MESSAGE", 9, Object.class, Object.class, null);
        q = inVar10;
        r = new in[]{inVar, inVar2, inVar3, inVar4, inVar5, inVar6, inVar7, inVar8, inVar9, inVar10};
    }

    private in(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f5919f = cls2;
        this.g = obj;
    }

    public static in[] values() {
        return (in[]) r.clone();
    }

    public final Class<?> a() {
        return this.f5919f;
    }
}
