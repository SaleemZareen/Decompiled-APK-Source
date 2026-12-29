package com.google.firebase.analytics;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.g0;
import com.google.android.gms.measurement.internal.s6;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class b implements s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g0 f7910a;

    b(g0 g0Var) {
        this.f7910a = g0Var;
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final String a() {
        return this.f7910a.H();
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final String b() {
        return this.f7910a.G();
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final long c() {
        return this.f7910a.I();
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final void d(String str, String str2, Bundle bundle) {
        this.f7910a.B(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final List<Bundle> e(String str, String str2) {
        return this.f7910a.C(str, str2);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final void f(Bundle bundle) {
        this.f7910a.A(bundle);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final int g(String str) {
        return this.f7910a.d(str);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final Map<String, Object> h(String str, String str2, boolean z) {
        return this.f7910a.b(str, str2, z);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final void i(String str, String str2, Bundle bundle) {
        this.f7910a.y(str, str2, bundle);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final void j(String str) {
        this.f7910a.F(str);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final void p(String str) {
        this.f7910a.E(str);
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final String zzg() {
        return this.f7910a.J();
    }

    @Override // com.google.android.gms.measurement.internal.s6
    public final String zzh() {
        return this.f7910a.a();
    }
}
