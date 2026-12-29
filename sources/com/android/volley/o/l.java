package com.android.volley.o;

import com.android.volley.ParseError;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsonObjectRequest.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends m<JSONObject> {
    public l(int i, String str, JSONObject jSONObject, com.android.volley.k.b<JSONObject> bVar, com.android.volley.k.a aVar) {
        super(i, str, jSONObject == null ? null : jSONObject.toString(), bVar, aVar);
    }

    @Override // com.android.volley.o.m, com.android.volley.i
    protected com.android.volley.k<JSONObject> parseNetworkResponse(com.android.volley.h hVar) {
        try {
            return com.android.volley.k.c(new JSONObject(new String(hVar.f3044b, g.e(hVar.f3045c, "utf-8"))), g.c(hVar));
        } catch (UnsupportedEncodingException e2) {
            return com.android.volley.k.a(new ParseError(e2));
        } catch (JSONException e3) {
            return com.android.volley.k.a(new ParseError(e3));
        }
    }

    public l(String str, JSONObject jSONObject, com.android.volley.k.b<JSONObject> bVar, com.android.volley.k.a aVar) {
        this(jSONObject == null ? 0 : 1, str, jSONObject, bVar, aVar);
    }
}
