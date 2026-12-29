package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.z;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: classes.dex */
final class n extends androidx.lifecycle.w {
    private static final androidx.lifecycle.x.b g = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f1643d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, Fragment> f1640a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, n> f1641b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, z> f1642c = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1644e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1645f = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    static class a implements androidx.lifecycle.x.b {
        a() {
        }

        @Override // androidx.lifecycle.x.b
        public <T extends androidx.lifecycle.w> T create(Class<T> cls) {
            return new n(true);
        }
    }

    n(boolean z) {
        this.f1643d = z;
    }

    static n e(z zVar) {
        return (n) new androidx.lifecycle.x(zVar, g).a(n.class);
    }

    boolean a(Fragment fragment) {
        if (this.f1640a.containsKey(fragment.mWho)) {
            return false;
        }
        this.f1640a.put(fragment.mWho, fragment);
        return true;
    }

    void b(Fragment fragment) {
        if (l.t0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        n nVar = this.f1641b.get(fragment.mWho);
        if (nVar != null) {
            nVar.onCleared();
            this.f1641b.remove(fragment.mWho);
        }
        z zVar = this.f1642c.get(fragment.mWho);
        if (zVar != null) {
            zVar.a();
            this.f1642c.remove(fragment.mWho);
        }
    }

    Fragment c(String str) {
        return this.f1640a.get(str);
    }

    n d(Fragment fragment) {
        n nVar = this.f1641b.get(fragment.mWho);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this.f1643d);
        this.f1641b.put(fragment.mWho, nVar2);
        return nVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        n nVar = (n) obj;
        return this.f1640a.equals(nVar.f1640a) && this.f1641b.equals(nVar.f1641b) && this.f1642c.equals(nVar.f1642c);
    }

    Collection<Fragment> f() {
        return this.f1640a.values();
    }

    z g(Fragment fragment) {
        z zVar = this.f1642c.get(fragment.mWho);
        if (zVar != null) {
            return zVar;
        }
        z zVar2 = new z();
        this.f1642c.put(fragment.mWho, zVar2);
        return zVar2;
    }

    boolean h() {
        return this.f1644e;
    }

    public int hashCode() {
        return (((this.f1640a.hashCode() * 31) + this.f1641b.hashCode()) * 31) + this.f1642c.hashCode();
    }

    boolean i(Fragment fragment) {
        return this.f1640a.remove(fragment.mWho) != null;
    }

    boolean j(Fragment fragment) {
        if (this.f1640a.containsKey(fragment.mWho)) {
            return this.f1643d ? this.f1644e : !this.f1645f;
        }
        return true;
    }

    @Override // androidx.lifecycle.w
    protected void onCleared() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1644e = true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f1640a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f1641b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1642c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
