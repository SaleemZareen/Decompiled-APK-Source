package com.google.firebase.database.u;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ChildrenNode.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements n {
    public static Comparator<com.google.firebase.database.u.b> i = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.firebase.database.q.c<com.google.firebase.database.u.b, n> f9018f;
    private final n g;
    private String h;

    /* JADX INFO: compiled from: ChildrenNode.java */
    class a implements Comparator<com.google.firebase.database.u.b> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(com.google.firebase.database.u.b bVar, com.google.firebase.database.u.b bVar2) {
            return bVar.compareTo(bVar2);
        }
    }

    /* JADX INFO: compiled from: ChildrenNode.java */
    class b extends com.google.firebase.database.q.h.b<com.google.firebase.database.u.b, n> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f9019a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC0271c f9020b;

        b(AbstractC0271c abstractC0271c) {
            this.f9020b = abstractC0271c;
        }

        @Override // com.google.firebase.database.q.h.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.database.u.b bVar, n nVar) {
            if (!this.f9019a && bVar.compareTo(com.google.firebase.database.u.b.p()) > 0) {
                this.f9019a = true;
                this.f9020b.b(com.google.firebase.database.u.b.p(), c.this.K());
            }
            this.f9020b.b(bVar, nVar);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.u.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChildrenNode.java */
    public static abstract class AbstractC0271c extends com.google.firebase.database.q.h.b<com.google.firebase.database.u.b, n> {
        public abstract void b(com.google.firebase.database.u.b bVar, n nVar);

        @Override // com.google.firebase.database.q.h.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.database.u.b bVar, n nVar) {
            b(bVar, nVar);
        }
    }

    /* JADX INFO: compiled from: ChildrenNode.java */
    private static class d implements Iterator<m> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Iterator<Map.Entry<com.google.firebase.database.u.b, n>> f9022f;

        public d(Iterator<Map.Entry<com.google.firebase.database.u.b, n>> it) {
            this.f9022f = it;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public m next() {
            Map.Entry<com.google.firebase.database.u.b, n> next = this.f9022f.next();
            return new m(next.getKey(), next.getValue());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9022f.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f9022f.remove();
        }
    }

    protected c() {
        this.h = null;
        this.f9018f = com.google.firebase.database.q.c.a.b(i);
        this.g = r.a();
    }

    private static void H(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(" ");
        }
    }

    private void O(StringBuilder sb, int i2) {
        if (this.f9018f.isEmpty() && this.g.isEmpty()) {
            sb.append("{ }");
            return;
        }
        sb.append("{\n");
        for (Map.Entry<com.google.firebase.database.u.b, n> entry : this.f9018f) {
            int i3 = i2 + 2;
            H(sb, i3);
            sb.append(entry.getKey().g());
            sb.append("=");
            if (entry.getValue() instanceof c) {
                ((c) entry.getValue()).O(sb, i3);
            } else {
                sb.append(entry.getValue().toString());
            }
            sb.append("\n");
        }
        if (!this.g.isEmpty()) {
            H(sb, i2 + 2);
            sb.append(".priority=");
            sb.append(this.g.toString());
            sb.append("\n");
        }
        H(sb, i2);
        sb.append("}");
    }

    @Override // com.google.firebase.database.u.n
    public n A0(n nVar) {
        return this.f9018f.isEmpty() ? g.Q() : new c(this.f9018f, nVar);
    }

    @Override // com.google.firebase.database.u.n
    public boolean C0() {
        return false;
    }

    @Override // com.google.firebase.database.u.n
    public n F(com.google.firebase.database.u.b bVar) {
        if (!bVar.H() || this.g.isEmpty()) {
            return this.f9018f.b(bVar) ? this.f9018f.c(bVar) : g.Q();
        }
        return this.g;
    }

    @Override // com.google.firebase.database.u.n
    public Iterator<m> F1() {
        return new d(this.f9018f.F1());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: I */
    public int compareTo(n nVar) {
        if (isEmpty()) {
            return nVar.isEmpty() ? 0 : -1;
        }
        if (nVar.C0() || nVar.isEmpty()) {
            return 1;
        }
        return nVar == n.f9042e ? -1 : 0;
    }

    public void J(AbstractC0271c abstractC0271c) {
        L(abstractC0271c, false);
    }

    @Override // com.google.firebase.database.u.n
    public n K() {
        return this.g;
    }

    public void L(AbstractC0271c abstractC0271c, boolean z) {
        if (!z || K().isEmpty()) {
            this.f9018f.l(abstractC0271c);
        } else {
            this.f9018f.l(new b(abstractC0271c));
        }
    }

    public com.google.firebase.database.u.b M() {
        return this.f9018f.f();
    }

    public com.google.firebase.database.u.b N() {
        return this.f9018f.e();
    }

    @Override // com.google.firebase.database.u.n
    public com.google.firebase.database.u.b U0(com.google.firebase.database.u.b bVar) {
        return this.f9018f.j(bVar);
    }

    @Override // com.google.firebase.database.u.n
    public String U1(n.b bVar) {
        boolean z;
        n.b bVar2 = n.b.V1;
        if (bVar != bVar2) {
            throw new IllegalArgumentException("Hashes on children nodes only supported for V1");
        }
        StringBuilder sb = new StringBuilder();
        if (!this.g.isEmpty()) {
            sb.append("priority:");
            sb.append(this.g.U1(bVar2));
            sb.append(":");
        }
        ArrayList<m> arrayList = new ArrayList();
        Iterator<m> it = iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                m next = it.next();
                arrayList.add(next);
                z = z || !next.d().K().isEmpty();
            }
        }
        if (z) {
            Collections.sort(arrayList, q.j());
        }
        for (m mVar : arrayList) {
            String strY = mVar.d().y();
            if (!strY.equals(BuildConfig.FLAVOR)) {
                sb.append(":");
                sb.append(mVar.c().g());
                sb.append(":");
                sb.append(strY);
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.database.u.n
    public boolean W0(com.google.firebase.database.u.b bVar) {
        return !F(bVar).isEmpty();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!K().equals(cVar.K()) || this.f9018f.size() != cVar.f9018f.size()) {
            return false;
        }
        Iterator<Map.Entry<com.google.firebase.database.u.b, n>> it = this.f9018f.iterator();
        Iterator<Map.Entry<com.google.firebase.database.u.b, n>> it2 = cVar.f9018f.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<com.google.firebase.database.u.b, n> next = it.next();
            Map.Entry<com.google.firebase.database.u.b, n> next2 = it2.next();
            if (!next.getKey().equals(next2.getKey()) || !next.getValue().equals(next2.getValue())) {
                return false;
            }
        }
        if (it.hasNext() || it2.hasNext()) {
            throw new IllegalStateException("Something went wrong internally.");
        }
        return true;
    }

    @Override // com.google.firebase.database.u.n
    public Object getValue() {
        return u1(false);
    }

    public int hashCode() {
        int iHashCode = 0;
        for (m mVar : this) {
            iHashCode = (((iHashCode * 31) + mVar.c().hashCode()) * 17) + mVar.d().hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.firebase.database.u.n
    public boolean isEmpty() {
        return this.f9018f.isEmpty();
    }

    @Override // java.lang.Iterable
    public Iterator<m> iterator() {
        return new d(this.f9018f.iterator());
    }

    @Override // com.google.firebase.database.u.n
    public n k0(com.google.firebase.database.s.l lVar) {
        com.google.firebase.database.u.b bVarU = lVar.U();
        return bVarU == null ? this : F(bVarU).k0(lVar.X());
    }

    @Override // com.google.firebase.database.u.n
    public n n1(com.google.firebase.database.u.b bVar, n nVar) {
        if (bVar.H()) {
            return A0(nVar);
        }
        com.google.firebase.database.q.c<com.google.firebase.database.u.b, n> cVarN = this.f9018f;
        if (cVarN.b(bVar)) {
            cVarN = cVarN.o(bVar);
        }
        if (!nVar.isEmpty()) {
            cVarN = cVarN.n(bVar, nVar);
        }
        return cVarN.isEmpty() ? g.Q() : new c(cVarN, this.g);
    }

    @Override // com.google.firebase.database.u.n
    public n q1(com.google.firebase.database.s.l lVar, n nVar) {
        com.google.firebase.database.u.b bVarU = lVar.U();
        if (bVarU == null) {
            return nVar;
        }
        if (!bVarU.H()) {
            return n1(bVarU, F(bVarU).q1(lVar.X(), nVar));
        }
        com.google.firebase.database.s.h0.l.f(r.b(nVar));
        return A0(nVar);
    }

    @Override // com.google.firebase.database.u.n
    public int s() {
        return this.f9018f.size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        O(sb, 0);
        return sb.toString();
    }

    @Override // com.google.firebase.database.u.n
    public Object u1(boolean z) {
        Integer numK;
        if (isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        int i2 = 0;
        boolean z2 = true;
        int iIntValue = 0;
        for (Map.Entry<com.google.firebase.database.u.b, n> entry : this.f9018f) {
            String strG = entry.getKey().g();
            map.put(strG, entry.getValue().u1(z));
            i2++;
            if (z2) {
                if ((strG.length() > 1 && strG.charAt(0) == '0') || (numK = com.google.firebase.database.s.h0.l.k(strG)) == null || numK.intValue() < 0) {
                    z2 = false;
                } else if (numK.intValue() > iIntValue) {
                    iIntValue = numK.intValue();
                }
            }
        }
        if (z || !z2 || iIntValue >= i2 * 2) {
            if (z && !this.g.isEmpty()) {
                map.put(".priority", this.g.getValue());
            }
            return map;
        }
        ArrayList arrayList = new ArrayList(iIntValue + 1);
        for (int i3 = 0; i3 <= iIntValue; i3++) {
            arrayList.add(map.get(BuildConfig.FLAVOR + i3));
        }
        return arrayList;
    }

    @Override // com.google.firebase.database.u.n
    public String y() {
        if (this.h == null) {
            String strU1 = U1(n.b.V1);
            this.h = strU1.isEmpty() ? BuildConfig.FLAVOR : com.google.firebase.database.s.h0.l.i(strU1);
        }
        return this.h;
    }

    protected c(com.google.firebase.database.q.c<com.google.firebase.database.u.b, n> cVar, n nVar) {
        this.h = null;
        if (cVar.isEmpty() && !nVar.isEmpty()) {
            throw new IllegalArgumentException("Can't create empty ChildrenNode with priority!");
        }
        this.g = nVar;
        this.f9018f = cVar;
    }
}
