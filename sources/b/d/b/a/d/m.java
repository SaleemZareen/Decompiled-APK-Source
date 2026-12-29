package b.d.b.a.d;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: GenericData.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends AbstractMap<String, Object> implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Map<String, Object> f2790f;
    final h g;

    /* JADX INFO: compiled from: GenericData.java */
    final class a implements Iterator<Map.Entry<String, Object>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f2791f;
        private final Iterator<Map.Entry<String, Object>> g;
        private final Iterator<Map.Entry<String, Object>> h;

        a(m mVar, j.c cVar) {
            this.g = cVar.iterator();
            this.h = mVar.f2790f.entrySet().iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry<String, Object> next() {
            if (!this.f2791f) {
                if (this.g.hasNext()) {
                    return this.g.next();
                }
                this.f2791f = true;
            }
            return this.h.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.g.hasNext() || this.h.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f2791f) {
                this.h.remove();
            }
            this.g.remove();
        }
    }

    /* JADX INFO: compiled from: GenericData.java */
    final class b extends AbstractSet<Map.Entry<String, Object>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final j.c f2792f;

        b() {
            this.f2792f = new j(m.this, m.this.g.d()).entrySet();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            m.this.f2790f.clear();
            this.f2792f.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<String, Object>> iterator() {
            return new a(m.this, this.f2792f);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return m.this.f2790f.size() + this.f2792f.size();
        }
    }

    /* JADX INFO: compiled from: GenericData.java */
    public enum c {
        IGNORE_CASE
    }

    public m() {
        this(EnumSet.noneOf(c.class));
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: a */
    public m clone() {
        try {
            m mVar = (m) super.clone();
            i.b(this, mVar);
            mVar.f2790f = (Map) i.a(this.f2790f);
            return mVar;
        } catch (CloneNotSupportedException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public final h c() {
        return this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object put(String str, Object obj) {
        l lVarB = this.g.b(str);
        if (lVarB != null) {
            Object objG = lVarB.g(this);
            lVarB.m(this, obj);
            return objG;
        }
        if (this.g.d()) {
            str = str.toLowerCase(Locale.US);
        }
        return this.f2790f.put(str, obj);
    }

    public m e(String str, Object obj) {
        l lVarB = this.g.b(str);
        if (lVarB != null) {
            lVarB.m(this, obj);
        } else {
            if (this.g.d()) {
                str = str.toLowerCase(Locale.US);
            }
            this.f2790f.put(str, obj);
        }
        return this;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<String, Object>> entrySet() {
        return new b();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        l lVarB = this.g.b(lowerCase);
        if (lVarB != null) {
            return lVarB.g(this);
        }
        if (this.g.d()) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.f2790f.get(lowerCase);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends String, ?> map) {
        for (Map.Entry<? extends String, ?> entry : map.entrySet()) {
            e(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        String lowerCase = (String) obj;
        if (this.g.b(lowerCase) != null) {
            throw new UnsupportedOperationException();
        }
        if (this.g.d()) {
            lowerCase = lowerCase.toLowerCase(Locale.US);
        }
        return this.f2790f.remove(lowerCase);
    }

    public m(EnumSet<c> enumSet) {
        this.f2790f = b.d.b.a.d.a.c();
        this.g = h.g(getClass(), enumSet.contains(c.IGNORE_CASE));
    }
}
