package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
/* JADX INFO: loaded from: classes.dex */
final class g extends v.d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v.d.a.b f8373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f8375f;
    private final String g;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Application.java */
    static final class b extends v.d.a.AbstractC0242a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8376a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8377b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f8378c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private v.d.a.b f8379d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f8380e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f8381f;
        private String g;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a
        public v.d.a a() {
            String str = this.f8376a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " identifier";
            }
            if (this.f8377b == null) {
                str2 = str2 + " version";
            }
            if (str2.isEmpty()) {
                return new g(this.f8376a, this.f8377b, this.f8378c, this.f8379d, this.f8380e, this.f8381f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a
        public v.d.a.AbstractC0242a b(String str) {
            this.f8381f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a
        public v.d.a.AbstractC0242a c(String str) {
            this.g = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a
        public v.d.a.AbstractC0242a d(String str) {
            this.f8378c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a
        public v.d.a.AbstractC0242a e(String str) {
            Objects.requireNonNull(str, "Null identifier");
            this.f8376a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a
        public v.d.a.AbstractC0242a f(String str) {
            this.f8380e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.a.AbstractC0242a
        public v.d.a.AbstractC0242a g(String str) {
            Objects.requireNonNull(str, "Null version");
            this.f8377b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.a
    public String b() {
        return this.f8375f;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.a
    public String c() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.a
    public String d() {
        return this.f8372c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.a
    public String e() {
        return this.f8370a;
    }

    public boolean equals(Object obj) {
        String str;
        v.d.a.b bVar;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.a)) {
            return false;
        }
        v.d.a aVar = (v.d.a) obj;
        if (this.f8370a.equals(aVar.e()) && this.f8371b.equals(aVar.h()) && ((str = this.f8372c) != null ? str.equals(aVar.d()) : aVar.d() == null) && ((bVar = this.f8373d) != null ? bVar.equals(aVar.g()) : aVar.g() == null) && ((str2 = this.f8374e) != null ? str2.equals(aVar.f()) : aVar.f() == null) && ((str3 = this.f8375f) != null ? str3.equals(aVar.b()) : aVar.b() == null)) {
            String str4 = this.g;
            if (str4 == null) {
                if (aVar.c() == null) {
                    return true;
                }
            } else if (str4.equals(aVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.a
    public String f() {
        return this.f8374e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.a
    public v.d.a.b g() {
        return this.f8373d;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.a
    public String h() {
        return this.f8371b;
    }

    public int hashCode() {
        int iHashCode = (((this.f8370a.hashCode() ^ 1000003) * 1000003) ^ this.f8371b.hashCode()) * 1000003;
        String str = this.f8372c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        v.d.a.b bVar = this.f8373d;
        int iHashCode3 = (iHashCode2 ^ (bVar == null ? 0 : bVar.hashCode())) * 1000003;
        String str2 = this.f8374e;
        int iHashCode4 = (iHashCode3 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f8375f;
        int iHashCode5 = (iHashCode4 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.g;
        return iHashCode5 ^ (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "Application{identifier=" + this.f8370a + ", version=" + this.f8371b + ", displayVersion=" + this.f8372c + ", organization=" + this.f8373d + ", installationUuid=" + this.f8374e + ", developmentPlatform=" + this.f8375f + ", developmentPlatformVersion=" + this.g + "}";
    }

    private g(String str, String str2, String str3, v.d.a.b bVar, String str4, String str5, String str6) {
        this.f8370a = str;
        this.f8371b = str2;
        this.f8372c = str3;
        this.f8373d = bVar;
        this.f8374e = str4;
        this.f8375f = str5;
        this.g = str6;
    }
}
