package b.d.b.a.b.e.d;

import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.http.s;

/* JADX INFO: compiled from: AbstractGoogleJsonClientRequest.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> extends b.d.b.a.b.e.b<T> {
    private final Object p;

    /* JADX WARN: Illegal instructions before constructor call */
    protected b(a aVar, String str, String str2, Object obj, Class<T> cls) {
        com.google.api.client.http.g0.a aVar2;
        if (obj == null) {
            aVar2 = null;
        } else {
            com.google.api.client.http.g0.a aVar3 = new com.google.api.client.http.g0.a(aVar.j(), obj);
            aVar3.i(aVar.d().c().isEmpty() ? null : "data");
            aVar2 = aVar3;
        }
        super(aVar, str, str2, aVar2, cls);
        this.p = obj;
    }

    @Override // b.d.b.a.b.e.b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public a m() {
        return (a) super.m();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // b.d.b.a.b.e.b
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public GoogleJsonResponseException q(s sVar) {
        return GoogleJsonResponseException.b(m().j(), sVar);
    }

    @Override // b.d.b.a.b.e.b
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public b<T> e(String str, Object obj) {
        return (b) super.e(str, obj);
    }
}
