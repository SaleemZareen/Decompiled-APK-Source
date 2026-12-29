package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Base64;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.j.a;
import com.google.android.gms.common.m.c;
import com.google.firebase.auth.PhoneAuthCredential;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ej {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f5838d = new a("FirebaseAuth", "SmsRetrieverHelper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f5840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, dj> f5841c = new HashMap<>();

    ej(Context context) {
        p.k(context);
        this.f5839a = context;
        o8.a();
        this.f5840b = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
    }

    static String f(String str) {
        Matcher matcher = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)").matcher(str);
        if (matcher.find()) {
            return matcher.group();
        }
        return null;
    }

    static /* synthetic */ void j(ej ejVar, String str) {
        dj djVar = ejVar.f5841c.get(str);
        if (djVar == null || q1.b(djVar.f5810d) || q1.b(djVar.f5811e) || djVar.f5808b.isEmpty()) {
            return;
        }
        Iterator<eh> it = djVar.f5808b.iterator();
        while (it.hasNext()) {
            it.next().i(PhoneAuthCredential.Z1(djVar.f5810d, djVar.f5811e));
        }
        djVar.h = true;
    }

    private static String m(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        String string = sb.toString();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(string.getBytes(xf.f6161a));
            String strSubstring = Base64.encodeToString(Arrays.copyOf(messageDigest.digest(), 9), 3).substring(0, 11);
            a aVar = f5838d;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 19 + String.valueOf(strSubstring).length());
            sb2.append("Package: ");
            sb2.append(str);
            sb2.append(" -- Hash: ");
            sb2.append(strSubstring);
            aVar.a(sb2.toString(), new Object[0]);
            return strSubstring;
        } catch (NoSuchAlgorithmException e2) {
            a aVar2 = f5838d;
            String strValueOf = String.valueOf(e2.getMessage());
            aVar2.c(strValueOf.length() != 0 ? "NoSuchAlgorithm: ".concat(strValueOf) : new String("NoSuchAlgorithm: "), new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final void g(String str) {
        dj djVar = this.f5841c.get(str);
        if (djVar == null) {
            return;
        }
        if (!djVar.i) {
            o(str);
        }
        e(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(String str) {
        dj djVar = this.f5841c.get(str);
        if (djVar == null || djVar.h || q1.b(djVar.f5810d)) {
            return;
        }
        f5838d.h("Timed out waiting for SMS.", new Object[0]);
        Iterator<eh> it = djVar.f5808b.iterator();
        while (it.hasNext()) {
            it.next().j(djVar.f5810d);
        }
        djVar.i = true;
    }

    final boolean a(String str) {
        return this.f5841c.get(str) != null;
    }

    final void b(final String str, eh ehVar, long j, boolean z) {
        this.f5841c.put(str, new dj(j, z));
        c(ehVar, str);
        dj djVar = this.f5841c.get(str);
        long j2 = djVar.f5807a;
        if (j2 <= 0) {
            f5838d.h("Timeout of 0 specified; SmsRetriever will not start.", new Object[0]);
            return;
        }
        djVar.f5812f = this.f5840b.schedule(new Runnable(this, str) { // from class: com.google.android.gms.internal.firebase-auth-api.zi

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final ej f6207f;
            private final String g;

            {
                this.f6207f = this;
                this.g = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6207f.g(this.g);
            }
        }, j2, TimeUnit.SECONDS);
        if (!djVar.f5809c) {
            f5838d.h("SMS auto-retrieval unavailable; SmsRetriever will not start.", new Object[0]);
            return;
        }
        cj cjVar = new cj(this, str);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
        this.f5839a.getApplicationContext().registerReceiver(cjVar, intentFilter);
        com.google.android.gms.auth.b.d.a.a(this.f5839a).y().e(new aj(this));
    }

    final void c(eh ehVar, String str) {
        dj djVar = this.f5841c.get(str);
        if (djVar == null) {
            return;
        }
        djVar.f5808b.add(ehVar);
        if (djVar.g) {
            ehVar.h(djVar.f5810d);
        }
        if (djVar.h) {
            ehVar.i(PhoneAuthCredential.Z1(djVar.f5810d, djVar.f5811e));
        }
        if (djVar.i) {
            ehVar.j(djVar.f5810d);
        }
    }

    final String d() {
        try {
            String packageName = this.f5839a.getPackageName();
            String strM = m(packageName, (Build.VERSION.SDK_INT < 28 ? c.a(this.f5839a).e(packageName, 64).signatures : c.a(this.f5839a).e(packageName, 134217728).signingInfo.getApkContentsSigners())[0].toCharsString());
            if (strM != null) {
                return strM;
            }
            f5838d.c("Hash generation failed.", new Object[0]);
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            f5838d.c("Unable to find package to obtain hash.", new Object[0]);
            return null;
        }
    }

    final void e(String str) {
        dj djVar = this.f5841c.get(str);
        if (djVar == null) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = djVar.f5812f;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            djVar.f5812f.cancel(false);
        }
        djVar.f5808b.clear();
        this.f5841c.remove(str);
    }
}
