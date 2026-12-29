package org.apache.http.c0;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: ByteArrayEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends a implements Cloneable {
    private final byte[] i;
    private final int j;
    private final int k;

    public d(byte[] bArr, f fVar) {
        org.apache.http.j0.a.i(bArr, "Source byte array");
        this.i = bArr;
        this.j = 0;
        this.k = bArr.length;
        if (fVar != null) {
            q(fVar.toString());
        }
    }

    @Override // org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        org.apache.http.j0.a.i(outputStream, "Output stream");
        outputStream.write(this.i, this.j, this.k);
        outputStream.flush();
    }

    @Override // org.apache.http.j
    public long c() {
        return this.k;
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
    public InputStream m() {
        return new ByteArrayInputStream(this.i, this.j, this.k);
    }

    public d(byte[] bArr) {
        this(bArr, null);
    }
}
