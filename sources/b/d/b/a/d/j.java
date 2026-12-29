package b.d.b.a.d;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: DataMap.java */
/* JADX INFO: loaded from: classes.dex */
final class j extends AbstractMap<String, Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Object f2781f;
    final h g;

    /* JADX INFO: compiled from: DataMap.java */
    final class a implements Map.Entry<String, Object> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f2782f;
        private final l g;

        a(l lVar, Object obj) {
            this.g = lVar;
            x.d(obj);
            this.f2782f = obj;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String getKey() {
            String strE = this.g.e();
            return j.this.g.d() ? strE.toLowerCase(Locale.US) : strE;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return getKey().equals(entry.getKey()) && getValue().equals(entry.getValue());
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f2782f;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return getKey().hashCode() ^ getValue().hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f2782f;
            x.d(obj);
            this.f2782f = obj;
            this.g.m(j.this.f2781f, obj);
            return obj2;
        }
    }

    /* JADX INFO: compiled from: DataMap.java */
    final class b implements Iterator<Map.Entry<String, Object>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f2783f = -1;
        private l g;
        private Object h;
        private boolean i;
        private boolean j;
        private l k;

        b() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<String, Object> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            l lVar = this.g;
            this.k = lVar;
            Object obj = this.h;
            this.j = false;
            this.i = false;
            this.g = null;
            this.h = null;
            return j.this.new a(lVar, obj);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (!this.j) {
                this.j = true;
                this.h = null;
                while (this.h == null) {
                    int i = this.f2783f + 1;
                    this.f2783f = i;
                    if (i >= j.this.g.f2774d.size()) {
                        break;
                    }
                    h hVar = j.this.g;
                    l lVarB = hVar.b(hVar.f2774d.get(this.f2783f));
                    this.g = lVarB;
                    this.h = lVarB.g(j.this.f2781f);
                }
            }
            return this.h != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            x.g((this.k == null || this.i) ? false : true);
            this.i = true;
            this.k.m(j.this.f2781f, null);
        }
    }

    /* JADX INFO: compiled from: DataMap.java */
    final class c extends AbstractSet<Map.Entry<String, Object>> {
        c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b iterator() {
            return j.this.new b();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Iterator<String> it = j.this.g.f2774d.iterator();
            while (it.hasNext()) {
                j.this.g.b(it.next()).m(j.this.f2781f, null);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            Iterator<String> it = j.this.g.f2774d.iterator();
            while (it.hasNext()) {
                if (j.this.g.b(it.next()).g(j.this.f2781f) != null) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<String> it = j.this.g.f2774d.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (j.this.g.b(it.next()).g(j.this.f2781f) != null) {
                    i++;
                }
            }
            return i;
        }
    }

    j(Object obj, boolean z) {
        this.f2781f = obj;
        h hVarG = h.g(obj.getClass(), z);
        this.g = hVarG;
        x.a(!hVarG.e());
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c entrySet() {
        return new c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Object put(String str, Object obj) {
        l lVarB = this.g.b(str);
        x.e(lVarB, "no field of key " + str);
        Object objG = lVarB.g(this.f2781f);
        Object obj2 = this.f2781f;
        x.d(obj);
        lVarB.m(obj2, obj);
        return objG;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        l lVarB;
        if ((obj instanceof String) && (lVarB = this.g.b((String) obj)) != null) {
            return lVarB.g(this.f2781f);
        }
        return null;
    }
}
