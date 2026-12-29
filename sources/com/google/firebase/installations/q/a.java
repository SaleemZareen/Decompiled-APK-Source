package com.google.firebase.installations.q;

/* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f9223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f9224e;

    /* JADX INFO: compiled from: AutoValue_InstallationResponse.java */
    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f9226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f9227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f9228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f9229e;

        b() {
        }

        @Override // com.google.firebase.installations.q.d.a
        public d a() {
            return new a(this.f9225a, this.f9226b, this.f9227c, this.f9228d, this.f9229e);
        }

        @Override // com.google.firebase.installations.q.d.a
        public d.a b(f fVar) {
            this.f9228d = fVar;
            return this;
        }

        @Override // com.google.firebase.installations.q.d.a
        public d.a c(String str) {
            this.f9226b = str;
            return this;
        }

        @Override // com.google.firebase.installations.q.d.a
        public d.a d(String str) {
            this.f9227c = str;
            return this;
        }

        @Override // com.google.firebase.installations.q.d.a
        public d.a e(d.b bVar) {
            this.f9229e = bVar;
            return this;
        }

        @Override // com.google.firebase.installations.q.d.a
        public d.a f(String str) {
            this.f9225a = str;
            return this;
        }
    }

    @Override // com.google.firebase.installations.q.d
    public f b() {
        return this.f9223d;
    }

    @Override // com.google.firebase.installations.q.d
    public String c() {
        return this.f9221b;
    }

    @Override // com.google.firebase.installations.q.d
    public String d() {
        return this.f9222c;
    }

    @Override // com.google.firebase.installations.q.d
    public d.b e() {
        return this.f9224e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f9220a;
        if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
            String str2 = this.f9221b;
            if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                String str3 = this.f9222c;
                if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                    f fVar = this.f9223d;
                    if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                        d.b bVar = this.f9224e;
                        if (bVar == null) {
                            if (dVar.e() == null) {
                                return true;
                            }
                        } else if (bVar.equals(dVar.e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.installations.q.d
    public String f() {
        return this.f9220a;
    }

    public int hashCode() {
        String str = this.f9220a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f9221b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f9222c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f9223d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f9224e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f9220a + ", fid=" + this.f9221b + ", refreshToken=" + this.f9222c + ", authToken=" + this.f9223d + ", responseCode=" + this.f9224e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f9220a = str;
        this.f9221b = str2;
        this.f9222c = str3;
        this.f9223d = fVar;
        this.f9224e = bVar;
    }
}
