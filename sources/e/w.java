package e;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: FormBody.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w extends h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b0 f11560c = b0.b("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f11561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f11562b;

    /* JADX INFO: compiled from: FormBody.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f11563a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<String> f11564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Charset f11565c;

        public a() {
            this(null);
        }

        public a a(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.f11563a.add(z.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f11565c));
            this.f11564b.add(z.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true, this.f11565c));
            return this;
        }

        public a b(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            Objects.requireNonNull(str2, "value == null");
            this.f11563a.add(z.c(str, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f11565c));
            this.f11564b.add(z.c(str2, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true, this.f11565c));
            return this;
        }

        public w c() {
            return new w(this.f11563a, this.f11564b);
        }

        public a(Charset charset) {
            this.f11563a = new ArrayList();
            this.f11564b = new ArrayList();
            this.f11565c = charset;
        }
    }

    w(List<String> list, List<String> list2) {
        this.f11561a = e.m0.e.s(list);
        this.f11562b = e.m0.e.s(list2);
    }

    private long i(f.d dVar, boolean z) {
        f.c cVar = z ? new f.c() : dVar.l();
        int size = this.f11561a.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                cVar.g0(38);
            }
            cVar.p0(this.f11561a.get(i));
            cVar.g0(61);
            cVar.p0(this.f11562b.get(i));
        }
        if (!z) {
            return 0L;
        }
        long jP = cVar.P();
        cVar.a();
        return jP;
    }

    @Override // e.h0
    public long a() {
        return i(null, true);
    }

    @Override // e.h0
    public b0 b() {
        return f11560c;
    }

    @Override // e.h0
    public void h(f.d dVar) throws IOException {
        i(dVar, false);
    }
}
