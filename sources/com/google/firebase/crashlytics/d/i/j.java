package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends v.d.AbstractC0243d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v.d.AbstractC0243d.a f8397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v.d.AbstractC0243d.c f8398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v.d.AbstractC0243d.AbstractC0254d f8399e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    static final class b extends v.d.AbstractC0243d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f8400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private v.d.AbstractC0243d.a f8402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private v.d.AbstractC0243d.c f8403d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private v.d.AbstractC0243d.AbstractC0254d f8404e;

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b
        public v.d.AbstractC0243d a() {
            Long l = this.f8400a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " timestamp";
            }
            if (this.f8401b == null) {
                str = str + " type";
            }
            if (this.f8402c == null) {
                str = str + " app";
            }
            if (this.f8403d == null) {
                str = str + " device";
            }
            if (str.isEmpty()) {
                return new j(this.f8400a.longValue(), this.f8401b, this.f8402c, this.f8403d, this.f8404e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b
        public v.d.AbstractC0243d.b b(v.d.AbstractC0243d.a aVar) {
            Objects.requireNonNull(aVar, "Null app");
            this.f8402c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b
        public v.d.AbstractC0243d.b c(v.d.AbstractC0243d.c cVar) {
            Objects.requireNonNull(cVar, "Null device");
            this.f8403d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b
        public v.d.AbstractC0243d.b d(v.d.AbstractC0243d.AbstractC0254d abstractC0254d) {
            this.f8404e = abstractC0254d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b
        public v.d.AbstractC0243d.b e(long j) {
            this.f8400a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.b
        public v.d.AbstractC0243d.b f(String str) {
            Objects.requireNonNull(str, "Null type");
            this.f8401b = str;
            return this;
        }

        b() {
        }

        private b(v.d.AbstractC0243d abstractC0243d) {
            this.f8400a = Long.valueOf(abstractC0243d.e());
            this.f8401b = abstractC0243d.f();
            this.f8402c = abstractC0243d.b();
            this.f8403d = abstractC0243d.c();
            this.f8404e = abstractC0243d.d();
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d
    public v.d.AbstractC0243d.a b() {
        return this.f8397c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d
    public v.d.AbstractC0243d.c c() {
        return this.f8398d;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d
    public v.d.AbstractC0243d.AbstractC0254d d() {
        return this.f8399e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d
    public long e() {
        return this.f8395a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d)) {
            return false;
        }
        v.d.AbstractC0243d abstractC0243d = (v.d.AbstractC0243d) obj;
        if (this.f8395a == abstractC0243d.e() && this.f8396b.equals(abstractC0243d.f()) && this.f8397c.equals(abstractC0243d.b()) && this.f8398d.equals(abstractC0243d.c())) {
            v.d.AbstractC0243d.AbstractC0254d abstractC0254d = this.f8399e;
            if (abstractC0254d == null) {
                if (abstractC0243d.d() == null) {
                    return true;
                }
            } else if (abstractC0254d.equals(abstractC0243d.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d
    public String f() {
        return this.f8396b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d
    public v.d.AbstractC0243d.b g() {
        return new b(this);
    }

    public int hashCode() {
        long j = this.f8395a;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f8396b.hashCode()) * 1000003) ^ this.f8397c.hashCode()) * 1000003) ^ this.f8398d.hashCode()) * 1000003;
        v.d.AbstractC0243d.AbstractC0254d abstractC0254d = this.f8399e;
        return (abstractC0254d == null ? 0 : abstractC0254d.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Event{timestamp=" + this.f8395a + ", type=" + this.f8396b + ", app=" + this.f8397c + ", device=" + this.f8398d + ", log=" + this.f8399e + "}";
    }

    private j(long j, String str, v.d.AbstractC0243d.a aVar, v.d.AbstractC0243d.c cVar, v.d.AbstractC0243d.AbstractC0254d abstractC0254d) {
        this.f8395a = j;
        this.f8396b = str;
        this.f8397c = aVar;
        this.f8398d = cVar;
        this.f8399e = abstractC0254d;
    }
}
