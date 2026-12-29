package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends v.d.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f8386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f8387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f8388f;
    private final int g;
    private final String h;
    private final String i;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    static final class b extends v.d.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f8389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f8391c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f8392d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f8393e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Boolean f8394f;
        private Integer g;
        private String h;
        private String i;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c a() {
            Integer num = this.f8389a;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " arch";
            }
            if (this.f8390b == null) {
                str = str + " model";
            }
            if (this.f8391c == null) {
                str = str + " cores";
            }
            if (this.f8392d == null) {
                str = str + " ram";
            }
            if (this.f8393e == null) {
                str = str + " diskSpace";
            }
            if (this.f8394f == null) {
                str = str + " simulator";
            }
            if (this.g == null) {
                str = str + " state";
            }
            if (this.h == null) {
                str = str + " manufacturer";
            }
            if (this.i == null) {
                str = str + " modelClass";
            }
            if (str.isEmpty()) {
                return new i(this.f8389a.intValue(), this.f8390b, this.f8391c.intValue(), this.f8392d.longValue(), this.f8393e.longValue(), this.f8394f.booleanValue(), this.g.intValue(), this.h, this.i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a b(int i) {
            this.f8389a = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a c(int i) {
            this.f8391c = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a d(long j) {
            this.f8393e = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a e(String str) {
            Objects.requireNonNull(str, "Null manufacturer");
            this.h = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a f(String str) {
            Objects.requireNonNull(str, "Null model");
            this.f8390b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a g(String str) {
            Objects.requireNonNull(str, "Null modelClass");
            this.i = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a h(long j) {
            this.f8392d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a i(boolean z) {
            this.f8394f = Boolean.valueOf(z);
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.d.c.a
        public v.d.c.a j(int i) {
            this.g = Integer.valueOf(i);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public int b() {
        return this.f8383a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public int c() {
        return this.f8385c;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public long d() {
        return this.f8387e;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.d.c)) {
            return false;
        }
        v.d.c cVar = (v.d.c) obj;
        return this.f8383a == cVar.b() && this.f8384b.equals(cVar.f()) && this.f8385c == cVar.c() && this.f8386d == cVar.h() && this.f8387e == cVar.d() && this.f8388f == cVar.j() && this.g == cVar.i() && this.h.equals(cVar.e()) && this.i.equals(cVar.g());
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public String f() {
        return this.f8384b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public String g() {
        return this.i;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public long h() {
        return this.f8386d;
    }

    public int hashCode() {
        int iHashCode = (((((this.f8383a ^ 1000003) * 1000003) ^ this.f8384b.hashCode()) * 1000003) ^ this.f8385c) * 1000003;
        long j = this.f8386d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.f8387e;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ (this.f8388f ? 1231 : 1237)) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.i.hashCode();
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public int i() {
        return this.g;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.d.c
    public boolean j() {
        return this.f8388f;
    }

    public String toString() {
        return "Device{arch=" + this.f8383a + ", model=" + this.f8384b + ", cores=" + this.f8385c + ", ram=" + this.f8386d + ", diskSpace=" + this.f8387e + ", simulator=" + this.f8388f + ", state=" + this.g + ", manufacturer=" + this.h + ", modelClass=" + this.i + "}";
    }

    private i(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.f8383a = i;
        this.f8384b = str;
        this.f8385c = i2;
        this.f8386d = j;
        this.f8387e = j2;
        this.f8388f = z;
        this.g = i3;
        this.h = str2;
        this.i = str3;
    }
}
