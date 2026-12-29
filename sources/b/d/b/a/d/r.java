package b.d.b.a.d;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: LoggingInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class r extends FilterInputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q f2796f;

    public r(InputStream inputStream, Logger logger, Level level, int i) {
        super(inputStream);
        this.f2796f = new q(logger, level, i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2796f.close();
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = super.read();
        this.f2796f.write(i);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 > 0) {
            this.f2796f.write(bArr, i, i3);
        }
        return i3;
    }
}
