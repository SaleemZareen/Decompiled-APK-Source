package com.facebook.share.internal;

import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.util.Pair;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.internal.x;
import com.facebook.l;
import com.facebook.share.model.ShareOpenGraphContent;
import com.facebook.share.model.SharePhoto;
import java.io.File;
import java.io.FileNotFoundException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShareInternalUtility.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: ShareInternalUtility.java */
    static class a implements com.facebook.share.internal.a.InterfaceC0146a {
        a() {
        }

        @Override // com.facebook.share.internal.a.InterfaceC0146a
        public JSONObject a(SharePhoto sharePhoto) {
            Uri uriA = sharePhoto.a();
            if (!x.Q(uriA)) {
                throw new FacebookException("Only web images may be used in OG objects shared via the web dialog");
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", uriA.toString());
                return jSONObject;
            } catch (JSONException e2) {
                throw new FacebookException("Unable to attach images", e2);
            }
        }
    }

    public static Pair<String, String> a(String str) {
        String strSubstring;
        int i;
        int iIndexOf = str.indexOf(58);
        if (iIndexOf == -1 || str.length() <= (i = iIndexOf + 1)) {
            strSubstring = null;
        } else {
            strSubstring = str.substring(0, iIndexOf);
            str = str.substring(i);
        }
        return new Pair<>(strSubstring, str);
    }

    public static GraphRequest b(AccessToken accessToken, Uri uri, GraphRequest.f fVar) throws FileNotFoundException {
        if (x.N(uri)) {
            return c(accessToken, new File(uri.getPath()), fVar);
        }
        if (!x.L(uri)) {
            throw new FacebookException("The image Uri must be either a file:// or content:// Uri");
        }
        GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = new GraphRequest.ParcelableResourceWithMimeType(uri, "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", parcelableResourceWithMimeType);
        return new GraphRequest(accessToken, "me/staging_resources", bundle, l.POST, fVar);
    }

    public static GraphRequest c(AccessToken accessToken, File file, GraphRequest.f fVar) throws FileNotFoundException {
        GraphRequest.ParcelableResourceWithMimeType parcelableResourceWithMimeType = new GraphRequest.ParcelableResourceWithMimeType(ParcelFileDescriptor.open(file, 268435456), "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", parcelableResourceWithMimeType);
        return new GraphRequest(accessToken, "me/staging_resources", bundle, l.POST, fVar);
    }

    public static JSONArray d(JSONArray jSONArray, boolean z) throws JSONException {
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objE = jSONArray.get(i);
            if (objE instanceof JSONArray) {
                objE = d((JSONArray) objE, z);
            } else if (objE instanceof JSONObject) {
                objE = e((JSONObject) objE, z);
            }
            jSONArray2.put(objE);
        }
        return jSONArray2;
    }

    public static JSONObject e(JSONObject jSONObject, boolean z) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArrayNames = jSONObject.names();
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String string = jSONArrayNames.getString(i);
                Object objD = jSONObject.get(string);
                if (objD instanceof JSONObject) {
                    objD = e((JSONObject) objD, true);
                } else if (objD instanceof JSONArray) {
                    objD = d((JSONArray) objD, true);
                }
                Pair<String, String> pairA = a(string);
                String str = (String) pairA.first;
                String str2 = (String) pairA.second;
                if (z) {
                    if (str != null && str.equals("fbsdk")) {
                        jSONObject2.put(string, objD);
                    } else if (str == null || str.equals("og")) {
                        jSONObject2.put(str2, objD);
                    } else {
                        jSONObject3.put(str2, objD);
                    }
                } else if (str == null || !str.equals("fb")) {
                    jSONObject2.put(str2, objD);
                } else {
                    jSONObject2.put(string, objD);
                }
            }
            if (jSONObject3.length() > 0) {
                jSONObject2.put("data", jSONObject3);
            }
            return jSONObject2;
        } catch (JSONException unused) {
            throw new FacebookException("Failed to create json object from share content");
        }
    }

    public static JSONObject f(ShareOpenGraphContent shareOpenGraphContent) throws JSONException {
        return com.facebook.share.internal.a.b(shareOpenGraphContent.d(), new a());
    }
}
