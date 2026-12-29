package f;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: compiled from: BufferedSource.java */
/* JADX INFO: loaded from: classes2.dex */
public interface e extends t, ReadableByteChannel {
    byte[] B0(long j) throws IOException;

    f L(long j) throws IOException;

    long L1(byte b2) throws IOException;

    long O1() throws IOException;

    InputStream P1();

    short Q0() throws IOException;

    int V1(m mVar) throws IOException;

    String f1(long j) throws IOException;

    long j1(s sVar) throws IOException;

    @Deprecated
    c l();

    String o0() throws IOException;

    c q();

    byte readByte() throws IOException;

    void readFully(byte[] bArr) throws IOException;

    int readInt() throws IOException;

    short readShort() throws IOException;

    void skip(long j) throws IOException;

    int t0() throws IOException;

    boolean x0() throws IOException;

    void z1(long j) throws IOException;
}
