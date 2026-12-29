package com.google.firebase.perf.network;

import android.os.Build;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: InstrURLConnectionBase.java */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.firebase.perf.g.a f9475f = com.google.firebase.perf.g.a.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f9476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.perf.f.a f9477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f9478c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f9479d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Timer f9480e;

    public e(HttpURLConnection httpURLConnection, Timer timer, com.google.firebase.perf.f.a aVar) {
        this.f9476a = httpURLConnection;
        this.f9477b = aVar;
        this.f9480e = timer;
        aVar.t(httpURLConnection.getURL().toString());
    }

    private void a0() {
        if (this.f9478c == -1) {
            this.f9480e.e();
            long jD = this.f9480e.d();
            this.f9478c = jD;
            this.f9477b.n(jD);
        }
        String strF = F();
        if (strF != null) {
            this.f9477b.j(strF);
        } else if (o()) {
            this.f9477b.j("POST");
        } else {
            this.f9477b.j("GET");
        }
    }

    public boolean A() {
        return this.f9476a.getInstanceFollowRedirects();
    }

    public long B() {
        a0();
        return this.f9476a.getLastModified();
    }

    public OutputStream C() throws IOException {
        try {
            return new b(this.f9476a.getOutputStream(), this.f9477b, this.f9480e);
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }

    public Permission D() throws IOException {
        try {
            return this.f9476a.getPermission();
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }

    public int E() {
        return this.f9476a.getReadTimeout();
    }

    public String F() {
        return this.f9476a.getRequestMethod();
    }

    public Map<String, List<String>> G() {
        return this.f9476a.getRequestProperties();
    }

    public String H(String str) {
        return this.f9476a.getRequestProperty(str);
    }

    public int I() throws IOException {
        a0();
        if (this.f9479d == -1) {
            long jB = this.f9480e.b();
            this.f9479d = jB;
            this.f9477b.s(jB);
        }
        try {
            int responseCode = this.f9476a.getResponseCode();
            this.f9477b.k(responseCode);
            return responseCode;
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }

    public String J() throws IOException {
        a0();
        if (this.f9479d == -1) {
            long jB = this.f9480e.b();
            this.f9479d = jB;
            this.f9477b.s(jB);
        }
        try {
            String responseMessage = this.f9476a.getResponseMessage();
            this.f9477b.k(this.f9476a.getResponseCode());
            return responseMessage;
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }

    public URL K() {
        return this.f9476a.getURL();
    }

    public boolean L() {
        return this.f9476a.getUseCaches();
    }

    public void M(boolean z) {
        this.f9476a.setAllowUserInteraction(z);
    }

    public void N(int i) {
        this.f9476a.setChunkedStreamingMode(i);
    }

    public void O(int i) {
        this.f9476a.setConnectTimeout(i);
    }

    public void P(boolean z) {
        this.f9476a.setDefaultUseCaches(z);
    }

    public void Q(boolean z) {
        this.f9476a.setDoInput(z);
    }

    public void R(boolean z) {
        this.f9476a.setDoOutput(z);
    }

    public void S(int i) {
        this.f9476a.setFixedLengthStreamingMode(i);
    }

    public void T(long j) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f9476a.setFixedLengthStreamingMode(j);
        }
    }

    public void U(long j) {
        this.f9476a.setIfModifiedSince(j);
    }

    public void V(boolean z) {
        this.f9476a.setInstanceFollowRedirects(z);
    }

    public void W(int i) {
        this.f9476a.setReadTimeout(i);
    }

    public void X(String str) throws ProtocolException {
        this.f9476a.setRequestMethod(str);
    }

    public void Y(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.f9477b.u(str2);
        }
        this.f9476a.setRequestProperty(str, str2);
    }

    public void Z(boolean z) {
        this.f9476a.setUseCaches(z);
    }

    public void a(String str, String str2) {
        this.f9476a.addRequestProperty(str, str2);
    }

    public void b() throws IOException {
        if (this.f9478c == -1) {
            this.f9480e.e();
            long jD = this.f9480e.d();
            this.f9478c = jD;
            this.f9477b.n(jD);
        }
        try {
            this.f9476a.connect();
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }

    public boolean b0() {
        return this.f9476a.usingProxy();
    }

    public void c() {
        this.f9477b.r(this.f9480e.b());
        this.f9477b.b();
        this.f9476a.disconnect();
    }

    public boolean d() {
        return this.f9476a.getAllowUserInteraction();
    }

    public int e() {
        return this.f9476a.getConnectTimeout();
    }

    public boolean equals(Object obj) {
        return this.f9476a.equals(obj);
    }

    public Object f() throws IOException {
        a0();
        this.f9477b.k(this.f9476a.getResponseCode());
        try {
            Object content = this.f9476a.getContent();
            if (content instanceof InputStream) {
                this.f9477b.o(this.f9476a.getContentType());
                return new a((InputStream) content, this.f9477b, this.f9480e);
            }
            this.f9477b.o(this.f9476a.getContentType());
            this.f9477b.p(this.f9476a.getContentLength());
            this.f9477b.r(this.f9480e.b());
            this.f9477b.b();
            return content;
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }

    public Object g(Class[] clsArr) throws IOException {
        a0();
        this.f9477b.k(this.f9476a.getResponseCode());
        try {
            Object content = this.f9476a.getContent(clsArr);
            if (content instanceof InputStream) {
                this.f9477b.o(this.f9476a.getContentType());
                return new a((InputStream) content, this.f9477b, this.f9480e);
            }
            this.f9477b.o(this.f9476a.getContentType());
            this.f9477b.p(this.f9476a.getContentLength());
            this.f9477b.r(this.f9480e.b());
            this.f9477b.b();
            return content;
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }

    public String h() {
        a0();
        return this.f9476a.getContentEncoding();
    }

    public int hashCode() {
        return this.f9476a.hashCode();
    }

    public int i() {
        a0();
        return this.f9476a.getContentLength();
    }

    public long j() {
        a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f9476a.getContentLengthLong();
        }
        return 0L;
    }

    public String k() {
        a0();
        return this.f9476a.getContentType();
    }

    public long l() {
        a0();
        return this.f9476a.getDate();
    }

    public boolean m() {
        return this.f9476a.getDefaultUseCaches();
    }

    public boolean n() {
        return this.f9476a.getDoInput();
    }

    public boolean o() {
        return this.f9476a.getDoOutput();
    }

    public InputStream p() {
        a0();
        try {
            this.f9477b.k(this.f9476a.getResponseCode());
        } catch (IOException unused) {
            f9475f.a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.f9476a.getErrorStream();
        return errorStream != null ? new a(errorStream, this.f9477b, this.f9480e) : errorStream;
    }

    public long q() {
        a0();
        return this.f9476a.getExpiration();
    }

    public String r(int i) {
        a0();
        return this.f9476a.getHeaderField(i);
    }

    public String s(String str) {
        a0();
        return this.f9476a.getHeaderField(str);
    }

    public long t(String str, long j) {
        a0();
        return this.f9476a.getHeaderFieldDate(str, j);
    }

    public String toString() {
        return this.f9476a.toString();
    }

    public int u(String str, int i) {
        a0();
        return this.f9476a.getHeaderFieldInt(str, i);
    }

    public String v(int i) {
        a0();
        return this.f9476a.getHeaderFieldKey(i);
    }

    public long w(String str, long j) {
        a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f9476a.getHeaderFieldLong(str, j);
        }
        return 0L;
    }

    public Map<String, List<String>> x() {
        a0();
        return this.f9476a.getHeaderFields();
    }

    public long y() {
        return this.f9476a.getIfModifiedSince();
    }

    public InputStream z() throws IOException {
        a0();
        this.f9477b.k(this.f9476a.getResponseCode());
        this.f9477b.o(this.f9476a.getContentType());
        try {
            return new a(this.f9476a.getInputStream(), this.f9477b, this.f9480e);
        } catch (IOException e2) {
            this.f9477b.r(this.f9480e.b());
            h.d(this.f9477b);
            throw e2;
        }
    }
}
