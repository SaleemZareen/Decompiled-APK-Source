package com.google.firebase.crashlytics.d.g;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: IdManager.java */
/* JADX INFO: loaded from: classes.dex */
public class v implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Pattern f8216f = Pattern.compile("[^\\p{Alnum}]");
    private static final String g = Pattern.quote("/");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f8217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f8218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f8219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.installations.g f8220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f8221e;

    public v(Context context, String str, com.google.firebase.installations.g gVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f8218b = context;
        this.f8219c = str;
        this.f8220d = gVar;
        this.f8217a = new x();
    }

    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strC;
        strC = c(UUID.randomUUID().toString());
        com.google.firebase.crashlytics.d.b.f().b("Created new Crashlytics IID: " + strC);
        sharedPreferences.edit().putString("crashlytics.installation.id", strC).putString("firebase.installation.id", str).apply();
        return strC;
    }

    private static String c(String str) {
        if (str == null) {
            return null;
        }
        return f8216f.matcher(str).replaceAll(BuildConfig.FLAVOR).toLowerCase(Locale.US);
    }

    private synchronized void i(String str, String str2, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        com.google.firebase.crashlytics.d.b.f().b("Migrating legacy Crashlytics IID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", str).putString("firebase.installation.id", str2).apply();
        sharedPreferences2.edit().remove("crashlytics.installation.id").remove("crashlytics.advertising.id").apply();
    }

    private String j(String str) {
        return str.replaceAll(g, BuildConfig.FLAVOR);
    }

    @Override // com.google.firebase.crashlytics.d.g.w
    public synchronized String a() {
        String str;
        String str2 = this.f8221e;
        if (str2 != null) {
            return str2;
        }
        SharedPreferences sharedPreferencesS = g.s(this.f8218b);
        com.google.android.gms.tasks.j<String> jVarC = this.f8220d.c();
        String string = sharedPreferencesS.getString("firebase.installation.id", null);
        try {
            str = (String) h0.a(jVarC);
        } catch (Exception e2) {
            com.google.firebase.crashlytics.d.b.f().c("Failed to retrieve installation id", e2);
            str = string != null ? string : null;
        }
        if (string != null) {
            if (string.equals(str)) {
                this.f8221e = sharedPreferencesS.getString("crashlytics.installation.id", null);
                com.google.firebase.crashlytics.d.b.f().b("Found matching FID, using Crashlytics IID: " + this.f8221e);
                if (this.f8221e == null) {
                    this.f8221e = b(str, sharedPreferencesS);
                }
            } else {
                this.f8221e = b(str, sharedPreferencesS);
            }
            return this.f8221e;
        }
        SharedPreferences sharedPreferencesN = g.n(this.f8218b);
        String string2 = sharedPreferencesN.getString("crashlytics.installation.id", null);
        com.google.firebase.crashlytics.d.b.f().b("No cached FID; legacy id is " + string2);
        if (string2 == null) {
            this.f8221e = b(str, sharedPreferencesS);
        } else {
            this.f8221e = string2;
            i(string2, str, sharedPreferencesS, sharedPreferencesN);
        }
        return this.f8221e;
    }

    public String d() {
        return this.f8219c;
    }

    public String e() {
        return this.f8217a.a(this.f8218b);
    }

    public String f() {
        return String.format(Locale.US, "%s/%s", j(Build.MANUFACTURER), j(Build.MODEL));
    }

    public String g() {
        return j(Build.VERSION.INCREMENTAL);
    }

    public String h() {
        return j(Build.VERSION.RELEASE);
    }
}
