package org.apache.http.impl.conn.s;

import java.io.IOException;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;

/* JADX INFO: compiled from: RouteSpecificPool.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final org.apache.http.conn.r.b f12758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f12759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final org.apache.http.conn.q.b f12760d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final org.apache.commons.logging.a f12757a = org.apache.commons.logging.h.n(f.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final LinkedList<b> f12761e = new LinkedList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final Queue<h> f12762f = new LinkedList();
    protected int g = 0;

    public f(org.apache.http.conn.r.b bVar, org.apache.http.conn.q.b bVar2) {
        this.f12758b = bVar;
        this.f12760d = bVar2;
        this.f12759c = bVar2.a(bVar);
    }

    public b a(Object obj) {
        if (!this.f12761e.isEmpty()) {
            LinkedList<b> linkedList = this.f12761e;
            ListIterator<b> listIterator = linkedList.listIterator(linkedList.size());
            while (listIterator.hasPrevious()) {
                b bVarPrevious = listIterator.previous();
                if (bVarPrevious.a() == null || org.apache.http.j0.h.a(obj, bVarPrevious.a())) {
                    listIterator.remove();
                    return bVarPrevious;
                }
            }
        }
        if (f() != 0 || this.f12761e.isEmpty()) {
            return null;
        }
        b bVarRemove = this.f12761e.remove();
        bVarRemove.e();
        try {
            bVarRemove.g().close();
        } catch (IOException e2) {
            this.f12757a.b("I/O error closing connection", e2);
        }
        return bVarRemove;
    }

    public void b(b bVar) {
        org.apache.http.j0.a.a(this.f12758b.equals(bVar.h()), "Entry not planned for this pool");
        this.g++;
    }

    public boolean c(b bVar) {
        boolean zRemove = this.f12761e.remove(bVar);
        if (zRemove) {
            this.g--;
        }
        return zRemove;
    }

    public void d() {
        org.apache.http.j0.b.a(this.g > 0, "There is no entry that could be dropped");
        this.g--;
    }

    public void e(b bVar) {
        int i = this.g;
        if (i < 1) {
            throw new IllegalStateException("No entry created for this pool. " + this.f12758b);
        }
        if (i > this.f12761e.size()) {
            this.f12761e.add(bVar);
            return;
        }
        throw new IllegalStateException("No entry allocated from this pool. " + this.f12758b);
    }

    public int f() {
        return this.f12760d.a(this.f12758b) - this.g;
    }

    public final int g() {
        return this.f12759c;
    }

    public final org.apache.http.conn.r.b h() {
        return this.f12758b;
    }

    public boolean i() {
        return !this.f12762f.isEmpty();
    }

    public boolean j() {
        return this.g < 1 && this.f12762f.isEmpty();
    }

    public h k() {
        return this.f12762f.peek();
    }

    public void l(h hVar) {
        org.apache.http.j0.a.i(hVar, "Waiting thread");
        this.f12762f.add(hVar);
    }

    public void m(h hVar) {
        if (hVar == null) {
            return;
        }
        this.f12762f.remove(hVar);
    }
}
