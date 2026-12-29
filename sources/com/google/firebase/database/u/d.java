package com.google.firebase.database.u;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: CompoundHash.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<com.google.firebase.database.s.l> f9023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f9024b;

    /* JADX INFO: compiled from: CompoundHash.java */
    class a extends com.google.firebase.database.u.c.AbstractC0271c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f9025a;

        a(b bVar) {
            this.f9025a = bVar;
        }

        @Override // com.google.firebase.database.u.c.AbstractC0271c
        public void b(com.google.firebase.database.u.b bVar, n nVar) {
            this.f9025a.q(bVar);
            d.f(nVar, this.f9025a);
            this.f9025a.l();
        }
    }

    /* JADX INFO: compiled from: CompoundHash.java */
    static class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f9029d;
        private final InterfaceC0272d h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f9026a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Stack<com.google.firebase.database.u.b> f9027b = new Stack<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9028c = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f9030e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<com.google.firebase.database.s.l> f9031f = new ArrayList();
        private final List<String> g = new ArrayList();

        public b(InterfaceC0272d interfaceC0272d) {
            this.h = interfaceC0272d;
        }

        private void g(StringBuilder sb, com.google.firebase.database.u.b bVar) {
            sb.append(com.google.firebase.database.s.h0.l.j(bVar.g()));
        }

        private com.google.firebase.database.s.l k(int i) {
            com.google.firebase.database.u.b[] bVarArr = new com.google.firebase.database.u.b[i];
            for (int i2 = 0; i2 < i; i2++) {
                bVarArr[i2] = this.f9027b.get(i2);
            }
            return new com.google.firebase.database.s.l(bVarArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() {
            this.f9029d--;
            if (h()) {
                this.f9026a.append(")");
            }
            this.f9030e = true;
        }

        private void m() {
            com.google.firebase.database.s.h0.l.g(h(), "Can't end range without starting a range!");
            for (int i = 0; i < this.f9029d; i++) {
                this.f9026a.append(")");
            }
            this.f9026a.append(")");
            com.google.firebase.database.s.l lVarK = k(this.f9028c);
            this.g.add(com.google.firebase.database.s.h0.l.i(this.f9026a.toString()));
            this.f9031f.add(lVarK);
            this.f9026a = null;
        }

        private void n() {
            if (h()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            this.f9026a = sb;
            sb.append("(");
            Iterator<com.google.firebase.database.u.b> it = k(this.f9029d).iterator();
            while (it.hasNext()) {
                g(this.f9026a, it.next());
                this.f9026a.append(":(");
            }
            this.f9030e = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o() {
            com.google.firebase.database.s.h0.l.g(this.f9029d == 0, "Can't finish hashing in the middle processing a child");
            if (h()) {
                m();
            }
            this.g.add(BuildConfig.FLAVOR);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(k<?> kVar) {
            n();
            this.f9028c = this.f9029d;
            this.f9026a.append(kVar.U1(n.b.V2));
            this.f9030e = true;
            if (this.h.a(this)) {
                m();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q(com.google.firebase.database.u.b bVar) {
            n();
            if (this.f9030e) {
                this.f9026a.append(",");
            }
            g(this.f9026a, bVar);
            this.f9026a.append(":(");
            if (this.f9029d == this.f9027b.size()) {
                this.f9027b.add(bVar);
            } else {
                this.f9027b.set(this.f9029d, bVar);
            }
            this.f9029d++;
            this.f9030e = false;
        }

        public boolean h() {
            return this.f9026a != null;
        }

        public int i() {
            return this.f9026a.length();
        }

        public com.google.firebase.database.s.l j() {
            return k(this.f9029d);
        }
    }

    /* JADX INFO: compiled from: CompoundHash.java */
    private static class c implements InterfaceC0272d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f9032a;

        public c(n nVar) {
            this.f9032a = Math.max(512L, (long) Math.sqrt(com.google.firebase.database.s.h0.e.b(nVar) * 100));
        }

        @Override // com.google.firebase.database.u.d.InterfaceC0272d
        public boolean a(b bVar) {
            return ((long) bVar.i()) > this.f9032a && (bVar.j().isEmpty() || !bVar.j().R().equals(com.google.firebase.database.u.b.p()));
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.u.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompoundHash.java */
    public interface InterfaceC0272d {
        boolean a(b bVar);
    }

    private d(List<com.google.firebase.database.s.l> list, List<String> list2) {
        if (list.size() != list2.size() - 1) {
            throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
        }
        this.f9023a = list;
        this.f9024b = list2;
    }

    public static d b(n nVar) {
        return c(nVar, new c(nVar));
    }

    public static d c(n nVar, InterfaceC0272d interfaceC0272d) {
        if (nVar.isEmpty()) {
            return new d(Collections.emptyList(), Collections.singletonList(BuildConfig.FLAVOR));
        }
        b bVar = new b(interfaceC0272d);
        f(nVar, bVar);
        bVar.o();
        return new d(bVar.f9031f, bVar.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(n nVar, b bVar) {
        if (nVar.C0()) {
            bVar.p((k) nVar);
            return;
        }
        if (nVar.isEmpty()) {
            throw new IllegalArgumentException("Can't calculate hash on empty node!");
        }
        if (nVar instanceof com.google.firebase.database.u.c) {
            ((com.google.firebase.database.u.c) nVar).L(new a(bVar), true);
            return;
        }
        throw new IllegalStateException("Expected children node, but got: " + nVar);
    }

    public List<String> d() {
        return Collections.unmodifiableList(this.f9024b);
    }

    public List<com.google.firebase.database.s.l> e() {
        return Collections.unmodifiableList(this.f9023a);
    }
}
