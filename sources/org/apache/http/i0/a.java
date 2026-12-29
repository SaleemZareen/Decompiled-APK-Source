package org.apache.http.i0;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BasicHttpContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f12624f;
    private final Map<String, Object> g;

    public a() {
        this(null);
    }

    @Override // org.apache.http.i0.e
    public Object a(String str) {
        e eVar;
        org.apache.http.j0.a.i(str, "Id");
        Object obj = this.g.get(str);
        return (obj != null || (eVar = this.f12624f) == null) ? obj : eVar.a(str);
    }

    @Override // org.apache.http.i0.e
    public void b(String str, Object obj) {
        org.apache.http.j0.a.i(str, "Id");
        if (obj != null) {
            this.g.put(str, obj);
        } else {
            this.g.remove(str);
        }
    }

    public String toString() {
        return this.g.toString();
    }

    public a(e eVar) {
        this.g = new ConcurrentHashMap();
        this.f12624f = eVar;
    }
}
