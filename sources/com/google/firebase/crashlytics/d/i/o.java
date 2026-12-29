package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* JADX INFO: loaded from: classes.dex */
final class o extends v.d.AbstractC0243d.a.b.AbstractC0249d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8441c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
    static final class b extends v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f8444c;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a
        public v.d.AbstractC0243d.a.b.AbstractC0249d a() {
            String str = this.f8442a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " name";
            }
            if (this.f8443b == null) {
                str2 = str2 + " code";
            }
            if (this.f8444c == null) {
                str2 = str2 + " address";
            }
            if (str2.isEmpty()) {
                return new o(this.f8442a, this.f8443b, this.f8444c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a
        public v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a b(long j) {
            this.f8444c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a
        public v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a c(String str) {
            Objects.requireNonNull(str, "Null code");
            this.f8443b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a
        public v.d.AbstractC0243d.a.b.AbstractC0249d.AbstractC0250a d(String str) {
            Objects.requireNonNull(str, "Null name");
            this.f8442a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d
    public long b() {
        return this.f8441c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d
    public String c() {
        return this.f8440b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0249d
    public String d() {
        return this.f8439a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.a.b.AbstractC0249d)) {
            return false;
        }
        v.d.AbstractC0243d.a.b.AbstractC0249d abstractC0249d = (v.d.AbstractC0243d.a.b.AbstractC0249d) obj;
        return this.f8439a.equals(abstractC0249d.d()) && this.f8440b.equals(abstractC0249d.c()) && this.f8441c == abstractC0249d.b();
    }

    public int hashCode() {
        int iHashCode = (((this.f8439a.hashCode() ^ 1000003) * 1000003) ^ this.f8440b.hashCode()) * 1000003;
        long j = this.f8441c;
        return iHashCode ^ ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "Signal{name=" + this.f8439a + ", code=" + this.f8440b + ", address=" + this.f8441c + "}";
    }

    private o(String str, String str2, long j) {
        this.f8439a = str;
        this.f8440b = str2;
        this.f8441c = j;
    }
}
