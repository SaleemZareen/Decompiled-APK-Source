package com.google.android.gms.common.internal;

import android.util.Log;
import com.google.errorprone.annotations.FormatMethod;
import com.google.errorprone.annotations.FormatString;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5036b;

    public h(String str) {
        this(str, null);
    }

    private final String h(String str) {
        String str2 = this.f5036b;
        return str2 == null ? str : str2.concat(str);
    }

    @FormatMethod
    private final String i(String str, Object... objArr) {
        String str2 = String.format(str, objArr);
        String str3 = this.f5036b;
        return str3 == null ? str2 : str3.concat(str2);
    }

    public boolean a(int i) {
        return Log.isLoggable(this.f5035a, i);
    }

    public void b(String str, String str2) {
        if (a(3)) {
            Log.d(str, h(str2));
        }
    }

    public void c(String str, String str2, Throwable th) {
        if (a(6)) {
            Log.e(str, h(str2), th);
        }
    }

    @FormatMethod
    public void d(String str, @FormatString String str2, Object... objArr) {
        if (a(6)) {
            Log.e(str, i(str2, objArr));
        }
    }

    public void e(String str, String str2) {
        if (a(2)) {
            Log.v(str, h(str2));
        }
    }

    public void f(String str, String str2) {
        if (a(5)) {
            Log.w(str, h(str2));
        }
    }

    @FormatMethod
    public void g(String str, @FormatString String str2, Object... objArr) {
        if (a(5)) {
            Log.w(this.f5035a, i(str2, objArr));
        }
    }

    public h(String str, String str2) {
        p.l(str, "log tag cannot be null");
        p.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f5035a = str;
        if (str2 == null || str2.length() <= 0) {
            this.f5036b = null;
        } else {
            this.f5036b = str2;
        }
    }
}
