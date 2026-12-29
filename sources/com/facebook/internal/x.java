package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: Utility.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f3869a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f3870b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f3871c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f3872d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f3873e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f3874f = "";
    private static String g = "NoCarrier";

    /* JADX INFO: compiled from: Utility.java */
    static class a implements GraphRequest.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f3875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3876b;

        a(c cVar, String str) {
            this.f3875a = cVar;
            this.f3876b = str;
        }

        @Override // com.facebook.GraphRequest.f
        public void b(com.facebook.k kVar) {
            if (kVar.g() != null) {
                this.f3875a.a(kVar.g().f());
            } else {
                u.b(this.f3876b, kVar.h());
                this.f3875a.b(kVar.h());
            }
        }
    }

    /* JADX INFO: compiled from: Utility.java */
    static class b implements FilenameFilter {
        b() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return Pattern.matches("cpu[0-9]+", str);
        }
    }

    /* JADX INFO: compiled from: Utility.java */
    public interface c {
        void a(FacebookException facebookException);

        void b(JSONObject jSONObject);
    }

    /* JADX INFO: compiled from: Utility.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<String> f3877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<String> f3878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<String> f3879c;

        public d(List<String> list, List<String> list2, List<String> list3) {
            this.f3877a = list;
            this.f3878b = list2;
            this.f3879c = list3;
        }

        public List<String> a() {
            return this.f3878b;
        }

        public List<String> b() {
            return this.f3879c;
        }

        public List<String> c() {
            return this.f3877a;
        }
    }

    public static Method A(String str, String str2, Class<?>... clsArr) {
        try {
            return z(Class.forName(str), str2, clsArr);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static Locale B() {
        try {
            return com.facebook.h.e().getResources().getConfiguration().locale;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object C(JSONObject jSONObject, String str, String str2) throws JSONException {
        Object objOpt = jSONObject.opt(str);
        if (objOpt != null && (objOpt instanceof String)) {
            objOpt = new JSONTokener((String) objOpt).nextValue();
        }
        if (objOpt == null || (objOpt instanceof JSONObject) || (objOpt instanceof JSONArray)) {
            return objOpt;
        }
        if (str2 == null) {
            throw new FacebookException("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, objOpt);
        return jSONObject2;
    }

    public static d D(JSONObject jSONObject) throws JSONException {
        String strOptString;
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        ArrayList arrayList2 = new ArrayList(jSONArray.length());
        ArrayList arrayList3 = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            String strOptString2 = jSONObjectOptJSONObject.optString("permission");
            if (strOptString2 != null && !strOptString2.equals("installed") && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                if (strOptString.equals("granted")) {
                    arrayList.add(strOptString2);
                } else if (strOptString.equals("declined")) {
                    arrayList2.add(strOptString2);
                } else if (strOptString.equals("expired")) {
                    arrayList3.add(strOptString2);
                }
            }
        }
        return new d(arrayList, arrayList2, arrayList3);
    }

    private static String E(MessageDigest messageDigest, byte[] bArr) {
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArrDigest) {
            sb.append(Integer.toHexString((b2 >> 4) & 15));
            sb.append(Integer.toHexString((b2 >> 0) & 15));
        }
        return sb.toString();
    }

    private static String F(String str, String str2) {
        return G(str, str2.getBytes());
    }

    private static String G(String str, byte[] bArr) {
        try {
            return E(MessageDigest.getInstance(str), bArr);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static Object H(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean I() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(String.format("fb%s://applinks", com.facebook.h.f())));
            Context contextE = com.facebook.h.e();
            PackageManager packageManager = contextE.getPackageManager();
            String packageName = contextE.getPackageName();
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 65536).iterator();
            while (it.hasNext()) {
                if (packageName.equals(it.next().activityInfo.packageName)) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean J(Context context) {
        AutofillManager autofillManager;
        return Build.VERSION.SDK_INT >= 26 && (autofillManager = (AutofillManager) context.getSystemService(AutofillManager.class)) != null && autofillManager.isAutofillSupported() && autofillManager.isEnabled();
    }

    public static boolean K(Context context) {
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String str = Build.DEVICE;
        return str != null && str.matches(".+_cheets|cheets_.+");
    }

    public static boolean L(Uri uri) {
        return uri != null && "content".equalsIgnoreCase(uri.getScheme());
    }

    public static boolean M(AccessToken accessToken) {
        return accessToken != null && accessToken.equals(AccessToken.g());
    }

    public static boolean N(Uri uri) {
        return uri != null && "file".equalsIgnoreCase(uri.getScheme());
    }

    public static boolean O(String str) {
        return str == null || str.length() == 0;
    }

    public static <T> boolean P(Collection<T> collection) {
        return collection == null || collection.size() == 0;
    }

    public static boolean Q(Uri uri) {
        return uri != null && ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()) || "fbstaging".equalsIgnoreCase(uri.getScheme()));
    }

    public static List<String> R(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }

    public static void S(String str, Exception exc) {
        if (!com.facebook.h.s() || str == null || exc == null) {
            return;
        }
        Log.d(str, exc.getClass().getSimpleName() + ": " + exc.getMessage());
    }

    public static void T(String str, String str2) {
        if (!com.facebook.h.s() || str == null || str2 == null) {
            return;
        }
        Log.d(str, str2);
    }

    public static void U(String str, String str2, Throwable th) {
        if (!com.facebook.h.s() || O(str)) {
            return;
        }
        Log.d(str, str2, th);
    }

    public static String V(Map<String, String> map) {
        if (map.isEmpty()) {
            return BuildConfig.FLAVOR;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public static String W(String str) {
        return F("MD5", str);
    }

    public static boolean X(Context context) {
        return J(context);
    }

    public static Bundle Y(String str) {
        Bundle bundle = new Bundle();
        if (!O(str)) {
            for (String str2 : str.split("&")) {
                String[] strArrSplit = str2.split("=");
                try {
                    if (strArrSplit.length == 2) {
                        bundle.putString(URLDecoder.decode(strArrSplit[0], "UTF-8"), URLDecoder.decode(strArrSplit[1], "UTF-8"));
                    } else if (strArrSplit.length == 1) {
                        bundle.putString(URLDecoder.decode(strArrSplit[0], "UTF-8"), BuildConfig.FLAVOR);
                    }
                } catch (UnsupportedEncodingException e2) {
                    S("FacebookSDK", e2);
                }
            }
        }
        return bundle;
    }

    public static boolean Z(Bundle bundle, String str, Object obj) {
        if (obj == null) {
            bundle.remove(str);
            return true;
        }
        if (obj instanceof Boolean) {
            bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            return true;
        }
        if (obj instanceof boolean[]) {
            bundle.putBooleanArray(str, (boolean[]) obj);
            return true;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
            return true;
        }
        if (obj instanceof double[]) {
            bundle.putDoubleArray(str, (double[]) obj);
            return true;
        }
        if (obj instanceof Integer) {
            bundle.putInt(str, ((Integer) obj).intValue());
            return true;
        }
        if (obj instanceof int[]) {
            bundle.putIntArray(str, (int[]) obj);
            return true;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return true;
        }
        if (obj instanceof long[]) {
            bundle.putLongArray(str, (long[]) obj);
            return true;
        }
        if (obj instanceof String) {
            bundle.putString(str, (String) obj);
            return true;
        }
        if (obj instanceof JSONArray) {
            bundle.putString(str, obj.toString());
            return true;
        }
        if (!(obj instanceof JSONObject)) {
            return false;
        }
        bundle.putString(str, obj.toString());
        return true;
    }

    public static Map<String, String> a(String str) {
        if (str.isEmpty()) {
            return new HashMap();
        }
        try {
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static void a0(Bundle bundle, String str, String str2) {
        if (O(str2)) {
            return;
        }
        bundle.putString(str, str2);
    }

    public static <T> boolean b(T t, T t2) {
        if (t == null) {
            return t2 == null;
        }
        return t.equals(t2);
    }

    public static void b0(Bundle bundle, String str, Uri uri) {
        if (uri != null) {
            a0(bundle, str, uri.toString());
        }
    }

    public static <T> List<T> c(T... tArr) {
        ArrayList arrayList = new ArrayList();
        for (T t : tArr) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static String c0(InputStream inputStream) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb = new StringBuilder();
                    char[] cArr = new char[RecyclerView.l.FLAG_MOVED];
                    while (true) {
                        int i = inputStreamReader.read(cArr);
                        if (i == -1) {
                            String string = sb.toString();
                            h(bufferedInputStream);
                            h(inputStreamReader);
                            return string;
                        }
                        sb.append(cArr, 0, i);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    h(bufferedInputStream);
                    h(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            bufferedInputStream = null;
            th = th4;
            inputStreamReader = null;
        }
    }

    public static JSONObject d(String str) {
        JSONObject jSONObjectA = u.a(str);
        if (jSONObjectA != null) {
            return jSONObjectA;
        }
        com.facebook.k kVarG = w(str).g();
        if (kVarG.g() != null) {
            return null;
        }
        return kVarG.h();
    }

    public static Map<String, String> d0(Parcel parcel) {
        int i = parcel.readInt();
        if (i < 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < i; i2++) {
            map.put(parcel.readString(), parcel.readString());
        }
        return map;
    }

    public static Uri e(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        return builder.build();
    }

    private static void e0() {
        try {
            if (o()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f3872d = ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
            }
            f3872d = j(f3872d);
        } catch (Exception unused) {
        }
    }

    private static void f(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        for (String str2 : cookie.split(";")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length > 0) {
                cookieManager.setCookie(str, strArrSplit[0].trim() + "=;expires=Sat, 1 Jan 2000 00:00:01 UTC;");
            }
        }
        cookieManager.removeExpiredCookie();
    }

    private static int f0() {
        int i = f3869a;
        if (i > 0) {
            return i;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new b());
            if (fileArrListFiles != null) {
                f3869a = fileArrListFiles.length;
            }
        } catch (Exception unused) {
        }
        if (f3869a <= 0) {
            f3869a = Math.max(Runtime.getRuntime().availableProcessors(), 1);
        }
        return f3869a;
    }

    public static void g(Context context) {
        f(context, "facebook.com");
        f(context, ".facebook.com");
        f(context, "https://facebook.com");
        f(context, "https://.facebook.com");
    }

    private static void g0(Context context) {
        if (g.equals("NoCarrier")) {
            try {
                g = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            } catch (Exception unused) {
            }
        }
    }

    public static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static void h0(Context context) {
        if (f3870b == -1 || System.currentTimeMillis() - f3870b >= 1800000) {
            f3870b = System.currentTimeMillis();
            i0();
            g0(context);
            j0();
            e0();
        }
    }

    public static String i(String str, String str2) {
        return O(str) ? str2 : str;
    }

    private static void i0() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            f3873e = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
            f3874f = timeZone.getID();
        } catch (AssertionError | Exception unused) {
        }
    }

    private static long j(double d2) {
        return Math.round(d2 / 1.073741824E9d);
    }

    private static void j0() {
        try {
            if (o()) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                f3871c = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            }
            f3871c = j(f3871c);
        } catch (Exception unused) {
        }
    }

    public static List<String> k(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static void k0(Runnable runnable) {
        try {
            com.facebook.h.m().execute(runnable);
        } catch (Exception unused) {
        }
    }

    public static Map<String, String> l(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (strOptString != null) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    public static void l0(JSONObject jSONObject, com.facebook.internal.a aVar, String str, boolean z) throws JSONException {
        jSONObject.put("anon_id", str);
        jSONObject.put("application_tracking_enabled", !z);
        if (aVar != null) {
            if (aVar.g() != null) {
                jSONObject.put("attribution", aVar.g());
            }
            if (aVar.b() != null) {
                jSONObject.put("advertiser_id", aVar.b());
                jSONObject.put("advertiser_tracking_enabled", !aVar.k());
            }
            if (!aVar.k()) {
                String strD = com.facebook.v.p.d();
                if (!strD.isEmpty()) {
                    jSONObject.put("ud", strD);
                }
            }
            if (aVar.f() != null) {
                jSONObject.put("installer_package", aVar.f());
            }
        }
    }

    public static int m(InputStream inputStream, OutputStream outputStream) throws Throwable {
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[8192];
                int i = 0;
                while (true) {
                    int i2 = bufferedInputStream2.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    outputStream.write(bArr, 0, i2);
                    i += i2;
                }
                bufferedInputStream2.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                return i;
            } catch (Throwable th) {
                th = th;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void m0(JSONObject jSONObject, Context context) throws JSONException {
        String str;
        Locale locale;
        int i;
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("a2");
        h0(context);
        String packageName = context.getPackageName();
        int i2 = 0;
        int i3 = -1;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            i3 = packageInfo.versionCode;
            str = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str = BuildConfig.FLAVOR;
        }
        jSONArray.put(packageName);
        jSONArray.put(i3);
        jSONArray.put(str);
        jSONArray.put(Build.VERSION.RELEASE);
        jSONArray.put(Build.MODEL);
        try {
            locale = context.getResources().getConfiguration().locale;
        } catch (Exception unused2) {
            locale = Locale.getDefault();
        }
        jSONArray.put(locale.getLanguage() + "_" + locale.getCountry());
        jSONArray.put(f3873e);
        jSONArray.put(g);
        double d2 = 0.0d;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                int i4 = displayMetrics.widthPixels;
                try {
                    int i5 = displayMetrics.heightPixels;
                    try {
                        d2 = displayMetrics.density;
                    } catch (Exception unused3) {
                    }
                    i2 = i4;
                    i = i5;
                } catch (Exception unused4) {
                    i2 = i4;
                    i = 0;
                }
            } else {
                i = 0;
            }
        } catch (Exception unused5) {
        }
        jSONArray.put(i2);
        jSONArray.put(i);
        jSONArray.put(new DecimalFormat("#.##").format(d2));
        jSONArray.put(f0());
        jSONArray.put(f3871c);
        jSONArray.put(f3872d);
        jSONArray.put(f3874f);
        jSONObject.put("extinfo", jSONArray.toString());
    }

    public static void n(URLConnection uRLConnection) {
        if (uRLConnection == null || !(uRLConnection instanceof HttpURLConnection)) {
            return;
        }
        ((HttpURLConnection) uRLConnection).disconnect();
    }

    public static String n0(byte[] bArr) {
        return G("SHA-1", bArr);
    }

    private static boolean o() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static String o0(String str) {
        if (str == null) {
            return null;
        }
        return F("SHA-256", str);
    }

    public static String p(int i) {
        return new BigInteger(i * 5, new Random()).toString(32);
    }

    public static <T> Collection<T> p0(T... tArr) {
        return Collections.unmodifiableCollection(Arrays.asList(tArr));
    }

    public static String q(Context context) {
        if (context == null) {
            return "null";
        }
        return context == context.getApplicationContext() ? "unknown" : context.getClass().getSimpleName();
    }

    public static void q0(Parcel parcel, Map<String, String> map) {
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }

    public static String r(Context context) {
        try {
            String strG = com.facebook.h.g();
            if (strG != null) {
                return strG;
            }
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            int i = applicationInfo.labelRes;
            return i == 0 ? applicationInfo.nonLocalizedLabel.toString() : context.getString(i);
        } catch (Exception unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public static String s() {
        Context contextE = com.facebook.h.e();
        if (contextE == null) {
            return null;
        }
        try {
            return contextE.getPackageManager().getPackageInfo(contextE.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static Date t(Bundle bundle, String str, Date date) {
        long jLongValue;
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            jLongValue = ((Long) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                jLongValue = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return jLongValue == 0 ? new Date(Long.MAX_VALUE) : new Date(date.getTime() + (jLongValue * 1000));
    }

    public static long u(Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = com.facebook.h.e().getContentResolver().query(uri, null, null, null, null);
            int columnIndex = cursorQuery.getColumnIndex("_size");
            cursorQuery.moveToFirst();
            return cursorQuery.getLong(columnIndex);
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public static Locale v() {
        Locale localeB = B();
        return localeB != null ? localeB : Locale.getDefault();
    }

    private static GraphRequest w(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,name,first_name,middle_name,last_name,link");
        bundle.putString("access_token", str);
        return new GraphRequest(null, "me", bundle, com.facebook.l.GET, null);
    }

    public static void x(String str, c cVar) {
        JSONObject jSONObjectA = u.a(str);
        if (jSONObjectA != null) {
            cVar.b(jSONObjectA);
            return;
        }
        a aVar = new a(cVar, str);
        GraphRequest graphRequestW = w(str);
        graphRequestW.W(aVar);
        graphRequestW.i();
    }

    public static String y(Context context) {
        y.i(context, "context");
        com.facebook.h.A(context);
        return com.facebook.h.f();
    }

    public static Method z(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }
}
