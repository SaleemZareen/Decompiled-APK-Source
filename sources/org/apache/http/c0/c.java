package org.apache.http.c0;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.j;

/* JADX INFO: compiled from: BufferedHttpEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends g {
    private final byte[] g;

    public c(j jVar) throws IOException {
        super(jVar);
        if (jVar.l() && jVar.c() >= 0) {
            this.g = null;
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        jVar.a(byteArrayOutputStream);
        byteArrayOutputStream.flush();
        this.g = byteArrayOutputStream.toByteArray();
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        org.apache.http.j0.a.i(outputStream, "Output stream");
        byte[] bArr = this.g;
        if (bArr != null) {
            outputStream.write(bArr);
        } else {
            super.a(outputStream);
        }
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public long c() {
        byte[] bArr = this.g;
        return bArr != null ? bArr.length : super.c();
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public boolean g() {
        return this.g == null && super.g();
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public boolean i() {
        return this.g == null && super.i();
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public boolean l() {
        return true;
    }

    @Override // org.apache.http.c0.g, org.apache.http.j
    public InputStream m() throws IOException {
        return this.g != null ? new ByteArrayInputStream(this.g) : super.m();
    }
}
