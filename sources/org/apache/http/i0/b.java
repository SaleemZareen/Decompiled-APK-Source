package org.apache.http.i0;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.o;
import org.apache.http.p;
import org.apache.http.q;
import org.apache.http.s;

/* JADX INFO: compiled from: BasicHttpProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class b implements g, Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final List<p> f12625f = new ArrayList();
    protected final List<s> g = new ArrayList();

    @Override // org.apache.http.p
    public void a(o oVar, e eVar) throws HttpException, IOException {
        Iterator<p> it = this.f12625f.iterator();
        while (it.hasNext()) {
            it.next().a(oVar, eVar);
        }
    }

    @Override // org.apache.http.s
    public void c(q qVar, e eVar) throws HttpException, IOException {
        Iterator<s> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().c(qVar, eVar);
        }
    }

    public Object clone() throws CloneNotSupportedException {
        b bVar = (b) super.clone();
        i(bVar);
        return bVar;
    }

    public final void d(p pVar) {
        g(pVar);
    }

    public final void e(s sVar) {
        h(sVar);
    }

    public void g(p pVar) {
        if (pVar == null) {
            return;
        }
        this.f12625f.add(pVar);
    }

    public void h(s sVar) {
        if (sVar == null) {
            return;
        }
        this.g.add(sVar);
    }

    protected void i(b bVar) {
        bVar.f12625f.clear();
        bVar.f12625f.addAll(this.f12625f);
        bVar.g.clear();
        bVar.g.addAll(this.g);
    }

    public p k(int i) {
        if (i < 0 || i >= this.f12625f.size()) {
            return null;
        }
        return this.f12625f.get(i);
    }

    public int l() {
        return this.f12625f.size();
    }

    public s m(int i) {
        if (i < 0 || i >= this.g.size()) {
            return null;
        }
        return this.g.get(i);
    }

    public int p() {
        return this.g.size();
    }
}
