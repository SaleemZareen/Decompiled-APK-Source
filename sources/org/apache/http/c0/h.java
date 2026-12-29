package org.apache.http.c0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: compiled from: StringEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends a implements Cloneable {
    protected final byte[] i;

    public h(String str, f fVar) throws UnsupportedCharsetException {
        org.apache.http.j0.a.i(str, "Source string");
        Charset charsetF = fVar != null ? fVar.f() : null;
        this.i = str.getBytes(charsetF == null ? org.apache.http.i0.d.f12627a : charsetF);
        if (fVar != null) {
            q(fVar.toString());
        }
    }

    @Override // org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        org.apache.http.j0.a.i(outputStream, "Output stream");
        outputStream.write(this.i);
        outputStream.flush();
    }

    @Override // org.apache.http.j
    public long c() {
        return this.i.length;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.j
    public boolean i() {
        return false;
    }

    @Override // org.apache.http.j
    public boolean l() {
        return true;
    }

    @Override // org.apache.http.j
    public InputStream m() throws IOException {
        return new ByteArrayInputStream(this.i);
    }
}
