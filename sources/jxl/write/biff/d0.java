package jxl.write.biff;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: File.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private z f12022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OutputStream f12023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private jxl.j f12026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    jxl.read.biff.b f12027f;

    static {
        jxl.common.b.a(d0.class);
    }

    d0(OutputStream outputStream, jxl.j jVar, jxl.read.biff.b bVar) throws IOException {
        this.f12023b = outputStream;
        this.f12026e = jVar;
        b();
    }

    private void b() throws IOException {
        if (this.f12026e.p()) {
            this.f12022a = new e0(this.f12026e.o());
            return;
        }
        this.f12024c = this.f12026e.j();
        this.f12025d = this.f12026e.a();
        this.f12022a = new w0(this.f12024c, this.f12025d);
    }

    void a(boolean z) throws IOException, JxlWriteException {
        z zVar = this.f12022a;
        new n(zVar, zVar.getPosition(), this.f12023b, this.f12027f).e();
        this.f12023b.flush();
        this.f12022a.close();
        if (z) {
            this.f12023b.close();
        }
        this.f12022a = null;
        if (this.f12026e.h()) {
            return;
        }
        System.gc();
    }

    int c() throws IOException {
        return this.f12022a.getPosition();
    }

    void d(byte[] bArr, int i) throws IOException {
        this.f12022a.v(bArr, i);
    }

    public void e(jxl.biff.h hVar) throws IOException {
        this.f12022a.t(hVar.b());
    }
}
