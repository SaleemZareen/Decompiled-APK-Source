package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
/* JADX INFO: loaded from: classes.dex */
final class n extends v.d.AbstractC0243d.a.b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> f8431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v.d.AbstractC0243d.a.b.c f8432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8433e;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Exception.java */
    static final class b extends v.d.AbstractC0243d.a.b.c.AbstractC0248a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> f8436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private v.d.AbstractC0243d.a.b.c f8437d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f8438e;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.AbstractC0248a
        public v.d.AbstractC0243d.a.b.c a() {
            String str = this.f8434a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " type";
            }
            if (this.f8436c == null) {
                str2 = str2 + " frames";
            }
            if (this.f8438e == null) {
                str2 = str2 + " overflowCount";
            }
            if (str2.isEmpty()) {
                return new n(this.f8434a, this.f8435b, this.f8436c, this.f8437d, this.f8438e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.AbstractC0248a
        public v.d.AbstractC0243d.a.b.c.AbstractC0248a b(v.d.AbstractC0243d.a.b.c cVar) {
            this.f8437d = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.AbstractC0248a
        public v.d.AbstractC0243d.a.b.c.AbstractC0248a c(w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> wVar) {
            Objects.requireNonNull(wVar, "Null frames");
            this.f8436c = wVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.AbstractC0248a
        public v.d.AbstractC0243d.a.b.c.AbstractC0248a d(int i) {
            this.f8438e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.AbstractC0248a
        public v.d.AbstractC0243d.a.b.c.AbstractC0248a e(String str) {
            this.f8435b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c.AbstractC0248a
        public v.d.AbstractC0243d.a.b.c.AbstractC0248a f(String str) {
            Objects.requireNonNull(str, "Null type");
            this.f8434a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c
    public v.d.AbstractC0243d.a.b.c b() {
        return this.f8432d;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c
    public w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> c() {
        return this.f8431c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c
    public int d() {
        return this.f8433e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c
    public String e() {
        return this.f8430b;
    }

    public boolean equals(Object obj) {
        String str;
        v.d.AbstractC0243d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.AbstractC0243d.a.b.c)) {
            return false;
        }
        v.d.AbstractC0243d.a.b.c cVar2 = (v.d.AbstractC0243d.a.b.c) obj;
        return this.f8429a.equals(cVar2.f()) && ((str = this.f8430b) != null ? str.equals(cVar2.e()) : cVar2.e() == null) && this.f8431c.equals(cVar2.c()) && ((cVar = this.f8432d) != null ? cVar.equals(cVar2.b()) : cVar2.b() == null) && this.f8433e == cVar2.d();
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.AbstractC0243d.a.b.c
    public String f() {
        return this.f8429a;
    }

    public int hashCode() {
        int iHashCode = (this.f8429a.hashCode() ^ 1000003) * 1000003;
        String str = this.f8430b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f8431c.hashCode()) * 1000003;
        v.d.AbstractC0243d.a.b.c cVar = this.f8432d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * 1000003) ^ this.f8433e;
    }

    public String toString() {
        return "Exception{type=" + this.f8429a + ", reason=" + this.f8430b + ", frames=" + this.f8431c + ", causedBy=" + this.f8432d + ", overflowCount=" + this.f8433e + "}";
    }

    private n(String str, String str2, w<v.d.AbstractC0243d.a.b.e.AbstractC0252b> wVar, v.d.AbstractC0243d.a.b.c cVar, int i) {
        this.f8429a = str;
        this.f8430b = str2;
        this.f8431c = wVar;
        this.f8432d = cVar;
        this.f8433e = i;
    }
}
