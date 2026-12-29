package b.d.b.a.d;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: ArrayValueMap.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f2747a = b.d.b.a.d.a.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Field, a> f2748b = b.d.b.a.d.a.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f2749c;

    /* JADX INFO: compiled from: ArrayValueMap.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<?> f2750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<Object> f2751b = new ArrayList<>();

        a(Class<?> cls) {
            this.f2750a = cls;
        }

        void a(Class<?> cls, Object obj) {
            x.a(cls == this.f2750a);
            this.f2751b.add(obj);
        }

        Object b() {
            return e0.o(this.f2751b, this.f2750a);
        }
    }

    public b(Object obj) {
        this.f2749c = obj;
    }

    public void a(Field field, Class<?> cls, Object obj) {
        a aVar = this.f2748b.get(field);
        if (aVar == null) {
            aVar = new a(cls);
            this.f2748b.put(field, aVar);
        }
        aVar.a(cls, obj);
    }

    public void b() {
        for (Map.Entry<String, a> entry : this.f2747a.entrySet()) {
            ((Map) this.f2749c).put(entry.getKey(), entry.getValue().b());
        }
        for (Map.Entry<Field, a> entry2 : this.f2748b.entrySet()) {
            l.l(entry2.getKey(), this.f2749c, entry2.getValue().b());
        }
    }
}
