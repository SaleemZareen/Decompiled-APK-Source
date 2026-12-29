package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
/* JADX INFO: loaded from: classes.dex */
final class k extends v.d.AbstractC0243d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v.d.AbstractC0243d.a.b f8405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<v.b> f8406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Boolean f8407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8408d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application.java */
    static final class b extends v.d.AbstractC0243d.a.AbstractC0244a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private v.d.AbstractC0243d.a.b f8409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w<v.b> f8410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f8411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f8412d;

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.AbstractC0244a
        public v.d.AbstractC0243d.a a() {
            v.d.AbstractC0243d.a.b bVar = this.f8409a;
            String str = BuildConfig.FLAVOR;
            if (bVar == null) {
                str = BuildConfig.FLAVOR + " execution";
            }
            if (this.f8412d == null) {
                str = str + " uiOrientation";
            }
            if (str.isEmpty()) {
                return new k(this.f8409a, this.f8410b, this.f8411c, this.f8412d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.AbstractC0244a
        public v.d.AbstractC0243d.a.AbstractC0244a b(Boolean bool) {
            this.f8411c = bool;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.AbstractC0244a
        public v.d.AbstractC0243d.a.AbstractC0244a c(w<v.b> wVar) {
            this.f8410b = wVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.AbstractC0244a
        public v.d.AbstractC0243d.a.AbstractC0244a d(v.d.AbstractC0243d.a.b bVar) {
            Objects.requireNonNull(bVar, "Null execution");
            this.f8409a = bVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.AbstractC0244a
        public v.d.AbstractC0243d.a.AbstractC0244a e(int i) {
            this.f8412d = Integer.valueOf(i);
            return this;
        }

        b() {
        }

        private b(v.d.AbstractC0243d.a aVar) {
            this.f8409a = aVar.d();
            this.f8410b = aVar.c();
            this.f8411c = aVar.b();
            this.f8412d = Integer.valueOf(aVar.e());
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a
    public Boolean b() {
        return this.f8407c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a
    public w<v.b> c() {
        return this.f8406b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a
    public v.d.AbstractC0243d.a.b d() {
        return this.f8405a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a
    public int e() {
        return this.f8408d;
    }

    public boolean equals(Object obj) {
        w<v.b> wVar;
        Boolean bool;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.a)) {
            return false;
        }
        v.d.AbstractC0243d.a aVar = (v.d.AbstractC0243d.a) obj;
        return this.f8405a.equals(aVar.d()) && ((wVar = this.f8406b) != null ? wVar.equals(aVar.c()) : aVar.c() == null) && ((bool = this.f8407c) != null ? bool.equals(aVar.b()) : aVar.b() == null) && this.f8408d == aVar.e();
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a
    public v.d.AbstractC0243d.a.AbstractC0244a f() {
        return new b(this);
    }

    public int hashCode() {
        int iHashCode = (this.f8405a.hashCode() ^ 1000003) * 1000003;
        w<v.b> wVar = this.f8406b;
        int iHashCode2 = (iHashCode ^ (wVar == null ? 0 : wVar.hashCode())) * 1000003;
        Boolean bool = this.f8407c;
        return ((iHashCode2 ^ (bool != null ? bool.hashCode() : 0)) * 1000003) ^ this.f8408d;
    }

    public String toString() {
        return "Application{execution=" + this.f8405a + ", customAttributes=" + this.f8406b + ", background=" + this.f8407c + ", uiOrientation=" + this.f8408d + "}";
    }

    private k(v.d.AbstractC0243d.a.b bVar, w<v.b> wVar, Boolean bool, int i) {
        this.f8405a = bVar;
        this.f8406b = wVar;
        this.f8407c = bool;
        this.f8408d = i;
    }
}
