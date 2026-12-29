package com.android.volley.o;

import com.android.volley.AuthFailureError;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: HurlStack.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends com.android.volley.o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SSLSocketFactory f3095b;

    /* JADX INFO: compiled from: HurlStack.java */
    static class a extends FilterInputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final HttpURLConnection f3096f;

        a(HttpURLConnection httpURLConnection) {
            super(j.i(httpURLConnection));
            this.f3096f = httpURLConnection;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            this.f3096f.disconnect();
        }
    }

    /* JADX INFO: compiled from: HurlStack.java */
    public interface b {
        String a(String str);
    }

    public j() {
        this(null);
    }

    private static void d(HttpURLConnection httpURLConnection, com.android.volley.i<?> iVar, byte[] bArr) throws IOException {
        httpURLConnection.setDoOutput(true);
        if (!httpURLConnection.getRequestProperties().containsKey("Content-Type")) {
            httpURLConnection.setRequestProperty("Content-Type", iVar.getBodyContentType());
        }
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        dataOutputStream.write(bArr);
        dataOutputStream.close();
    }

    private static void e(HttpURLConnection httpURLConnection, com.android.volley.i<?> iVar) throws IOException, AuthFailureError {
        byte[] body = iVar.getBody();
        if (body != null) {
            d(httpURLConnection, iVar, body);
        }
    }

    static List<com.android.volley.e> f(Map<String, List<String>> map) {
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    arrayList.add(new com.android.volley.e(entry.getKey(), it.next()));
                }
            }
        }
        return arrayList;
    }

    private static boolean h(int i, int i2) {
        return (i == 4 || (100 <= i2 && i2 < 200) || i2 == 204 || i2 == 304) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InputStream i(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getInputStream();
        } catch (IOException unused) {
            return httpURLConnection.getErrorStream();
        }
    }

    private HttpURLConnection j(URL url, com.android.volley.i<?> iVar) throws IOException {
        SSLSocketFactory sSLSocketFactory;
        HttpURLConnection httpURLConnectionG = g(url);
        int timeoutMs = iVar.getTimeoutMs();
        httpURLConnectionG.setConnectTimeout(timeoutMs);
        httpURLConnectionG.setReadTimeout(timeoutMs);
        httpURLConnectionG.setUseCaches(false);
        httpURLConnectionG.setDoInput(true);
        if ("https".equals(url.getProtocol()) && (sSLSocketFactory = this.f3095b) != null) {
            ((HttpsURLConnection) httpURLConnectionG).setSSLSocketFactory(sSLSocketFactory);
        }
        return httpURLConnectionG;
    }

    static void k(HttpURLConnection httpURLConnection, com.android.volley.i<?> iVar) throws IOException, AuthFailureError {
        switch (iVar.getMethod()) {
            case com.google.android.gms.common.api.b.SUCCESS_CACHE /* -1 */:
                byte[] postBody = iVar.getPostBody();
                if (postBody != null) {
                    httpURLConnection.setRequestMethod("POST");
                    d(httpURLConnection, iVar, postBody);
                    return;
                }
                return;
            case 0:
                httpURLConnection.setRequestMethod("GET");
                return;
            case 1:
                httpURLConnection.setRequestMethod("POST");
                e(httpURLConnection, iVar);
                return;
            case 2:
                httpURLConnection.setRequestMethod("PUT");
                e(httpURLConnection, iVar);
                return;
            case 3:
                httpURLConnection.setRequestMethod("DELETE");
                return;
            case 4:
                httpURLConnection.setRequestMethod("HEAD");
                return;
            case 5:
                httpURLConnection.setRequestMethod("OPTIONS");
                return;
            case 6:
                httpURLConnection.setRequestMethod("TRACE");
                return;
            case 7:
                httpURLConnection.setRequestMethod("PATCH");
                e(httpURLConnection, iVar);
                return;
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }

    @Override // com.android.volley.o.b
    public h b(com.android.volley.i<?> iVar, Map<String, String> map) throws IOException, AuthFailureError {
        String url = iVar.getUrl();
        HashMap map2 = new HashMap();
        map2.putAll(map);
        map2.putAll(iVar.getHeaders());
        b bVar = this.f3094a;
        if (bVar != null) {
            String strA = bVar.a(url);
            if (strA == null) {
                throw new IOException("URL blocked by rewriter: " + url);
            }
            url = strA;
        }
        HttpURLConnection httpURLConnectionJ = j(new URL(url), iVar);
        try {
            for (String str : map2.keySet()) {
                httpURLConnectionJ.setRequestProperty(str, (String) map2.get(str));
            }
            k(httpURLConnectionJ, iVar);
            int responseCode = httpURLConnectionJ.getResponseCode();
            if (responseCode == -1) {
                throw new IOException("Could not retrieve response code from HttpUrlConnection.");
            }
            if (h(iVar.getMethod(), responseCode)) {
                return new h(responseCode, f(httpURLConnectionJ.getHeaderFields()), httpURLConnectionJ.getContentLength(), new a(httpURLConnectionJ));
            }
            h hVar = new h(responseCode, f(httpURLConnectionJ.getHeaderFields()));
            httpURLConnectionJ.disconnect();
            return hVar;
        } catch (Throwable th) {
            if (0 == 0) {
                httpURLConnectionJ.disconnect();
            }
            throw th;
        }
    }

    protected HttpURLConnection g(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
        return httpURLConnection;
    }

    public j(b bVar) {
        this(bVar, null);
    }

    public j(b bVar, SSLSocketFactory sSLSocketFactory) {
        this.f3094a = bVar;
        this.f3095b = sSLSocketFactory;
    }
}
