package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import java.net.URLConnection;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class gi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private vi f5880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5882d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f5883e;

    public gi(Context context, String str) {
        p.k(context);
        this.f5879a = context.getApplicationContext();
        this.f5881c = String.format("Android/%s/%s", "Fallback", str);
    }

    public final void a(URLConnection uRLConnection) {
        String string;
        if (this.f5882d) {
            String str = this.f5881c;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 19);
            sb.append(str);
            sb.append("/");
            sb.append("FirebaseUI-Android");
            string = sb.toString();
        } else {
            String str2 = this.f5881c;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 21);
            sb2.append(str2);
            sb2.append("/");
            sb2.append("FirebaseCore-Android");
            string = sb2.toString();
        }
        if (this.f5880b == null) {
            Context context = this.f5879a;
            this.f5880b = new vi(context, context.getPackageName());
        }
        uRLConnection.setRequestProperty("X-Android-Package", this.f5880b.a());
        uRLConnection.setRequestProperty("X-Android-Cert", this.f5880b.b());
        uRLConnection.setRequestProperty("Accept-Language", hi.a());
        uRLConnection.setRequestProperty("X-Client-Version", string);
        uRLConnection.setRequestProperty("X-Firebase-Locale", this.f5883e);
        this.f5883e = null;
    }

    public final void b(String str) {
        this.f5882d = !TextUtils.isEmpty(str);
    }

    public final void c(String str) {
        this.f5883e = str;
    }
}
