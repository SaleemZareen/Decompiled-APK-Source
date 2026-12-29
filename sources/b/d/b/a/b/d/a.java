package b.d.b.a.b.d;

import b.d.b.a.d.f;
import b.d.b.a.d.x;
import b.d.b.a.d.z;
import com.google.api.client.http.a0;
import com.google.api.client.http.d;
import com.google.api.client.http.e;
import com.google.api.client.http.g;
import com.google.api.client.http.h;
import com.google.api.client.http.i;
import com.google.api.client.http.m;
import com.google.api.client.http.p;
import com.google.api.client.http.q;
import com.google.api.client.http.r;
import com.google.api.client.http.s;
import com.google.api.client.http.v;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: compiled from: MediaHttpUploader.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.api.client.http.b f2694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f2695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i f2696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f2697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2698f;
    private p i;
    private InputStream j;
    private boolean k;
    private b l;
    private long n;
    private Byte p;
    private long q;
    private int r;
    private byte[] s;
    private boolean t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumC0092a f2693a = EnumC0092a.NOT_STARTED;
    private String g = "POST";
    private m h = new m();
    String m = "*";
    private int o = 10485760;

    /* JADX INFO: renamed from: b.d.b.a.b.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaHttpUploader.java */
    public enum EnumC0092a {
        NOT_STARTED,
        INITIATION_STARTED,
        INITIATION_COMPLETE,
        MEDIA_IN_PROGRESS,
        MEDIA_COMPLETE
    }

    public a(com.google.api.client.http.b bVar, v vVar, r rVar) {
        z zVar = z.f2802a;
        x.d(bVar);
        this.f2694b = bVar;
        x.d(vVar);
        this.f2695c = rVar == null ? vVar.c() : vVar.d(rVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private s a(h hVar) throws IOException {
        i iVar;
        o(EnumC0092a.MEDIA_IN_PROGRESS);
        com.google.api.client.http.b bVar = this.f2694b;
        if (this.f2696d != null) {
            a0 a0Var = new a0();
            a0Var.k(Arrays.asList(this.f2696d, this.f2694b));
            hVar.put("uploadType", "multipart");
            iVar = a0Var;
        } else {
            hVar.put("uploadType", "media");
            iVar = bVar;
        }
        p pVarB = this.f2695c.b(this.g, hVar, iVar);
        pVarB.e().putAll(this.h);
        s sVarB = b(pVarB);
        try {
            if (g()) {
                this.n = e();
            }
            o(EnumC0092a.MEDIA_COMPLETE);
            return sVarB;
        } catch (Throwable th) {
            sVarB.a();
            throw th;
        }
    }

    private s b(p pVar) throws IOException {
        if (!this.t && !(pVar.b() instanceof e)) {
            pVar.r(new g());
        }
        return c(pVar);
    }

    private s c(p pVar) throws IOException {
        new b.d.b.a.b.b().a(pVar);
        pVar.x(false);
        return pVar.a();
    }

    private s d(h hVar) throws IOException {
        o(EnumC0092a.INITIATION_STARTED);
        hVar.put("uploadType", "resumable");
        i eVar = this.f2696d;
        if (eVar == null) {
            eVar = new e();
        }
        p pVarB = this.f2695c.b(this.g, hVar, eVar);
        this.h.e("X-Upload-Content-Type", this.f2694b.c());
        if (g()) {
            this.h.e("X-Upload-Content-Length", Long.valueOf(e()));
        }
        pVarB.e().putAll(this.h);
        s sVarB = b(pVarB);
        try {
            o(EnumC0092a.INITIATION_COMPLETE);
            return sVarB;
        } catch (Throwable th) {
            sVarB.a();
            throw th;
        }
    }

    private long e() throws IOException {
        if (!this.f2698f) {
            this.f2697e = this.f2694b.d();
            this.f2698f = true;
        }
        return this.f2697e;
    }

    private long f(String str) {
        if (str == null) {
            return 0L;
        }
        return Long.parseLong(str.substring(str.indexOf(45) + 1)) + 1;
    }

    private boolean g() throws IOException {
        return e() >= 0;
    }

    private s h(h hVar) throws IOException {
        s sVarD = d(hVar);
        if (!sVarD.k()) {
            return sVarD;
        }
        try {
            h hVar2 = new h(sVarD.e().q());
            sVarD.a();
            InputStream inputStreamF = this.f2694b.f();
            this.j = inputStreamF;
            if (!inputStreamF.markSupported() && g()) {
                this.j = new BufferedInputStream(this.j);
            }
            while (true) {
                this.i = this.f2695c.a(hVar2, null);
                j();
                new c(this, this.i);
                s sVarC = g() ? c(this.i) : b(this.i);
                try {
                    if (sVarC.k()) {
                        this.n = e();
                        if (this.f2694b.b()) {
                            this.j.close();
                        }
                        o(EnumC0092a.MEDIA_COMPLETE);
                        return sVarC;
                    }
                    if (sVarC.g() != 308) {
                        return sVarC;
                    }
                    String strQ = sVarC.e().q();
                    if (strQ != null) {
                        hVar2 = new h(strQ);
                    }
                    long jF = f(sVarC.e().r());
                    long j = jF - this.n;
                    boolean z = true;
                    x.g(j >= 0 && j <= ((long) this.r));
                    long j2 = ((long) this.r) - j;
                    if (g()) {
                        if (j2 > 0) {
                            this.j.reset();
                            if (j != this.j.skip(j)) {
                                z = false;
                            }
                            x.g(z);
                        }
                    } else if (j2 == 0) {
                        this.s = null;
                    }
                    this.n = jF;
                    o(EnumC0092a.MEDIA_IN_PROGRESS);
                    sVarC.a();
                } catch (Throwable th) {
                    sVarC.a();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            sVarD.a();
            throw th2;
        }
    }

    private void j() throws IOException {
        int i;
        int i2;
        i dVar;
        int iMin = g() ? (int) Math.min(this.o, e() - this.n) : this.o;
        if (g()) {
            this.j.mark(iMin);
            long j = iMin;
            com.google.api.client.http.x xVar = new com.google.api.client.http.x(this.f2694b.c(), f.b(this.j, j));
            xVar.k(true);
            xVar.j(j);
            dVar = xVar.i(false);
            this.m = String.valueOf(e());
        } else {
            byte[] bArr = this.s;
            if (bArr == null) {
                Byte b2 = this.p;
                i2 = b2 == null ? iMin + 1 : iMin;
                byte[] bArr2 = new byte[iMin + 1];
                this.s = bArr2;
                if (b2 != null) {
                    bArr2[0] = b2.byteValue();
                }
                i = 0;
            } else {
                i = (int) (this.q - this.n);
                System.arraycopy(bArr, this.r - i, bArr, 0, i);
                Byte b3 = this.p;
                if (b3 != null) {
                    this.s[i] = b3.byteValue();
                }
                i2 = iMin - i;
            }
            int iC = f.c(this.j, this.s, (iMin + 1) - i2, i2);
            if (iC < i2) {
                int iMax = i + Math.max(0, iC);
                if (this.p != null) {
                    iMax++;
                    this.p = null;
                }
                if (this.m.equals("*")) {
                    this.m = String.valueOf(this.n + ((long) iMax));
                }
                iMin = iMax;
            } else {
                this.p = Byte.valueOf(this.s[iMin]);
            }
            dVar = new d(this.f2694b.c(), this.s, 0, iMin);
            this.q = this.n + ((long) iMin);
        }
        this.r = iMin;
        this.i.q(dVar);
        if (iMin == 0) {
            this.i.e().H("bytes */" + this.m);
            return;
        }
        this.i.e().H("bytes " + this.n + "-" + ((this.n + ((long) iMin)) - 1) + "/" + this.m);
    }

    private void o(EnumC0092a enumC0092a) throws IOException {
        this.f2693a = enumC0092a;
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    void i() throws IOException {
        x.e(this.i, "The current request should not be null");
        this.i.q(new e());
        this.i.e().H("bytes */" + this.m);
    }

    public a k(boolean z) {
        this.t = z;
        return this;
    }

    public a l(m mVar) {
        this.h = mVar;
        return this;
    }

    public a m(String str) {
        x.a(str.equals("POST") || str.equals("PUT") || str.equals("PATCH"));
        this.g = str;
        return this;
    }

    public a n(i iVar) {
        this.f2696d = iVar;
        return this;
    }

    public s p(h hVar) throws IOException {
        x.a(this.f2693a == EnumC0092a.NOT_STARTED);
        return this.k ? a(hVar) : h(hVar);
    }
}
