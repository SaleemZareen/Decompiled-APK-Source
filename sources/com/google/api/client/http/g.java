package com.google.api.client.http;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: GZipEncoding.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements j {

    /* JADX INFO: compiled from: GZipEncoding.java */
    class a extends BufferedOutputStream {
        a(g gVar, OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            try {
                flush();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.google.api.client.http.j
    public void a(b.d.b.a.d.a0 a0Var, OutputStream outputStream) throws IOException {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(new a(this, outputStream));
        a0Var.a(gZIPOutputStream);
        gZIPOutputStream.close();
    }

    @Override // com.google.api.client.http.j
    public String getName() {
        return "gzip";
    }
}
