package com.google.android.datatransport.cct.f;

import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_LogEvent.java */
/* JADX INFO: loaded from: classes.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f4521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f4522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f4523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4525f;
    private final o g;

    /* JADX INFO: compiled from: AutoValue_LogEvent.java */
    static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4526a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4527b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f4528c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f4529d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4530e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f4531f;
        private o g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        public l a() {
            Long l = this.f4526a;
            String str = BuildConfig.FLAVOR;
            if (l == null) {
                str = BuildConfig.FLAVOR + " eventTimeMs";
            }
            if (this.f4528c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f4531f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f4526a.longValue(), this.f4527b, this.f4528c.longValue(), this.f4529d, this.f4530e, this.f4531f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        public l.a b(Integer num) {
            this.f4527b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        public l.a c(long j) {
            this.f4526a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        public l.a d(long j) {
            this.f4528c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        public l.a e(o oVar) {
            this.g = oVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        l.a f(byte[] bArr) {
            this.f4529d = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        l.a g(String str) {
            this.f4530e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.f.l.a
        public l.a h(long j) {
            this.f4531f = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.f.l
    public Integer b() {
        return this.f4521b;
    }

    @Override // com.google.android.datatransport.cct.f.l
    public long c() {
        return this.f4520a;
    }

    @Override // com.google.android.datatransport.cct.f.l
    public long d() {
        return this.f4522c;
    }

    @Override // com.google.android.datatransport.cct.f.l
    public o e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f4520a == lVar.c() && ((num = this.f4521b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f4522c == lVar.d()) {
            if (Arrays.equals(this.f4523d, lVar instanceof f ? ((f) lVar).f4523d : lVar.f()) && ((str = this.f4524e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f4525f == lVar.h()) {
                o oVar = this.g;
                if (oVar == null) {
                    if (lVar.e() == null) {
                        return true;
                    }
                } else if (oVar.equals(lVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.f.l
    public byte[] f() {
        return this.f4523d;
    }

    @Override // com.google.android.datatransport.cct.f.l
    public String g() {
        return this.f4524e;
    }

    @Override // com.google.android.datatransport.cct.f.l
    public long h() {
        return this.f4525f;
    }

    public int hashCode() {
        long j = this.f4520a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f4521b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.f4522c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f4523d)) * 1000003;
        String str = this.f4524e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f4525f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        o oVar = this.g;
        return i2 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f4520a + ", eventCode=" + this.f4521b + ", eventUptimeMs=" + this.f4522c + ", sourceExtension=" + Arrays.toString(this.f4523d) + ", sourceExtensionJsonProto3=" + this.f4524e + ", timezoneOffsetSeconds=" + this.f4525f + ", networkConnectionInfo=" + this.g + "}";
    }

    private f(long j, Integer num, long j2, byte[] bArr, String str, long j3, o oVar) {
        this.f4520a = j;
        this.f4521b = num;
        this.f4522c = j2;
        this.f4523d = bArr;
        this.f4524e = str;
        this.f4525f = j3;
        this.g = oVar;
    }
}
