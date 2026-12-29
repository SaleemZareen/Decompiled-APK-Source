package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.p.n;
import org.apache.http.l;
import org.apache.http.o;
import org.apache.http.q;

/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfHttpClient {
    private FirebasePerfHttpClient() {
    }

    static <T> T a(HttpClient httpClient, l lVar, o oVar, org.apache.http.client.l<? extends T> lVar2, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(lVar.h() + oVar.l().g());
            aVarC.j(oVar.l().e());
            Long lA = h.a(oVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            return (T) httpClient.execute(lVar, oVar, new f(lVar2, timer, aVarC));
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    static <T> T b(HttpClient httpClient, l lVar, o oVar, org.apache.http.client.l<? extends T> lVar2, org.apache.http.i0.e eVar, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(lVar.h() + oVar.l().g());
            aVarC.j(oVar.l().e());
            Long lA = h.a(oVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            return (T) httpClient.execute(lVar, oVar, new f(lVar2, timer, aVarC), eVar);
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    static <T> T c(HttpClient httpClient, n nVar, org.apache.http.client.l<T> lVar, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(nVar.s().toString());
            aVarC.j(nVar.e());
            Long lA = h.a(nVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            return (T) httpClient.execute(nVar, new f(lVar, timer, aVarC));
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    static <T> T d(HttpClient httpClient, n nVar, org.apache.http.client.l<T> lVar, org.apache.http.i0.e eVar, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(nVar.s().toString());
            aVarC.j(nVar.e());
            Long lA = h.a(nVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            return (T) httpClient.execute(nVar, new f(lVar, timer, aVarC), eVar);
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    static q e(HttpClient httpClient, l lVar, o oVar, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(lVar.h() + oVar.l().g());
            aVarC.j(oVar.l().e());
            Long lA = h.a(oVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            q qVarExecute = httpClient.execute(lVar, oVar);
            aVarC.r(timer.b());
            aVarC.k(qVarExecute.C().c());
            Long lA2 = h.a(qVarExecute);
            if (lA2 != null) {
                aVarC.p(lA2.longValue());
            }
            String strB = h.b(qVarExecute);
            if (strB != null) {
                aVarC.o(strB);
            }
            aVarC.b();
            return qVarExecute;
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    @Keep
    public static q execute(HttpClient httpClient, n nVar) throws IOException {
        return g(httpClient, nVar, new Timer(), k.e());
    }

    static q f(HttpClient httpClient, l lVar, o oVar, org.apache.http.i0.e eVar, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(lVar.h() + oVar.l().g());
            aVarC.j(oVar.l().e());
            Long lA = h.a(oVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            q qVarExecute = httpClient.execute(lVar, oVar, eVar);
            aVarC.r(timer.b());
            aVarC.k(qVarExecute.C().c());
            Long lA2 = h.a(qVarExecute);
            if (lA2 != null) {
                aVarC.p(lA2.longValue());
            }
            String strB = h.b(qVarExecute);
            if (strB != null) {
                aVarC.o(strB);
            }
            aVarC.b();
            return qVarExecute;
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    static q g(HttpClient httpClient, n nVar, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(nVar.s().toString());
            aVarC.j(nVar.e());
            Long lA = h.a(nVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            q qVarExecute = httpClient.execute(nVar);
            aVarC.r(timer.b());
            aVarC.k(qVarExecute.C().c());
            Long lA2 = h.a(qVarExecute);
            if (lA2 != null) {
                aVarC.p(lA2.longValue());
            }
            String strB = h.b(qVarExecute);
            if (strB != null) {
                aVarC.o(strB);
            }
            aVarC.b();
            return qVarExecute;
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    static q h(HttpClient httpClient, n nVar, org.apache.http.i0.e eVar, Timer timer, k kVar) throws IOException {
        com.google.firebase.perf.f.a aVarC = com.google.firebase.perf.f.a.c(kVar);
        try {
            aVarC.t(nVar.s().toString());
            aVarC.j(nVar.e());
            Long lA = h.a(nVar);
            if (lA != null) {
                aVarC.m(lA.longValue());
            }
            timer.e();
            aVarC.n(timer.d());
            q qVarExecute = httpClient.execute(nVar, eVar);
            aVarC.r(timer.b());
            aVarC.k(qVarExecute.C().c());
            Long lA2 = h.a(qVarExecute);
            if (lA2 != null) {
                aVarC.p(lA2.longValue());
            }
            String strB = h.b(qVarExecute);
            if (strB != null) {
                aVarC.o(strB);
            }
            aVarC.b();
            return qVarExecute;
        } catch (IOException e2) {
            aVarC.r(timer.b());
            h.d(aVarC);
            throw e2;
        }
    }

    @Keep
    public static q execute(HttpClient httpClient, n nVar, org.apache.http.i0.e eVar) throws IOException {
        return h(httpClient, nVar, eVar, new Timer(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, n nVar, org.apache.http.client.l<T> lVar) throws IOException {
        return (T) c(httpClient, nVar, lVar, new Timer(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, n nVar, org.apache.http.client.l<T> lVar, org.apache.http.i0.e eVar) throws IOException {
        return (T) d(httpClient, nVar, lVar, eVar, new Timer(), k.e());
    }

    @Keep
    public static q execute(HttpClient httpClient, l lVar, o oVar) throws IOException {
        return e(httpClient, lVar, oVar, new Timer(), k.e());
    }

    @Keep
    public static q execute(HttpClient httpClient, l lVar, o oVar, org.apache.http.i0.e eVar) throws IOException {
        return f(httpClient, lVar, oVar, eVar, new Timer(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, l lVar, o oVar, org.apache.http.client.l<? extends T> lVar2) throws IOException {
        return (T) a(httpClient, lVar, oVar, lVar2, new Timer(), k.e());
    }

    @Keep
    public static <T> T execute(HttpClient httpClient, l lVar, o oVar, org.apache.http.client.l<? extends T> lVar2, org.apache.http.i0.e eVar) throws IOException {
        return (T) b(httpClient, lVar, oVar, lVar2, eVar, new Timer(), k.e());
    }
}
