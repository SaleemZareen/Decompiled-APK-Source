package com.google.firebase.installations.p;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c.a f9203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f9206e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f9207f;
    private final String g;

    /* JADX INFO: compiled from: AutoValue_PersistedInstallationEntry.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f9209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f9210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f9211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f9212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f9213f;
        private String g;

        @Override // com.google.firebase.installations.p.d.a
        public d a() {
            c.a aVar = this.f9209b;
            String str = BuildConfig.FLAVOR;
            if (aVar == null) {
                str = BuildConfig.FLAVOR + " registrationStatus";
            }
            if (this.f9212e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f9213f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f9208a, this.f9209b, this.f9210c, this.f9211d, this.f9212e.longValue(), this.f9213f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.p.d.a
        public d.a b(String str) {
            this.f9210c = str;
            return this;
        }

        @Override // com.google.firebase.installations.p.d.a
        public d.a c(long j) {
            this.f9212e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.p.d.a
        public d.a d(String str) {
            this.f9208a = str;
            return this;
        }

        @Override // com.google.firebase.installations.p.d.a
        public d.a e(String str) {
            this.g = str;
            return this;
        }

        @Override // com.google.firebase.installations.p.d.a
        public d.a f(String str) {
            this.f9211d = str;
            return this;
        }

        @Override // com.google.firebase.installations.p.d.a
        public d.a g(c.a aVar) {
            Objects.requireNonNull(aVar, "Null registrationStatus");
            this.f9209b = aVar;
            return this;
        }

        @Override // com.google.firebase.installations.p.d.a
        public d.a h(long j) {
            this.f9213f = Long.valueOf(j);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f9208a = dVar.d();
            this.f9209b = dVar.g();
            this.f9210c = dVar.b();
            this.f9211d = dVar.f();
            this.f9212e = Long.valueOf(dVar.c());
            this.f9213f = Long.valueOf(dVar.h());
            this.g = dVar.e();
        }
    }

    @Override // com.google.firebase.installations.p.d
    public String b() {
        return this.f9204c;
    }

    @Override // com.google.firebase.installations.p.d
    public long c() {
        return this.f9206e;
    }

    @Override // com.google.firebase.installations.p.d
    public String d() {
        return this.f9202a;
    }

    @Override // com.google.firebase.installations.p.d
    public String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f9202a;
        if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
            if (this.f9203b.equals(dVar.g()) && ((str = this.f9204c) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f9205d) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f9206e == dVar.c() && this.f9207f == dVar.h()) {
                String str4 = this.g;
                if (str4 == null) {
                    if (dVar.e() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.p.d
    public String f() {
        return this.f9205d;
    }

    @Override // com.google.firebase.installations.p.d
    public c.a g() {
        return this.f9203b;
    }

    @Override // com.google.firebase.installations.p.d
    public long h() {
        return this.f9207f;
    }

    public int hashCode() {
        String str = this.f9202a;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f9203b.hashCode()) * 1000003;
        String str2 = this.f9204c;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f9205d;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j = this.f9206e;
        int i = (iHashCode3 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f9207f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        String str4 = this.g;
        return i2 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // com.google.firebase.installations.p.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f9202a + ", registrationStatus=" + this.f9203b + ", authToken=" + this.f9204c + ", refreshToken=" + this.f9205d + ", expiresInSecs=" + this.f9206e + ", tokenCreationEpochInSecs=" + this.f9207f + ", fisError=" + this.g + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j, long j2, String str4) {
        this.f9202a = str;
        this.f9203b = aVar;
        this.f9204c = str2;
        this.f9205d = str3;
        this.f9206e = j;
        this.f9207f = j2;
        this.g = str4;
    }
}
