package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: InstrHttpsURLConnection.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends HttpsURLConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpsURLConnection f9474b;

    d(HttpsURLConnection httpsURLConnection, Timer timer, com.google.firebase.perf.f.a aVar) {
        super(httpsURLConnection.getURL());
        this.f9474b = httpsURLConnection;
        this.f9473a = new e(httpsURLConnection, timer, aVar);
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f9473a.a(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.f9473a.b();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f9473a.c();
    }

    public boolean equals(Object obj) {
        return this.f9473a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f9473a.d();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public String getCipherSuite() {
        return this.f9474b.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f9473a.e();
    }

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        return this.f9473a.f();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f9473a.h();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f9473a.i();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f9473a.j();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f9473a.k();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f9473a.l();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f9473a.m();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f9473a.n();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f9473a.o();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f9473a.p();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f9473a.q();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        return this.f9473a.r(i);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j) {
        return this.f9473a.t(str, j);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i) {
        return this.f9473a.u(str, i);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        return this.f9473a.v(i);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j) {
        return this.f9473a.w(str, j);
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return this.f9473a.x();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public HostnameVerifier getHostnameVerifier() {
        return this.f9474b.getHostnameVerifier();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f9473a.y();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        return this.f9473a.z();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f9473a.A();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f9473a.B();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getLocalCertificates() {
        return this.f9474b.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getLocalPrincipal() {
        return this.f9474b.getLocalPrincipal();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        return this.f9473a.C();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        return this.f9474b.getPeerPrincipal();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.f9473a.D();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f9473a.E();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f9473a.F();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f9473a.G();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f9473a.H(str);
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return this.f9473a.I();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return this.f9473a.J();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public SSLSocketFactory getSSLSocketFactory() {
        return this.f9474b.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getServerCertificates() throws SSLPeerUnverifiedException {
        return this.f9474b.getServerCertificates();
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f9473a.K();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f9473a.L();
    }

    public int hashCode() {
        return this.f9473a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z) {
        this.f9473a.M(z);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i) {
        this.f9473a.N(i);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f9473a.O(i);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z) {
        this.f9473a.P(z);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z) {
        this.f9473a.Q(z);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z) {
        this.f9473a.R(z);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        this.f9473a.S(i);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.f9474b.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        this.f9473a.U(j);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.f9473a.V(z);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f9473a.W(i);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f9473a.X(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f9473a.Y(str, str2);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.f9474b.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z) {
        this.f9473a.Z(z);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f9473a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f9473a.b0();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        return this.f9473a.g(clsArr);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f9473a.s(str);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j) {
        this.f9473a.T(j);
    }
}
