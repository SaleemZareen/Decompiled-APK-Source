package b.d.a.a.i;

import java.util.Arrays;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f2305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.d f2306c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f2308b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b.d.a.a.d f2309c;

        b() {
        }

        @Override // b.d.a.a.i.m.a
        public m a() {
            String str = this.f2307a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " backendName";
            }
            if (this.f2309c == null) {
                str2 = str2 + " priority";
            }
            if (str2.isEmpty()) {
                return new c(this.f2307a, this.f2308b, this.f2309c);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // b.d.a.a.i.m.a
        public m.a b(String str) {
            Objects.requireNonNull(str, "Null backendName");
            this.f2307a = str;
            return this;
        }

        @Override // b.d.a.a.i.m.a
        public m.a c(byte[] bArr) {
            this.f2308b = bArr;
            return this;
        }

        @Override // b.d.a.a.i.m.a
        public m.a d(b.d.a.a.d dVar) {
            Objects.requireNonNull(dVar, "Null priority");
            this.f2309c = dVar;
            return this;
        }
    }

    @Override // b.d.a.a.i.m
    public String b() {
        return this.f2304a;
    }

    @Override // b.d.a.a.i.m
    public byte[] c() {
        return this.f2305b;
    }

    @Override // b.d.a.a.i.m
    public b.d.a.a.d d() {
        return this.f2306c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f2304a.equals(mVar.b())) {
            if (Arrays.equals(this.f2305b, mVar instanceof c ? ((c) mVar).f2305b : mVar.c()) && this.f2306c.equals(mVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f2304a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f2305b)) * 1000003) ^ this.f2306c.hashCode();
    }

    private c(String str, byte[] bArr, b.d.a.a.d dVar) {
        this.f2304a = str;
        this.f2305b = bArr;
        this.f2306c = dVar;
    }
}
