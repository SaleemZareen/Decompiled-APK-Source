package com.facebook;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import com.facebook.internal.v;
import com.facebook.internal.x;
import com.facebook.internal.y;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GraphRequest {
    public static final String n = "GraphRequest";
    private static final String o;
    private static String p;
    private static Pattern q = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    private static volatile String r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AccessToken f3679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f3680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONObject f3682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3684f;
    private boolean g;
    private Bundle h;
    private f i;
    private String j;
    private Object k;
    private String l;
    private boolean m;

    public static class ParcelableResourceWithMimeType<RESOURCE extends Parcelable> implements Parcelable {
        public static final Parcelable.Creator<ParcelableResourceWithMimeType> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String f3685f;
        private final RESOURCE g;

        static class a implements Parcelable.Creator<ParcelableResourceWithMimeType> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType createFromParcel(Parcel parcel) {
                return new ParcelableResourceWithMimeType(parcel, (a) null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ParcelableResourceWithMimeType[] newArray(int i) {
                return new ParcelableResourceWithMimeType[i];
            }
        }

        /* synthetic */ ParcelableResourceWithMimeType(Parcel parcel, a aVar) {
            this(parcel);
        }

        public String a() {
            return this.f3685f;
        }

        public RESOURCE b() {
            return this.g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f3685f);
            parcel.writeParcelable(this.g, i);
        }

        public ParcelableResourceWithMimeType(RESOURCE resource, String str) {
            this.f3685f = str;
            this.g = resource;
        }

        private ParcelableResourceWithMimeType(Parcel parcel) {
            this.f3685f = parcel.readString();
            this.g = (RESOURCE) parcel.readParcelable(com.facebook.h.e().getClassLoader());
        }
    }

    static class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f3686a;

        a(g gVar) {
            this.f3686a = gVar;
        }

        @Override // com.facebook.GraphRequest.f
        public void b(k kVar) {
            g gVar = this.f3686a;
            if (gVar != null) {
                gVar.a(kVar.h(), kVar);
            }
        }
    }

    class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f3687a;

        b(GraphRequest graphRequest, f fVar) {
            this.f3687a = fVar;
        }

        @Override // com.facebook.GraphRequest.f
        public void b(k kVar) {
            JSONObject jSONObjectH = kVar.h();
            JSONObject jSONObjectOptJSONObject = jSONObjectH != null ? jSONObjectH.optJSONObject("__debug__") : null;
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONArray("messages") : null;
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("message") : null;
                    String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("type") : null;
                    String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("link") : null;
                    if (strOptString != null && strOptString2 != null) {
                        n nVar = n.GRAPH_API_DEBUG_INFO;
                        if (strOptString2.equals("warning")) {
                            nVar = n.GRAPH_API_DEBUG_WARNING;
                        }
                        if (!x.O(strOptString3)) {
                            strOptString = strOptString + " Link: " + strOptString3;
                        }
                        com.facebook.internal.r.g(nVar, GraphRequest.n, strOptString);
                    }
                }
            }
            f fVar = this.f3687a;
            if (fVar != null) {
                fVar.b(kVar);
            }
        }
    }

    static class c implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f3688f;
        final /* synthetic */ com.facebook.j g;

        c(ArrayList arrayList, com.facebook.j jVar) {
            this.f3688f = arrayList;
            this.g = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (Pair pair : this.f3688f) {
                ((f) pair.first).b((k) pair.second);
            }
            Iterator<com.facebook.j.a> it = this.g.r().iterator();
            while (it.hasNext()) {
                it.next().a(this.g);
            }
        }
    }

    class d implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f3689a;

        d(GraphRequest graphRequest, ArrayList arrayList) {
            this.f3689a = arrayList;
        }

        @Override // com.facebook.GraphRequest.h
        public void a(String str, String str2) throws IOException {
            this.f3689a.add(String.format(Locale.US, "%s=%s", str, URLEncoder.encode(str2, "UTF-8")));
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final GraphRequest f3690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f3691b;

        public e(GraphRequest graphRequest, Object obj) {
            this.f3690a = graphRequest;
            this.f3691b = obj;
        }

        public GraphRequest a() {
            return this.f3690a;
        }

        public Object b() {
            return this.f3691b;
        }
    }

    public interface f {
        void b(k kVar);
    }

    public interface g {
        void a(JSONObject jSONObject, k kVar);
    }

    private interface h {
        void a(String str, String str2) throws IOException;
    }

    public interface i extends f {
        void a(long j, long j2);
    }

    private static class j implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutputStream f3692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.facebook.internal.r f3693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3694c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3695d;

        public j(OutputStream outputStream, com.facebook.internal.r rVar, boolean z) {
            this.f3695d = false;
            this.f3692a = outputStream;
            this.f3693b = rVar;
            this.f3695d = z;
        }

        private RuntimeException b() {
            return new IllegalArgumentException("value is not a supported type.");
        }

        @Override // com.facebook.GraphRequest.h
        public void a(String str, String str2) throws IOException {
            f(str, null, null);
            i("%s", str2);
            k();
            com.facebook.internal.r rVar = this.f3693b;
            if (rVar != null) {
                rVar.c("    " + str, str2);
            }
        }

        public void c(String str, Object... objArr) throws IOException {
            if (this.f3695d) {
                this.f3692a.write(URLEncoder.encode(String.format(Locale.US, str, objArr), "UTF-8").getBytes());
                return;
            }
            if (this.f3694c) {
                this.f3692a.write("--".getBytes());
                this.f3692a.write(GraphRequest.o.getBytes());
                this.f3692a.write("\r\n".getBytes());
                this.f3694c = false;
            }
            this.f3692a.write(String.format(str, objArr).getBytes());
        }

        public void d(String str, Bitmap bitmap) throws IOException {
            f(str, str, "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, this.f3692a);
            i(BuildConfig.FLAVOR, new Object[0]);
            k();
            com.facebook.internal.r rVar = this.f3693b;
            if (rVar != null) {
                rVar.c("    " + str, "<Image>");
            }
        }

        public void e(String str, byte[] bArr) throws IOException {
            f(str, str, "content/unknown");
            this.f3692a.write(bArr);
            i(BuildConfig.FLAVOR, new Object[0]);
            k();
            com.facebook.internal.r rVar = this.f3693b;
            if (rVar != null) {
                rVar.c("    " + str, String.format(Locale.ROOT, "<Data: %d>", Integer.valueOf(bArr.length)));
            }
        }

        public void f(String str, String str2, String str3) throws IOException {
            if (this.f3695d) {
                this.f3692a.write(String.format("%s=", str).getBytes());
                return;
            }
            c("Content-Disposition: form-data; name=\"%s\"", str);
            if (str2 != null) {
                c("; filename=\"%s\"", str2);
            }
            i(BuildConfig.FLAVOR, new Object[0]);
            if (str3 != null) {
                i("%s: %s", "Content-Type", str3);
            }
            i(BuildConfig.FLAVOR, new Object[0]);
        }

        public void g(String str, Uri uri, String str2) throws IOException {
            int iM;
            if (str2 == null) {
                str2 = "content/unknown";
            }
            f(str, str, str2);
            if (this.f3692a instanceof q) {
                ((q) this.f3692a).b(x.u(uri));
                iM = 0;
            } else {
                iM = x.m(com.facebook.h.e().getContentResolver().openInputStream(uri), this.f3692a) + 0;
            }
            i(BuildConfig.FLAVOR, new Object[0]);
            k();
            com.facebook.internal.r rVar = this.f3693b;
            if (rVar != null) {
                rVar.c("    " + str, String.format(Locale.ROOT, "<Data: %d>", Integer.valueOf(iM)));
            }
        }

        public void h(String str, ParcelFileDescriptor parcelFileDescriptor, String str2) throws IOException {
            int iM;
            if (str2 == null) {
                str2 = "content/unknown";
            }
            f(str, str, str2);
            OutputStream outputStream = this.f3692a;
            if (outputStream instanceof q) {
                ((q) outputStream).b(parcelFileDescriptor.getStatSize());
                iM = 0;
            } else {
                iM = x.m(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.f3692a) + 0;
            }
            i(BuildConfig.FLAVOR, new Object[0]);
            k();
            com.facebook.internal.r rVar = this.f3693b;
            if (rVar != null) {
                rVar.c("    " + str, String.format(Locale.ROOT, "<Data: %d>", Integer.valueOf(iM)));
            }
        }

        public void i(String str, Object... objArr) throws IOException {
            c(str, objArr);
            if (this.f3695d) {
                return;
            }
            c("\r\n", new Object[0]);
        }

        public void j(String str, Object obj, GraphRequest graphRequest) throws IOException {
            Closeable closeable = this.f3692a;
            if (closeable instanceof s) {
                ((s) closeable).a(graphRequest);
            }
            if (GraphRequest.I(obj)) {
                a(str, GraphRequest.M(obj));
                return;
            }
            if (obj instanceof Bitmap) {
                d(str, (Bitmap) obj);
                return;
            }
            if (obj instanceof byte[]) {
                e(str, (byte[]) obj);
                return;
            }
            if (obj instanceof Uri) {
                g(str, (Uri) obj, null);
                return;
            }
            if (obj instanceof ParcelFileDescriptor) {
                h(str, (ParcelFileDescriptor) obj, null);
                return;
            }
            if (!(obj instanceof ParcelableResourceWithMimeType)) {
                throw b();
            }
            ParcelableResourceWithMimeType parcelableResourceWithMimeType = (ParcelableResourceWithMimeType) obj;
            Parcelable parcelableB = parcelableResourceWithMimeType.b();
            String strA = parcelableResourceWithMimeType.a();
            if (parcelableB instanceof ParcelFileDescriptor) {
                h(str, (ParcelFileDescriptor) parcelableB, strA);
            } else {
                if (!(parcelableB instanceof Uri)) {
                    throw b();
                }
                g(str, (Uri) parcelableB, strA);
            }
        }

        public void k() throws IOException {
            if (this.f3695d) {
                this.f3692a.write("&".getBytes());
            } else {
                i("--%s", GraphRequest.o);
            }
        }

        public void l(String str, JSONArray jSONArray, Collection<GraphRequest> collection) throws JSONException, IOException {
            Closeable closeable = this.f3692a;
            if (!(closeable instanceof s)) {
                a(str, jSONArray.toString());
                return;
            }
            s sVar = (s) closeable;
            f(str, null, null);
            c("[", new Object[0]);
            int i = 0;
            for (GraphRequest graphRequest : collection) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                sVar.a(graphRequest);
                if (i > 0) {
                    c(",%s", jSONObject.toString());
                } else {
                    c("%s", jSONObject.toString());
                }
                i++;
            }
            c("]", new Object[0]);
            com.facebook.internal.r rVar = this.f3693b;
            if (rVar != null) {
                rVar.c("    " + str, jSONArray.toString());
            }
        }
    }

    static {
        char[] charArray = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        for (int i2 = 0; i2 < iNextInt; i2++) {
            sb.append(charArray[secureRandom.nextInt(charArray.length)]);
        }
        o = sb.toString();
    }

    public GraphRequest() {
        this(null, null, null, null, null);
    }

    private static String C() {
        if (r == null) {
            r = String.format("%s.%s", "FBAndroidSDK", "5.15.3");
            String strA = com.facebook.internal.p.a();
            if (!x.O(strA)) {
                r = String.format(Locale.ROOT, "%s/%s", r, strA);
            }
        }
        return r;
    }

    private static boolean E(com.facebook.j jVar) {
        Iterator<com.facebook.j.a> it = jVar.r().iterator();
        while (it.hasNext()) {
            if (it.next() instanceof com.facebook.j.b) {
                return true;
            }
        }
        Iterator<GraphRequest> it2 = jVar.iterator();
        while (it2.hasNext()) {
            if (it2.next().s() instanceof i) {
                return true;
            }
        }
        return false;
    }

    private static boolean F(com.facebook.j jVar) {
        for (GraphRequest graphRequest : jVar) {
            Iterator<String> it = graphRequest.h.keySet().iterator();
            while (it.hasNext()) {
                if (H(graphRequest.h.get(it.next()))) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean G(String str) {
        Matcher matcher = q.matcher(str);
        if (matcher.matches()) {
            str = matcher.group(1);
        }
        return str.startsWith("me/") || str.startsWith("/me/");
    }

    private static boolean H(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof ParcelableResourceWithMimeType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean I(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static GraphRequest J(AccessToken accessToken, String str, f fVar) {
        return new GraphRequest(accessToken, str, null, null, fVar);
    }

    public static GraphRequest K(AccessToken accessToken, g gVar) {
        return new GraphRequest(accessToken, "me", null, null, new a(gVar));
    }

    public static GraphRequest L(AccessToken accessToken, String str, JSONObject jSONObject, f fVar) {
        GraphRequest graphRequest = new GraphRequest(accessToken, str, null, l.POST, fVar);
        graphRequest.Y(jSONObject);
        return graphRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String M(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (obj instanceof Date) {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format(obj);
        }
        throw new IllegalArgumentException("Unsupported parameter type.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    private static void N(JSONObject jSONObject, String str, h hVar) throws IOException {
        boolean z;
        if (G(str)) {
            int iIndexOf = str.indexOf(":");
            int iIndexOf2 = str.indexOf("?");
            if (iIndexOf <= 3 || (iIndexOf2 != -1 && iIndexOf >= iIndexOf2)) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            O(next, jSONObject.opt(next), hVar, z && next.equalsIgnoreCase("image"));
        }
    }

    private static void O(String str, Object obj, h hVar, boolean z) throws IOException {
        Class<?> cls = obj.getClass();
        if (JSONObject.class.isAssignableFrom(cls)) {
            JSONObject jSONObject = (JSONObject) obj;
            if (z) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    O(String.format("%s[%s]", str, next), jSONObject.opt(next), hVar, z);
                }
                return;
            }
            if (jSONObject.has("id")) {
                O(str, jSONObject.optString("id"), hVar, z);
                return;
            } else if (jSONObject.has("url")) {
                O(str, jSONObject.optString("url"), hVar, z);
                return;
            } else {
                if (jSONObject.has("fbsdk:create_object")) {
                    O(str, jSONObject.toString(), hVar, z);
                    return;
                }
                return;
            }
        }
        if (JSONArray.class.isAssignableFrom(cls)) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                O(String.format(Locale.ROOT, "%s[%d]", str, Integer.valueOf(i2)), jSONArray.opt(i2), hVar, z);
            }
            return;
        }
        if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
            hVar.a(str, obj.toString());
        } else if (Date.class.isAssignableFrom(cls)) {
            hVar.a(str, new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj));
        }
    }

    private static void P(com.facebook.j jVar, com.facebook.internal.r rVar, int i2, URL url, OutputStream outputStream, boolean z) throws JSONException, IOException {
        j jVar2 = new j(outputStream, rVar, z);
        if (i2 != 1) {
            String strR = r(jVar);
            if (x.O(strR)) {
                throw new FacebookException("App ID was not specified at the request or Settings.");
            }
            jVar2.a("batch_app_id", strR);
            HashMap map = new HashMap();
            T(jVar2, jVar, map);
            if (rVar != null) {
                rVar.a("  Attachments:\n");
            }
            R(map, jVar2);
            return;
        }
        GraphRequest graphRequestN = jVar.get(0);
        HashMap map2 = new HashMap();
        for (String str : graphRequestN.h.keySet()) {
            Object obj = graphRequestN.h.get(str);
            if (H(obj)) {
                map2.put(str, new e(graphRequestN, obj));
            }
        }
        if (rVar != null) {
            rVar.a("  Parameters:\n");
        }
        S(graphRequestN.h, jVar2, graphRequestN);
        if (rVar != null) {
            rVar.a("  Attachments:\n");
        }
        R(map2, jVar2);
        JSONObject jSONObject = graphRequestN.f3682d;
        if (jSONObject != null) {
            N(jSONObject, url.getPath(), jVar2);
        }
    }

    static void Q(com.facebook.j jVar, List<k> list) {
        int size = jVar.size();
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < size; i2++) {
            GraphRequest graphRequestN = jVar.get(i2);
            if (graphRequestN.i != null) {
                arrayList.add(new Pair(graphRequestN.i, list.get(i2)));
            }
        }
        if (arrayList.size() > 0) {
            c cVar = new c(arrayList, jVar);
            Handler handlerQ = jVar.q();
            if (handlerQ == null) {
                cVar.run();
            } else {
                handlerQ.post(cVar);
            }
        }
    }

    private static void R(Map<String, e> map, j jVar) throws IOException {
        for (String str : map.keySet()) {
            e eVar = map.get(str);
            if (H(eVar.b())) {
                jVar.j(str, eVar.b(), eVar.a());
            }
        }
    }

    private static void S(Bundle bundle, j jVar, GraphRequest graphRequest) throws IOException {
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (I(obj)) {
                jVar.j(str, obj, graphRequest);
            }
        }
    }

    private static void T(j jVar, Collection<GraphRequest> collection, Map<String, e> map) throws JSONException, IOException {
        JSONArray jSONArray = new JSONArray();
        Iterator<GraphRequest> it = collection.iterator();
        while (it.hasNext()) {
            it.next().U(jSONArray, map);
        }
        jVar.l("batch", jSONArray, collection);
    }

    private void U(JSONArray jSONArray, Map<String, e> map) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        String str = this.f3683e;
        if (str != null) {
            jSONObject.put("name", str);
            jSONObject.put("omit_response_on_success", this.g);
        }
        String str2 = this.f3684f;
        if (str2 != null) {
            jSONObject.put("depends_on", str2);
        }
        String strZ = z();
        jSONObject.put("relative_url", strZ);
        jSONObject.put("method", this.f3680b);
        AccessToken accessToken = this.f3679a;
        if (accessToken != null) {
            com.facebook.internal.r.j(accessToken.q());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.h.keySet().iterator();
        while (it.hasNext()) {
            Object obj = this.h.get(it.next());
            if (H(obj)) {
                String str3 = String.format(Locale.ROOT, "%s%d", "file", Integer.valueOf(map.size()));
                arrayList.add(str3);
                map.put(str3, new e(this, obj));
            }
        }
        if (!arrayList.isEmpty()) {
            jSONObject.put("attached_files", TextUtils.join(",", arrayList));
        }
        if (this.f3682d != null) {
            ArrayList arrayList2 = new ArrayList();
            N(this.f3682d, strZ, new d(this, arrayList2));
            jSONObject.put("body", TextUtils.join("&", arrayList2));
        }
        jSONArray.put(jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cc  */
    static final void V(com.facebook.j jVar, HttpURLConnection httpURLConnection) throws Throwable {
        OutputStream rVar;
        com.facebook.internal.r rVar2 = new com.facebook.internal.r(n.REQUESTS, "Request");
        int size = jVar.size();
        boolean zF = F(jVar);
        l lVar = size == 1 ? jVar.get(0).f3680b : l.POST;
        httpURLConnection.setRequestMethod(lVar.name());
        X(httpURLConnection, zF);
        URL url = httpURLConnection.getURL();
        rVar2.a("Request:\n");
        rVar2.c("Id", jVar.t());
        rVar2.c("URL", url);
        rVar2.c("Method", httpURLConnection.getRequestMethod());
        rVar2.c("User-Agent", httpURLConnection.getRequestProperty("User-Agent"));
        rVar2.c("Content-Type", httpURLConnection.getRequestProperty("Content-Type"));
        httpURLConnection.setConnectTimeout(jVar.x());
        httpURLConnection.setReadTimeout(jVar.x());
        if (!(lVar == l.POST)) {
            rVar2.d();
            return;
        }
        httpURLConnection.setDoOutput(true);
        OutputStream gZIPOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
            if (zF) {
                try {
                    gZIPOutputStream = new GZIPOutputStream(bufferedOutputStream);
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = bufferedOutputStream;
                    if (gZIPOutputStream != null) {
                        gZIPOutputStream.close();
                    }
                    throw th;
                }
            } else {
                gZIPOutputStream = bufferedOutputStream;
            }
            if (E(jVar)) {
                q qVar = new q(jVar.q());
                P(jVar, null, size, url, qVar, zF);
                rVar = new r(gZIPOutputStream, jVar, qVar.f(), qVar.d());
            } else {
                rVar = gZIPOutputStream;
            }
            try {
                P(jVar, rVar2, size, url, rVar, zF);
                rVar.close();
                rVar2.d();
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream = rVar;
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static void X(HttpURLConnection httpURLConnection, boolean z) {
        if (!z) {
            httpURLConnection.setRequestProperty("Content-Type", x());
        } else {
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        }
    }

    private void d() {
        if (this.f3679a != null) {
            if (!this.h.containsKey("access_token")) {
                String strQ = this.f3679a.q();
                com.facebook.internal.r.j(strQ);
                this.h.putString("access_token", strQ);
            }
        } else if (!this.m && !this.h.containsKey("access_token")) {
            String strF = com.facebook.h.f();
            String strK = com.facebook.h.k();
            if (x.O(strF) || x.O(strK)) {
                x.T(n, "Warning: Request without access token missing application ID or client token.");
            } else {
                this.h.putString("access_token", strF + "|" + strK);
            }
        }
        this.h.putString("sdk", "android");
        this.h.putString("format", "json");
        if (com.facebook.h.w(n.GRAPH_API_DEBUG_INFO)) {
            this.h.putString("debug", "info");
        } else if (com.facebook.h.w(n.GRAPH_API_DEBUG_WARNING)) {
            this.h.putString("debug", "warning");
        }
    }

    static final boolean d0(GraphRequest graphRequest) {
        String strD = graphRequest.D();
        if (x.O(strD)) {
            return true;
        }
        if (strD.startsWith("v")) {
            strD = strD.substring(1);
        }
        String[] strArrSplit = strD.split("\\.");
        if (strArrSplit.length < 2 || Integer.parseInt(strArrSplit[0]) <= 2) {
            return Integer.parseInt(strArrSplit[0]) >= 2 && Integer.parseInt(strArrSplit[1]) >= 4;
        }
        return true;
    }

    private String e(String str, Boolean bool) {
        if (!bool.booleanValue() && this.f3680b == l.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.h.keySet()) {
            Object obj = this.h.get(str2);
            if (obj == null) {
                obj = BuildConfig.FLAVOR;
            }
            if (I(obj)) {
                builderBuildUpon.appendQueryParameter(str2, M(obj).toString());
            } else if (this.f3680b == l.GET) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unsupported parameter type for GET request: %s", obj.getClass().getSimpleName()));
            }
        }
        return builderBuildUpon.toString();
    }

    public static HttpURLConnection e0(com.facebook.j jVar) {
        f0(jVar);
        try {
            HttpURLConnection httpURLConnectionF = null;
            try {
                httpURLConnectionF = f(jVar.size() == 1 ? new URL(jVar.get(0).B()) : new URL(v.c()));
                V(jVar, httpURLConnectionF);
                return httpURLConnectionF;
            } catch (IOException | JSONException e2) {
                x.n(httpURLConnectionF);
                throw new FacebookException("could not construct request body", e2);
            }
        } catch (MalformedURLException e3) {
            throw new FacebookException("could not construct URL for request", e3);
        }
    }

    private static HttpURLConnection f(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        httpURLConnection.setRequestProperty("User-Agent", C());
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    static final void f0(com.facebook.j jVar) {
        for (GraphRequest graphRequest : jVar) {
            if (l.GET.equals(graphRequest.w()) && d0(graphRequest)) {
                Bundle bundleY = graphRequest.y();
                if (!bundleY.containsKey("fields") || x.O(bundleY.getString("fields"))) {
                    com.facebook.internal.r.f(n.DEVELOPER_ERRORS, 5, "Request", "starting with Graph API v2.4, GET requests for /%s should contain an explicit \"fields\" parameter.", graphRequest.u());
                }
            }
        }
    }

    public static k h(GraphRequest graphRequest) {
        List<k> listL = l(graphRequest);
        if (listL == null || listL.size() != 1) {
            throw new FacebookException("invalid state: expected a single response");
        }
        return listL.get(0);
    }

    public static List<k> j(com.facebook.j jVar) {
        y.h(jVar, "requests");
        try {
            try {
                HttpURLConnection httpURLConnectionE0 = e0(jVar);
                List<k> listP = p(httpURLConnectionE0, jVar);
                x.n(httpURLConnectionE0);
                return listP;
            } catch (Exception e2) {
                List<k> listA = k.a(jVar.w(), null, new FacebookException(e2));
                Q(jVar, listA);
                x.n(null);
                return listA;
            }
        } catch (Throwable th) {
            x.n(null);
            throw th;
        }
    }

    public static List<k> k(Collection<GraphRequest> collection) {
        return j(new com.facebook.j(collection));
    }

    public static List<k> l(GraphRequest... graphRequestArr) {
        y.i(graphRequestArr, "requests");
        return k(Arrays.asList(graphRequestArr));
    }

    public static com.facebook.i m(com.facebook.j jVar) {
        y.h(jVar, "requests");
        com.facebook.i iVar = new com.facebook.i(jVar);
        iVar.executeOnExecutor(com.facebook.h.m(), new Void[0]);
        return iVar;
    }

    public static com.facebook.i n(Collection<GraphRequest> collection) {
        return m(new com.facebook.j(collection));
    }

    public static com.facebook.i o(GraphRequest... graphRequestArr) {
        y.i(graphRequestArr, "requests");
        return n(Arrays.asList(graphRequestArr));
    }

    public static List<k> p(HttpURLConnection httpURLConnection, com.facebook.j jVar) {
        List<k> listF = k.f(httpURLConnection, jVar);
        x.n(httpURLConnection);
        int size = jVar.size();
        if (size != listF.size()) {
            throw new FacebookException(String.format(Locale.US, "Received %d responses while expecting %d", Integer.valueOf(listF.size()), Integer.valueOf(size)));
        }
        Q(jVar, listF);
        com.facebook.b.h().f();
        return listF;
    }

    private static String r(com.facebook.j jVar) {
        String strF;
        if (!x.O(jVar.o())) {
            return jVar.o();
        }
        Iterator<GraphRequest> it = jVar.iterator();
        while (it.hasNext()) {
            AccessToken accessToken = it.next().f3679a;
            if (accessToken != null && (strF = accessToken.f()) != null) {
                return strF;
            }
        }
        return !x.O(p) ? p : com.facebook.h.f();
    }

    private String v() {
        return q.matcher(this.f3681c).matches() ? this.f3681c : String.format("%s/%s", this.l, this.f3681c);
    }

    private static String x() {
        return String.format("multipart/form-data; boundary=%s", o);
    }

    public final Object A() {
        return this.k;
    }

    final String B() {
        String str;
        String str2 = this.j;
        if (str2 != null) {
            return str2.toString();
        }
        String str3 = String.format("%s/%s", (w() == l.POST && (str = this.f3681c) != null && str.endsWith("/videos")) ? v.d() : v.c(), v());
        d();
        return e(str3, Boolean.FALSE);
    }

    public final String D() {
        return this.l;
    }

    public final void W(f fVar) {
        if (com.facebook.h.w(n.GRAPH_API_DEBUG_INFO) || com.facebook.h.w(n.GRAPH_API_DEBUG_WARNING)) {
            this.i = new b(this, fVar);
        } else {
            this.i = fVar;
        }
    }

    public final void Y(JSONObject jSONObject) {
        this.f3682d = jSONObject;
    }

    public final void Z(l lVar) {
        if (this.j != null && lVar != l.GET) {
            throw new FacebookException("Can't change HTTP method on request with overridden URL.");
        }
        if (lVar == null) {
            lVar = l.GET;
        }
        this.f3680b = lVar;
    }

    public final void a0(Bundle bundle) {
        this.h = bundle;
    }

    public final void b0(boolean z) {
        this.m = z;
    }

    public final void c0(Object obj) {
        this.k = obj;
    }

    public final k g() {
        return h(this);
    }

    public final com.facebook.i i() {
        return o(this);
    }

    public final AccessToken q() {
        return this.f3679a;
    }

    public final f s() {
        return this.i;
    }

    public final JSONObject t() {
        return this.f3682d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{Request: ");
        sb.append(" accessToken: ");
        Object obj = this.f3679a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.f3681c);
        sb.append(", graphObject: ");
        sb.append(this.f3682d);
        sb.append(", httpMethod: ");
        sb.append(this.f3680b);
        sb.append(", parameters: ");
        sb.append(this.h);
        sb.append("}");
        return sb.toString();
    }

    public final String u() {
        return this.f3681c;
    }

    public final l w() {
        return this.f3680b;
    }

    public final Bundle y() {
        return this.h;
    }

    final String z() {
        if (this.j != null) {
            throw new FacebookException("Can't override URL for a batch request");
        }
        String str = String.format("%s/%s", v.c(), v());
        d();
        Uri uri = Uri.parse(e(str, Boolean.TRUE));
        return String.format("%s?%s", uri.getPath(), uri.getQuery());
    }

    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, l lVar, f fVar) {
        this(accessToken, str, bundle, lVar, fVar, null);
    }

    public GraphRequest(AccessToken accessToken, String str, Bundle bundle, l lVar, f fVar, String str2) {
        this.g = true;
        this.m = false;
        this.f3679a = accessToken;
        this.f3681c = str;
        this.l = str2;
        W(fVar);
        Z(lVar);
        if (bundle != null) {
            this.h = new Bundle(bundle);
        } else {
            this.h = new Bundle();
        }
        if (this.l == null) {
            this.l = com.facebook.h.o();
        }
    }
}
