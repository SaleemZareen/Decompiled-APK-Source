package b.d.b.a.d;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: ByteCountingOutputStream.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f2753f;

    e() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f2753f += (long) i2;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.f2753f++;
    }
}
