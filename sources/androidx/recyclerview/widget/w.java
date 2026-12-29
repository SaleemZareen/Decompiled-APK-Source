package androidx.recyclerview.widget;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a.e.g<RecyclerView.c0, a> f2048a = new a.e.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a.e.d<RecyclerView.c0> f2049b = new a.e.d<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static a.h.k.e<a> f2050d = new a.h.k.f(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.l.c f2052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        RecyclerView.l.c f2053c;

        private a() {
        }

        static void a() {
            while (f2050d.b() != null) {
            }
        }

        static a b() {
            a aVarB = f2050d.b();
            return aVarB == null ? new a() : aVarB;
        }

        static void c(a aVar) {
            aVar.f2051a = 0;
            aVar.f2052b = null;
            aVar.f2053c = null;
            f2050d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: ViewInfoStore.java */
    interface b {
        void a(RecyclerView.c0 c0Var);

        void b(RecyclerView.c0 c0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void c(RecyclerView.c0 c0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void d(RecyclerView.c0 c0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);
    }

    w() {
    }

    private RecyclerView.l.c l(RecyclerView.c0 c0Var, int i) {
        a aVarM;
        RecyclerView.l.c cVar;
        int iF = this.f2048a.f(c0Var);
        if (iF >= 0 && (aVarM = this.f2048a.m(iF)) != null) {
            int i2 = aVarM.f2051a;
            if ((i2 & i) != 0) {
                int i3 = (i ^ (-1)) & i2;
                aVarM.f2051a = i3;
                if (i == 4) {
                    cVar = aVarM.f2052b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarM.f2053c;
                }
                if ((i3 & 12) == 0) {
                    this.f2048a.k(iF);
                    a.c(aVarM);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.c0 c0Var, RecyclerView.l.c cVar) {
        a aVarB = this.f2048a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2048a.put(c0Var, aVarB);
        }
        aVarB.f2051a |= 2;
        aVarB.f2052b = cVar;
    }

    void b(RecyclerView.c0 c0Var) {
        a aVarB = this.f2048a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2048a.put(c0Var, aVarB);
        }
        aVarB.f2051a |= 1;
    }

    void c(long j, RecyclerView.c0 c0Var) {
        this.f2049b.l(j, c0Var);
    }

    void d(RecyclerView.c0 c0Var, RecyclerView.l.c cVar) {
        a aVarB = this.f2048a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2048a.put(c0Var, aVarB);
        }
        aVarB.f2053c = cVar;
        aVarB.f2051a |= 8;
    }

    void e(RecyclerView.c0 c0Var, RecyclerView.l.c cVar) {
        a aVarB = this.f2048a.get(c0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.f2048a.put(c0Var, aVarB);
        }
        aVarB.f2052b = cVar;
        aVarB.f2051a |= 4;
    }

    void f() {
        this.f2048a.clear();
        this.f2049b.c();
    }

    RecyclerView.c0 g(long j) {
        return this.f2049b.g(j);
    }

    boolean h(RecyclerView.c0 c0Var) {
        a aVar = this.f2048a.get(c0Var);
        return (aVar == null || (aVar.f2051a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.c0 c0Var) {
        a aVar = this.f2048a.get(c0Var);
        return (aVar == null || (aVar.f2051a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.c0 c0Var) {
        p(c0Var);
    }

    RecyclerView.l.c m(RecyclerView.c0 c0Var) {
        return l(c0Var, 8);
    }

    RecyclerView.l.c n(RecyclerView.c0 c0Var) {
        return l(c0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.f2048a.size() - 1; size >= 0; size--) {
            RecyclerView.c0 c0VarI = this.f2048a.i(size);
            a aVarK = this.f2048a.k(size);
            int i = aVarK.f2051a;
            if ((i & 3) == 3) {
                bVar.a(c0VarI);
            } else if ((i & 1) != 0) {
                RecyclerView.l.c cVar = aVarK.f2052b;
                if (cVar == null) {
                    bVar.a(c0VarI);
                } else {
                    bVar.c(c0VarI, cVar, aVarK.f2053c);
                }
            } else if ((i & 14) == 14) {
                bVar.b(c0VarI, aVarK.f2052b, aVarK.f2053c);
            } else if ((i & 12) == 12) {
                bVar.d(c0VarI, aVarK.f2052b, aVarK.f2053c);
            } else if ((i & 4) != 0) {
                bVar.c(c0VarI, aVarK.f2052b, null);
            } else if ((i & 8) != 0) {
                bVar.b(c0VarI, aVarK.f2052b, aVarK.f2053c);
            }
            a.c(aVarK);
        }
    }

    void p(RecyclerView.c0 c0Var) {
        a aVar = this.f2048a.get(c0Var);
        if (aVar == null) {
            return;
        }
        aVar.f2051a &= -2;
    }

    void q(RecyclerView.c0 c0Var) {
        for (int iQ = this.f2049b.q() - 1; iQ >= 0; iQ--) {
            if (c0Var == this.f2049b.r(iQ)) {
                this.f2049b.p(iQ);
                break;
            }
        }
        a aVarRemove = this.f2048a.remove(c0Var);
        if (aVarRemove != null) {
            a.c(aVarRemove);
        }
    }
}
