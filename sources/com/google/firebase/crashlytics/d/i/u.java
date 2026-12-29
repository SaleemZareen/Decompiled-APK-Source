package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
/* JADX INFO: loaded from: classes.dex */
final class u extends v.d.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8483a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_User.java */
    static final class b extends v.d.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8484a;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.f.a
        public v.d.f a() {
            String str = this.f8484a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " identifier";
            }
            if (str2.isEmpty()) {
                return new u(this.f8484a);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.f.a
        public v.d.f.a b(String str) {
            Objects.requireNonNull(str, "Null identifier");
            this.f8484a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.f
    public String b() {
        return this.f8483a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v.d.f) {
            return this.f8483a.equals(((v.d.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f8483a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "User{identifier=" + this.f8483a + "}";
    }

    private u(String str) {
        this.f8483a = str;
    }
}
