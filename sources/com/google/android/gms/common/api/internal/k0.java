package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class k0 extends r0 {
    private final Map<com.google.android.gms.common.api.a.f, h0> g;
    final /* synthetic */ s0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(s0 s0Var, Map<com.google.android.gms.common.api.a.f, h0> map) {
        super(s0Var, null);
        this.h = s0Var;
        this.g = map;
    }

    @Override // com.google.android.gms.common.api.internal.r0
    public final void a() {
        com.google.android.gms.common.internal.j0 j0Var = new com.google.android.gms.common.internal.j0(this.h.f4909d);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.google.android.gms.common.api.a.f fVar : this.g.keySet()) {
            if (!fVar.i() || this.g.get(fVar).f4843c) {
                arrayList2.add(fVar);
            } else {
                arrayList.add(fVar);
            }
        }
        int iB = -1;
        int i = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            while (i < size) {
                iB = j0Var.b(this.h.f4908c, (com.google.android.gms.common.api.a.f) arrayList.get(i));
                i++;
                if (iB != 0) {
                    break;
                }
            }
        } else {
            int size2 = arrayList2.size();
            while (i < size2) {
                iB = j0Var.b(this.h.f4908c, (com.google.android.gms.common.api.a.f) arrayList2.get(i));
                i++;
                if (iB == 0) {
                    break;
                }
            }
        }
        if (iB != 0) {
            ConnectionResult connectionResult = new ConnectionResult(iB, null);
            s0 s0Var = this.h;
            s0Var.f4906a.o(new i0(this, s0Var, connectionResult));
            return;
        }
        s0 s0Var2 = this.h;
        if (s0Var2.m && s0Var2.k != null) {
            s0Var2.k.v();
        }
        for (com.google.android.gms.common.api.a.f fVar2 : this.g.keySet()) {
            h0 h0Var = this.g.get(fVar2);
            if (!fVar2.i() || j0Var.b(this.h.f4908c, fVar2) == 0) {
                fVar2.r(h0Var);
            } else {
                s0 s0Var3 = this.h;
                s0Var3.f4906a.o(new j0(this, s0Var3, h0Var));
            }
        }
    }
}
