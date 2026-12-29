package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
/* JADX INFO: loaded from: classes.dex */
final class l extends v.d.AbstractC0243d.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<v.d.AbstractC0243d.a.b.e> f8413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v.d.AbstractC0243d.a.b.c f8414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v.d.AbstractC0243d.a.b.AbstractC0249d f8415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<v.d.AbstractC0243d.a.b.AbstractC0245a> f8416d;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution.java */
    static final class b extends v.d.AbstractC0243d.a.b.AbstractC0247b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private w<v.d.AbstractC0243d.a.b.e> f8417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v.d.AbstractC0243d.a.b.c f8418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private v.d.AbstractC0243d.a.b.AbstractC0249d f8419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private w<v.d.AbstractC0243d.a.b.AbstractC0245a> f8420d;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0247b
        public v.d.AbstractC0243d.a.b a() {
            w<v.d.AbstractC0243d.a.b.e> wVar = this.f8417a;
            String str = BuildConfig.FLAVOR;
            if (wVar == null) {
                str = BuildConfig.FLAVOR + " threads";
            }
            if (this.f8418b == null) {
                str = str + " exception";
            }
            if (this.f8419c == null) {
                str = str + " signal";
            }
            if (this.f8420d == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new l(this.f8417a, this.f8418b, this.f8419c, this.f8420d);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0247b
        public v.d.AbstractC0243d.a.b.AbstractC0247b b(w<v.d.AbstractC0243d.a.b.AbstractC0245a> wVar) {
            Objects.requireNonNull(wVar, "Null binaries");
            this.f8420d = wVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0247b
        public v.d.AbstractC0243d.a.b.AbstractC0247b c(v.d.AbstractC0243d.a.b.c cVar) {
            Objects.requireNonNull(cVar, "Null exception");
            this.f8418b = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0247b
        public v.d.AbstractC0243d.a.b.AbstractC0247b d(v.d.AbstractC0243d.a.b.AbstractC0249d abstractC0249d) {
            Objects.requireNonNull(abstractC0249d, "Null signal");
            this.f8419c = abstractC0249d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.AbstractC0247b
        public v.d.AbstractC0243d.a.b.AbstractC0247b e(w<v.d.AbstractC0243d.a.b.e> wVar) {
            Objects.requireNonNull(wVar, "Null threads");
            this.f8417a = wVar;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b
    public w<v.d.AbstractC0243d.a.b.AbstractC0245a> b() {
        return this.f8416d;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b
    public v.d.AbstractC0243d.a.b.c c() {
        return this.f8414b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b
    public v.d.AbstractC0243d.a.b.AbstractC0249d d() {
        return this.f8415c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b
    public w<v.d.AbstractC0243d.a.b.e> e() {
        return this.f8413a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.a.b)) {
            return false;
        }
        v.d.AbstractC0243d.a.b bVar = (v.d.AbstractC0243d.a.b) obj;
        return this.f8413a.equals(bVar.e()) && this.f8414b.equals(bVar.c()) && this.f8415c.equals(bVar.d()) && this.f8416d.equals(bVar.b());
    }

    public int hashCode() {
        return ((((((this.f8413a.hashCode() ^ 1000003) * 1000003) ^ this.f8414b.hashCode()) * 1000003) ^ this.f8415c.hashCode()) * 1000003) ^ this.f8416d.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.f8413a + ", exception=" + this.f8414b + ", signal=" + this.f8415c + ", binaries=" + this.f8416d + "}";
    }

    private l(w<v.d.AbstractC0243d.a.b.e> wVar, v.d.AbstractC0243d.a.b.c cVar, v.d.AbstractC0243d.a.b.AbstractC0249d abstractC0249d, w<v.d.AbstractC0243d.a.b.AbstractC0245a> wVar2) {
        this.f8413a = wVar;
        this.f8414b = cVar;
        this.f8415c = abstractC0249d;
        this.f8416d = wVar2;
    }
}
