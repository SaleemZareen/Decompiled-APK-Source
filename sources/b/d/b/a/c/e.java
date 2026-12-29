package b.d.b.a.c;

import b.d.b.a.d.v;
import b.d.b.a.d.x;
import b.d.b.a.d.y;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: JsonObjectParser.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f2723b;

    /* JADX INFO: compiled from: JsonObjectParser.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f2724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Collection<String> f2725b = y.a();

        public a(c cVar) {
            x.d(cVar);
            this.f2724a = cVar;
        }

        public e a() {
            return new e(this);
        }

        public a b(Collection<String> collection) {
            this.f2725b = collection;
            return this;
        }
    }

    protected e(a aVar) {
        this.f2722a = aVar.f2724a;
        this.f2723b = new HashSet(aVar.f2725b);
    }

    private void d(f fVar) throws IOException {
        if (this.f2723b.isEmpty()) {
            return;
        }
        try {
            x.c((fVar.z(this.f2723b) == null || fVar.f() == i.END_OBJECT) ? false : true, "wrapper key(s) not found: %s", this.f2723b);
        } catch (Throwable th) {
            fVar.a();
            throw th;
        }
    }

    @Override // b.d.b.a.d.v
    public <T> T a(InputStream inputStream, Charset charset, Class<T> cls) throws IOException {
        return (T) e(inputStream, charset, cls);
    }

    public final c b() {
        return this.f2722a;
    }

    public Set<String> c() {
        return Collections.unmodifiableSet(this.f2723b);
    }

    public Object e(InputStream inputStream, Charset charset, Type type) throws IOException {
        f fVarC = this.f2722a.c(inputStream, charset);
        d(fVarC);
        return fVarC.q(type, true);
    }
}
