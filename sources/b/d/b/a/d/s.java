package b.d.b.a.d;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: LoggingOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class s extends FilterOutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f2797f;

    public s(OutputStream outputStream, Logger logger, Level level, int i) {
        super(outputStream);
        this.f2797f = new q(logger, level, i);
    }

    public final q a() {
        return this.f2797f;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2797f.close();
        super.close();
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        ((FilterOutputStream) this).out.write(i);
        this.f2797f.write(i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        ((FilterOutputStream) this).out.write(bArr, i, i2);
        this.f2797f.write(bArr, i, i2);
    }
}
