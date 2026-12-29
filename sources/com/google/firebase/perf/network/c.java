package com.google.firebase.perf.network;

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

/* JADX INFO: compiled from: InstrHttpURLConnection.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends HttpURLConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f9472a;

    c(HttpURLConnection httpURLConnection, Timer timer, com.google.firebase.perf.f.a aVar) {
        super(httpURLConnection.getURL());
        this.f9472a = new e(httpURLConnection, timer, aVar);
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f9472a.a(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        this.f9472a.b();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f9472a.c();
    }

    public boolean equals(Object obj) {
        return this.f9472a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f9472a.d();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f9472a.e();
    }

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        return this.f9472a.f();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f9472a.h();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f9472a.i();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f9472a.j();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f9472a.k();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f9472a.l();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f9472a.m();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f9472a.n();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f9472a.o();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f9472a.p();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f9472a.q();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i) {
        return this.f9472a.r(i);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j) {
        return this.f9472a.t(str, j);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i) {
        return this.f9472a.u(str, i);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i) {
        return this.f9472a.v(i);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j) {
        return this.f9472a.w(str, j);
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        return this.f9472a.x();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f9472a.y();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        return this.f9472a.z();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f9472a.A();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f9472a.B();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        return this.f9472a.C();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.f9472a.D();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f9472a.E();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f9472a.F();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.f9472a.G();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f9472a.H(str);
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        return this.f9472a.I();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        return this.f9472a.J();
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f9472a.K();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f9472a.L();
    }

    public int hashCode() {
        return this.f9472a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z) {
        this.f9472a.M(z);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i) {
        this.f9472a.N(i);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i) {
        this.f9472a.O(i);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z) {
        this.f9472a.P(z);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z) {
        this.f9472a.Q(z);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z) {
        this.f9472a.R(z);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i) {
        this.f9472a.S(i);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j) {
        this.f9472a.U(j);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z) {
        this.f9472a.V(z);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i) {
        this.f9472a.W(i);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        this.f9472a.X(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f9472a.Y(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z) {
        this.f9472a.Z(z);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f9472a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f9472a.b0();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        return this.f9472a.g(clsArr);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f9472a.s(str);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j) {
        this.f9472a.T(j);
    }
}
