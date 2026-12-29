package org.apache.http.c0;

import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.d0.h.i;

/* JADX INFO: compiled from: BasicHttpEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends a {
    private InputStream i;
    private long j = -1;

    @Override // org.apache.http.j
    public void a(OutputStream outputStream) throws IOException {
        org.apache.http.j0.a.i(outputStream, "Output stream");
        InputStream inputStreamM = m();
        try {
            byte[] bArr = new byte[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT];
            while (true) {
                int i = inputStreamM.read(bArr);
                if (i == -1) {
                    inputStreamM.close();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            inputStreamM.close();
            throw th;
        }
    }

    @Override // org.apache.http.j
    public long c() {
        return this.j;
    }

    @Override // org.apache.http.j
    public boolean i() {
        InputStream inputStream = this.i;
        return (inputStream == null || inputStream == i.f12590f) ? false : true;
    }

    @Override // org.apache.http.j
    public boolean l() {
        return false;
    }

    @Override // org.apache.http.j
    public InputStream m() throws IllegalStateException {
        org.apache.http.j0.b.a(this.i != null, "Content has not been provided");
        return this.i;
    }

    public void s(InputStream inputStream) {
        this.i = inputStream;
    }

    public void t(long j) {
        this.j = j;
    }
}
