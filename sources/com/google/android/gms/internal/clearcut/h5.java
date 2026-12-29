package com.google.android.gms.internal.clearcut;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.clearcut.zze;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
final class h5 extends com.google.android.gms.common.api.internal.d<Status, l5> {
    private final zze t;

    h5(zze zzeVar, com.google.android.gms.common.api.d dVar) {
        super(com.google.android.gms.clearcut.a.o, dVar);
        this.t = zzeVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final /* synthetic */ com.google.android.gms.common.api.h f(Status status) {
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.d
    protected final /* synthetic */ void s(com.google.android.gms.common.api.a.b bVar) throws RemoteException {
        l5 l5Var = (l5) bVar;
        k5 k5Var = new k5(this);
        try {
            zze zzeVar = this.t;
            com.google.android.gms.clearcut.a.c cVar = zzeVar.o;
            if (cVar != null) {
                i5 i5Var = zzeVar.n;
                if (i5Var.p.length == 0) {
                    i5Var.p = cVar.zza();
                }
            }
            com.google.android.gms.clearcut.a.c cVar2 = zzeVar.p;
            if (cVar2 != null) {
                i5 i5Var2 = zzeVar.n;
                if (i5Var2.w.length == 0) {
                    i5Var2.w = cVar2.zza();
                }
            }
            i5 i5Var3 = zzeVar.n;
            int iD = i5Var3.d();
            byte[] bArr = new byte[iD];
            t4.c(i5Var3, bArr, 0, iD);
            zzeVar.g = bArr;
            ((p5) l5Var.J()).E0(k5Var, this.t);
        } catch (RuntimeException e2) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e2);
            y(new Status(10, "MessageProducer"));
        }
    }
}
