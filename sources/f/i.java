package f;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingTimeout.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f11595e;

    public i(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f11595e = uVar;
    }

    @Override // f.u
    public u a() {
        return this.f11595e.a();
    }

    @Override // f.u
    public u b() {
        return this.f11595e.b();
    }

    @Override // f.u
    public long c() {
        return this.f11595e.c();
    }

    @Override // f.u
    public u d(long j) {
        return this.f11595e.d(j);
    }

    @Override // f.u
    public boolean e() {
        return this.f11595e.e();
    }

    @Override // f.u
    public void f() throws IOException {
        this.f11595e.f();
    }

    @Override // f.u
    public u g(long j, TimeUnit timeUnit) {
        return this.f11595e.g(j, timeUnit);
    }

    public final u i() {
        return this.f11595e;
    }

    public final i j(u uVar) {
        if (uVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f11595e = uVar;
        return this;
    }
}
