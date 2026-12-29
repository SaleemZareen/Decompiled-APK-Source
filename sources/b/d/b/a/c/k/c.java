package b.d.b.a.c.k;

import b.d.b.a.c.f;
import b.d.b.a.c.i;
import com.fasterxml.jackson.core.e;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: JacksonParser.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f2741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f2742d;

    c(a aVar, e eVar) {
        this.f2742d = aVar;
        this.f2741c = eVar;
    }

    @Override // b.d.b.a.c.f
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public a i() {
        return this.f2742d;
    }

    @Override // b.d.b.a.c.f
    public void a() throws IOException {
        this.f2741c.close();
    }

    @Override // b.d.b.a.c.f
    public BigInteger b() throws IOException {
        return this.f2741c.b();
    }

    @Override // b.d.b.a.c.f
    public byte c() throws IOException {
        return this.f2741c.d();
    }

    @Override // b.d.b.a.c.f
    public String e() throws IOException {
        return this.f2741c.g();
    }

    @Override // b.d.b.a.c.f
    public i f() {
        return a.i(this.f2741c.h());
    }

    @Override // b.d.b.a.c.f
    public BigDecimal g() throws IOException {
        return this.f2741c.i();
    }

    @Override // b.d.b.a.c.f
    public double h() throws IOException {
        return this.f2741c.j();
    }

    @Override // b.d.b.a.c.f
    public float j() throws IOException {
        return this.f2741c.k();
    }

    @Override // b.d.b.a.c.f
    public int k() throws IOException {
        return this.f2741c.m();
    }

    @Override // b.d.b.a.c.f
    public long l() throws IOException {
        return this.f2741c.n();
    }

    @Override // b.d.b.a.c.f
    public short m() throws IOException {
        return this.f2741c.o();
    }

    @Override // b.d.b.a.c.f
    public String n() throws IOException {
        return this.f2741c.p();
    }

    @Override // b.d.b.a.c.f
    public i o() throws IOException {
        return a.i(this.f2741c.u());
    }

    @Override // b.d.b.a.c.f
    public f y() throws IOException {
        this.f2741c.v();
        return this;
    }
}
