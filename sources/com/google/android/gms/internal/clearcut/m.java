package com.google.android.gms.internal.clearcut;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
final class m<T> extends f<T> {
    private final Object k;
    private String l;
    private T m;
    private final /* synthetic */ o n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m(p pVar, String str, Object obj, o oVar) {
        super(pVar, str, obj, null);
        this.n = oVar;
        this.k = new Object();
    }

    @Override // com.google.android.gms.internal.clearcut.f
    protected final T f(SharedPreferences sharedPreferences) {
        try {
            return m(sharedPreferences.getString(this.f5414b, BuildConfig.FLAVOR));
        } catch (ClassCastException e2) {
            String strValueOf = String.valueOf(this.f5414b);
            Log.e("PhenotypeFlag", strValueOf.length() != 0 ? "Invalid byte[] value in SharedPreferences for ".concat(strValueOf) : new String("Invalid byte[] value in SharedPreferences for "), e2);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.f
    protected final T m(String str) {
        T t;
        try {
            synchronized (this.k) {
                if (!str.equals(this.l)) {
                    T t2 = (T) this.n.a(Base64.decode(str, 3));
                    this.l = str;
                    this.m = t2;
                }
                t = this.m;
            }
            return t;
        } catch (IOException | IllegalArgumentException unused) {
            String str2 = this.f5414b;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 27 + String.valueOf(str).length());
            sb.append("Invalid byte[] value for ");
            sb.append(str2);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
