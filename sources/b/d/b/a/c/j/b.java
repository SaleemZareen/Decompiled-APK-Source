package b.d.b.a.c.j;

import b.d.b.a.c.d;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: GsonGenerator.java */
/* JADX INFO: loaded from: classes.dex */
class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.gson.stream.c f2730a;

    b(a aVar, com.google.gson.stream.c cVar) {
        this.f2730a = cVar;
        cVar.E(true);
    }

    @Override // b.d.b.a.c.d
    public void a() throws IOException {
        this.f2730a.D("  ");
    }

    @Override // b.d.b.a.c.d
    public void b() throws IOException {
        this.f2730a.flush();
    }

    @Override // b.d.b.a.c.d
    public void e(boolean z) throws IOException {
        this.f2730a.R(z);
    }

    @Override // b.d.b.a.c.d
    public void f() throws IOException {
        this.f2730a.h();
    }

    @Override // b.d.b.a.c.d
    public void g() throws IOException {
        this.f2730a.i();
    }

    @Override // b.d.b.a.c.d
    public void h(String str) throws IOException {
        this.f2730a.n(str);
    }

    @Override // b.d.b.a.c.d
    public void i() throws IOException {
        this.f2730a.p();
    }

    @Override // b.d.b.a.c.d
    public void j(double d2) throws IOException {
        this.f2730a.K(d2);
    }

    @Override // b.d.b.a.c.d
    public void k(float f2) throws IOException {
        this.f2730a.K(f2);
    }

    @Override // b.d.b.a.c.d
    public void l(int i) throws IOException {
        this.f2730a.M(i);
    }

    @Override // b.d.b.a.c.d
    public void m(long j) throws IOException {
        this.f2730a.M(j);
    }

    @Override // b.d.b.a.c.d
    public void n(BigDecimal bigDecimal) throws IOException {
        this.f2730a.P(bigDecimal);
    }

    @Override // b.d.b.a.c.d
    public void o(BigInteger bigInteger) throws IOException {
        this.f2730a.P(bigInteger);
    }

    @Override // b.d.b.a.c.d
    public void p() throws IOException {
        this.f2730a.d();
    }

    @Override // b.d.b.a.c.d
    public void q() throws IOException {
        this.f2730a.f();
    }

    @Override // b.d.b.a.c.d
    public void r(String str) throws IOException {
        this.f2730a.Q(str);
    }
}
