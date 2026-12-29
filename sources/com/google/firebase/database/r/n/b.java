package com.google.firebase.database.r.n;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: StringListReader.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends Reader {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<String> f8723f;
    private boolean g = false;
    private int h;
    private int j = this.h;
    private int i;
    private int k = this.i;
    private boolean l = false;

    public b() {
        this.f8723f = null;
        this.f8723f = new ArrayList();
    }

    private long b(long j) {
        long j2 = 0;
        while (this.i < this.f8723f.size() && j2 < j) {
            long j3 = j - j2;
            long jG = g();
            if (j3 < jG) {
                this.h = (int) (((long) this.h) + j3);
                j2 += j3;
            } else {
                j2 += jG;
                this.h = 0;
                this.i++;
            }
        }
        return j2;
    }

    private void d() throws IOException {
        if (this.g) {
            throw new IOException("Stream already closed");
        }
        if (!this.l) {
            throw new IOException("Reader needs to be frozen before read operations can be called");
        }
    }

    private String f() {
        if (this.i < this.f8723f.size()) {
            return this.f8723f.get(this.i);
        }
        return null;
    }

    private int g() {
        String strF = f();
        if (strF == null) {
            return 0;
        }
        return strF.length() - this.h;
    }

    public void a(String str) {
        if (this.l) {
            throw new IllegalStateException("Trying to add string after reading");
        }
        if (str.length() > 0) {
            this.f8723f.add(str);
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        d();
        this.g = true;
    }

    public void h() {
        if (this.l) {
            throw new IllegalStateException("Trying to freeze frozen StringListReader");
        }
        this.l = true;
    }

    @Override // java.io.Reader
    public void mark(int i) throws IOException {
        d();
        this.j = this.h;
        this.k = this.i;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        d();
        int iRemaining = charBuffer.remaining();
        String strF = f();
        int i = 0;
        while (iRemaining > 0 && strF != null) {
            int iMin = Math.min(strF.length() - this.h, iRemaining);
            String str = this.f8723f.get(this.i);
            int i2 = this.h;
            charBuffer.put(str, i2, i2 + iMin);
            iRemaining -= iMin;
            i += iMin;
            b(iMin);
            strF = f();
        }
        if (i > 0 || strF != null) {
            return i;
        }
        return -1;
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        d();
        return true;
    }

    @Override // java.io.Reader
    public void reset() throws IOException {
        this.h = this.j;
        this.i = this.k;
    }

    @Override // java.io.Reader
    public long skip(long j) throws IOException {
        d();
        return b(j);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = this.f8723f.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        d();
        String strF = f();
        if (strF == null) {
            return -1;
        }
        char cCharAt = strF.charAt(this.h);
        b(1L);
        return cCharAt;
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        d();
        String strF = f();
        int i3 = 0;
        while (strF != null && i3 < i2) {
            int iMin = Math.min(g(), i2 - i3);
            int i4 = this.h;
            strF.getChars(i4, i4 + iMin, cArr, i + i3);
            i3 += iMin;
            b(iMin);
            strF = f();
        }
        if (i3 > 0 || strF != null) {
            return i3;
        }
        return -1;
    }
}
