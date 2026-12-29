package com.google.android.gms.measurement.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class u6 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final URL f7089f;
    private final String g;
    final /* synthetic */ v6 h;
    private final m4 i;

    public u6(v6 v6Var, String str, URL url, byte[] bArr, Map map, m4 m4Var, byte[] bArr2) {
        this.h = v6Var;
        com.google.android.gms.common.internal.p.g(str);
        com.google.android.gms.common.internal.p.k(url);
        com.google.android.gms.common.internal.p.k(m4Var);
        this.f7089f = url;
        this.i = m4Var;
        this.g = str;
    }

    private final void b(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.h.f6902a.d().r(new Runnable(this, i, exc, bArr, map) { // from class: com.google.android.gms.measurement.internal.t6

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final u6 f7072f;
            private final int g;
            private final Exception h;
            private final byte[] i;
            private final Map j;

            {
                this.f7072f = this;
                this.g = i;
                this.h = exc;
                this.i = bArr;
                this.j = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7072f.a(this.g, this.h, this.i, this.j);
            }
        });
    }

    final /* synthetic */ void a(int i, Exception exc, byte[] bArr, Map map) {
        this.i.a(this.g, i, exc, bArr, map);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0065  */
    /* JADX WARN: Code duplicated, block: B:47:0x0073  */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Map<String, List<String>> map;
        Throwable th;
        int responseCode;
        HttpURLConnection httpURLConnectionO;
        Map<String, List<String>> map2;
        IOException e2;
        InputStream inputStream;
        this.h.g();
        try {
            httpURLConnectionO = this.h.o(this.f7089f);
            try {
                responseCode = httpURLConnectionO.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnectionO.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnectionO.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = inputStream.read(bArr);
                                    if (i <= 0) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (httpURLConnectionO != null) {
                                    httpURLConnectionO.disconnect();
                                }
                                b(responseCode, null, byteArray, headerFields);
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                        }
                    } catch (IOException e3) {
                        e2 = e3;
                        map2 = null;
                        if (httpURLConnectionO != null) {
                            httpURLConnectionO.disconnect();
                        }
                        b(responseCode, e2, null, map2);
                    } catch (Throwable th4) {
                        th = th4;
                        map = null;
                        if (httpURLConnectionO != null) {
                            httpURLConnectionO.disconnect();
                        }
                        b(responseCode, null, null, map);
                        throw th;
                    }
                } catch (IOException e4) {
                    e2 = e4;
                    if (httpURLConnectionO != null) {
                        httpURLConnectionO.disconnect();
                    }
                    b(responseCode, e2, null, map2);
                } catch (Throwable th5) {
                    th = th5;
                    if (httpURLConnectionO != null) {
                        httpURLConnectionO.disconnect();
                    }
                    b(responseCode, null, null, map);
                    throw th;
                }
            } catch (IOException e5) {
                map2 = null;
                e2 = e5;
                responseCode = 0;
            } catch (Throwable th6) {
                map = null;
                th = th6;
                responseCode = 0;
            }
        } catch (IOException e6) {
            map2 = null;
            e2 = e6;
            responseCode = 0;
            httpURLConnectionO = null;
        } catch (Throwable th7) {
            map = null;
            th = th7;
            responseCode = 0;
            httpURLConnectionO = null;
        }
    }
}
