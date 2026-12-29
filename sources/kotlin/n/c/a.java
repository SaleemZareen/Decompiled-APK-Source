package kotlin.n.c;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: CallableReference.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements kotlin.o.a, Serializable {
    public static final Object h = C0354a.f12228f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient kotlin.o.a f12227f;
    protected final Object g;

    /* JADX INFO: renamed from: kotlin.n.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallableReference.java */
    private static class C0354a implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final C0354a f12228f = new C0354a();

        private C0354a() {
        }

        private Object readResolve() throws ObjectStreamException {
            return f12228f;
        }
    }

    public a() {
        this(h);
    }

    public kotlin.o.a a() {
        kotlin.o.a aVar = this.f12227f;
        if (aVar != null) {
            return aVar;
        }
        kotlin.o.a aVarB = b();
        this.f12227f = aVarB;
        return aVarB;
    }

    protected abstract kotlin.o.a b();

    public Object c() {
        return this.g;
    }

    public String d() {
        throw new AbstractMethodError();
    }

    public kotlin.o.c e() {
        throw new AbstractMethodError();
    }

    public String f() {
        throw new AbstractMethodError();
    }

    protected a(Object obj) {
        this.g = obj;
    }
}
