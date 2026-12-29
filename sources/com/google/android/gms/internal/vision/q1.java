package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class q1 extends r1<c2.e> {
    q1() {
    }

    @Override // com.google.android.gms.internal.vision.r1
    final int a(Map.Entry<?, ?> entry) {
        return ((c2.e) entry.getKey()).f6541f;
    }

    @Override // com.google.android.gms.internal.vision.r1
    final v1<c2.e> b(Object obj) {
        return ((c2.c) obj).zzc;
    }

    @Override // com.google.android.gms.internal.vision.r1
    final Object c(p1 p1Var, j3 j3Var, int i) {
        return p1Var.a(j3Var, i);
    }

    @Override // com.google.android.gms.internal.vision.r1
    final void d(o5 o5Var, Map.Entry<?, ?> entry) throws IOException {
        c2.e eVar = (c2.e) entry.getKey();
        if (!eVar.h) {
            switch (t1.f6633a[eVar.g.ordinal()]) {
                case 1:
                    o5Var.zza(eVar.f6541f, ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    o5Var.zza(eVar.f6541f, ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    o5Var.zza(eVar.f6541f, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    o5Var.zzc(eVar.f6541f, ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    o5Var.zzc(eVar.f6541f, ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    o5Var.zzd(eVar.f6541f, ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    o5Var.zzd(eVar.f6541f, ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    o5Var.zza(eVar.f6541f, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    o5Var.zze(eVar.f6541f, ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    o5Var.zza(eVar.f6541f, ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    o5Var.zzb(eVar.f6541f, ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    o5Var.zzf(eVar.f6541f, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    o5Var.zze(eVar.f6541f, ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    o5Var.zzc(eVar.f6541f, ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    o5Var.a(eVar.f6541f, (x0) entry.getValue());
                    break;
                case 16:
                    o5Var.zza(eVar.f6541f, (String) entry.getValue());
                    break;
                case 17:
                    o5Var.e(eVar.f6541f, entry.getValue(), x3.a().b(entry.getValue().getClass()));
                    break;
                case 18:
                    o5Var.d(eVar.f6541f, entry.getValue(), x3.a().b(entry.getValue().getClass()));
                    break;
            }
        }
        switch (t1.f6633a[eVar.g.ordinal()]) {
            case 1:
                c4.l(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 2:
                c4.y(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 3:
                c4.C(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 4:
                c4.G(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 5:
                c4.T(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 6:
                c4.N(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 7:
                c4.a0(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 8:
                c4.d0(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 9:
                c4.W(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 10:
                c4.b0(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 11:
                c4.Q(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 12:
                c4.Z(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 13:
                c4.K(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 14:
                c4.T(eVar.f6541f, (List) entry.getValue(), o5Var, false);
                break;
            case 15:
                c4.w(eVar.f6541f, (List) entry.getValue(), o5Var);
                break;
            case 16:
                c4.j(eVar.f6541f, (List) entry.getValue(), o5Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    c4.x(eVar.f6541f, (List) entry.getValue(), o5Var, x3.a().b(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    c4.k(eVar.f6541f, (List) entry.getValue(), o5Var, x3.a().b(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.vision.r1
    final boolean e(j3 j3Var) {
        return j3Var instanceof c2.c;
    }

    @Override // com.google.android.gms.internal.vision.r1
    final v1<c2.e> f(Object obj) {
        return ((c2.c) obj).u();
    }

    @Override // com.google.android.gms.internal.vision.r1
    final void g(Object obj) {
        b(obj).j();
    }
}
