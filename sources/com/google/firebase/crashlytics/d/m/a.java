package com.google.firebase.crashlytics.d.m;

import android.content.Context;
import com.google.firebase.crashlytics.d.k.i;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;

/* JADX INFO: compiled from: CachedSettingsIo.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8521a;

    public a(Context context) {
        this.f8521a = context;
    }

    private File a() {
        return new File(new i(this.f8521a).b(), "com.crashlytics.settings.json");
    }

    public JSONObject b() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        com.google.firebase.crashlytics.d.b.f().b("Reading cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileA = a();
                if (fileA.exists()) {
                    fileInputStream = new FileInputStream(fileA);
                    try {
                        jSONObject = new JSONObject(com.google.firebase.crashlytics.d.g.g.C(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        com.google.firebase.crashlytics.d.b.f().e("Failed to fetch cached settings", e);
                        com.google.firebase.crashlytics.d.g.g.e(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    com.google.firebase.crashlytics.d.b.f().b("No cached settings found.");
                    jSONObject = null;
                }
                com.google.firebase.crashlytics.d.g.g.e(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                com.google.firebase.crashlytics.d.g.g.e(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            com.google.firebase.crashlytics.d.g.g.e(null, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void c(long j, JSONObject jSONObject) throws Throwable {
        com.google.firebase.crashlytics.d.b.f().b("Writing settings to cache file...");
        if (jSONObject != null) {
            FileWriter fileWriter = null;
            try {
                try {
                    jSONObject.put("expires_at", j);
                    FileWriter fileWriter2 = new FileWriter(a());
                    try {
                        fileWriter2.write(jSONObject.toString());
                        fileWriter2.flush();
                        com.google.firebase.crashlytics.d.g.g.e(fileWriter2, "Failed to close settings writer.");
                    } catch (Exception e2) {
                        e = e2;
                        fileWriter = fileWriter2;
                        com.google.firebase.crashlytics.d.b.f().e("Failed to cache settings", e);
                        com.google.firebase.crashlytics.d.g.g.e(fileWriter, "Failed to close settings writer.");
                    } catch (Throwable th) {
                        th = th;
                        fileWriter = fileWriter2;
                        com.google.firebase.crashlytics.d.g.g.e(fileWriter, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
    }
}
