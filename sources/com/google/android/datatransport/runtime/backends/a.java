package com.google.android.datatransport.runtime.backends;

import java.util.Arrays;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_BackendRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable<b.d.a.a.i.h> f4553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4554b;

    /* JADX INFO: compiled from: AutoValue_BackendRequest.java */
    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable<b.d.a.a.i.h> f4555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f4556b;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.backends.f.a
        public f a() {
            Iterable<b.d.a.a.i.h> iterable = this.f4555a;
            String str = BuildConfig.FLAVOR;
            if (iterable == null) {
                str = BuildConfig.FLAVOR + " events";
            }
            if (str.isEmpty()) {
                return new a(this.f4555a, this.f4556b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.backends.f.a
        public f.a b(Iterable<b.d.a.a.i.h> iterable) {
            Objects.requireNonNull(iterable, "Null events");
            this.f4555a = iterable;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.backends.f.a
        public f.a c(byte[] bArr) {
            this.f4556b = bArr;
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public Iterable<b.d.a.a.i.h> b() {
        return this.f4553a;
    }

    @Override // com.google.android.datatransport.runtime.backends.f
    public byte[] c() {
        return this.f4554b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f4553a.equals(fVar.b())) {
            if (Arrays.equals(this.f4554b, fVar instanceof a ? ((a) fVar).f4554b : fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4553a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4554b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f4553a + ", extras=" + Arrays.toString(this.f4554b) + "}";
    }

    private a(Iterable<b.d.a.a.i.h> iterable, byte[] bArr) {
        this.f4553a = iterable;
        this.f4554b = bArr;
    }
}
