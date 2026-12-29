package b.d.a.a.i;

import java.util.Set;

/* JADX INFO: compiled from: TransportFactoryImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class n implements b.d.a.a.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<b.d.a.a.b> f2317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f2318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f2319c;

    n(Set<b.d.a.a.b> set, m mVar, q qVar) {
        this.f2317a = set;
        this.f2318b = mVar;
        this.f2319c = qVar;
    }

    @Override // b.d.a.a.g
    public <T> b.d.a.a.f<T> a(String str, Class<T> cls, b.d.a.a.e<T, byte[]> eVar) {
        return b(str, cls, b.d.a.a.b.b("proto"), eVar);
    }

    @Override // b.d.a.a.g
    public <T> b.d.a.a.f<T> b(String str, Class<T> cls, b.d.a.a.b bVar, b.d.a.a.e<T, byte[]> eVar) {
        if (this.f2317a.contains(bVar)) {
            return new p(this.f2318b, str, bVar, eVar, this.f2319c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f2317a));
    }
}
