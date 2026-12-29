package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import b.d.a.a.i.g;
import b.d.a.a.i.h;
import com.google.android.datatransport.cct.f.j;
import com.google.android.datatransport.cct.f.k;
import com.google.android.datatransport.cct.f.l;
import com.google.android.datatransport.cct.f.n;
import com.google.android.datatransport.cct.f.o;
import com.google.android.datatransport.cct.f.p;
import com.google.android.datatransport.runtime.backends.f;
import com.google.android.datatransport.runtime.backends.m;
import com.google.firebase.encoders.EncodingException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: CctTransportBackend.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.encoders.a f4464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f4465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f4466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final URL f4467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4469f;
    private final int g;

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final URL f4470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j f4471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f4472c;

        a(URL url, j jVar, String str) {
            this.f4470a = url;
            this.f4471b = jVar;
            this.f4472c = str;
        }

        a a(URL url) {
            return new a(url, this.f4471b, this.f4472c);
        }
    }

    /* JADX INFO: compiled from: CctTransportBackend.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final URL f4474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f4475c;

        b(int i, URL url, long j) {
            this.f4473a = i;
            this.f4474b = url;
            this.f4475c = j;
        }
    }

    d(Context context, b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2, int i) {
        this.f4464a = j.b();
        this.f4466c = context;
        this.f4465b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f4467d = m(com.google.android.datatransport.cct.a.f4456c);
        this.f4468e = aVar2;
        this.f4469f = aVar;
        this.g = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b d(a aVar) throws IOException {
        b.d.a.a.i.v.a.a("CctTransportBackend", "Making request to: %s", aVar.f4470a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f4470a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "2.3.3"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f4472c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f4464a.b(aVar.f4471b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    b.d.a.a.i.v.a.e("CctTransportBackend", "Status Code: " + responseCode);
                    b.d.a.a.i.v.a.e("CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    b.d.a.a.i.v.a.e("CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamL = l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, n.b(new BufferedReader(new InputStreamReader(inputStreamL))).c());
                            if (inputStreamL != null) {
                                inputStreamL.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (inputStreamL != null) {
                                try {
                                    inputStreamL.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th4;
            }
        } catch (EncodingException e2) {
            e = e2;
            b.d.a.a.i.v.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e3) {
            e = e3;
            b.d.a.a.i.v.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e4) {
            e = e4;
            b.d.a.a.i.v.a.c("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e5) {
            e = e5;
            b.d.a.a.i.v.a.c("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int e(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return o.b.UNKNOWN_MOBILE_SUBTYPE.g();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return o.b.COMBINED.g();
        }
        if (o.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int f(NetworkInfo networkInfo) {
        return networkInfo == null ? o.c.NONE.g() : networkInfo.getType();
    }

    private static int g(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            b.d.a.a.i.v.a.c("CctTransportBackend", "Unable to find version code for package", e2);
            return -1;
        }
    }

    private j h(f fVar) {
        l.a aVarJ;
        HashMap map = new HashMap();
        for (h hVar : fVar.b()) {
            String strJ = hVar.j();
            if (map.containsKey(strJ)) {
                ((List) map.get(strJ)).add(hVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(hVar);
                map.put(strJ, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            h hVar2 = (h) ((List) entry.getValue()).get(0);
            com.google.android.datatransport.cct.f.m.a aVarA = com.google.android.datatransport.cct.f.m.a();
            aVarA.f(p.DEFAULT);
            aVarA.g(this.f4469f.a());
            aVarA.h(this.f4468e.a());
            k.a aVarA2 = k.a();
            aVarA2.c(k.b.ANDROID_FIREBASE);
            com.google.android.datatransport.cct.f.a.AbstractC0168a abstractC0168aA = com.google.android.datatransport.cct.f.a.a();
            abstractC0168aA.m(Integer.valueOf(hVar2.g("sdk-version")));
            abstractC0168aA.j(hVar2.b("model"));
            abstractC0168aA.f(hVar2.b("hardware"));
            abstractC0168aA.d(hVar2.b("device"));
            abstractC0168aA.l(hVar2.b("product"));
            abstractC0168aA.k(hVar2.b("os-uild"));
            abstractC0168aA.h(hVar2.b("manufacturer"));
            abstractC0168aA.e(hVar2.b("fingerprint"));
            abstractC0168aA.c(hVar2.b("country"));
            abstractC0168aA.g(hVar2.b("locale"));
            abstractC0168aA.i(hVar2.b("mcc_mnc"));
            abstractC0168aA.b(hVar2.b("application_build"));
            aVarA2.b(abstractC0168aA.a());
            aVarA.b(aVarA2.a());
            try {
                aVarA.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarA.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (h hVar3 : (List) entry.getValue()) {
                g gVarE = hVar3.e();
                b.d.a.a.b bVarB = gVarE.b();
                if (bVarB.equals(b.d.a.a.b.b("proto"))) {
                    aVarJ = l.j(gVarE.a());
                } else if (bVarB.equals(b.d.a.a.b.b("json"))) {
                    aVarJ = l.i(new String(gVarE.a(), Charset.forName("UTF-8")));
                } else {
                    b.d.a.a.i.v.a.f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", bVarB);
                }
                aVarJ.c(hVar3.f());
                aVarJ.d(hVar3.k());
                aVarJ.h(hVar3.h("tz-offset"));
                o.a aVarA3 = o.a();
                aVarA3.c(o.c.a(hVar3.g("net-type")));
                aVarA3.b(o.b.a(hVar3.g("mobile-subtype")));
                aVarJ.e(aVarA3.a());
                if (hVar3.d() != null) {
                    aVarJ.b(hVar3.d());
                }
                arrayList3.add(aVarJ.a());
            }
            aVarA.c(arrayList3);
            arrayList2.add(aVarA.a());
        }
        return j.a(arrayList2);
    }

    private static TelephonyManager i(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    static long j() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
    }

    static /* synthetic */ a k(a aVar, b bVar) {
        URL url = bVar.f4474b;
        if (url == null) {
            return null;
        }
        b.d.a.a.i.v.a.a("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f4474b);
    }

    private static InputStream l(InputStream inputStream, String str) throws IOException {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException("Invalid url: " + str, e2);
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.m
    public h a(h hVar) {
        NetworkInfo activeNetworkInfo = this.f4465b.getActiveNetworkInfo();
        h.a aVarL = hVar.l();
        aVarL.a("sdk-version", Build.VERSION.SDK_INT);
        aVarL.c("model", Build.MODEL);
        aVarL.c("hardware", Build.HARDWARE);
        aVarL.c("device", Build.DEVICE);
        aVarL.c("product", Build.PRODUCT);
        aVarL.c("os-uild", Build.ID);
        aVarL.c("manufacturer", Build.MANUFACTURER);
        aVarL.c("fingerprint", Build.FINGERPRINT);
        aVarL.b("tz-offset", j());
        aVarL.a("net-type", f(activeNetworkInfo));
        aVarL.a("mobile-subtype", e(activeNetworkInfo));
        aVarL.c("country", Locale.getDefault().getCountry());
        aVarL.c("locale", Locale.getDefault().getLanguage());
        aVarL.c("mcc_mnc", i(this.f4466c).getSimOperator());
        aVarL.c("application_build", Integer.toString(g(this.f4466c)));
        return aVarL.d();
    }

    @Override // com.google.android.datatransport.runtime.backends.m
    public com.google.android.datatransport.runtime.backends.g b(f fVar) {
        j jVarH = h(fVar);
        URL urlM = this.f4467d;
        String strD = null;
        if (fVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a aVarC = com.google.android.datatransport.cct.a.c(fVar.c());
                strD = aVarC.d() != null ? aVarC.d() : null;
                if (aVarC.e() != null) {
                    urlM = m(aVarC.e());
                }
            } catch (IllegalArgumentException unused) {
                return com.google.android.datatransport.runtime.backends.g.a();
            }
        }
        try {
            b bVar = (b) b.d.a.a.i.w.b.a(5, new a(urlM, jVarH, strD), com.google.android.datatransport.cct.b.a(this), c.b());
            int i = bVar.f4473a;
            if (i == 200) {
                return com.google.android.datatransport.runtime.backends.g.d(bVar.f4475c);
            }
            if (i < 500 && i != 404) {
                return com.google.android.datatransport.runtime.backends.g.a();
            }
            return com.google.android.datatransport.runtime.backends.g.e();
        } catch (IOException e2) {
            b.d.a.a.i.v.a.c("CctTransportBackend", "Could not make request to the backend", e2);
            return com.google.android.datatransport.runtime.backends.g.e();
        }
    }

    d(Context context, b.d.a.a.i.y.a aVar, b.d.a.a.i.y.a aVar2) {
        this(context, aVar, aVar2, 40000);
    }
}
