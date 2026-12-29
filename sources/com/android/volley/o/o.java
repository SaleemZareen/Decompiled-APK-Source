package com.android.volley.o;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: StringRequest.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends com.android.volley.i<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f3098f;
    private com.android.volley.k.b<String> g;

    public o(int i, String str, com.android.volley.k.b<String> bVar, com.android.volley.k.a aVar) {
        super(i, str, aVar);
        this.f3098f = new Object();
        this.g = bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.volley.i
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void deliverResponse(String str) {
        com.android.volley.k.b<String> bVar;
        synchronized (this.f3098f) {
            bVar = this.g;
        }
        if (bVar != null) {
            bVar.onResponse(str);
        }
    }

    @Override // com.android.volley.i
    public void cancel() {
        super.cancel();
        synchronized (this.f3098f) {
            this.g = null;
        }
    }

    @Override // com.android.volley.i
    protected com.android.volley.k<String> parseNetworkResponse(com.android.volley.h hVar) {
        String str;
        try {
            str = new String(hVar.f3044b, g.d(hVar.f3045c));
        } catch (UnsupportedEncodingException unused) {
            str = new String(hVar.f3044b);
        }
        return com.android.volley.k.c(str, g.c(hVar));
    }
}
