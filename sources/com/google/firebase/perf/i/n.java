package com.google.firebase.perf.i;

import com.google.protobuf.x;
import com.google.protobuf.y0;
import com.google.protobuf.z;

/* JADX INFO: compiled from: TransportInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class n extends x<n, b> implements Object {
    private static final n DEFAULT_INSTANCE;
    public static final int DISPATCH_DESTINATION_FIELD_NUMBER = 1;
    private static volatile y0<n> PARSER;
    private int bitField0_;
    private int dispatchDestination_;

    /* JADX INFO: compiled from: TransportInfo.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9441a;

        static {
            int[] iArr = new int[x.f.values().length];
            f9441a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9441a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9441a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9441a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9441a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9441a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9441a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: TransportInfo.java */
    public static final class b extends x.a<n, b> implements Object {
        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            super(n.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: TransportInfo.java */
    public enum c implements z.c {
        SOURCE_UNKNOWN(0),
        FL_LEGACY_V1(1);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f9442f;

        /* JADX INFO: compiled from: TransportInfo.java */
        private static final class a implements z.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final z.e f9443a = new a();

            private a() {
            }

            @Override // com.google.protobuf.z.e
            public boolean a(int i) {
                return c.a(i) != null;
            }
        }

        c(int i2) {
            this.f9442f = i2;
        }

        public static c a(int i2) {
            if (i2 == 0) {
                return SOURCE_UNKNOWN;
            }
            if (i2 != 1) {
                return null;
            }
            return FL_LEGACY_V1;
        }

        public static z.e g() {
            return a.f9443a;
        }

        @Override // com.google.protobuf.z.c
        public final int c() {
            return this.f9442f;
        }
    }

    static {
        n nVar = new n();
        DEFAULT_INSTANCE = nVar;
        x.N(n.class, nVar);
    }

    private n() {
    }

    @Override // com.google.protobuf.x
    protected final Object A(x.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f9441a[fVar.ordinal()]) {
            case 1:
                return new n();
            case 2:
                return new b(aVar);
            case 3:
                return x.L(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဌ\u0000", new Object[]{"bitField0_", "dispatchDestination_", c.g()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<n> bVar = PARSER;
                if (bVar == null) {
                    synchronized (n.class) {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new x.b<>(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
