package com.android.volley.o;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.AuthFailureError;
import com.android.volley.ClientError;
import com.android.volley.NetworkError;
import com.android.volley.NoConnectionError;
import com.android.volley.ServerError;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: BasicNetwork.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements com.android.volley.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final boolean f3070c = com.android.volley.n.f3061b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final d f3072b;

    @Deprecated
    public c(i iVar) {
        this(iVar, new d(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT));
    }

    private static void b(String str, com.android.volley.i<?> iVar, VolleyError volleyError) throws VolleyError {
        com.android.volley.m retryPolicy = iVar.getRetryPolicy();
        int timeoutMs = iVar.getTimeoutMs();
        try {
            retryPolicy.a(volleyError);
            iVar.addMarker(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(timeoutMs)));
        } catch (VolleyError e2) {
            iVar.addMarker(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(timeoutMs)));
            throw e2;
        }
    }

    private static List<com.android.volley.e> c(List<com.android.volley.e> list, com.android.volley.a.C0110a c0110a) {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (!list.isEmpty()) {
            Iterator<com.android.volley.e> it = list.iterator();
            while (it.hasNext()) {
                treeSet.add(it.next().a());
            }
        }
        ArrayList arrayList = new ArrayList(list);
        List<com.android.volley.e> list2 = c0110a.h;
        if (list2 != null) {
            if (!list2.isEmpty()) {
                for (com.android.volley.e eVar : c0110a.h) {
                    if (!treeSet.contains(eVar.a())) {
                        arrayList.add(eVar);
                    }
                }
            }
        } else if (!c0110a.g.isEmpty()) {
            for (Map.Entry<String, String> entry : c0110a.g.entrySet()) {
                if (!treeSet.contains(entry.getKey())) {
                    arrayList.add(new com.android.volley.e(entry.getKey(), entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    private Map<String, String> d(com.android.volley.a.C0110a c0110a) {
        if (c0110a == null) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        String str = c0110a.f3024b;
        if (str != null) {
            map.put("If-None-Match", str);
        }
        long j = c0110a.f3026d;
        if (j > 0) {
            map.put("If-Modified-Since", g.a(j));
        }
        return map;
    }

    private byte[] e(InputStream inputStream, int i) throws ServerError, IOException {
        n nVar = new n(this.f3072b, i);
        try {
            if (inputStream == null) {
                throw new ServerError();
            }
            byte[] bArrA = this.f3072b.a(1024);
            while (true) {
                int i2 = inputStream.read(bArrA);
                if (i2 == -1) {
                    break;
                }
                nVar.write(bArrA, 0, i2);
            }
            byte[] byteArray = nVar.toByteArray();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                    com.android.volley.n.e("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.f3072b.b(bArrA);
            nVar.close();
            return byteArray;
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    com.android.volley.n.e("Error occurred when closing InputStream", new Object[0]);
                }
            }
            this.f3072b.b(null);
            nVar.close();
            throw th;
        }
    }

    private void f(long j, com.android.volley.i<?> iVar, byte[] bArr, int i) {
        if (f3070c || j > 3000) {
            Object[] objArr = new Object[5];
            objArr[0] = iVar;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
            objArr[3] = Integer.valueOf(i);
            objArr[4] = Integer.valueOf(iVar.getRetryPolicy().c());
            com.android.volley.n.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.android.volley.o.c] */
    @Override // com.android.volley.f
    public com.android.volley.h a(com.android.volley.i<?> iVar) throws VolleyError {
        ?? r19;
        byte[] bArr;
        byte[] bArrE;
        ?? r1;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            List<com.android.volley.e> listEmptyList = Collections.emptyList();
            h hVar = null;
            try {
                try {
                    h hVarB = this.f3071a.b(iVar, d(iVar.getCacheEntry()));
                    try {
                        int iD = hVarB.d();
                        List<com.android.volley.e> listC = hVarB.c();
                        if (iD == 304) {
                            com.android.volley.a.C0110a cacheEntry = iVar.getCacheEntry();
                            return cacheEntry == null ? new com.android.volley.h(304, (byte[]) null, true, SystemClock.elapsedRealtime() - jElapsedRealtime, listC) : new com.android.volley.h(304, cacheEntry.f3023a, true, SystemClock.elapsedRealtime() - jElapsedRealtime, c(listC, cacheEntry));
                        }
                        try {
                            InputStream inputStreamA = hVarB.a();
                            if (inputStreamA != null) {
                                try {
                                    bArrE = e(inputStreamA, hVarB.b());
                                } catch (IOException e2) {
                                    e = e2;
                                    bArr = null;
                                    hVar = hVarB;
                                    r19 = listC;
                                }
                            } else {
                                bArrE = new byte[0];
                            }
                            byte[] bArr2 = bArrE;
                            try {
                                r1 = this;
                                r1.f(SystemClock.elapsedRealtime() - jElapsedRealtime, iVar, bArr2, iD);
                                try {
                                    if (iD < 200 || iD > 299) {
                                        throw new IOException();
                                    }
                                    return new com.android.volley.h(iD, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listC);
                                } catch (IOException e3) {
                                    e = e3;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                r1 = listC;
                            }
                            r19 = r1;
                            hVar = hVarB;
                            bArr = bArr2;
                        } catch (IOException e5) {
                            e = e5;
                            listEmptyList = listC;
                            r19 = listEmptyList;
                            bArr = null;
                            hVar = hVarB;
                        }
                        if (hVar == null) {
                            throw new NoConnectionError(e);
                        }
                        int iD2 = hVar.d();
                        com.android.volley.n.c("Unexpected response code %d for %s", Integer.valueOf(iD2), iVar.getUrl());
                        if (bArr != null) {
                            com.android.volley.h hVar2 = new com.android.volley.h(iD2, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, (List<com.android.volley.e>) r19);
                            if (iD2 == 401 || iD2 == 403) {
                                b("auth", iVar, new AuthFailureError(hVar2));
                            } else {
                                if (iD2 >= 400 && iD2 <= 499) {
                                    throw new ClientError(hVar2);
                                }
                                if (iD2 < 500 || iD2 > 599) {
                                    throw new ServerError(hVar2);
                                }
                                if (!iVar.shouldRetryServerErrors()) {
                                    throw new ServerError(hVar2);
                                }
                                b("server", iVar, new ServerError(hVar2));
                            }
                        } else {
                            b("network", iVar, new NetworkError());
                        }
                    } catch (IOException e6) {
                        e = e6;
                    }
                } catch (IOException e7) {
                    e = e7;
                    r19 = listEmptyList;
                    bArr = null;
                }
            } catch (MalformedURLException e8) {
                throw new RuntimeException("Bad URL " + iVar.getUrl(), e8);
            } catch (SocketTimeoutException unused) {
                b("socket", iVar, new TimeoutError());
            }
        }
    }

    @Deprecated
    public c(i iVar, d dVar) {
        this.f3071a = new a(iVar);
        this.f3072b = dVar;
    }

    public c(b bVar) {
        this(bVar, new d(RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT));
    }

    public c(b bVar, d dVar) {
        this.f3071a = bVar;
        this.f3072b = dVar;
    }
}
