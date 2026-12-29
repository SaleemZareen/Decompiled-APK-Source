package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.j.a;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public interface mh {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f5983d = new a("FirebaseAuth", "GetAuthDomainTaskResponseHandler");

    String a(String str);

    void b(Uri uri, String str);

    Uri.Builder d(Intent intent, String str, String str2);

    HttpURLConnection g(URL url);

    void h(String str, Status status);

    Context zzf();
}
