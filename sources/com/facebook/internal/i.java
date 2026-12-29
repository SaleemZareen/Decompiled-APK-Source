package com.facebook.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FacebookWebFallbackDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends z {
    private static final String u = i.class.getName();
    private boolean t;

    /* JADX INFO: compiled from: FacebookWebFallbackDialog.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i.super.cancel();
        }
    }

    private i(Context context, String str, String str2) {
        super(context, str);
        v(str2);
    }

    public static i A(Context context, String str, String str2) {
        z.n(context);
        return new i(context, str, str2);
    }

    @Override // com.facebook.internal.z, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        WebView webViewM = m();
        if (!p() || o() || webViewM == null || !webViewM.isShown()) {
            super.cancel();
            return;
        }
        if (this.t) {
            return;
        }
        this.t = true;
        webViewM.loadUrl("javascript:(function() {  var event = document.createEvent('Event');  event.initEvent('fbPlatformDialogMustClose',true,true);  document.dispatchEvent(event);})();");
        new Handler(Looper.getMainLooper()).postDelayed(new a(), 1500L);
    }

    @Override // com.facebook.internal.z
    protected Bundle r(String str) {
        Bundle bundleY = x.Y(Uri.parse(str).getQuery());
        String string = bundleY.getString("bridge_args");
        bundleY.remove("bridge_args");
        if (!x.O(string)) {
            try {
                bundleY.putBundle("com.facebook.platform.protocol.BRIDGE_ARGS", c.a(new JSONObject(string)));
            } catch (JSONException e2) {
                x.U(u, "Unable to parse bridge_args JSON", e2);
            }
        }
        String string2 = bundleY.getString("method_results");
        bundleY.remove("method_results");
        if (!x.O(string2)) {
            if (x.O(string2)) {
                string2 = "{}";
            }
            try {
                bundleY.putBundle("com.facebook.platform.protocol.RESULT_ARGS", c.a(new JSONObject(string2)));
            } catch (JSONException e3) {
                x.U(u, "Unable to parse bridge_args JSON", e3);
            }
        }
        bundleY.remove("version");
        bundleY.putInt("com.facebook.platform.protocol.PROTOCOL_VERSION", s.t());
        return bundleY;
    }
}
