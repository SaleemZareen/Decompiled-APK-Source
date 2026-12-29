package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8347b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_CustomAttribute.java */
    static final class b extends v.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8349b;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.b.a
        public v.b a() {
            String str = this.f8348a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " key";
            }
            if (this.f8349b == null) {
                str2 = str2 + " value";
            }
            if (str2.isEmpty()) {
                return new c(this.f8348a, this.f8349b);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.b.a
        public v.b.a b(String str) {
            Objects.requireNonNull(str, "Null key");
            this.f8348a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.b.a
        public v.b.a c(String str) {
            Objects.requireNonNull(str, "Null value");
            this.f8349b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.b
    public String b() {
        return this.f8346a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.b
    public String c() {
        return this.f8347b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.b)) {
            return false;
        }
        v.b bVar = (v.b) obj;
        return this.f8346a.equals(bVar.b()) && this.f8347b.equals(bVar.c());
    }

    public int hashCode() {
        return ((this.f8346a.hashCode() ^ 1000003) * 1000003) ^ this.f8347b.hashCode();
    }

    public String toString() {
        return "CustomAttribute{key=" + this.f8346a + ", value=" + this.f8347b + "}";
    }

    private c(String str, String str2) {
        this.f8346a = str;
        this.f8347b = str2;
    }
}
