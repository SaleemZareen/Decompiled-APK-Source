package e;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/* JADX INFO: compiled from: ResponseBody.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Reader f11445f;

    /* JADX INFO: compiled from: ResponseBody.java */
    class a extends j0 {
        final /* synthetic */ b0 g;
        final /* synthetic */ long h;
        final /* synthetic */ f.e i;

        a(b0 b0Var, long j, f.e eVar) {
            this.g = b0Var;
            this.h = j;
            this.i = eVar;
        }

        @Override // e.j0
        public long d() {
            return this.h;
        }

        @Override // e.j0
        public b0 f() {
            return this.g;
        }

        @Override // e.j0
        public f.e i() {
            return this.i;
        }
    }

    /* JADX INFO: compiled from: ResponseBody.java */
    static final class b extends Reader {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final f.e f11446f;
        private final Charset g;
        private boolean h;
        private Reader i;

        b(f.e eVar, Charset charset) {
            this.f11446f = eVar;
            this.g = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.h = true;
            Reader reader = this.i;
            if (reader != null) {
                reader.close();
            } else {
                this.f11446f.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (this.h) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.i;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.f11446f.P1(), e.m0.e.b(this.f11446f, this.g));
                this.i = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i, i2);
        }
    }

    private Charset b() {
        b0 b0VarF = f();
        return b0VarF != null ? b0VarF.a(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    public static j0 g(b0 b0Var, long j, f.e eVar) {
        Objects.requireNonNull(eVar, "source == null");
        return new a(b0Var, j, eVar);
    }

    public static j0 h(b0 b0Var, byte[] bArr) {
        f.c cVar = new f.c();
        cVar.a0(bArr);
        return g(b0Var, bArr.length, cVar);
    }

    public final Reader a() {
        Reader reader = this.f11445f;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(i(), b());
        this.f11445f = bVar;
        return bVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        e.m0.e.f(i());
    }

    public abstract long d();

    public abstract b0 f();

    public abstract f.e i();
}
