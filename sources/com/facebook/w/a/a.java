package com.facebook.w.a;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import com.facebook.h;
import com.facebook.internal.l;
import com.facebook.internal.m;
import com.facebook.internal.w;
import com.facebook.internal.x;
import com.google.zxing.WriterException;
import com.google.zxing.c;
import com.google.zxing.d;
import com.google.zxing.g.b;
import java.util.EnumMap;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DeviceRequestsHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4233a = "com.facebook.w.a.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<String, NsdManager.RegistrationListener> f4234b = new HashMap<>();

    /* JADX INFO: renamed from: com.facebook.w.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceRequestsHelper.java */
    static class C0163a implements NsdManager.RegistrationListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4236b;

        C0163a(String str, String str2) {
            this.f4235a = str;
            this.f4236b = str2;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i) {
            a.a(this.f4236b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
            if (this.f4235a.equals(nsdServiceInfo.getServiceName())) {
                return;
            }
            a.a(this.f4236b);
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i) {
        }
    }

    public static void a(String str) {
        b(str);
    }

    @TargetApi(16)
    private static void b(String str) {
        NsdManager.RegistrationListener registrationListener = f4234b.get(str);
        if (registrationListener != null) {
            try {
                ((NsdManager) h.e().getSystemService("servicediscovery")).unregisterService(registrationListener);
            } catch (IllegalArgumentException e2) {
                x.S(f4233a, e2);
            }
            f4234b.remove(str);
        }
    }

    public static Bitmap c(String str) {
        EnumMap enumMap = new EnumMap(c.class);
        enumMap.put(c.MARGIN, 2);
        Bitmap bitmapCreateBitmap = null;
        try {
            b bVarA = new d().a(str, com.google.zxing.a.QR_CODE, 200, 200, enumMap);
            int iG = bVarA.g();
            int iH = bVarA.h();
            int[] iArr = new int[iG * iH];
            for (int i = 0; i < iG; i++) {
                int i2 = i * iH;
                for (int i3 = 0; i3 < iH; i3++) {
                    iArr[i2 + i3] = bVarA.e(i3, i) ? -16777216 : -1;
                }
            }
            bitmapCreateBitmap = Bitmap.createBitmap(iH, iG, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, iH, 0, 0, iH, iG);
            return bitmapCreateBitmap;
        } catch (WriterException unused) {
            return bitmapCreateBitmap;
        }
    }

    public static String d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device", Build.DEVICE);
            jSONObject.put("model", Build.MODEL);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public static boolean e() {
        l lVarJ = m.j(h.f());
        return Build.VERSION.SDK_INT >= 16 && lVarJ != null && lVarJ.l().contains(w.Enabled);
    }

    public static boolean f(String str) {
        if (e()) {
            return g(str);
        }
        return false;
    }

    @TargetApi(16)
    private static boolean g(String str) {
        if (f4234b.containsKey(str)) {
            return true;
        }
        String str2 = String.format("%s_%s_%s", "fbsdk", String.format("%s-%s", "android", h.r().replace('.', '|')), str);
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        nsdServiceInfo.setServiceType("_fb._tcp.");
        nsdServiceInfo.setServiceName(str2);
        nsdServiceInfo.setPort(80);
        NsdManager nsdManager = (NsdManager) h.e().getSystemService("servicediscovery");
        C0163a c0163a = new C0163a(str2, str);
        f4234b.put(str, c0163a);
        nsdManager.registerService(nsdServiceInfo, 1, c0163a);
        return true;
    }
}
