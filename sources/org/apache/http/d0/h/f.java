package org.apache.http.d0.h;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.OutputStream;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ChunkedOutputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends OutputStream {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final org.apache.http.e0.g f12587f;
    private final byte[] g;
    private int h;
    private boolean i;
    private boolean j;

    @Deprecated
    public f(org.apache.http.e0.g gVar) throws IOException {
        this(RecyclerView.l.FLAG_MOVED, gVar);
    }

    public void a() throws IOException {
        if (this.i) {
            return;
        }
        b();
        f();
        this.i = true;
    }

    protected void b() throws IOException {
        int i = this.h;
        if (i > 0) {
            this.f12587f.b(Integer.toHexString(i));
            this.f12587f.e(this.g, 0, this.h);
            this.f12587f.b(BuildConfig.FLAVOR);
            this.h = 0;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.j) {
            return;
        }
        this.j = true;
        a();
        this.f12587f.flush();
    }

    protected void d(byte[] bArr, int i, int i2) throws IOException {
        this.f12587f.b(Integer.toHexString(this.h + i2));
        this.f12587f.e(this.g, 0, this.h);
        this.f12587f.e(bArr, i, i2);
        this.f12587f.b(BuildConfig.FLAVOR);
        this.h = 0;
    }

    protected void f() throws IOException {
        this.f12587f.b("0");
        this.f12587f.b(BuildConfig.FLAVOR);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        b();
        this.f12587f.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        if (this.j) {
            throw new IOException("Attempted write to closed stream.");
        }
        byte[] bArr = this.g;
        int i2 = this.h;
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        this.h = i3;
        if (i3 == bArr.length) {
            b();
        }
    }

    public f(int i, org.apache.http.e0.g gVar) {
        this.h = 0;
        this.i = false;
        this.j = false;
        this.g = new byte[i];
        this.f12587f = gVar;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (!this.j) {
            byte[] bArr2 = this.g;
            int length = bArr2.length;
            int i3 = this.h;
            if (i2 >= length - i3) {
                d(bArr, i, i2);
                return;
            } else {
                System.arraycopy(bArr, i, bArr2, i3, i2);
                this.h += i2;
                return;
            }
        }
        throw new IOException("Attempted write to closed stream.");
    }
}
