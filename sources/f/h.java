package f;

import java.io.IOException;

/* JADX INFO: compiled from: ForwardingSource.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h implements t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final t f11594f;

    public h(t tVar) {
        if (tVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f11594f = tVar;
    }

    public final t a() {
        return this.f11594f;
    }

    @Override // f.t
    public long a1(c cVar, long j) throws IOException {
        return this.f11594f.a1(cVar, j);
    }

    @Override // f.t, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11594f.close();
    }

    @Override // f.t
    public u r() {
        return this.f11594f.r();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f11594f.toString() + ")";
    }
}
