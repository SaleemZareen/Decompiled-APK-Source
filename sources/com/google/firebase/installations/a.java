package com.google.firebase.installations;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9174c;

    /* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f9175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f9176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f9177c;

        b() {
        }

        @Override // com.google.firebase.installations.k.a
        public k a() {
            String str = this.f9175a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " token";
            }
            if (this.f9176b == null) {
                str2 = str2 + " tokenExpirationTimestamp";
            }
            if (this.f9177c == null) {
                str2 = str2 + " tokenCreationTimestamp";
            }
            if (str2.isEmpty()) {
                return new a(this.f9175a, this.f9176b.longValue(), this.f9177c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.installations.k.a
        public k.a b(String str) {
            Objects.requireNonNull(str, "Null token");
            this.f9175a = str;
            return this;
        }

        @Override // com.google.firebase.installations.k.a
        public k.a c(long j) {
            this.f9177c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.installations.k.a
        public k.a d(long j) {
            this.f9176b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.firebase.installations.k
    public String b() {
        return this.f9172a;
    }

    @Override // com.google.firebase.installations.k
    public long c() {
        return this.f9174c;
    }

    @Override // com.google.firebase.installations.k
    public long d() {
        return this.f9173b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f9172a.equals(kVar.b()) && this.f9173b == kVar.d() && this.f9174c == kVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f9172a.hashCode() ^ 1000003) * 1000003;
        long j = this.f9173b;
        long j2 = this.f9174c;
        return ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f9172a + ", tokenExpirationTimestamp=" + this.f9173b + ", tokenCreationTimestamp=" + this.f9174c + "}";
    }

    private a(String str, long j, long j2) {
        this.f9172a = str;
        this.f9173b = j;
        this.f9174c = j2;
    }
}
