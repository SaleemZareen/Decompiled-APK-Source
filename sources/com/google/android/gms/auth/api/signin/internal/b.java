package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lock f4650c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static b f4651d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lock f4652a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f4653b;

    b(Context context) {
        this.f4653b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public static b b(Context context) {
        com.google.android.gms.common.internal.p.k(context);
        f4650c.lock();
        try {
            if (f4651d == null) {
                f4651d = new b(context.getApplicationContext());
            }
            return f4651d;
        } finally {
            f4650c.unlock();
        }
    }

    private static final String i(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    public void a() {
        this.f4652a.lock();
        try {
            this.f4653b.edit().clear().apply();
        } finally {
            this.f4652a.unlock();
        }
    }

    public GoogleSignInAccount c() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strG2) || (strG = g(i("googleSignInAccount", strG2))) == null) {
            return null;
        }
        try {
            return GoogleSignInAccount.e2(strG);
        } catch (JSONException unused) {
            return null;
        }
    }

    public GoogleSignInOptions d() {
        String strG;
        String strG2 = g("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strG2) || (strG = g(i("googleSignInOptions", strG2))) == null) {
            return null;
        }
        try {
            return GoogleSignInOptions.e2(strG);
        } catch (JSONException unused) {
            return null;
        }
    }

    public String e() {
        return g("refreshToken");
    }

    public void f(GoogleSignInAccount googleSignInAccount, GoogleSignInOptions googleSignInOptions) {
        com.google.android.gms.common.internal.p.k(googleSignInAccount);
        com.google.android.gms.common.internal.p.k(googleSignInOptions);
        h("defaultGoogleSignInAccount", googleSignInAccount.f2());
        com.google.android.gms.common.internal.p.k(googleSignInAccount);
        com.google.android.gms.common.internal.p.k(googleSignInOptions);
        String strF2 = googleSignInAccount.f2();
        h(i("googleSignInAccount", strF2), googleSignInAccount.g2());
        h(i("googleSignInOptions", strF2), googleSignInOptions.i2());
    }

    protected final String g(String str) {
        this.f4652a.lock();
        try {
            return this.f4653b.getString(str, null);
        } finally {
            this.f4652a.unlock();
        }
    }

    protected final void h(String str, String str2) {
        this.f4652a.lock();
        try {
            this.f4653b.edit().putString(str, str2).apply();
        } finally {
            this.f4652a.unlock();
        }
    }
}
