package com.google.api.client.http.f0;

import b.d.b.a.d.x;
import com.google.api.client.http.y;
import com.google.api.client.http.z;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: NetHttpRequest.java */
/* JADX INFO: loaded from: classes.dex */
final class c extends y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HttpURLConnection f7750e;

    c(HttpURLConnection httpURLConnection) {
        this.f7750e = httpURLConnection;
        httpURLConnection.setInstanceFollowRedirects(false);
    }

    @Override // com.google.api.client.http.y
    public void a(String str, String str2) {
        this.f7750e.addRequestProperty(str, str2);
    }

    @Override // com.google.api.client.http.y
    public z b() throws IOException {
        HttpURLConnection httpURLConnection = this.f7750e;
        if (f() != null) {
            String strE = e();
            if (strE != null) {
                a("Content-Type", strE);
            }
            String strC = c();
            if (strC != null) {
                a("Content-Encoding", strC);
            }
            long jD = d();
            if (jD >= 0) {
                httpURLConnection.setRequestProperty("Content-Length", Long.toString(jD));
            }
            String requestMethod = httpURLConnection.getRequestMethod();
            if ("POST".equals(requestMethod) || "PUT".equals(requestMethod)) {
                httpURLConnection.setDoOutput(true);
                if (jD < 0 || jD > 2147483647L) {
                    httpURLConnection.setChunkedStreamingMode(0);
                } else {
                    httpURLConnection.setFixedLengthStreamingMode((int) jD);
                }
                OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    f().a(outputStream);
                    try {
                        outputStream.close();
                    } catch (IOException e2) {
                        throw e2;
                    }
                } catch (Throwable th) {
                    try {
                        outputStream.close();
                    } catch (IOException unused) {
                    }
                    throw th;
                }
            } else {
                x.c(jD == 0, "%s with non-zero content length is not supported", requestMethod);
            }
        }
        try {
            httpURLConnection.connect();
            return new d(httpURLConnection);
        } catch (Throwable th2) {
            httpURLConnection.disconnect();
            throw th2;
        }
    }

    @Override // com.google.api.client.http.y
    public void k(int i, int i2) {
        this.f7750e.setReadTimeout(i2);
        this.f7750e.setConnectTimeout(i);
    }
}
