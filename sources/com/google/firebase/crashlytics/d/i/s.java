package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
/* JADX INFO: loaded from: classes.dex */
final class s extends v.d.AbstractC0243d.AbstractC0254d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8473a;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Log.java */
    static final class b extends v.d.AbstractC0243d.AbstractC0254d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8474a;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.AbstractC0254d.a
        public v.d.AbstractC0243d.AbstractC0254d a() {
            String str = this.f8474a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " content";
            }
            if (str2.isEmpty()) {
                return new s(this.f8474a);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.AbstractC0254d.a
        public v.d.AbstractC0243d.AbstractC0254d.a b(String str) {
            Objects.requireNonNull(str, "Null content");
            this.f8474a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.AbstractC0254d
    public String b() {
        return this.f8473a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v.d.AbstractC0243d.AbstractC0254d) {
            return this.f8473a.equals(((v.d.AbstractC0243d.AbstractC0254d) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f8473a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Log{content=" + this.f8473a + "}";
    }

    private s(String str) {
        this.f8473a = str;
    }
}
