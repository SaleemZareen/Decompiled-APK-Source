package com.google.api.client.http;

import b.d.b.a.d.e0;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: UrlEncodedContent.java */
/* JADX INFO: loaded from: classes.dex */
public class c0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f7737c;

    public c0(Object obj) {
        super(d0.f7741a);
        j(obj);
    }

    private static boolean i(boolean z, Writer writer, String str, Object obj) throws IOException {
        if (obj != null && !b.d.b.a.d.i.c(obj)) {
            if (z) {
                z = false;
            } else {
                writer.write("&");
            }
            writer.write(str);
            String strB = b.d.b.a.d.g0.a.b(obj instanceof Enum ? b.d.b.a.d.l.j((Enum) obj).e() : obj.toString());
            if (strB.length() != 0) {
                writer.write("=");
                writer.write(strB);
            }
        }
        return z;
    }

    @Override // b.d.b.a.d.a0
    public void a(OutputStream outputStream) throws IOException {
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, g()));
        boolean zI = true;
        for (Map.Entry<String, Object> entry : b.d.b.a.d.i.f(this.f7737c).entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                String strB = b.d.b.a.d.g0.a.b(entry.getKey());
                Class<?> cls = value.getClass();
                if ((value instanceof Iterable) || cls.isArray()) {
                    Iterator it = e0.l(value).iterator();
                    while (it.hasNext()) {
                        zI = i(zI, bufferedWriter, strB, it.next());
                    }
                } else {
                    zI = i(zI, bufferedWriter, strB, value);
                }
            }
        }
        bufferedWriter.flush();
    }

    public c0 j(Object obj) {
        b.d.b.a.d.x.d(obj);
        this.f7737c = obj;
        return this;
    }
}
