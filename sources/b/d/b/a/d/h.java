package b.d.b.a.d;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.WeakHashMap;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ClassInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<Class<?>, h> f2769e = new WeakHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<Class<?>, h> f2770f = new WeakHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f2771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<String, l> f2773c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List<String> f2774d;

    /* JADX INFO: compiled from: ClassInfo.java */
    class a implements Comparator<String> {
        a(h hVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            if (w.a(str, str2)) {
                return 0;
            }
            if (str == null) {
                return -1;
            }
            if (str2 == null) {
                return 1;
            }
            return str.compareTo(str2);
        }
    }

    private h(Class<?> cls, boolean z) {
        this.f2771a = cls;
        this.f2772b = z;
        x.b((z && cls.isEnum()) ? false : true, "cannot ignore case on an enum: " + cls);
        TreeSet treeSet = new TreeSet(new a(this));
        for (Field field : cls.getDeclaredFields()) {
            l lVarK = l.k(field);
            if (lVarK != null) {
                String strE = lVarK.e();
                strE = z ? strE.toLowerCase(Locale.US).intern() : strE;
                l lVar = this.f2773c.get(strE);
                boolean z2 = lVar == null;
                Object[] objArr = new Object[4];
                objArr[0] = z ? "case-insensitive " : BuildConfig.FLAVOR;
                objArr[1] = strE;
                objArr[2] = field;
                objArr[3] = lVar == null ? null : lVar.b();
                x.c(z2, "two fields have the same %sname <%s>: %s and %s", objArr);
                this.f2773c.put(strE, lVarK);
                treeSet.add(strE);
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            h hVarG = g(superclass, z);
            treeSet.addAll(hVarG.f2774d);
            for (Map.Entry<String, l> entry : hVarG.f2773c.entrySet()) {
                String key = entry.getKey();
                if (!this.f2773c.containsKey(key)) {
                    this.f2773c.put(key, entry.getValue());
                }
            }
        }
        this.f2774d = treeSet.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(treeSet));
    }

    public static h f(Class<?> cls) {
        return g(cls, false);
    }

    public static h g(Class<?> cls, boolean z) {
        h hVar;
        if (cls == null) {
            return null;
        }
        Map<Class<?>, h> map = z ? f2770f : f2769e;
        synchronized (map) {
            hVar = map.get(cls);
            if (hVar == null) {
                hVar = new h(cls, z);
                map.put(cls, hVar);
            }
        }
        return hVar;
    }

    public Field a(String str) {
        l lVarB = b(str);
        if (lVarB == null) {
            return null;
        }
        return lVarB.b();
    }

    public l b(String str) {
        if (str != null) {
            if (this.f2772b) {
                str = str.toLowerCase(Locale.US);
            }
            str = str.intern();
        }
        return this.f2773c.get(str);
    }

    public Collection<l> c() {
        return Collections.unmodifiableCollection(this.f2773c.values());
    }

    public final boolean d() {
        return this.f2772b;
    }

    public boolean e() {
        return this.f2771a.isEnum();
    }
}
