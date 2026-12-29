package kotlin.m.e.a;

/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends a {
    private transient kotlin.m.a<Object> g;
    private final kotlin.m.c h;

    public c(kotlin.m.a<Object> aVar, kotlin.m.c cVar) {
        super(aVar);
        this.h = cVar;
    }

    @Override // kotlin.m.a
    public kotlin.m.c c() {
        kotlin.m.c cVar = this.h;
        if (cVar != null) {
            return cVar;
        }
        kotlin.n.c.f.f();
        throw null;
    }

    @Override // kotlin.m.e.a.a
    protected void e() {
        kotlin.m.a<?> aVar = this.g;
        if (aVar != null && aVar != this) {
            kotlin.m.c.a aVarC = c().c(kotlin.m.b.f12216a);
            if (aVarC == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            ((kotlin.m.b) aVarC).a(aVar);
        }
        this.g = b.f12220f;
    }

    public final kotlin.m.a<Object> f() {
        kotlin.m.a<Object> aVarB = this.g;
        if (aVarB == null) {
            kotlin.m.b bVar = (kotlin.m.b) c().c(kotlin.m.b.f12216a);
            if (bVar == null || (aVarB = bVar.b(this)) == null) {
                aVarB = this;
            }
            this.g = aVarB;
        }
        return aVarB;
    }

    public c(kotlin.m.a<Object> aVar) {
        this(aVar, aVar != null ? aVar.c() : null);
    }
}
