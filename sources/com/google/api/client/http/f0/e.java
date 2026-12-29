package com.google.api.client.http.f0;

import b.d.b.a.d.x;
import com.google.api.client.http.v;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.util.Arrays;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: NetHttpTransport.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String[] f7757f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f7758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SSLSocketFactory f7759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HostnameVerifier f7760e;

    static {
        String[] strArr = {"DELETE", "GET", "HEAD", "OPTIONS", "POST", "PUT", "TRACE"};
        f7757f = strArr;
        Arrays.sort(strArr);
    }

    public e() {
        this(null, null, null);
    }

    private static Proxy g() {
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(System.getProperty("https.proxyHost"), Integer.parseInt(System.getProperty("https.proxyPort"))));
    }

    private a h(a aVar) {
        if (aVar == null) {
            return System.getProperty("com.google.api.client.should_use_proxy") != null ? new b(g()) : new b();
        }
        return aVar;
    }

    @Override // com.google.api.client.http.v
    public boolean e(String str) {
        return Arrays.binarySearch(f7757f, str) >= 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.api.client.http.v
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public c b(String str, String str2) throws IOException {
        x.c(e(str), "HTTP method %s not supported", str);
        HttpURLConnection httpURLConnectionA = this.f7758c.a(new URL(str2));
        httpURLConnectionA.setRequestMethod(str);
        if (httpURLConnectionA instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnectionA;
            HostnameVerifier hostnameVerifier = this.f7760e;
            if (hostnameVerifier != null) {
                httpsURLConnection.setHostnameVerifier(hostnameVerifier);
            }
            SSLSocketFactory sSLSocketFactory = this.f7759d;
            if (sSLSocketFactory != null) {
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
            }
        }
        return new c(httpURLConnectionA);
    }

    e(a aVar, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier) {
        this.f7758c = h(aVar);
        this.f7759d = sSLSocketFactory;
        this.f7760e = hostnameVerifier;
    }
}
