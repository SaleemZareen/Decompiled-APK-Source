package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f5043a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.d f5044b;

    public j0(com.google.android.gms.common.d dVar) {
        p.k(dVar);
        this.f5044b = dVar;
    }

    public final int a(Context context, int i) {
        return this.f5043a.get(i, -1);
    }

    public final int b(Context context, com.google.android.gms.common.api.a.f fVar) {
        p.k(context);
        p.k(fVar);
        int i = 0;
        if (!fVar.i()) {
            return 0;
        }
        int iK = fVar.k();
        int iA = a(context, iK);
        if (iA == -1) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f5043a.size()) {
                    i = -1;
                    break;
                }
                int iKeyAt = this.f5043a.keyAt(i2);
                if (iKeyAt > iK && this.f5043a.get(iKeyAt) == 0) {
                    break;
                }
                i2++;
            }
            iA = i == -1 ? this.f5044b.j(context, iK) : i;
            this.f5043a.put(iK, iA);
        }
        return iA;
    }

    public final void c() {
        this.f5043a.clear();
    }
}
