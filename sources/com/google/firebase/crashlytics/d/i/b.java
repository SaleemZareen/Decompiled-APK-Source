package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f8339f;
    private final String g;
    private final v.d h;
    private final v.c i;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.d.i.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport.java */
    static final class C0241b extends v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f8342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f8343d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f8344e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f8345f;
        private v.d g;
        private v.c h;

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v a() {
            String str = this.f8340a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " sdkVersion";
            }
            if (this.f8341b == null) {
                str2 = str2 + " gmpAppId";
            }
            if (this.f8342c == null) {
                str2 = str2 + " platform";
            }
            if (this.f8343d == null) {
                str2 = str2 + " installationUuid";
            }
            if (this.f8344e == null) {
                str2 = str2 + " buildVersion";
            }
            if (this.f8345f == null) {
                str2 = str2 + " displayVersion";
            }
            if (str2.isEmpty()) {
                return new b(this.f8340a, this.f8341b, this.f8342c.intValue(), this.f8343d, this.f8344e, this.f8345f, this.g, this.h);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a b(String str) {
            Objects.requireNonNull(str, "Null buildVersion");
            this.f8344e = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a c(String str) {
            Objects.requireNonNull(str, "Null displayVersion");
            this.f8345f = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a d(String str) {
            Objects.requireNonNull(str, "Null gmpAppId");
            this.f8341b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a e(String str) {
            Objects.requireNonNull(str, "Null installationUuid");
            this.f8343d = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a f(v.c cVar) {
            this.h = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a g(int i) {
            this.f8342c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a h(String str) {
            Objects.requireNonNull(str, "Null sdkVersion");
            this.f8340a = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.a
        public v.a i(v.d dVar) {
            this.g = dVar;
            return this;
        }

        C0241b() {
        }

        private C0241b(v vVar) {
            this.f8340a = vVar.i();
            this.f8341b = vVar.e();
            this.f8342c = Integer.valueOf(vVar.h());
            this.f8343d = vVar.f();
            this.f8344e = vVar.c();
            this.f8345f = vVar.d();
            this.g = vVar.j();
            this.h = vVar.g();
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public String c() {
        return this.f8339f;
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public String d() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public String e() {
        return this.f8336c;
    }

    public boolean equals(Object obj) {
        v.d dVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (this.f8335b.equals(vVar.i()) && this.f8336c.equals(vVar.e()) && this.f8337d == vVar.h() && this.f8338e.equals(vVar.f()) && this.f8339f.equals(vVar.c()) && this.g.equals(vVar.d()) && ((dVar = this.h) != null ? dVar.equals(vVar.j()) : vVar.j() == null)) {
            v.c cVar = this.i;
            if (cVar == null) {
                if (vVar.g() == null) {
                    return true;
                }
            } else if (cVar.equals(vVar.g())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public String f() {
        return this.f8338e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public v.c g() {
        return this.i;
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public int h() {
        return this.f8337d;
    }

    public int hashCode() {
        int iHashCode = (((((((((((this.f8335b.hashCode() ^ 1000003) * 1000003) ^ this.f8336c.hashCode()) * 1000003) ^ this.f8337d) * 1000003) ^ this.f8338e.hashCode()) * 1000003) ^ this.f8339f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003;
        v.d dVar = this.h;
        int iHashCode2 = (iHashCode ^ (dVar == null ? 0 : dVar.hashCode())) * 1000003;
        v.c cVar = this.i;
        return iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0);
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public String i() {
        return this.f8335b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    public v.d j() {
        return this.h;
    }

    @Override // com.google.firebase.crashlytics.d.i.v
    protected v.a k() {
        return new C0241b(this);
    }

    public String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f8335b + ", gmpAppId=" + this.f8336c + ", platform=" + this.f8337d + ", installationUuid=" + this.f8338e + ", buildVersion=" + this.f8339f + ", displayVersion=" + this.g + ", session=" + this.h + ", ndkPayload=" + this.i + "}";
    }

    private b(String str, String str2, int i, String str3, String str4, String str5, v.d dVar, v.c cVar) {
        this.f8335b = str;
        this.f8336c = str2;
        this.f8337d = i;
        this.f8338e = str3;
        this.f8339f = str4;
        this.g = str5;
        this.h = dVar;
        this.i = cVar;
    }
}
