package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
/* JADX INFO: loaded from: classes.dex */
final class p extends v.d.AbstractC0243d.a.b.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> f8447c;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread.java */
    static final class b extends v.d.AbstractC0243d.a.b.e.AbstractC0251a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f8449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> f8450c;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0251a
        public v.d.AbstractC0243d.a.b.e a() {
            String str = this.f8448a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " name";
            }
            if (this.f8449b == null) {
                str2 = str2 + " importance";
            }
            if (this.f8450c == null) {
                str2 = str2 + " frames";
            }
            if (str2.isEmpty()) {
                return new p(this.f8448a, this.f8449b.intValue(), this.f8450c);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0251a
        public v.d.AbstractC0243d.a.b.e.AbstractC0251a b(w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> wVar) {
            Objects.requireNonNull(wVar, "Null frames");
            this.f8450c = wVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0251a
        public v.d.AbstractC0243d.a.b.e.AbstractC0251a c(int i) {
            this.f8449b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e.AbstractC0251a
        public v.d.AbstractC0243d.a.b.e.AbstractC0251a d(String str) {
            Objects.requireNonNull(str, "Null name");
            this.f8448a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e
    public w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> b() {
        return this.f8447c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e
    public int c() {
        return this.f8446b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.e
    public String d() {
        return this.f8445a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.a.b.e)) {
            return false;
        }
        v.d.AbstractC0243d.a.b.e eVar = (v.d.AbstractC0243d.a.b.e) obj;
        return this.f8445a.equals(eVar.d()) && this.f8446b == eVar.c() && this.f8447c.equals(eVar.b());
    }

    public int hashCode() {
        return ((((this.f8445a.hashCode() ^ 1000003) * 1000003) ^ this.f8446b) * 1000003) ^ this.f8447c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.f8445a + ", importance=" + this.f8446b + ", frames=" + this.f8447c + "}";
    }

    private p(String str, int i, w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> wVar) {
        this.f8445a = str;
        this.f8446b = i;
        this.f8447c = wVar;
    }
}
