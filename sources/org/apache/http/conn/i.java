package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: EofSensorInputStream.java */
/* JADX INFO: loaded from: classes2.dex */
public class i extends InputStream implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected InputStream f12512f;
    private boolean g;
    private final j h;

    public i(InputStream inputStream, j jVar) {
        org.apache.http.j0.a.i(inputStream, "Wrapped stream");
        this.f12512f = inputStream;
        this.g = false;
        this.h = jVar;
    }

    protected void a() throws IOException {
        InputStream inputStream = this.f12512f;
        if (inputStream != null) {
            try {
                j jVar = this.h;
                if (jVar != null ? jVar.j(inputStream) : true) {
                    inputStream.close();
                }
            } finally {
                this.f12512f = null;
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (!g()) {
            return 0;
        }
        try {
            return this.f12512f.available();
        } catch (IOException e2) {
            a();
            throw e2;
        }
    }

    protected void b() throws IOException {
        InputStream inputStream = this.f12512f;
        if (inputStream != null) {
            try {
                j jVar = this.h;
                if (jVar != null ? jVar.b(inputStream) : true) {
                    inputStream.close();
                }
            } finally {
                this.f12512f = null;
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.g = true;
        b();
    }

    protected void d(int i) throws IOException {
        InputStream inputStream = this.f12512f;
        if (inputStream == null || i >= 0) {
            return;
        }
        try {
            j jVar = this.h;
            if (jVar != null ? jVar.e(inputStream) : true) {
                inputStream.close();
            }
        } finally {
            this.f12512f = null;
        }
    }

    @Override // org.apache.http.conn.g
    public void f() throws IOException {
        this.g = true;
        a();
    }

    protected boolean g() throws IOException {
        if (this.g) {
            throw new IOException("Attempted read on closed stream.");
        }
        return this.f12512f != null;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!g()) {
            return -1;
        }
        try {
            int i = this.f12512f.read();
            d(i);
            return i;
        } catch (IOException e2) {
            a();
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!g()) {
            return -1;
        }
        try {
            int i3 = this.f12512f.read(bArr, i, i2);
            d(i3);
            return i3;
        } catch (IOException e2) {
            a();
            throw e2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
