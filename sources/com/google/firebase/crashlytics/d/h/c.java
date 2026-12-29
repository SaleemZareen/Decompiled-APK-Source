package com.google.firebase.crashlytics.d.h;

import androidx.recyclerview.widget.RecyclerView;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: QueueFile.java */
/* JADX INFO: loaded from: classes.dex */
class c implements Closeable {
    private static final Logger l = Logger.getLogger(c.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RandomAccessFile f8228f;
    int g;
    private int h;
    private b i;
    private b j;
    private final byte[] k = new byte[16];

    /* JADX INFO: compiled from: QueueFile.java */
    class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f8229a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ StringBuilder f8230b;

        a(c cVar, StringBuilder sb) {
            this.f8230b = sb;
        }

        @Override // com.google.firebase.crashlytics.d.h.c.d
        public void a(InputStream inputStream, int i) throws IOException {
            if (this.f8229a) {
                this.f8229a = false;
            } else {
                this.f8230b.append(", ");
            }
            this.f8230b.append(i);
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final b f8231c = new b(0, 0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f8232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f8233b;

        b(int i, int i2) {
            this.f8232a = i;
            this.f8233b = i2;
        }

        public String toString() {
            return b.class.getSimpleName() + "[position = " + this.f8232a + ", length = " + this.f8233b + "]";
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.d.h.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: QueueFile.java */
    private final class C0239c extends InputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f8234f;
        private int g;

        /* synthetic */ C0239c(c cVar, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            c.b(bArr, "buffer");
            if ((i | i2) < 0 || i2 > bArr.length - i) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i3 = this.g;
            if (i3 <= 0) {
                return -1;
            }
            if (i2 > i3) {
                i2 = i3;
            }
            c.this.D(this.f8234f, bArr, i, i2);
            this.f8234f = c.this.K(this.f8234f + i2);
            this.g -= i2;
            return i2;
        }

        private C0239c(b bVar) {
            this.f8234f = c.this.K(bVar.f8232a + 4);
            this.g = bVar.f8233b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.g == 0) {
                return -1;
            }
            c.this.f8228f.seek(this.f8234f);
            int i = c.this.f8228f.read();
            this.f8234f = c.this.K(this.f8234f + 1);
            this.g--;
            return i;
        }
    }

    /* JADX INFO: compiled from: QueueFile.java */
    public interface d {
        void a(InputStream inputStream, int i) throws IOException;
    }

    public c(File file) throws IOException {
        if (!file.exists()) {
            m(file);
        }
        this.f8228f = p(file);
        u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iK = K(i);
        int i4 = iK + i3;
        int i5 = this.g;
        if (i4 <= i5) {
            this.f8228f.seek(iK);
            this.f8228f.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iK;
        this.f8228f.seek(iK);
        this.f8228f.readFully(bArr, i2, i6);
        this.f8228f.seek(16L);
        this.f8228f.readFully(bArr, i2 + i6, i3 - i6);
    }

    private void E(int i, byte[] bArr, int i2, int i3) throws IOException {
        int iK = K(i);
        int i4 = iK + i3;
        int i5 = this.g;
        if (i4 <= i5) {
            this.f8228f.seek(iK);
            this.f8228f.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - iK;
        this.f8228f.seek(iK);
        this.f8228f.write(bArr, i2, i6);
        this.f8228f.seek(16L);
        this.f8228f.write(bArr, i2 + i6, i3 - i6);
    }

    private void F(int i) throws IOException {
        this.f8228f.setLength(i);
        this.f8228f.getChannel().force(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int K(int i) {
        int i2 = this.g;
        return i < i2 ? i : (i + 16) - i2;
    }

    private void M(int i, int i2, int i3, int i4) throws IOException {
        P(this.k, i, i2, i3, i4);
        this.f8228f.seek(0L);
        this.f8228f.write(this.k);
    }

    private static void N(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private static void P(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            N(bArr, i, i2);
            i += 4;
        }
    }

    static /* synthetic */ Object b(Object obj, String str) {
        o(obj, str);
        return obj;
    }

    private void j(int i) throws IOException {
        int i2 = i + 4;
        int iX = x();
        if (iX >= i2) {
            return;
        }
        int i3 = this.g;
        do {
            iX += i3;
            i3 <<= 1;
        } while (iX < i2);
        F(i3);
        b bVar = this.j;
        int iK = K(bVar.f8232a + 4 + bVar.f8233b);
        if (iK < this.i.f8232a) {
            FileChannel channel = this.f8228f.getChannel();
            channel.position(this.g);
            long j = iK - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.j.f8232a;
        int i5 = this.i.f8232a;
        if (i4 < i5) {
            int i6 = (this.g + i4) - 16;
            M(i3, this.h, i5, i6);
            this.j = new b(i6, this.j.f8233b);
        } else {
            M(i3, this.h, i5, i4);
        }
        this.g = i3;
    }

    private static void m(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileP = p(file2);
        try {
            randomAccessFileP.setLength(4096L);
            randomAccessFileP.seek(0L);
            byte[] bArr = new byte[16];
            P(bArr, RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT, 0, 0, 0);
            randomAccessFileP.write(bArr);
            randomAccessFileP.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileP.close();
            throw th;
        }
    }

    private static <T> T o(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    private static RandomAccessFile p(File file) throws FileNotFoundException {
        return new RandomAccessFile(file, "rwd");
    }

    private b s(int i) throws IOException {
        if (i == 0) {
            return b.f8231c;
        }
        this.f8228f.seek(i);
        return new b(i, this.f8228f.readInt());
    }

    private void u() throws IOException {
        this.f8228f.seek(0L);
        this.f8228f.readFully(this.k);
        int iV = v(this.k, 0);
        this.g = iV;
        if (iV <= this.f8228f.length()) {
            this.h = v(this.k, 4);
            int iV2 = v(this.k, 8);
            int iV3 = v(this.k, 12);
            this.i = s(iV2);
            this.j = s(iV3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.g + ", Actual length: " + this.f8228f.length());
    }

    private static int v(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    private int x() {
        return this.g - I();
    }

    public int I() {
        if (this.h == 0) {
            return 16;
        }
        b bVar = this.j;
        int i = bVar.f8232a;
        int i2 = this.i.f8232a;
        return i >= i2 ? (i - i2) + 4 + bVar.f8233b + 16 : (((i + 4) + bVar.f8233b) + this.g) - i2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f8228f.close();
    }

    public void g(byte[] bArr) throws IOException {
        h(bArr, 0, bArr.length);
    }

    public synchronized void h(byte[] bArr, int i, int i2) throws IOException {
        int iK;
        o(bArr, "buffer");
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new IndexOutOfBoundsException();
        }
        j(i2);
        boolean zN = n();
        if (zN) {
            iK = 16;
        } else {
            b bVar = this.j;
            iK = K(bVar.f8232a + 4 + bVar.f8233b);
        }
        b bVar2 = new b(iK, i2);
        N(this.k, 0, i2);
        E(bVar2.f8232a, this.k, 0, 4);
        E(bVar2.f8232a + 4, bArr, i, i2);
        M(this.g, this.h + 1, zN ? bVar2.f8232a : this.i.f8232a, bVar2.f8232a);
        this.j = bVar2;
        this.h++;
        if (zN) {
            this.i = bVar2;
        }
    }

    public synchronized void i() throws IOException {
        M(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT, 0, 0, 0);
        this.h = 0;
        b bVar = b.f8231c;
        this.i = bVar;
        this.j = bVar;
        if (this.g > 4096) {
            F(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT);
        }
        this.g = RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT;
    }

    public synchronized void k(d dVar) throws IOException {
        int iK = this.i.f8232a;
        for (int i = 0; i < this.h; i++) {
            b bVarS = s(iK);
            dVar.a(new C0239c(this, bVarS, null), bVarS.f8233b);
            iK = K(bVarS.f8232a + 4 + bVarS.f8233b);
        }
    }

    public synchronized boolean n() {
        return this.h == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(c.class.getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.g);
        sb.append(", size=");
        sb.append(this.h);
        sb.append(", first=");
        sb.append(this.i);
        sb.append(", last=");
        sb.append(this.j);
        sb.append(", element lengths=[");
        try {
            k(new a(this, sb));
        } catch (IOException e2) {
            l.log(Level.WARNING, "read error", (Throwable) e2);
        }
        sb.append("]]");
        return sb.toString();
    }

    public synchronized void y() throws IOException {
        if (n()) {
            throw new NoSuchElementException();
        }
        if (this.h == 1) {
            i();
        } else {
            b bVar = this.i;
            int iK = K(bVar.f8232a + 4 + bVar.f8233b);
            D(iK, this.k, 0, 4);
            int iV = v(this.k, 0);
            M(this.g, this.h - 1, iK, this.j.f8232a);
            this.h--;
            this.i = new b(iK, iV);
        }
    }
}
