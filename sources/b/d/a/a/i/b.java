package b.d.a.a.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_SendRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class b extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f2294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.c<?> f2296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.d.a.a.e<?, byte[]> f2297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b.d.a.a.b f2298e;

    /* JADX INFO: renamed from: b.d.a.a.i.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoValue_SendRequest.java */
    static final class C0081b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private m f2299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b.d.a.a.c<?> f2301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private b.d.a.a.e<?, byte[]> f2302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b.d.a.a.b f2303e;

        C0081b() {
        }

        @Override // b.d.a.a.i.l.a
        public l a() {
            m mVar = this.f2299a;
            String str = BuildConfig.FLAVOR;
            if (mVar == null) {
                str = BuildConfig.FLAVOR + " transportContext";
            }
            if (this.f2300b == null) {
                str = str + " transportName";
            }
            if (this.f2301c == null) {
                str = str + " event";
            }
            if (this.f2302d == null) {
                str = str + " transformer";
            }
            if (this.f2303e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new b(this.f2299a, this.f2300b, this.f2301c, this.f2302d, this.f2303e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // b.d.a.a.i.l.a
        l.a b(b.d.a.a.b bVar) {
            Objects.requireNonNull(bVar, "Null encoding");
            this.f2303e = bVar;
            return this;
        }

        @Override // b.d.a.a.i.l.a
        l.a c(b.d.a.a.c<?> cVar) {
            Objects.requireNonNull(cVar, "Null event");
            this.f2301c = cVar;
            return this;
        }

        @Override // b.d.a.a.i.l.a
        l.a d(b.d.a.a.e<?, byte[]> eVar) {
            Objects.requireNonNull(eVar, "Null transformer");
            this.f2302d = eVar;
            return this;
        }

        @Override // b.d.a.a.i.l.a
        public l.a e(m mVar) {
            Objects.requireNonNull(mVar, "Null transportContext");
            this.f2299a = mVar;
            return this;
        }

        @Override // b.d.a.a.i.l.a
        public l.a f(String str) {
            Objects.requireNonNull(str, "Null transportName");
            this.f2300b = str;
            return this;
        }
    }

    @Override // b.d.a.a.i.l
    public b.d.a.a.b b() {
        return this.f2298e;
    }

    @Override // b.d.a.a.i.l
    b.d.a.a.c<?> c() {
        return this.f2296c;
    }

    @Override // b.d.a.a.i.l
    b.d.a.a.e<?, byte[]> e() {
        return this.f2297d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f2294a.equals(lVar.f()) && this.f2295b.equals(lVar.g()) && this.f2296c.equals(lVar.c()) && this.f2297d.equals(lVar.e()) && this.f2298e.equals(lVar.b());
    }

    @Override // b.d.a.a.i.l
    public m f() {
        return this.f2294a;
    }

    @Override // b.d.a.a.i.l
    public String g() {
        return this.f2295b;
    }

    public int hashCode() {
        return ((((((((this.f2294a.hashCode() ^ 1000003) * 1000003) ^ this.f2295b.hashCode()) * 1000003) ^ this.f2296c.hashCode()) * 1000003) ^ this.f2297d.hashCode()) * 1000003) ^ this.f2298e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f2294a + ", transportName=" + this.f2295b + ", event=" + this.f2296c + ", transformer=" + this.f2297d + ", encoding=" + this.f2298e + "}";
    }

    private b(m mVar, String str, b.d.a.a.c<?> cVar, b.d.a.a.e<?, byte[]> eVar, b.d.a.a.b bVar) {
        this.f2294a = mVar;
        this.f2295b = str;
        this.f2296c = cVar;
        this.f2297d = eVar;
        this.f2298e = bVar;
    }
}
