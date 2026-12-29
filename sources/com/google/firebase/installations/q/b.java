package com.google.firebase.installations.q;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_TokenResult.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f9232c;

    /* JADX INFO: renamed from: com.google.firebase.installations.q.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_TokenResult.java */
    static final class C0276b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f9234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f9235c;

        C0276b() {
        }

        @Override // com.google.firebase.installations.q.f.a
        public f a() {
            Long l = this.f9234b;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f9233a, this.f9234b.longValue(), this.f9235c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.q.f.a
        public f.a b(f.b bVar) {
            this.f9235c = bVar;
            return this;
        }

        @Override // com.google.firebase.installations.q.f.a
        public f.a c(String str) {
            this.f9233a = str;
            return this;
        }

        @Override // com.google.firebase.installations.q.f.a
        public f.a d(long j) {
            this.f9234b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.firebase.installations.q.f
    public f.b b() {
        return this.f9232c;
    }

    @Override // com.google.firebase.installations.q.f
    public String c() {
        return this.f9230a;
    }

    @Override // com.google.firebase.installations.q.f
    public long d() {
        return this.f9231b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f9230a;
        if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
            if (this.f9231b == fVar.d()) {
                f.b bVar = this.f9232c;
                if (bVar == null) {
                    if (fVar.b() == null) {
                        return true;
                    }
                } else if (bVar.equals(fVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f9230a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f9231b;
        int i = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        f.b bVar = this.f9232c;
        return i ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f9230a + ", tokenExpirationTimestamp=" + this.f9231b + ", responseCode=" + this.f9232c + "}";
    }

    private b(String str, long j, f.b bVar) {
        this.f9230a = str;
        this.f9231b = j;
        this.f9232c = bVar;
    }
}
