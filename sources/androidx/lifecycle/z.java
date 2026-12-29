package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: ViewModelStore.java */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, w> f1771a = new HashMap<>();

    public final void a() {
        Iterator<w> it = this.f1771a.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f1771a.clear();
    }

    final w b(String str) {
        return this.f1771a.get(str);
    }

    Set<String> c() {
        return new HashSet(this.f1771a.keySet());
    }

    final void d(String str, w wVar) {
        w wVarPut = this.f1771a.put(str, wVar);
        if (wVarPut != null) {
            wVarPut.onCleared();
        }
    }
}
