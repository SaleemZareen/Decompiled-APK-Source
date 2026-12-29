package b.d.b.a.c;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: JsonFactory.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private ByteArrayOutputStream e(Object obj, boolean z) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        d dVarA = a(byteArrayOutputStream, b.d.b.a.d.g.f2757a);
        if (z) {
            dVarA.a();
        }
        dVarA.c(obj);
        dVarA.b();
        return byteArrayOutputStream;
    }

    private String h(Object obj, boolean z) throws IOException {
        return e(obj, z).toString("UTF-8");
    }

    public abstract d a(OutputStream outputStream, Charset charset) throws IOException;

    public abstract f b(InputStream inputStream) throws IOException;

    public abstract f c(InputStream inputStream, Charset charset) throws IOException;

    public abstract f d(String str) throws IOException;

    public final String f(Object obj) throws IOException {
        return h(obj, true);
    }

    public final String g(Object obj) throws IOException {
        return h(obj, false);
    }
}
