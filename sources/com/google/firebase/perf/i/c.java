package com.google.firebase.perf.i;

import com.google.protobuf.j0;
import com.google.protobuf.k0;
import com.google.protobuf.r1;
import com.google.protobuf.x;
import com.google.protobuf.y0;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ApplicationInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends x<c, b> implements Object {
    public static final int ANDROID_APP_INFO_FIELD_NUMBER = 3;
    public static final int APPLICATION_PROCESS_STATE_FIELD_NUMBER = 5;
    public static final int APP_INSTANCE_ID_FIELD_NUMBER = 2;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 6;
    private static final c DEFAULT_INSTANCE;
    public static final int GOOGLE_APP_ID_FIELD_NUMBER = 1;
    private static volatile y0<c> PARSER;
    private com.google.firebase.perf.i.a androidAppInfo_;
    private int applicationProcessState_;
    private int bitField0_;
    private k0<String, String> customAttributes_ = k0.e();
    private String googleAppId_ = BuildConfig.FLAVOR;
    private String appInstanceId_ = BuildConfig.FLAVOR;

    /* JADX INFO: compiled from: ApplicationInfo.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9421a;

        static {
            int[] iArr = new int[x.f.values().length];
            f9421a = iArr;
            try {
                iArr[x.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9421a[x.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9421a[x.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9421a[x.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9421a[x.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9421a[x.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9421a[x.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: ApplicationInfo.java */
    public static final class b extends x.a<c, b> implements Object {
        /* synthetic */ b(a aVar) {
            this();
        }

        public boolean L() {
            return ((c) this.g).a0();
        }

        public b N(Map<String, String> map) {
            C();
            ((c) this.g).Y().putAll(map);
            return this;
        }

        public b O(com.google.firebase.perf.i.a.b bVar) {
            C();
            ((c) this.g).f0(bVar.b());
            return this;
        }

        public b P(String str) {
            C();
            ((c) this.g).g0(str);
            return this;
        }

        public b Q(d dVar) {
            C();
            ((c) this.g).h0(dVar);
            return this;
        }

        public b S(String str) {
            C();
            ((c) this.g).i0(str);
            return this;
        }

        private b() {
            super(c.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.i.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApplicationInfo.java */
    private static final class C0283c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0<String, String> f9422a;

        static {
            r1.b bVar = r1.b.p;
            f9422a = j0.d(bVar, BuildConfig.FLAVOR, bVar, BuildConfig.FLAVOR);
        }
    }

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        x.N(c.class, cVar);
    }

    private c() {
    }

    public static c X() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> Y() {
        return d0();
    }

    private k0<String, String> d0() {
        if (!this.customAttributes_.k()) {
            this.customAttributes_ = this.customAttributes_.p();
        }
        return this.customAttributes_;
    }

    public static b e0() {
        return DEFAULT_INSTANCE.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0(com.google.firebase.perf.i.a aVar) {
        aVar.getClass();
        this.androidAppInfo_ = aVar;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(String str) {
        str.getClass();
        this.bitField0_ |= 2;
        this.appInstanceId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(d dVar) {
        this.applicationProcessState_ = dVar.c();
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.googleAppId_ = str;
    }

    @Override // com.google.protobuf.x
    protected final Object A(x.f fVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.f9421a[fVar.ordinal()]) {
            case 1:
                return new c();
            case 2:
                return new b(aVar);
            case 3:
                return x.L(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0001\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0005ဌ\u0003\u00062", new Object[]{"bitField0_", "googleAppId_", "appInstanceId_", "androidAppInfo_", "applicationProcessState_", d.g(), "customAttributes_", C0283c.f9422a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0<c> bVar = PARSER;
                if (bVar == null) {
                    synchronized (c.class) {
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

    public com.google.firebase.perf.i.a W() {
        com.google.firebase.perf.i.a aVar = this.androidAppInfo_;
        return aVar == null ? com.google.firebase.perf.i.a.U() : aVar;
    }

    public boolean Z() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean a0() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean b0() {
        return (this.bitField0_ & 8) != 0;
    }

    public boolean c0() {
        return (this.bitField0_ & 1) != 0;
    }
}
