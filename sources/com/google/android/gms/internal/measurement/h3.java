package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class h3 implements e3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static h3 f6332c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f6334b;

    private h3() {
        this.f6333a = null;
        this.f6334b = null;
    }

    private h3(Context context) {
        this.f6333a = context;
        g3 g3Var = new g3(this, null);
        this.f6334b = g3Var;
        context.getContentResolver().registerContentObserver(v2.f6475a, true, g3Var);
    }

    static h3 b(Context context) {
        h3 h3Var;
        synchronized (h3.class) {
            if (f6332c == null) {
                f6332c = androidx.core.content.b.c(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new h3(context) : new h3();
            }
            h3Var = f6332c;
        }
        return h3Var;
    }

    static synchronized void d() {
        Context context;
        h3 h3Var = f6332c;
        if (h3Var != null && (context = h3Var.f6333a) != null && h3Var.f6334b != null) {
            context.getContentResolver().unregisterContentObserver(f6332c.f6334b);
        }
        f6332c = null;
    }

    @Override // com.google.android.gms.internal.measurement.e3
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        if (this.f6333a == null) {
            return null;
        }
        try {
            return (String) c3.a(new d3(this, str) { // from class: com.google.android.gms.internal.measurement.f3

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final h3 f6316a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final String f6317b;

                {
                    this.f6316a = this;
                    this.f6317b = str;
                }

                @Override // com.google.android.gms.internal.measurement.d3
                public final Object zza() {
                    return this.f6316a.e(this.f6317b);
                }
            });
        } catch (IllegalStateException | SecurityException e2) {
            String strValueOf = String.valueOf(str);
            Log.e("GservicesLoader", strValueOf.length() != 0 ? "Unable to read GServices for: ".concat(strValueOf) : new String("Unable to read GServices for: "), e2);
            return null;
        }
    }

    final /* synthetic */ String e(String str) {
        return v2.a(this.f6333a.getContentResolver(), str, null);
    }
}
