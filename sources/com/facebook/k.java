package com.facebook;

import android.util.Log;
import com.facebook.internal.x;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: GraphResponse.java */
/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f3900d = "k";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpURLConnection f3901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f3902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FacebookRequestError f3903c;

    k(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(graphRequest, httpURLConnection, str, jSONObject, null, null);
    }

    static List<k> a(List<GraphRequest> list, HttpURLConnection httpURLConnection, FacebookException facebookException) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new k(list.get(i), httpURLConnection, new FacebookRequestError(httpURLConnection, facebookException)));
        }
        return arrayList;
    }

    private static k b(GraphRequest graphRequest, HttpURLConnection httpURLConnection, Object obj, Object obj2) throws JSONException {
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            FacebookRequestError facebookRequestErrorA = FacebookRequestError.a(jSONObject, obj2, httpURLConnection);
            if (facebookRequestErrorA != null) {
                Log.e(f3900d, facebookRequestErrorA.toString());
                if (facebookRequestErrorA.c() == 190 && x.M(graphRequest.q())) {
                    if (facebookRequestErrorA.h() != 493) {
                        AccessToken.u(null);
                    } else if (!AccessToken.g().t()) {
                        AccessToken.e();
                    }
                }
                return new k(graphRequest, httpURLConnection, facebookRequestErrorA);
            }
            Object objC = x.C(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
            if (objC instanceof JSONObject) {
                return new k(graphRequest, httpURLConnection, objC.toString(), (JSONObject) objC);
            }
            if (objC instanceof JSONArray) {
                return new k(graphRequest, httpURLConnection, objC.toString(), (JSONArray) objC);
            }
            obj = JSONObject.NULL;
        }
        if (obj == JSONObject.NULL) {
            return new k(graphRequest, httpURLConnection, obj.toString(), (JSONObject) null);
        }
        throw new FacebookException("Got unexpected object type in response, class: " + obj.getClass().getSimpleName());
    }

    private static List<k> c(HttpURLConnection httpURLConnection, List<GraphRequest> list, Object obj) throws JSONException, FacebookException {
        Object obj2;
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        if (size == 1) {
            GraphRequest graphRequest = list.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("body", obj);
                jSONObject.put("code", httpURLConnection != null ? httpURLConnection.getResponseCode() : 200);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                obj2 = jSONArray;
            } catch (IOException e2) {
                arrayList.add(new k(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e2)));
                obj2 = obj;
            } catch (JSONException e3) {
                arrayList.add(new k(graphRequest, httpURLConnection, new FacebookRequestError(httpURLConnection, e3)));
                obj2 = obj;
            }
        } else {
            obj2 = obj;
        }
        if (obj2 instanceof JSONArray) {
            JSONArray jSONArray2 = (JSONArray) obj2;
            if (jSONArray2.length() == size) {
                for (int i = 0; i < jSONArray2.length(); i++) {
                    GraphRequest graphRequest2 = list.get(i);
                    try {
                        arrayList.add(b(graphRequest2, httpURLConnection, jSONArray2.get(i), obj));
                    } catch (FacebookException e4) {
                        arrayList.add(new k(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e4)));
                    } catch (JSONException e5) {
                        arrayList.add(new k(graphRequest2, httpURLConnection, new FacebookRequestError(httpURLConnection, e5)));
                    }
                }
                return arrayList;
            }
        }
        throw new FacebookException("Unexpected number of results");
    }

    static List<k> d(InputStream inputStream, HttpURLConnection httpURLConnection, j jVar) throws Throwable {
        String strC0 = x.c0(inputStream);
        com.facebook.internal.r.h(n.INCLUDE_RAW_RESPONSES, "Response", "Response (raw)\n  Size: %d\n  Response:\n%s\n", Integer.valueOf(strC0.length()), strC0);
        return e(strC0, httpURLConnection, jVar);
    }

    static List<k> e(String str, HttpURLConnection httpURLConnection, j jVar) throws JSONException, FacebookException, IOException {
        List<k> listC = c(httpURLConnection, jVar, new JSONTokener(str).nextValue());
        com.facebook.internal.r.h(n.REQUESTS, "Response", "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n", jVar.t(), Integer.valueOf(str.length()), listC);
        return listC;
    }

    static List<k> f(HttpURLConnection httpURLConnection, j jVar) {
        try {
            try {
                if (!h.t()) {
                    Log.e(f3900d, "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                    throw new FacebookException("GraphRequest can't be used when Facebook SDK isn't fully initialized");
                }
                InputStream errorStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
                List<k> listD = d(errorStream, httpURLConnection, jVar);
                x.h(errorStream);
                return listD;
            } catch (FacebookException e2) {
                com.facebook.internal.r.h(n.REQUESTS, "Response", "Response <Error>: %s", e2);
                List<k> listA = a(jVar, httpURLConnection, e2);
                x.h(null);
                return listA;
            } catch (Exception e3) {
                com.facebook.internal.r.h(n.REQUESTS, "Response", "Response <Error>: %s", e3);
                List<k> listA2 = a(jVar, httpURLConnection, new FacebookException(e3));
                x.h(null);
                return listA2;
            }
        } catch (Throwable th) {
            x.h(null);
            throw th;
        }
    }

    public final FacebookRequestError g() {
        return this.f3903c;
    }

    public final JSONObject h() {
        return this.f3902b;
    }

    public String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            Object[] objArr = new Object[1];
            HttpURLConnection httpURLConnection = this.f3901a;
            objArr[0] = Integer.valueOf(httpURLConnection != null ? httpURLConnection.getResponseCode() : 200);
            str = String.format(locale, "%d", objArr);
        } catch (IOException unused) {
            str = "unknown";
        }
        return "{Response:  responseCode: " + str + ", graphObject: " + this.f3902b + ", error: " + this.f3903c + "}";
    }

    k(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONArray jSONArray) {
        this(graphRequest, httpURLConnection, str, null, jSONArray, null);
    }

    k(GraphRequest graphRequest, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(graphRequest, httpURLConnection, null, null, null, facebookRequestError);
    }

    k(GraphRequest graphRequest, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        this.f3901a = httpURLConnection;
        this.f3902b = jSONObject;
        this.f3903c = facebookRequestError;
    }
}
