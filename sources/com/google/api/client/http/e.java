package com.google.api.client.http;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: EmptyContent.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements i {
    @Override // b.d.b.a.d.a0
    public void a(OutputStream outputStream) throws IOException {
        outputStream.flush();
    }

    @Override // com.google.api.client.http.i
    public String c() {
        return null;
    }

    @Override // com.google.api.client.http.i
    public long d() throws IOException {
        return 0L;
    }

    @Override // com.google.api.client.http.i
    public boolean e() {
        return true;
    }
}
