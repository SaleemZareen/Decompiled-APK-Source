package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {
    private static final com.google.android.gms.common.j.a h = new com.google.android.gms.common.j.a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4654f;
    private final com.google.android.gms.common.api.internal.s g;

    public e(String str) {
        com.google.android.gms.common.internal.p.g(str);
        this.f4654f = str;
        this.g = new com.google.android.gms.common.api.internal.s(null);
    }

    public static com.google.android.gms.common.api.e a(String str) {
        if (str == null) {
            return com.google.android.gms.common.api.f.a(new Status(4), null);
        }
        e eVar = new e(str);
        new Thread(eVar).start();
        return eVar.g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status status = Status.m;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f4654f).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.k;
            } else {
                h.c("Unable to revoke access!", new Object[0]);
            }
            h.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e2) {
            h.c("IOException when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]);
        } catch (Exception e3) {
            h.c("Exception when revoking access: ".concat(String.valueOf(e3.toString())), new Object[0]);
        }
        this.g.k(status);
    }
}
