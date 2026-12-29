package com.google.firebase.perf.i;

import com.google.protobuf.a0;
import com.google.protobuf.x;
import com.google.protobuf.y0;
import com.google.protobuf.z;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: PerfSession.java */
/* JADX INFO: loaded from: classes.dex */
public final class k extends x<k, c> implements Object {
    private static final k DEFAULT_INSTANCE;
    private static volatile y0<k> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final a0<Integer, l> sessionVerbosity_converter_ = new a();
    private int bitField0_;
    private String sessionId_ = BuildConfig.FLAVOR;
    private z.g sessionVerbosity_ = x.B();

    /* JADX INFO: compiled from: PerfSession.java */
    class a implements a0<Integer, l> {
        a() {
        }

        @Override // com.google.protobuf.a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public l a(Integer num) {
            l lVarA = l.a(num.intValue());
            return lVarA == null ? l.SESSION_VERBOSITY_NONE : lVarA;
        }
    }

    /* JADX INFO: compiled from: PerfSession.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9435a;

        static {
            int[] iArr = new int[x.f.values().length];
            f9435a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9435a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9435a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9435a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9435a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9435a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9435a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: PerfSession.java */
    public static final class c extends x.a<k, c> implements Object {
        /* synthetic */ c(a aVar) {
            this();
        }

        public c L(l lVar) {
            C();
            ((k) this.g).T(lVar);
            return this;
        }

        public c N(String str) {
            C();
            ((k) this.g).Y(str);
            return this;
        }

        private c() {
            super(k.DEFAULT_INSTANCE);
        }
    }

    static {
        k kVar = new k();
        DEFAULT_INSTANCE = kVar;
        x.N(k.class, kVar);
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(l lVar) {
        lVar.getClass();
        U();
        this.sessionVerbosity_.p0(lVar.c());
    }

    private void U() {
        z.g gVar = this.sessionVerbosity_;
        if (gVar.M1()) {
            return;
        }
        this.sessionVerbosity_ = x.I(gVar);
    }

    public static c X() {
        return DEFAULT_INSTANCE.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.sessionId_ = str;
    }

    @Override // com.google.protobuf.x
    protected final Object A(x.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (b.f9435a[fVar.ordinal()]) {
            case 1:
                return new k();
            case 2:
                return new c(aVar);
            case 3:
                return x.L(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001e", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", l.g()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<k> bVar = PARSER;
                if (bVar == null) {
                    synchronized (k.class) {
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

    public l V(int i) {
        return sessionVerbosity_converter_.a(Integer.valueOf(this.sessionVerbosity_.getInt(i)));
    }

    public int W() {
        return this.sessionVerbosity_.size();
    }
}
