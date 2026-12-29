package com.jbs.hk.c.helper;

import com.android.volley.AuthFailureError;
import com.android.volley.n;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CustomMultipartRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class d extends com.android.volley.i<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.android.volley.k.b<String> f11019f;
    private final HashMap<String, File> g;
    private final Map<String, String> h;
    private final Map<String, String> i;
    org.apache.http.c0.i.j j;
    org.apache.http.j k;

    public d(String str, com.android.volley.k.b<String> bVar, com.android.volley.k.a aVar, HashMap<String, File> map, Map<String, String> map2, Map<String, String> map3) {
        super(1, str, aVar);
        org.apache.http.c0.i.j jVarG = org.apache.http.c0.i.j.g();
        this.j = jVarG;
        this.f11019f = bVar;
        this.g = map;
        this.h = map2;
        this.i = map3;
        jVarG.k(org.apache.http.c0.i.e.BROWSER_COMPATIBLE);
        try {
            this.j.j(org.apache.http.j0.e.a("UTF-8"));
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        a();
        this.k = this.j.e();
    }

    private void a() {
        HashMap<String, File> map = this.g;
        if (map != null) {
            for (Map.Entry<String, File> entry : map.entrySet()) {
                this.j.a(entry.getKey(), new org.apache.http.c0.i.l.d(entry.getValue(), org.apache.http.c0.f.a("image/*"), entry.getValue().getName()));
            }
        }
        Map<String, String> map2 = this.h;
        if (map2 != null) {
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                this.j.c(entry2.getKey(), entry2.getValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void deliverResponse(String str) {
        this.f11019f.onResponse(str);
    }

    @Override // com.android.volley.i
    public byte[] getBody() throws AuthFailureError {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.k.a(byteArrayOutputStream);
        } catch (IOException e2) {
            n.c(e2.getMessage(), new Object[0]);
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.android.volley.i
    public String getBodyContentType() {
        return this.k.k().getValue();
    }

    @Override // com.android.volley.i
    public Map<String, String> getHeaders() throws AuthFailureError {
        Map<String, String> map = this.i;
        return map == null ? super.getHeaders() : map;
    }

    @Override // com.android.volley.i
    protected com.android.volley.k<String> parseNetworkResponse(com.android.volley.h hVar) {
        try {
            System.out.println("Network Response " + new String(hVar.f3044b, "UTF-8"));
            return com.android.volley.k.c(new String(hVar.f3044b, "UTF-8"), getCacheEntry());
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return com.android.volley.k.c(new String(hVar.f3044b), getCacheEntry());
        }
    }
}
