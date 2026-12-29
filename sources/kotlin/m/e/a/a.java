package kotlin.m.e.a;

import kotlin.h;
import kotlin.i;

/* JADX WARN: Unexpected interfaces in signature: [java.io.Serializable] */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements kotlin.m.a<Object>, Object {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.m.a<Object> f12219f;

    public a(kotlin.m.a<Object> aVar) {
        this.f12219f = aVar;
    }

    @Override // kotlin.m.a
    public final void a(Object obj) {
        a aVar = this;
        while (true) {
            f.a(aVar);
            kotlin.m.a<Object> aVar2 = aVar.f12219f;
            if (aVar2 == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            try {
                obj = aVar.d(obj);
                if (obj == kotlin.m.d.d.b()) {
                    return;
                }
                h.a aVar3 = h.f12211f;
                h.a(obj);
            } catch (Throwable th) {
                h.a aVar4 = h.f12211f;
                obj = i.a(th);
                h.a(obj);
            }
            aVar.e();
            if (!(aVar2 instanceof a)) {
                aVar2.a(obj);
                return;
            }
            aVar = (a) aVar2;
        }
    }

    public StackTraceElement b() {
        return e.d(this);
    }

    protected abstract Object d(Object obj);

    protected void e() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object objB = b();
        if (objB == null) {
            objB = getClass().getName();
        }
        sb.append(objB);
        return sb.toString();
    }
}
