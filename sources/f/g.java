package f;

import java.io.IOException;

/* JADX INFO: compiled from: ForwardingSink.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f11593f;

    public g(s sVar) {
        if (sVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f11593f = sVar;
    }

    @Override // f.s
    public void C(c cVar, long j) throws IOException {
        this.f11593f.C(cVar, j);
    }

    @Override // f.s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f11593f.close();
    }

    @Override // f.s, java.io.Flushable
    public void flush() throws IOException {
        this.f11593f.flush();
    }

    @Override // f.s
    public u r() {
        return this.f11593f.r();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f11593f.toString() + ")";
    }
}
