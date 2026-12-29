package f;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: BufferedSink.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d extends s, WritableByteChannel {
    d D1(String str) throws IOException;

    d E1(long j) throws IOException;

    d H(long j) throws IOException;

    d O0(f fVar) throws IOException;

    d U(int i) throws IOException;

    d V0() throws IOException;

    d d0(int i) throws IOException;

    d e(byte[] bArr, int i, int i2) throws IOException;

    @Override // f.s, java.io.Flushable
    void flush() throws IOException;

    c l();

    d t(byte[] bArr) throws IOException;

    d y0(int i) throws IOException;
}
