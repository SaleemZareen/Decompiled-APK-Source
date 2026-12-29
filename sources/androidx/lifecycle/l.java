package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LifecycleRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference<k> f1742c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.b.a.b.a<j, b> f1740a = new a.b.a.b.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1743d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1744e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1745f = false;
    private ArrayList<g.b> g = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g.b f1741b = g.b.INITIALIZED;

    /* JADX INFO: compiled from: LifecycleRegistry.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f1747b;

        static {
            int[] iArr = new int[g.b.values().length];
            f1747b = iArr;
            try {
                iArr[g.b.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1747b[g.b.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1747b[g.b.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1747b[g.b.RESUMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1747b[g.b.DESTROYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[g.a.values().length];
            f1746a = iArr2;
            try {
                iArr2[g.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1746a[g.a.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1746a[g.a.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1746a[g.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1746a[g.a.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1746a[g.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f1746a[g.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: compiled from: LifecycleRegistry.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g.b f1748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        i f1749b;

        b(j jVar, g.b bVar) {
            this.f1749b = n.f(jVar);
            this.f1748a = bVar;
        }

        void a(k kVar, g.a aVar) {
            g.b bVarH = l.h(aVar);
            this.f1748a = l.l(this.f1748a, bVarH);
            this.f1749b.d(kVar, aVar);
            this.f1748a = bVarH;
        }
    }

    public l(k kVar) {
        this.f1742c = new WeakReference<>(kVar);
    }

    private void d(k kVar) {
        Iterator<Map.Entry<j, b>> itB = this.f1740a.b();
        while (itB.hasNext() && !this.f1745f) {
            Map.Entry<j, b> next = itB.next();
            b value = next.getValue();
            while (value.f1748a.compareTo(this.f1741b) > 0 && !this.f1745f && this.f1740a.contains(next.getKey())) {
                g.a aVarF = f(value.f1748a);
                o(h(aVarF));
                value.a(kVar, aVarF);
                n();
            }
        }
    }

    private g.b e(j jVar) {
        Map.Entry<j, b> entryO = this.f1740a.o(jVar);
        g.b bVar = null;
        g.b bVar2 = entryO != null ? entryO.getValue().f1748a : null;
        if (!this.g.isEmpty()) {
            ArrayList<g.b> arrayList = this.g;
            bVar = arrayList.get(arrayList.size() - 1);
        }
        return l(l(this.f1741b, bVar2), bVar);
    }

    private static g.a f(g.b bVar) {
        int i = a.f1747b[bVar.ordinal()];
        if (i == 1) {
            throw new IllegalArgumentException();
        }
        if (i == 2) {
            return g.a.ON_DESTROY;
        }
        if (i == 3) {
            return g.a.ON_STOP;
        }
        if (i == 4) {
            return g.a.ON_PAUSE;
        }
        if (i == 5) {
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException("Unexpected state value " + bVar);
    }

    private void g(k kVar) {
        a.b.a.b.b<j, b>.d dVarE = this.f1740a.e();
        while (dVarE.hasNext() && !this.f1745f) {
            Map.Entry next = dVarE.next();
            b bVar = (b) next.getValue();
            while (bVar.f1748a.compareTo(this.f1741b) < 0 && !this.f1745f && this.f1740a.contains((j) next.getKey())) {
                o(bVar.f1748a);
                bVar.a(kVar, r(bVar.f1748a));
                n();
            }
        }
    }

    static g.b h(g.a aVar) {
        switch (a.f1746a[aVar.ordinal()]) {
            case 1:
            case 2:
                return g.b.CREATED;
            case 3:
            case 4:
                return g.b.STARTED;
            case 5:
                return g.b.RESUMED;
            case 6:
                return g.b.DESTROYED;
            default:
                throw new IllegalArgumentException("Unexpected event value " + aVar);
        }
    }

    private boolean j() {
        if (this.f1740a.size() == 0) {
            return true;
        }
        g.b bVar = this.f1740a.c().getValue().f1748a;
        g.b bVar2 = this.f1740a.f().getValue().f1748a;
        return bVar == bVar2 && this.f1741b == bVar2;
    }

    static g.b l(g.b bVar, g.b bVar2) {
        return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
    }

    private void m(g.b bVar) {
        if (this.f1741b == bVar) {
            return;
        }
        this.f1741b = bVar;
        if (this.f1744e || this.f1743d != 0) {
            this.f1745f = true;
            return;
        }
        this.f1744e = true;
        q();
        this.f1744e = false;
    }

    private void n() {
        ArrayList<g.b> arrayList = this.g;
        arrayList.remove(arrayList.size() - 1);
    }

    private void o(g.b bVar) {
        this.g.add(bVar);
    }

    private void q() {
        k kVar = this.f1742c.get();
        if (kVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (!j()) {
            this.f1745f = false;
            if (this.f1741b.compareTo(this.f1740a.c().getValue().f1748a) < 0) {
                d(kVar);
            }
            Map.Entry<j, b> entryF = this.f1740a.f();
            if (!this.f1745f && entryF != null && this.f1741b.compareTo(entryF.getValue().f1748a) > 0) {
                g(kVar);
            }
        }
        this.f1745f = false;
    }

    private static g.a r(g.b bVar) {
        int i = a.f1747b[bVar.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return g.a.ON_START;
            }
            if (i == 3) {
                return g.a.ON_RESUME;
            }
            if (i == 4) {
                throw new IllegalArgumentException();
            }
            if (i != 5) {
                throw new IllegalArgumentException("Unexpected state value " + bVar);
            }
        }
        return g.a.ON_CREATE;
    }

    @Override // androidx.lifecycle.g
    public void a(j jVar) {
        k kVar;
        g.b bVar = this.f1741b;
        g.b bVar2 = g.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = g.b.INITIALIZED;
        }
        b bVar3 = new b(jVar, bVar2);
        if (this.f1740a.l(jVar, bVar3) == null && (kVar = this.f1742c.get()) != null) {
            boolean z = this.f1743d != 0 || this.f1744e;
            g.b bVarE = e(jVar);
            this.f1743d++;
            while (bVar3.f1748a.compareTo(bVarE) < 0 && this.f1740a.contains(jVar)) {
                o(bVar3.f1748a);
                bVar3.a(kVar, r(bVar3.f1748a));
                n();
                bVarE = e(jVar);
            }
            if (!z) {
                q();
            }
            this.f1743d--;
        }
    }

    @Override // androidx.lifecycle.g
    public g.b b() {
        return this.f1741b;
    }

    @Override // androidx.lifecycle.g
    public void c(j jVar) {
        this.f1740a.n(jVar);
    }

    public void i(g.a aVar) {
        m(h(aVar));
    }

    @Deprecated
    public void k(g.b bVar) {
        p(bVar);
    }

    public void p(g.b bVar) {
        m(bVar);
    }
}
