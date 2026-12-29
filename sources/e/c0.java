package e;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: MultipartBody.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends h0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b0 f11380e = b0.b("multipart/mixed");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b0 f11381f;
    private static final byte[] g;
    private static final byte[] h;
    private static final byte[] i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f.f f11382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f11383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f11384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f11385d = -1;

    /* JADX INFO: compiled from: MultipartBody.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f.f f11386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b0 f11387b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List<b> f11388c;

        public a() {
            this(UUID.randomUUID().toString());
        }

        public a a(y yVar, h0 h0Var) {
            b(b.a(yVar, h0Var));
            return this;
        }

        public a b(b bVar) {
            Objects.requireNonNull(bVar, "part == null");
            this.f11388c.add(bVar);
            return this;
        }

        public c0 c() {
            if (this.f11388c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new c0(this.f11386a, this.f11387b, this.f11388c);
        }

        public a d(b0 b0Var) {
            Objects.requireNonNull(b0Var, "type == null");
            if (b0Var.d().equals("multipart")) {
                this.f11387b = b0Var;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + b0Var);
        }

        public a(String str) {
            this.f11387b = c0.f11380e;
            this.f11388c = new ArrayList();
            this.f11386a = f.f.p(str);
        }
    }

    /* JADX INFO: compiled from: MultipartBody.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final y f11389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final h0 f11390b;

        private b(y yVar, h0 h0Var) {
            this.f11389a = yVar;
            this.f11390b = h0Var;
        }

        public static b a(y yVar, h0 h0Var) {
            Objects.requireNonNull(h0Var, "body == null");
            if (yVar != null && yVar.c("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (yVar == null || yVar.c("Content-Length") == null) {
                return new b(yVar, h0Var);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
    }

    static {
        b0.b("multipart/alternative");
        b0.b("multipart/digest");
        b0.b("multipart/parallel");
        f11381f = b0.b("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    c0(f.f fVar, b0 b0Var, List<b> list) {
        this.f11382a = fVar;
        this.f11383b = b0.b(b0Var + "; boundary=" + fVar.T());
        this.f11384c = e.m0.e.s(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private long i(f.d dVar, boolean z) throws IOException {
        f.c cVar;
        if (z) {
            dVar = new f.c();
            cVar = dVar;
        } else {
            cVar = 0;
        }
        int size = this.f11384c.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f11384c.get(i2);
            y yVar = bVar.f11389a;
            h0 h0Var = bVar.f11390b;
            dVar.t(i);
            dVar.O0(this.f11382a);
            dVar.t(h);
            if (yVar != null) {
                int iH = yVar.h();
                for (int i3 = 0; i3 < iH; i3++) {
                    dVar.D1(yVar.e(i3)).t(g).D1(yVar.i(i3)).t(h);
                }
            }
            b0 b0VarB = h0Var.b();
            if (b0VarB != null) {
                dVar.D1("Content-Type: ").D1(b0VarB.toString()).t(h);
            }
            long jA = h0Var.a();
            if (jA != -1) {
                dVar.D1("Content-Length: ").E1(jA).t(h);
            } else if (z) {
                cVar.a();
                return -1L;
            }
            byte[] bArr = h;
            dVar.t(bArr);
            if (z) {
                j += jA;
            } else {
                h0Var.h(dVar);
            }
            dVar.t(bArr);
        }
        byte[] bArr2 = i;
        dVar.t(bArr2);
        dVar.O0(this.f11382a);
        dVar.t(bArr2);
        dVar.t(h);
        if (!z) {
            return j;
        }
        long jP = j + cVar.P();
        cVar.a();
        return jP;
    }

    @Override // e.h0
    public long a() throws IOException {
        long j = this.f11385d;
        if (j != -1) {
            return j;
        }
        long jI = i(null, true);
        this.f11385d = jI;
        return jI;
    }

    @Override // e.h0
    public b0 b() {
        return this.f11383b;
    }

    @Override // e.h0
    public void h(f.d dVar) throws IOException {
        i(dVar, false);
    }
}
