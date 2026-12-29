package kotlin.m.e.a;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: DebugMetadata.kt */
/* JADX INFO: loaded from: classes2.dex */
final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f12222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f12223c = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f12221a = new a(null, null, null);

    /* JADX INFO: compiled from: DebugMetadata.kt */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f12224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f12225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f12226c;

        public a(Method method, Method method2, Method method3) {
            this.f12224a = method;
            this.f12225b = method2;
            this.f12226c = method3;
        }
    }

    private g() {
    }

    private final a a(kotlin.m.e.a.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));
            f12222b = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f12221a;
            f12222b = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.m.e.a.a aVar) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        kotlin.n.c.f.c(aVar, "continuation");
        a aVarA = f12222b;
        if (aVarA == null) {
            aVarA = a(aVar);
        }
        if (aVarA == f12221a || (method = aVarA.f12224a) == null || (objInvoke = method.invoke(aVar.getClass(), new Object[0])) == null || (method2 = aVarA.f12225b) == null || (objInvoke2 = method2.invoke(objInvoke, new Object[0])) == null) {
            return null;
        }
        Method method3 = aVarA.f12226c;
        Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, new Object[0]) : null;
        return (String) (objInvoke3 instanceof String ? objInvoke3 : null);
    }
}
