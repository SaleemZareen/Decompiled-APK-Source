package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class s0 extends r0<e1.d> {
    s0() {
    }

    @Override // com.google.android.gms.internal.clearcut.r0
    final int a(Map.Entry<?, ?> entry) {
        return ((e1.d) entry.getKey()).f5405f;
    }

    @Override // com.google.android.gms.internal.clearcut.r0
    final v0<e1.d> b(Object obj) {
        return ((e1.c) obj).zzjv;
    }

    @Override // com.google.android.gms.internal.clearcut.r0
    final void c(m4 m4Var, Map.Entry<?, ?> entry) throws IOException {
        e1.d dVar = (e1.d) entry.getKey();
        switch (t0.f5495a[dVar.g.ordinal()]) {
            case 1:
                m4Var.zza(dVar.f5405f, ((Double) entry.getValue()).doubleValue());
                break;
            case 2:
                m4Var.zza(dVar.f5405f, ((Float) entry.getValue()).floatValue());
                break;
            case 3:
                m4Var.e(dVar.f5405f, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                m4Var.zza(dVar.f5405f, ((Long) entry.getValue()).longValue());
                break;
            case 5:
                m4Var.zzc(dVar.f5405f, ((Integer) entry.getValue()).intValue());
                break;
            case 6:
                m4Var.zzc(dVar.f5405f, ((Long) entry.getValue()).longValue());
                break;
            case 7:
                m4Var.zzf(dVar.f5405f, ((Integer) entry.getValue()).intValue());
                break;
            case 8:
                m4Var.c(dVar.f5405f, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 9:
                m4Var.zzd(dVar.f5405f, ((Integer) entry.getValue()).intValue());
                break;
            case 10:
                m4Var.d(dVar.f5405f, ((Integer) entry.getValue()).intValue());
                break;
            case 11:
                m4Var.b(dVar.f5405f, ((Long) entry.getValue()).longValue());
                break;
            case 12:
                m4Var.zze(dVar.f5405f, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                m4Var.zzb(dVar.f5405f, ((Long) entry.getValue()).longValue());
                break;
            case 14:
                m4Var.zzc(dVar.f5405f, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                m4Var.f(dVar.f5405f, (a0) entry.getValue());
                break;
            case 16:
                m4Var.zza(dVar.f5405f, (String) entry.getValue());
                break;
            case 17:
                m4Var.j(dVar.f5405f, entry.getValue(), v2.a().b(entry.getValue().getClass()));
                break;
            case 18:
                m4Var.h(dVar.f5405f, entry.getValue(), v2.a().b(entry.getValue().getClass()));
                break;
        }
    }

    @Override // com.google.android.gms.internal.clearcut.r0
    final void d(Object obj, v0<e1.d> v0Var) {
        ((e1.c) obj).zzjv = v0Var;
    }

    @Override // com.google.android.gms.internal.clearcut.r0
    final v0<e1.d> e(Object obj) {
        v0<e1.d> v0VarB = b(obj);
        if (!v0VarB.c()) {
            return v0VarB;
        }
        v0<e1.d> v0Var = (v0) v0VarB.clone();
        d(obj, v0Var);
        return v0Var;
    }

    @Override // com.google.android.gms.internal.clearcut.r0
    final void f(Object obj) {
        b(obj).u();
    }

    @Override // com.google.android.gms.internal.clearcut.r0
    final boolean g(i2 i2Var) {
        return i2Var instanceof e1.c;
    }
}
