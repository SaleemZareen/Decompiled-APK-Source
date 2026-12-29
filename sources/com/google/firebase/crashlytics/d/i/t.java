package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* JADX INFO: loaded from: classes.dex */
final class t extends v.d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8478d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    static final class b extends v.d.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f8479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f8482d;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.e.a
        public v.d.e a() {
            Integer num = this.f8479a;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " platform";
            }
            if (this.f8480b == null) {
                str = str + " version";
            }
            if (this.f8481c == null) {
                str = str + " buildVersion";
            }
            if (this.f8482d == null) {
                str = str + " jailbroken";
            }
            if (str.isEmpty()) {
                return new t(this.f8479a.intValue(), this.f8480b, this.f8481c, this.f8482d.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.e.a
        public v.d.e.a b(String str) {
            Objects.requireNonNull(str, "Null buildVersion");
            this.f8481c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.e.a
        public v.d.e.a c(boolean z) {
            this.f8482d = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.e.a
        public v.d.e.a d(int i) {
            this.f8479a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.e.a
        public v.d.e.a e(String str) {
            Objects.requireNonNull(str, "Null version");
            this.f8480b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.e
    public String b() {
        return this.f8477c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.e
    public int c() {
        return this.f8475a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.e
    public String d() {
        return this.f8476b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.e
    public boolean e() {
        return this.f8478d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.e)) {
            return false;
        }
        v.d.e eVar = (v.d.e) obj;
        return this.f8475a == eVar.c() && this.f8476b.equals(eVar.d()) && this.f8477c.equals(eVar.b()) && this.f8478d == eVar.e();
    }

    public int hashCode() {
        return ((((((this.f8475a ^ 1000003) * 1000003) ^ this.f8476b.hashCode()) * 1000003) ^ this.f8477c.hashCode()) * 1000003) ^ (this.f8478d ? 1231 : 1237);
    }

    public String toString() {
        return "OperatingSystem{platform=" + this.f8475a + ", version=" + this.f8476b + ", buildVersion=" + this.f8477c + ", jailbroken=" + this.f8478d + "}";
    }

    private t(int i, String str, String str2, boolean z) {
        this.f8475a = i;
        this.f8476b = str;
        this.f8477c = str2;
        this.f8478d = z;
    }
}
