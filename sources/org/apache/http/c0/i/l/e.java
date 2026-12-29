package org.apache.http.c0.i.l;

import androidx.recyclerview.widget.RecyclerView;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import org.apache.http.c0.f;

/* JADX INFO: compiled from: StringBody.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f12473b;

    public e(String str, f fVar) {
        super(fVar);
        org.apache.http.j0.a.i(str, "Text");
        Charset charsetF = fVar.f();
        String strName = (charsetF == null ? org.apache.http.b.f12437b : charsetF).name();
        try {
            this.f12473b = str.getBytes(strName);
        } catch (UnsupportedEncodingException unused) {
            throw new UnsupportedCharsetException(strName);
        }
    }

    @Override // org.apache.http.c0.i.l.b
    public void a(OutputStream outputStream) throws IOException {
        org.apache.http.j0.a.i(outputStream, "Output stream");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.f12473b);
        byte[] bArr = new byte[RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT];
        while (true) {
            int i = byteArrayInputStream.read(bArr);
            if (i == -1) {
                outputStream.flush();
                return;
            }
            outputStream.write(bArr, 0, i);
        }
    }

    @Override // org.apache.http.c0.i.l.c
    public String b() {
        return "8bit";
    }

    @Override // org.apache.http.c0.i.l.c
    public long c() {
        return this.f12473b.length;
    }

    @Override // org.apache.http.c0.i.l.b
    public String f() {
        return null;
    }
}
