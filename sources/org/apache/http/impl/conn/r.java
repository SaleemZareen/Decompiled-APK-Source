package org.apache.http.impl.conn;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Wire.java */
/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12745b;

    public r(org.apache.commons.logging.a aVar, String str) {
        this.f12744a = aVar;
        this.f12745b = str;
    }

    private void h(String str, InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i = inputStream.read();
            if (i == -1) {
                break;
            }
            if (i == 13) {
                sb.append("[\\r]");
            } else if (i == 10) {
                sb.append("[\\n]\"");
                sb.insert(0, "\"");
                sb.insert(0, str);
                this.f12744a.a(this.f12745b + " " + sb.toString());
                sb.setLength(0);
            } else if (i < 32 || i > 127) {
                sb.append("[0x");
                sb.append(Integer.toHexString(i));
                sb.append("]");
            } else {
                sb.append((char) i);
            }
        }
        if (sb.length() > 0) {
            sb.append('\"');
            sb.insert(0, '\"');
            sb.insert(0, str);
            this.f12744a.a(this.f12745b + " " + sb.toString());
        }
    }

    public boolean a() {
        return this.f12744a.d();
    }

    public void b(int i) throws IOException {
        c(new byte[]{(byte) i});
    }

    public void c(byte[] bArr) throws IOException {
        org.apache.http.j0.a.i(bArr, "Input");
        h("<< ", new ByteArrayInputStream(bArr));
    }

    public void d(byte[] bArr, int i, int i2) throws IOException {
        org.apache.http.j0.a.i(bArr, "Input");
        h("<< ", new ByteArrayInputStream(bArr, i, i2));
    }

    public void e(int i) throws IOException {
        f(new byte[]{(byte) i});
    }

    public void f(byte[] bArr) throws IOException {
        org.apache.http.j0.a.i(bArr, "Output");
        h(">> ", new ByteArrayInputStream(bArr));
    }

    public void g(byte[] bArr, int i, int i2) throws IOException {
        org.apache.http.j0.a.i(bArr, "Output");
        h(">> ", new ByteArrayInputStream(bArr, i, i2));
    }

    public r(org.apache.commons.logging.a aVar) {
        this(aVar, BuildConfig.FLAVOR);
    }
}
