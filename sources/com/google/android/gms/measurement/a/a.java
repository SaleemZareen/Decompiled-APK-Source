package com.google.android.gms.measurement.a;

import android.os.Bundle;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.measurement.internal.q5;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f6759a;

    /* JADX INFO: renamed from: com.google.android.gms.measurement.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
    public interface InterfaceC0181a extends q5 {
    }

    public a(g0 g0Var) {
        this.f6759a = g0Var;
    }

    public void a(@RecentlyNonNull String str, String str2, Bundle bundle) {
        this.f6759a.B(str, str2, bundle);
    }

    @RecentlyNonNull
    public List<Bundle> b(String str, String str2) {
        return this.f6759a.C(str, str2);
    }

    public int c(@RecentlyNonNull String str) {
        return this.f6759a.d(str);
    }

    @RecentlyNonNull
    public Map<String, Object> d(String str, String str2, boolean z) {
        return this.f6759a.b(str, str2, z);
    }

    public void e(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Bundle bundle) {
        this.f6759a.y(str, str2, bundle);
    }

    public void f(@RecentlyNonNull InterfaceC0181a interfaceC0181a) {
        this.f6759a.w(interfaceC0181a);
    }

    public void g(@RecentlyNonNull Bundle bundle) {
        this.f6759a.A(bundle);
    }

    public void h(@RecentlyNonNull String str, @RecentlyNonNull String str2, @RecentlyNonNull Object obj) {
        this.f6759a.z(str, str2, obj, true);
    }

    public final void i(boolean z) {
        this.f6759a.e(z);
    }
}
