package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class f extends w {
    final /* synthetic */ String j;
    final /* synthetic */ String k;
    final /* synthetic */ Context l;
    final /* synthetic */ Bundle m;
    final /* synthetic */ g0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f(g0 g0Var, String str, String str2, Context context, Bundle bundle) {
        super(g0Var, true);
        this.n = g0Var;
        this.j = str;
        this.k = str2;
        this.l = context;
        this.m = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.w
    public final void a() {
        String str;
        String str2;
        String str3;
        int iMax;
        boolean z;
        try {
            g0 g0Var = this.n;
            if (g0.s(this.j, this.k)) {
                String str4 = this.k;
                str2 = this.j;
                str3 = str4;
                str = this.n.f6321a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            g0.j(this.l);
            boolean z2 = g0.j.booleanValue() || str2 != null;
            g0 g0Var2 = this.n;
            g0Var2.h = g0Var2.v(this.l, z2);
            if (this.n.h == null) {
                Log.w(this.n.f6321a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.l, ModuleDescriptor.MODULE_ID);
            int iC = DynamiteModule.c(this.l, ModuleDescriptor.MODULE_ID);
            if (z2) {
                iMax = Math.max(iA, iC);
                z = iC < iA;
            } else {
                if (iA > 0) {
                    iC = iA;
                }
                iMax = iC;
                z = iA > 0;
            }
            this.n.h.initialize(com.google.android.gms.dynamic.d.A2(this.l), new zzy(39000L, iMax, z, str, str2, str3, this.m, com.google.android.gms.measurement.internal.h4.a(this.l)), this.f6494f);
        } catch (Exception e2) {
            this.n.q(e2, true, false);
        }
    }
}
