package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfUrlConnection {
    private FirebasePerfUrlConnection() {
    }

    static Object a(com.google.firebase.perf.util.h hVar, k kVar, Timer timer) throws IOException {
        timer.e();
        long jD = timer.d();
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            URLConnection uRLConnectionA = hVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, timer, aVarC).getContent();
            }
            return uRLConnectionA instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionA, timer, aVarC).getContent() : uRLConnectionA.getContent();
        } catch (IOException e2) {
            aVarC.n(jD);
            aVarC.r(timer.b());
            aVarC.t(hVar.toString());
            h.d(aVarC);
            throw e2;
        }
    }

    static Object b(com.google.firebase.perf.util.h hVar, Class[] clsArr, k kVar, Timer timer) throws IOException {
        timer.e();
        long jD = timer.d();
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            URLConnection uRLConnectionA = hVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, timer, aVarC).getContent(clsArr);
            }
            return uRLConnectionA instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionA, timer, aVarC).getContent(clsArr) : uRLConnectionA.getContent(clsArr);
        } catch (IOException e2) {
            aVarC.n(jD);
            aVarC.r(timer.b());
            aVarC.t(hVar.toString());
            h.d(aVarC);
            throw e2;
        }
    }

    static InputStream c(com.google.firebase.perf.util.h hVar, k kVar, Timer timer) throws IOException {
        timer.e();
        long jD = timer.d();
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            URLConnection uRLConnectionA = hVar.a();
            if (uRLConnectionA instanceof HttpsURLConnection) {
                return new d((HttpsURLConnection) uRLConnectionA, timer, aVarC).getInputStream();
            }
            return uRLConnectionA instanceof HttpURLConnection ? new c((HttpURLConnection) uRLConnectionA, timer, aVarC).getInputStream() : uRLConnectionA.getInputStream();
        } catch (IOException e2) {
            aVarC.n(jD);
            aVarC.r(timer.b());
            aVarC.t(hVar.toString());
            h.d(aVarC);
            throw e2;
        }
    }

    @Keep
    public static Object getContent(URL url) throws IOException {
        return a(new com.google.firebase.perf.util.h(url), k.e(), new Timer());
    }

    @Keep
    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new d((HttpsURLConnection) obj, new Timer(), com.google.firebase.perf.f.a.c(k.e()));
        }
        return obj instanceof HttpURLConnection ? new c((HttpURLConnection) obj, new Timer(), com.google.firebase.perf.f.a.c(k.e())) : obj;
    }

    @Keep
    public static InputStream openStream(URL url) throws IOException {
        return c(new com.google.firebase.perf.util.h(url), k.e(), new Timer());
    }

    @Keep
    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        return b(new com.google.firebase.perf.util.h(url), clsArr, k.e(), new Timer());
    }
}
