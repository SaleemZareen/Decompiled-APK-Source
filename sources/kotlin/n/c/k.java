package kotlin.n.c;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f12230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final kotlin.o.b[] f12231b;

    static {
        l lVar = null;
        try {
            lVar = (l) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (lVar == null) {
            lVar = new l();
        }
        f12230a = lVar;
        f12231b = new kotlin.o.b[0];
    }

    public static kotlin.o.b a(Class cls) {
        return f12230a.a(cls);
    }

    public static kotlin.o.d b(h hVar) {
        f12230a.b(hVar);
        return hVar;
    }

    public static String c(g gVar) {
        return f12230a.d(gVar);
    }
}
