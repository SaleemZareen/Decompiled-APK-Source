package b.d.b.a.c.j;

import b.d.b.a.c.d;
import b.d.b.a.c.f;
import b.d.b.a.d.g;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: GsonFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b.d.b.a.c.c {
    @Override // b.d.b.a.c.c
    public d a(OutputStream outputStream, Charset charset) {
        return i(new OutputStreamWriter(outputStream, charset));
    }

    @Override // b.d.b.a.c.c
    public f b(InputStream inputStream) {
        return j(new InputStreamReader(inputStream, g.f2757a));
    }

    @Override // b.d.b.a.c.c
    public f c(InputStream inputStream, Charset charset) {
        return charset == null ? b(inputStream) : j(new InputStreamReader(inputStream, charset));
    }

    @Override // b.d.b.a.c.c
    public f d(String str) {
        return j(new StringReader(str));
    }

    public d i(Writer writer) {
        return new b(this, new com.google.gson.stream.c(writer));
    }

    public f j(Reader reader) {
        return new c(this, new com.google.gson.stream.a(reader));
    }
}
