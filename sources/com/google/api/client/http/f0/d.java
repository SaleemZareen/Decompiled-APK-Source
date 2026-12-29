package com.google.api.client.http.f0;

import com.google.api.client.http.z;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NetHttpResponse.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f7751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<String> f7754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<String> f7755e;

    d(HttpURLConnection httpURLConnection) throws IOException {
        ArrayList<String> arrayList = new ArrayList<>();
        this.f7754d = arrayList;
        ArrayList<String> arrayList2 = new ArrayList<>();
        this.f7755e = arrayList2;
        this.f7751a = httpURLConnection;
        int responseCode = httpURLConnection.getResponseCode();
        this.f7752b = responseCode == -1 ? 0 : responseCode;
        this.f7753c = httpURLConnection.getResponseMessage();
        for (Map.Entry<String, List<String>> entry : httpURLConnection.getHeaderFields().entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                for (String str : entry.getValue()) {
                    if (str != null) {
                        arrayList.add(key);
                        arrayList2.add(str);
                    }
                }
            }
        }
    }

    @Override // com.google.api.client.http.z
    public void a() {
        this.f7751a.disconnect();
    }

    @Override // com.google.api.client.http.z
    public InputStream b() throws IOException {
        InputStream errorStream;
        try {
            errorStream = this.f7751a.getInputStream();
        } catch (IOException unused) {
            errorStream = this.f7751a.getErrorStream();
        }
        if (errorStream == null) {
            return null;
        }
        return new a(errorStream);
    }

    @Override // com.google.api.client.http.z
    public String c() {
        return this.f7751a.getContentEncoding();
    }

    @Override // com.google.api.client.http.z
    public String d() {
        return this.f7751a.getHeaderField("Content-Type");
    }

    @Override // com.google.api.client.http.z
    public int e() {
        return this.f7754d.size();
    }

    @Override // com.google.api.client.http.z
    public String f(int i) {
        return this.f7754d.get(i);
    }

    @Override // com.google.api.client.http.z
    public String g(int i) {
        return this.f7755e.get(i);
    }

    @Override // com.google.api.client.http.z
    public String h() {
        return this.f7753c;
    }

    @Override // com.google.api.client.http.z
    public int i() {
        return this.f7752b;
    }

    @Override // com.google.api.client.http.z
    public String j() {
        String headerField = this.f7751a.getHeaderField(0);
        if (headerField == null || !headerField.startsWith("HTTP/1.")) {
            return null;
        }
        return headerField;
    }

    public long k() {
        String headerField = this.f7751a.getHeaderField("Content-Length");
        if (headerField == null) {
            return -1L;
        }
        return Long.parseLong(headerField);
    }

    /* JADX INFO: compiled from: NetHttpResponse.java */
    private final class a extends FilterInputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f7756f;

        public a(InputStream inputStream) {
            super(inputStream);
            this.f7756f = 0L;
        }

        private void a() throws IOException {
            long jK = d.this.k();
            if (jK == -1) {
                return;
            }
            long j = this.f7756f;
            if (j == 0 || j >= jK) {
                return;
            }
            throw new IOException("Connection closed prematurely: bytesRead = " + this.f7756f + ", Content-Length = " + jK);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
            if (i3 == -1) {
                a();
            } else {
                this.f7756f += (long) i3;
            }
            return i3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(j);
            this.f7756f += jSkip;
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = ((FilterInputStream) this).in.read();
            if (i == -1) {
                a();
            } else {
                this.f7756f++;
            }
            return i;
        }
    }
}
