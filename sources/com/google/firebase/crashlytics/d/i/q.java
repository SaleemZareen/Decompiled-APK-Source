package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* JADX INFO: loaded from: classes.dex */
final class q extends v.d.AbstractC0243d.a.b.e.AbstractC0252b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f8454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8455e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    static final class b extends v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f8456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f8459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f8460e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a
        public v.d.AbstractC0243d.a.b.e.AbstractC0252b a() {
            Long l = this.f8456a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " pc";
            }
            if (this.f8457b == null) {
                str = str + " symbol";
            }
            if (this.f8459d == null) {
                str = str + " offset";
            }
            if (this.f8460e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new q(this.f8456a.longValue(), this.f8457b, this.f8458c, this.f8459d.longValue(), this.f8460e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a
        public v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a b(String str) {
            this.f8458c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a
        public v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a c(int i) {
            this.f8460e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a
        public v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a d(long j) {
            this.f8459d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a
        public v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a e(long j) {
            this.f8456a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a
        public v.d.AbstractC0243d.a.b.e.AbstractC0252b.AbstractC0253a f(String str) {
            Objects.requireNonNull(str, "Null symbol");
            this.f8457b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b
    public String b() {
        return this.f8453c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b
    public int c() {
        return this.f8455e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b
    public long d() {
        return this.f8454d;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b
    public long e() {
        return this.f8451a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.a.b.e.AbstractC0252b)) {
            return false;
        }
        v.d.AbstractC0243d.a.b.e.AbstractC0252b abstractC0252b = (v.d.AbstractC0243d.a.b.e.AbstractC0252b) obj;
        return this.f8451a == abstractC0252b.e() && this.f8452b.equals(abstractC0252b.f()) && ((str = this.f8453c) != null ? str.equals(abstractC0252b.b()) : abstractC0252b.b() == null) && this.f8454d == abstractC0252b.d() && this.f8455e == abstractC0252b.c();
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0252b
    public String f() {
        return this.f8452b;
    }

    public int hashCode() {
        long j = this.f8451a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f8452b.hashCode()) * 1000003;
        String str = this.f8453c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.f8454d;
        return this.f8455e ^ ((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.f8451a + ", symbol=" + this.f8452b + ", file=" + this.f8453c + ", offset=" + this.f8454d + ", importance=" + this.f8455e + "}";
    }

    private q(long j, String str, String str2, long j2, int i) {
        this.f8451a = j;
        this.f8452b = str;
        this.f8453c = str2;
        this.f8454d = j2;
        this.f8455e = i;
    }
}
