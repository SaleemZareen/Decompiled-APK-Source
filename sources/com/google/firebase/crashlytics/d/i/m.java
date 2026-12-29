package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* JADX INFO: loaded from: classes.dex */
final class m extends v.d.AbstractC0243d.a.b.AbstractC0245a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f8422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f8424d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
    static final class b extends v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f8425a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f8426b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8427c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f8428d;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a
        public v.d.AbstractC0243d.a.b.AbstractC0245a a() {
            Long l = this.f8425a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " baseAddress";
            }
            if (this.f8426b == null) {
                str = str + " size";
            }
            if (this.f8427c == null) {
                str = str + " name";
            }
            if (str.isEmpty()) {
                return new m(this.f8425a.longValue(), this.f8426b.longValue(), this.f8427c, this.f8428d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a
        public v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a b(long j) {
            this.f8425a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a
        public v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a c(String str) {
            Objects.requireNonNull(str, "Null name");
            this.f8427c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a
        public v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a d(long j) {
            this.f8426b = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a
        public v.d.AbstractC0243d.a.b.AbstractC0245a.AbstractC0246a e(String str) {
            this.f8428d = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a
    public long b() {
        return this.f8421a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a
    public String c() {
        return this.f8423c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a
    public long d() {
        return this.f8422b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0245a
    public String e() {
        return this.f8424d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.a.b.AbstractC0245a)) {
            return false;
        }
        v.d.AbstractC0243d.a.b.AbstractC0245a abstractC0245a = (v.d.AbstractC0243d.a.b.AbstractC0245a) obj;
        if (this.f8421a == abstractC0245a.b() && this.f8422b == abstractC0245a.d() && this.f8423c.equals(abstractC0245a.c())) {
            String str = this.f8424d;
            if (str == null) {
                if (abstractC0245a.e() == null) {
                    return true;
                }
            } else if (str.equals(abstractC0245a.e())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.f8421a;
        long j2 = this.f8422b;
        int iHashCode = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f8423c.hashCode()) * 1000003;
        String str = this.f8424d;
        return (str == null ? 0 : str.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "BinaryImage{baseAddress=" + this.f8421a + ", size=" + this.f8422b + ", name=" + this.f8423c + ", uuid=" + this.f8424d + "}";
    }

    private m(long j, long j2, String str, String str2) {
        this.f8421a = j;
        this.f8422b = j2;
        this.f8423c = str;
        this.f8424d = str2;
    }
}
