package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends v.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f8360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f8361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final v.d.a f8363f;
    private final v.d.f g;
    private final v.d.e h;
    private final v.d.c i;
    private final w<v.d.AbstractC0243d> j;
    private final int k;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session.java */
    static final class b extends v.d.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f8366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f8367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f8368e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private v.d.a f8369f;
        private v.d.f g;
        private v.d.e h;
        private v.d.c i;
        private w<v.d.AbstractC0243d> j;
        private Integer k;

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d a() {
            String str = this.f8364a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " generator";
            }
            if (this.f8365b == null) {
                str2 = str2 + " identifier";
            }
            if (this.f8366c == null) {
                str2 = str2 + " startedAt";
            }
            if (this.f8368e == null) {
                str2 = str2 + " crashed";
            }
            if (this.f8369f == null) {
                str2 = str2 + " app";
            }
            if (this.k == null) {
                str2 = str2 + " generatorType";
            }
            if (str2.isEmpty()) {
                return new f(this.f8364a, this.f8365b, this.f8366c.longValue(), this.f8367d, this.f8368e.booleanValue(), this.f8369f, this.g, this.h, this.i, this.j, this.k.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b b(v.d.a aVar) {
            Objects.requireNonNull(aVar, "Null app");
            this.f8369f = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b c(boolean z) {
            this.f8368e = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b d(v.d.c cVar) {
            this.i = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b e(Long l) {
            this.f8367d = l;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b f(w<v.d.AbstractC0243d> wVar) {
            this.j = wVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b g(String str) {
            Objects.requireNonNull(str, "Null generator");
            this.f8364a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b h(int i) {
            this.k = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b i(String str) {
            Objects.requireNonNull(str, "Null identifier");
            this.f8365b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b k(v.d.e eVar) {
            this.h = eVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b l(long j) {
            this.f8366c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.b
        public v.d.b m(v.d.f fVar) {
            this.g = fVar;
            return this;
        }

        b() {
        }

        private b(v.d dVar) {
            this.f8364a = dVar.f();
            this.f8365b = dVar.h();
            this.f8366c = Long.valueOf(dVar.k());
            this.f8367d = dVar.d();
            this.f8368e = Boolean.valueOf(dVar.m());
            this.f8369f = dVar.b();
            this.g = dVar.l();
            this.h = dVar.j();
            this.i = dVar.c();
            this.j = dVar.e();
            this.k = Integer.valueOf(dVar.g());
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public v.d.a b() {
        return this.f8363f;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public v.d.c c() {
        return this.i;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public Long d() {
        return this.f8361d;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public w<v.d.AbstractC0243d> e() {
        return this.j;
    }

    public boolean equals(Object obj) {
        Long l;
        v.d.f fVar;
        v.d.e eVar;
        v.d.c cVar;
        w<v.d.AbstractC0243d> wVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d)) {
            return false;
        }
        v.d dVar = (v.d) obj;
        return this.f8358a.equals(dVar.f()) && this.f8359b.equals(dVar.h()) && this.f8360c == dVar.k() && ((l = this.f8361d) != null ? l.equals(dVar.d()) : dVar.d() == null) && this.f8362e == dVar.m() && this.f8363f.equals(dVar.b()) && ((fVar = this.g) != null ? fVar.equals(dVar.l()) : dVar.l() == null) && ((eVar = this.h) != null ? eVar.equals(dVar.j()) : dVar.j() == null) && ((cVar = this.i) != null ? cVar.equals(dVar.c()) : dVar.c() == null) && ((wVar = this.j) != null ? wVar.equals(dVar.e()) : dVar.e() == null) && this.k == dVar.g();
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public String f() {
        return this.f8358a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public int g() {
        return this.k;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public String h() {
        return this.f8359b;
    }

    public int hashCode() {
        int iHashCode = (((this.f8358a.hashCode() ^ 1000003) * 1000003) ^ this.f8359b.hashCode()) * 1000003;
        long j = this.f8360c;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        Long l = this.f8361d;
        int iHashCode2 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f8362e ? 1231 : 1237)) * 1000003) ^ this.f8363f.hashCode()) * 1000003;
        v.d.f fVar = this.g;
        int iHashCode3 = (iHashCode2 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        v.d.e eVar = this.h;
        int iHashCode4 = (iHashCode3 ^ (eVar == null ? 0 : eVar.hashCode())) * 1000003;
        v.d.c cVar = this.i;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        w<v.d.AbstractC0243d> wVar = this.j;
        return ((iHashCode5 ^ (wVar != null ? wVar.hashCode() : 0)) * 1000003) ^ this.k;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public v.d.e j() {
        return this.h;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public long k() {
        return this.f8360c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public v.d.f l() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public boolean m() {
        return this.f8362e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d
    public v.d.b n() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.f8358a + ", identifier=" + this.f8359b + ", startedAt=" + this.f8360c + ", endedAt=" + this.f8361d + ", crashed=" + this.f8362e + ", app=" + this.f8363f + ", user=" + this.g + ", os=" + this.h + ", device=" + this.i + ", events=" + this.j + ", generatorType=" + this.k + "}";
    }

    private f(String str, String str2, long j, Long l, boolean z, v.d.a aVar, v.d.f fVar, v.d.e eVar, v.d.c cVar, w<v.d.AbstractC0243d> wVar, int i) {
        this.f8358a = str;
        this.f8359b = str2;
        this.f8360c = j;
        this.f8361d = l;
        this.f8362e = z;
        this.f8363f = aVar;
        this.g = fVar;
        this.h = eVar;
        this.i = cVar;
        this.j = wVar;
        this.k = i;
    }
}
