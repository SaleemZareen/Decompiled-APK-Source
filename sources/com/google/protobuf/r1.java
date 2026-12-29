package com.google.protobuf;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: WireFormat.java */
/* JADX INFO: loaded from: classes.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f9842a = c(1, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f9843b = c(1, 4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f9844c = c(2, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f9845d = c(3, 2);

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
    /* JADX INFO: compiled from: WireFormat.java */
    public static class b {
        public static final b h;
        public static final b i;
        public static final b j;
        public static final b k;
        public static final b l;
        public static final b m;
        public static final b n;
        public static final b o;
        public static final b p;
        public static final b q;
        public static final b r;
        public static final b s;
        public static final b t;
        public static final b u;
        public static final b v;
        public static final b w;
        public static final b x;
        public static final b y;
        private static final /* synthetic */ b[] z;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final c f9846f;
        private final int g;

        /* JADX INFO: compiled from: WireFormat.java */
        static enum a extends b {
            a(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.r1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WireFormat.java */
        static enum C0295b extends b {
            C0295b(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        static enum c extends b {
            c(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        /* JADX INFO: compiled from: WireFormat.java */
        static enum d extends b {
            d(String str, int i, c cVar, int i2) {
                super(str, i, cVar, i2);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            h = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            i = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            j = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            k = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            l = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            m = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            n = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            o = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            p = aVar;
            c cVar3 = c.MESSAGE;
            C0295b c0295b = new C0295b("GROUP", 9, cVar3, 3);
            q = c0295b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            r = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            s = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            t = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            u = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            v = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            w = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            x = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            y = bVar14;
            z = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c0295b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) z.clone();
        }

        public c a() {
            return this.f9846f;
        }

        public int g() {
            return this.g;
        }

        private b(String str, int i2, c cVar, int i3) {
            super(str, i2);
            this.f9846f = cVar;
            this.g = i3;
        }
    }

    /* JADX INFO: compiled from: WireFormat.java */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(BuildConfig.FLAVOR),
        BYTE_STRING(h.g),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Object f9847f;

        c(Object obj) {
            this.f9847f = obj;
        }
    }

    public static int a(int i) {
        return i >>> 3;
    }

    public static int b(int i) {
        return i & 7;
    }

    static int c(int i, int i2) {
        return (i << 3) | i2;
    }
}
