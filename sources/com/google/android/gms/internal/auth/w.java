package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class w implements t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static w f5355c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f5357b;

    private w() {
        this.f5356a = null;
        this.f5357b = null;
    }

    private w(Context context) {
        this.f5356a = context;
        v vVar = new v(this, null);
        this.f5357b = vVar;
        context.getContentResolver().registerContentObserver(j.f5280a, true, vVar);
    }

    static w b(Context context) {
        w wVar;
        synchronized (w.class) {
            if (f5355c == null) {
                f5355c = androidx.core.content.b.c(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new w(context) : new w();
            }
            wVar = f5355c;
        }
        return wVar;
    }

    static synchronized void e() {
        Context context;
        w wVar = f5355c;
        if (wVar != null && (context = wVar.f5356a) != null && wVar.f5357b != null) {
            context.getContentResolver().unregisterContentObserver(f5355c.f5357b);
        }
        f5355c = null;
    }

    @Override // com.google.android.gms.internal.auth.t
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.f5356a;
        if (context != null && !k.a(context)) {
            try {
                return (String) r.a(new s() { // from class: com.google.android.gms.internal.auth.u
                    @Override // com.google.android.gms.internal.auth.s
                    public final Object zza() {
                        return this.f5347a.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e2) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e2);
            }
        }
        return null;
    }

    final /* synthetic */ String d(String str) {
        return j.a(this.f5356a.getContentResolver(), str, null);
    }
}
