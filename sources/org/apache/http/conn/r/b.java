package org.apache.http.conn.r;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.apache.http.j0.h;
import org.apache.http.l;

/* JADX INFO: compiled from: HttpRoute.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements e, Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f12519f;
    private final InetAddress g;
    private final List<l> h;
    private final e.b i;
    private final e.a j;
    private final boolean k;

    private b(l lVar, InetAddress inetAddress, List<l> list, boolean z, e.b bVar, e.a aVar) {
        org.apache.http.j0.a.i(lVar, "Target host");
        this.f12519f = m(lVar);
        this.g = inetAddress;
        if (list == null || list.isEmpty()) {
            this.h = null;
        } else {
            this.h = new ArrayList(list);
        }
        if (bVar == e.b.TUNNELLED) {
            org.apache.http.j0.a.a(this.h != null, "Proxy required if tunnelled");
        }
        this.k = z;
        this.i = bVar == null ? e.b.PLAIN : bVar;
        this.j = aVar == null ? e.a.PLAIN : aVar;
    }

    private static int l(String str) {
        if ("http".equalsIgnoreCase(str)) {
            return 80;
        }
        return "https".equalsIgnoreCase(str) ? 443 : -1;
    }

    private static l m(l lVar) {
        if (lVar.d() >= 0) {
            return lVar;
        }
        InetAddress inetAddressA = lVar.a();
        String strE = lVar.e();
        return inetAddressA != null ? new l(inetAddressA, l(strE), strE) : new l(lVar.c(), l(strE), strE);
    }

    @Override // org.apache.http.conn.r.e
    public final int a() {
        List<l> list = this.h;
        if (list != null) {
            return 1 + list.size();
        }
        return 1;
    }

    @Override // org.apache.http.conn.r.e
    public final boolean c() {
        return this.k;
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
        return this.i == e.b.TUNNELLED;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.k == bVar.k && this.i == bVar.i && this.j == bVar.j && h.a(this.f12519f, bVar.f12519f) && h.a(this.g, bVar.g) && h.a(this.h, bVar.h);
    }

    @Override // org.apache.http.conn.r.e
    public final l g(int i) {
        org.apache.http.j0.a.g(i, "Hop index");
        int iA = a();
        org.apache.http.j0.a.a(i < iA, "Hop index exceeds tracked route length");
        return i < iA - 1 ? this.h.get(i) : this.f12519f;
    }

    @Override // org.apache.http.conn.r.e
    public final l h() {
        return this.f12519f;
    }

    public final int hashCode() {
        int iD = h.d(h.d(17, this.f12519f), this.g);
        List<l> list = this.h;
        if (list != null) {
            Iterator<l> it = list.iterator();
            while (it.hasNext()) {
                iD = h.d(iD, it.next());
            }
        }
        return h.d(h.d(h.e(iD, this.k), this.i), this.j);
    }

    @Override // org.apache.http.conn.r.e
    public final boolean i() {
        return this.j == e.a.LAYERED;
    }

    @Override // org.apache.http.conn.r.e
    public final l k() {
        List<l> list = this.h;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.h.get(0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((a() * 30) + 50);
        InetAddress inetAddress = this.g;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append('{');
        if (this.i == e.b.TUNNELLED) {
            sb.append('t');
        }
        if (this.j == e.a.LAYERED) {
            sb.append('l');
        }
        if (this.k) {
            sb.append('s');
        }
        sb.append("}->");
        List<l> list = this.h;
        if (list != null) {
            Iterator<l> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("->");
            }
        }
        sb.append(this.f12519f);
        return sb.toString();
    }

    public b(l lVar, InetAddress inetAddress, l[] lVarArr, boolean z, e.b bVar, e.a aVar) {
        this(lVar, inetAddress, (List<l>) (lVarArr != null ? Arrays.asList(lVarArr) : null), z, bVar, aVar);
    }

    public b(l lVar, InetAddress inetAddress, boolean z) {
        this(lVar, inetAddress, (List<l>) Collections.emptyList(), z, e.b.PLAIN, e.a.PLAIN);
    }

    public b(l lVar) {
        this(lVar, (InetAddress) null, (List<l>) Collections.emptyList(), false, e.b.PLAIN, e.a.PLAIN);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(l lVar, InetAddress inetAddress, l lVar2, boolean z) {
        this(lVar, inetAddress, (List<l>) Collections.singletonList(lVar2), z, z ? e.b.TUNNELLED : e.b.PLAIN, z ? e.a.LAYERED : e.a.PLAIN);
        org.apache.http.j0.a.i(lVar2, "Proxy host");
    }
}
