package com.google.android.gms.common.j;

import android.util.Log;
import com.google.android.gms.common.internal.h;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5092c;

    public a(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = BuildConfig.FLAVOR;
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.f5091b = string;
        this.f5090a = str;
        new h(str);
        int i = 2;
        while (i <= 7 && !Log.isLoggable(this.f5090a, i)) {
            i++;
        }
        this.f5092c = i;
    }

    public void a(String str, Object... objArr) {
        if (f(3)) {
            Log.d(this.f5090a, d(str, objArr));
        }
    }

    public void b(String str, Throwable th, Object... objArr) {
        Log.e(this.f5090a, d(str, objArr), th);
    }

    public void c(String str, Object... objArr) {
        Log.e(this.f5090a, d(str, objArr));
    }

    protected String d(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.f5091b.concat(str);
    }

    public void e(String str, Object... objArr) {
        Log.i(this.f5090a, d(str, objArr));
    }

    public boolean f(int i) {
        return this.f5092c <= i;
    }

    public void g(String str, Object... objArr) {
        if (f(2)) {
            Log.v(this.f5090a, d(str, objArr));
        }
    }

    public void h(String str, Object... objArr) {
        Log.w(this.f5090a, d(str, objArr));
    }

    public void i(String str, Throwable th, Object... objArr) {
        Log.wtf(this.f5090a, d(str, objArr), th);
    }

    public void j(Throwable th) {
        Log.wtf(this.f5090a, th);
    }
}
