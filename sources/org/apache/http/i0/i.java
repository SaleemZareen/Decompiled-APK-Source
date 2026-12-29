package org.apache.http.i0;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;
import org.apache.http.q;
import org.apache.http.s;

/* JADX INFO: compiled from: ImmutableHttpProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p[] f12631f;
    private final s[] g;

    public i(p[] pVarArr, s[] sVarArr) {
        if (pVarArr != null) {
            int length = pVarArr.length;
            p[] pVarArr2 = new p[length];
            this.f12631f = pVarArr2;
            System.arraycopy(pVarArr, 0, pVarArr2, 0, length);
        } else {
            this.f12631f = new p[0];
        }
        if (sVarArr == null) {
            this.g = new s[0];
            return;
        }
        int length2 = sVarArr.length;
        s[] sVarArr2 = new s[length2];
        this.g = sVarArr2;
        System.arraycopy(sVarArr, 0, sVarArr2, 0, length2);
    }

    @Override // org.apache.http.p
    public void a(o oVar, e eVar) throws HttpException, IOException {
        for (p pVar : this.f12631f) {
            pVar.a(oVar, eVar);
        }
    }

    @Override // org.apache.http.s
    public void c(q qVar, e eVar) throws HttpException, IOException {
        for (s sVar : this.g) {
            sVar.c(qVar, eVar);
        }
    }
}
