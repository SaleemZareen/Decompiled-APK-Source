package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.j.a;
import com.google.firebase.auth.internal.g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class kh extends AsyncTask<Void, Void, jh> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final a f5940f = new a("FirebaseAuth", "GetAuthDomainTask");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference<mh> f5943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Uri.Builder f5944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5945e;

    public kh(String str, String str2, Intent intent, mh mhVar) {
        p.g(str);
        this.f5941a = str;
        p.g(str2);
        p.k(intent);
        String stringExtra = intent.getStringExtra("com.google.firebase.auth.KEY_API_KEY");
        p.g(stringExtra);
        Uri.Builder builderBuildUpon = Uri.parse(mhVar.a(stringExtra)).buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendPath("getProjectConfig").appendQueryParameter("key", stringExtra).appendQueryParameter("androidPackageName", str);
        p.k(str2);
        builderAppendQueryParameter.appendQueryParameter("sha1Cert", str2);
        this.f5942b = builderBuildUpon.build().toString();
        this.f5943c = new WeakReference<>(mhVar);
        this.f5944d = mhVar.d(intent, str, str2);
        this.f5945e = intent.getStringExtra("com.google.firebase.auth.KEY_CUSTOM_AUTH_DOMAIN");
    }

    private static byte[] a(InputStream inputStream, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[128];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onPostExecute(jh jhVar) {
        String strB;
        Uri.Builder builder;
        mh mhVar = this.f5943c.get();
        String strA = null;
        if (jhVar != null) {
            strA = jhVar.a();
            strB = jhVar.b();
        } else {
            strB = null;
        }
        if (mhVar == null) {
            f5940f.c("An error has occurred: the handler reference has returned null.", new Object[0]);
        } else if (TextUtils.isEmpty(strA) || (builder = this.f5944d) == null) {
            mhVar.h(this.f5941a, g.a(strB));
        } else {
            builder.authority(strA);
            mhVar.b(this.f5944d.build(), this.f5941a);
        }
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ jh doInBackground(Void[] voidArr) {
        String str;
        if (!TextUtils.isEmpty(this.f5945e)) {
            return jh.c(this.f5945e);
        }
        try {
            try {
                URL url = new URL(this.f5942b);
                mh mhVar = this.f5943c.get();
                HttpURLConnection httpURLConnectionG = mhVar.g(url);
                httpURLConnectionG.addRequestProperty("Content-Type", "application/json; charset=UTF-8");
                new gi(mhVar.zzf(), ei.b().a()).a(httpURLConnectionG);
                int responseCode = httpURLConnectionG.getResponseCode();
                if (responseCode == 200) {
                    ck ckVar = new ck();
                    ckVar.b(new String(a(httpURLConnectionG.getInputStream(), 128)));
                    for (String str2 : ckVar.a()) {
                        if (str2.endsWith("firebaseapp.com") || str2.endsWith("web.app")) {
                            return jh.c(str2);
                        }
                    }
                    return null;
                }
                try {
                    if (httpURLConnectionG.getResponseCode() >= 400) {
                        InputStream errorStream = httpURLConnectionG.getErrorStream();
                        str = errorStream == null ? "WEB_INTERNAL_ERROR:Could not retrieve the authDomain for this project but did not receive an error response from the network request. Please try again." : new String(a(errorStream, 128));
                    } else {
                        str = null;
                    }
                } catch (IOException e2) {
                    a aVar = f5940f;
                    String strValueOf = String.valueOf(e2);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 75);
                    sb.append("Error parsing error message from response body in getErrorMessageFromBody. ");
                    sb.append(strValueOf);
                    aVar.h(sb.toString(), new Object[0]);
                }
                f5940f.c(String.format("Error getting project config. Failed with %s %s", str, Integer.valueOf(responseCode)), new Object[0]);
                return jh.d(str);
            } catch (IOException e3) {
                a aVar2 = f5940f;
                String strValueOf2 = String.valueOf(e3);
                StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 22);
                sb2.append("IOException occurred: ");
                sb2.append(strValueOf2);
                aVar2.c(sb2.toString(), new Object[0]);
                return null;
            }
        } catch (zzpp e4) {
            a aVar3 = f5940f;
            String strValueOf3 = String.valueOf(e4);
            StringBuilder sb3 = new StringBuilder(String.valueOf(strValueOf3).length() + 33);
            sb3.append("ConversionException encountered: ");
            sb3.append(strValueOf3);
            aVar3.c(sb3.toString(), new Object[0]);
            return null;
        } catch (NullPointerException e5) {
            a aVar4 = f5940f;
            String strValueOf4 = String.valueOf(e5);
            StringBuilder sb4 = new StringBuilder(String.valueOf(strValueOf4).length() + 26);
            sb4.append("Null pointer encountered: ");
            sb4.append(strValueOf4);
            aVar4.c(sb4.toString(), new Object[0]);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    protected final /* bridge */ /* synthetic */ void onCancelled(jh jhVar) {
        onPostExecute(null);
    }
}
