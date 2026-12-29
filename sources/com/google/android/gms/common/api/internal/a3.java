package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class a3 extends f3 {
    private final SparseArray<z2> k;

    private a3(i iVar) {
        super(iVar, com.google.android.gms.common.c.q());
        this.k = new SparseArray<>();
        this.f4796f.e("AutoManageHelper", this);
    }

    public static a3 t(h hVar) {
        i iVarD = LifecycleCallback.d(hVar);
        a3 a3Var = (a3) iVarD.t("AutoManageHelper", a3.class);
        return a3Var != null ? a3Var : new a3(iVarD);
    }

    private final z2 w(int i) {
        if (this.k.size() <= i) {
            return null;
        }
        SparseArray<z2> sparseArray = this.k;
        return sparseArray.get(sparseArray.keyAt(i));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.k.size(); i++) {
            z2 z2VarW = w(i);
            if (z2VarW != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(z2VarW.f4965f);
                printWriter.println(":");
                z2VarW.g.f(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        boolean z = this.g;
        String strValueOf = String.valueOf(this.k);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 14);
        sb.append("onStart ");
        sb.append(z);
        sb.append(" ");
        sb.append(strValueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.h.get() == null) {
            for (int i = 0; i < this.k.size(); i++) {
                z2 z2VarW = w(i);
                if (z2VarW != null) {
                    z2VarW.g.d();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        for (int i = 0; i < this.k.size(); i++) {
            z2 z2VarW = w(i);
            if (z2VarW != null) {
                z2VarW.g.e();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void m(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        z2 z2Var = this.k.get(i);
        if (z2Var != null) {
            v(i);
            com.google.android.gms.common.api.d.c cVar = z2Var.h;
            if (cVar != null) {
                cVar.onConnectionFailed(connectionResult);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void n() {
        for (int i = 0; i < this.k.size(); i++) {
            z2 z2VarW = w(i);
            if (z2VarW != null) {
                z2VarW.g.d();
            }
        }
    }

    public final void u(int i, com.google.android.gms.common.api.d dVar, com.google.android.gms.common.api.d.c cVar) {
        com.google.android.gms.common.internal.p.l(dVar, "GoogleApiClient instance cannot be null");
        boolean z = this.k.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        com.google.android.gms.common.internal.p.o(z, sb.toString());
        c3 c3Var = this.h.get();
        boolean z2 = this.g;
        String strValueOf = String.valueOf(c3Var);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 49);
        sb2.append("starting AutoManage for client ");
        sb2.append(i);
        sb2.append(" ");
        sb2.append(z2);
        sb2.append(" ");
        sb2.append(strValueOf);
        Log.d("AutoManageHelper", sb2.toString());
        z2 z2Var = new z2(this, i, dVar, cVar);
        dVar.p(z2Var);
        this.k.put(i, z2Var);
        if (this.g && c3Var == null) {
            Log.d("AutoManageHelper", "connecting ".concat(dVar.toString()));
            dVar.d();
        }
    }

    public final void v(int i) {
        z2 z2Var = this.k.get(i);
        this.k.remove(i);
        if (z2Var != null) {
            z2Var.g.s(z2Var);
            z2Var.g.e();
        }
    }
}
