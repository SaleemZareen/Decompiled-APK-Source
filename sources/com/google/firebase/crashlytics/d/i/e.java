package com.google.firebase.crashlytics.d.i;

import java.util.Arrays;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends v.c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f8355b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload_File.java */
    static final class b extends v.c.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f8357b;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.c.b.a
        public v.c.b a() {
            String str = this.f8356a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " filename";
            }
            if (this.f8357b == null) {
                str2 = str2 + " contents";
            }
            if (str2.isEmpty()) {
                return new e(this.f8356a, this.f8357b);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.c.b.a
        public v.c.b.a b(byte[] bArr) {
            Objects.requireNonNull(bArr, "Null contents");
            this.f8357b = bArr;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.c.b.a
        public v.c.b.a c(String str) {
            Objects.requireNonNull(str, "Null filename");
            this.f8356a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.c.b
    public byte[] b() {
        return this.f8355b;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.c.b
    public String c() {
        return this.f8354a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.c.b)) {
            return false;
        }
        v.c.b bVar = (v.c.b) obj;
        if (this.f8354a.equals(bVar.c())) {
            if (Arrays.equals(this.f8355b, bVar instanceof e ? ((e) bVar).f8355b : bVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f8354a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f8355b);
    }

    public String toString() {
        return "File{filename=" + this.f8354a + ", contents=" + Arrays.toString(this.f8355b) + "}";
    }

    private e(String str, byte[] bArr) {
        this.f8354a = str;
        this.f8355b = bArr;
    }
}
