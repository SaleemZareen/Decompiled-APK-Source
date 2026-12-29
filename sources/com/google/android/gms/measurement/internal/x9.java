package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class x9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o4 f7149a;

    public x9(o4 o4Var) {
        this.f7149a = o4Var;
    }

    final void a() {
        this.f7149a.d().h();
        if (e()) {
            if (d()) {
                this.f7149a.A().z.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.f7149a.F().X("auto", "_cmpx", bundle);
            } else {
                String strA = this.f7149a.A().z.a();
                if (TextUtils.isEmpty(strA)) {
                    this.f7149a.a().p().a("Cache still valid but referrer not found");
                } else {
                    long jA = ((this.f7149a.A().A.a() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jA);
                    this.f7149a.F().X((String) pair.first, "_cmp", (Bundle) pair.second);
                }
                this.f7149a.A().z.b(null);
            }
            this.f7149a.A().A.b(0L);
        }
    }

    final void b(String str, Bundle bundle) {
        String string;
        this.f7149a.d().h();
        if (this.f7149a.k()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f7149a.A().z.b(string);
        this.f7149a.A().A.b(this.f7149a.b().a());
    }

    final void c() {
        if (e() && d()) {
            this.f7149a.A().z.b(null);
        }
    }

    final boolean d() {
        return e() && this.f7149a.b().a() - this.f7149a.A().A.a() > this.f7149a.z().s(null, x2.R);
    }

    final boolean e() {
        return this.f7149a.A().A.a() > 0;
    }
}
