package org.apache.http.conn.r;

import java.net.InetAddress;
import org.apache.http.j0.h;
import org.apache.http.l;

/* JADX INFO: compiled from: RouteTracker.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements e, Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f12522f;
    private final InetAddress g;
    private boolean h;
    private l[] i;
    private e.b j;
    private e.a k;
    private boolean l;

    public f(l lVar, InetAddress inetAddress) {
        org.apache.http.j0.a.i(lVar, "Target host");
        this.f12522f = lVar;
        this.g = inetAddress;
        this.j = e.b.PLAIN;
        this.k = e.a.PLAIN;
    }

    @Override // org.apache.http.conn.r.e
    public final int a() {
        if (!this.h) {
            return 0;
        }
        l[] lVarArr = this.i;
        if (lVarArr == null) {
            return 1;
        }
        return 1 + lVarArr.length;
    }

    @Override // org.apache.http.conn.r.e
    public final boolean c() {
        return this.l;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.conn.r.e
    public final InetAddress d() {
        return this.g;
    }

    @Override // org.apache.http.conn.r.e
    public final boolean e() {
        return this.j == e.b.TUNNELLED;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.h == fVar.h && this.l == fVar.l && this.j == fVar.j && this.k == fVar.k && h.a(this.f12522f, fVar.f12522f) && h.a(this.g, fVar.g) && h.b(this.i, fVar.i);
    }

    @Override // org.apache.http.conn.r.e
    public final l g(int i) {
        org.apache.http.j0.a.g(i, "Hop index");
        int iA = a();
        org.apache.http.j0.a.a(i < iA, "Hop index exceeds tracked route length");
        return i < iA - 1 ? this.i[i] : this.f12522f;
    }

    @Override // org.apache.http.conn.r.e
    public final l h() {
        return this.f12522f;
    }

    public final int hashCode() {
        int iD = h.d(h.d(17, this.f12522f), this.g);
        l[] lVarArr = this.i;
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                iD = h.d(iD, lVar);
            }
        }
        return h.d(h.d(h.e(h.e(iD, this.h), this.l), this.j), this.k);
    }

    @Override // org.apache.http.conn.r.e
    public final boolean i() {
        return this.k == e.a.LAYERED;
    }

    @Override // org.apache.http.conn.r.e
    public final l k() {
        l[] lVarArr = this.i;
        if (lVarArr == null) {
            return null;
        }
        return lVarArr[0];
    }

    public final void l(l lVar, boolean z) {
        org.apache.http.j0.a.i(lVar, "Proxy host");
        org.apache.http.j0.b.a(!this.h, "Already connected");
        this.h = true;
        this.i = new l[]{lVar};
        this.l = z;
    }

    public final void m(boolean z) {
        org.apache.http.j0.b.a(!this.h, "Already connected");
        this.h = true;
        this.l = z;
    }

    public final boolean p() {
        return this.h;
    }

    public final void q(boolean z) {
        org.apache.http.j0.b.a(this.h, "No layered protocol unless connected");
        this.k = e.a.LAYERED;
        this.l = z;
    }

    public void r() {
        this.h = false;
        this.i = null;
        this.j = e.b.PLAIN;
        this.k = e.a.PLAIN;
        this.l = false;
    }

    public final b s() {
        if (this.h) {
            return new b(this.f12522f, this.g, this.i, this.l, this.j, this.k);
        }
        return null;
    }

    public final void t(boolean z) {
        org.apache.http.j0.b.a(this.h, "No tunnel unless connected");
        org.apache.http.j0.b.b(this.i, "No tunnel without proxy");
        this.j = e.b.TUNNELLED;
        this.l = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((a() * 30) + 50);
        sb.append("RouteTracker[");
        InetAddress inetAddress = this.g;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append('{');
        if (this.h) {
            sb.append('c');
        }
        if (this.j == e.b.TUNNELLED) {
            sb.append('t');
        }
        if (this.k == e.a.LAYERED) {
            sb.append('l');
        }
        if (this.l) {
            sb.append('s');
        }
        sb.append("}->");
        l[] lVarArr = this.i;
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                sb.append(lVar);
                sb.append("->");
            }
        }
        sb.append(this.f12522f);
        sb.append(']');
        return sb.toString();
    }

    public f(b bVar) {
        this(bVar.h(), bVar.d());
    }
}
