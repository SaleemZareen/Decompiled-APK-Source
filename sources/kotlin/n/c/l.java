package kotlin.n.c;

/* JADX INFO: compiled from: ReflectionFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class l {
    public kotlin.o.b a(Class cls) {
        return new c(cls);
    }

    public kotlin.o.d b(h hVar) {
        return hVar;
    }

    public String c(e eVar) {
        String string = eVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String d(g gVar) {
        return c(gVar);
    }
}
