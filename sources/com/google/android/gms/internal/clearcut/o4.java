package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.o4;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class o4<M extends o4<M>> extends t4 {
    protected q4 g;

    @Override // com.google.android.gms.internal.clearcut.t4
    public void a(n4 n4Var) throws IOException {
        if (this.g == null) {
            return;
        }
        for (int i = 0; i < this.g.c(); i++) {
            this.g.d(i).c(n4Var);
        }
    }

    @Override // com.google.android.gms.internal.clearcut.t4
    protected int e() {
        if (this.g != null) {
            for (int i = 0; i < this.g.c(); i++) {
                this.g.d(i).d();
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: g */
    public /* synthetic */ t4 clone() throws CloneNotSupportedException {
        return (o4) clone();
    }

    @Override // com.google.android.gms.internal.clearcut.t4
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        s4.h(this, m);
        return m;
    }
}
