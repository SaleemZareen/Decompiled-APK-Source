package org.apache.http.g0;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BasicHttpParams.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class b extends a implements Serializable, Cloneable {
    private static final long serialVersionUID = -7086398485908701455L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, Object> f12617f = new ConcurrentHashMap();

    public Object clone() throws CloneNotSupportedException {
        b bVar = (b) super.clone();
        l(bVar);
        return bVar;
    }

    @Override // org.apache.http.g0.e
    public e e(String str, Object obj) {
        if (str == null) {
            return this;
        }
        if (obj != null) {
            this.f12617f.put(str, obj);
        } else {
            this.f12617f.remove(str);
        }
        return this;
    }

    @Override // org.apache.http.g0.e
    public Object h(String str) {
        return this.f12617f.get(str);
    }

    public void l(e eVar) {
        for (Map.Entry<String, Object> entry : this.f12617f.entrySet()) {
            eVar.e(entry.getKey(), entry.getValue());
        }
    }

    public String toString() {
        return "[parameters=" + this.f12617f + "]";
    }
}
