package androidx.fragment.app;

import android.view.ViewGroup;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1665f;
    boolean g;
    String i;
    int j;
    CharSequence k;
    int l;
    CharSequence m;
    ArrayList<String> n;
    ArrayList<String> o;
    ArrayList<Runnable> q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<a> f1660a = new ArrayList<>();
    boolean h = true;
    boolean p = false;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f1667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1669d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1670e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1671f;
        androidx.lifecycle.g.b g;
        androidx.lifecycle.g.b h;

        a() {
        }

        a(int i, Fragment fragment) {
            this.f1666a = i;
            this.f1667b = fragment;
            androidx.lifecycle.g.b bVar = androidx.lifecycle.g.b.RESUMED;
            this.g = bVar;
            this.h = bVar;
        }

        a(int i, Fragment fragment, androidx.lifecycle.g.b bVar) {
            this.f1666a = i;
            this.f1667b = fragment;
            this.g = fragment.mMaxState;
            this.h = bVar;
        }
    }

    s(h hVar, ClassLoader classLoader) {
    }

    public s b(int i, Fragment fragment) {
        p(i, fragment, null, 1);
        return this;
    }

    public s d(int i, Fragment fragment, String str) {
        p(i, fragment, str, 1);
        return this;
    }

    s e(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        d(viewGroup.getId(), fragment, str);
        return this;
    }

    public s f(Fragment fragment, String str) {
        p(0, fragment, str, 1);
        return this;
    }

    void g(a aVar) {
        this.f1660a.add(aVar);
        aVar.f1668c = this.f1661b;
        aVar.f1669d = this.f1662c;
        aVar.f1670e = this.f1663d;
        aVar.f1671f = this.f1664e;
    }

    public s h(String str) {
        if (!this.h) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.g = true;
        this.i = str;
        return this;
    }

    public s i(Fragment fragment) {
        g(new a(7, fragment));
        return this;
    }

    public abstract int j();

    public abstract int k();

    public abstract void l();

    public abstract void m();

    public s n(Fragment fragment) {
        g(new a(6, fragment));
        return this;
    }

    public s o() {
        if (this.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.h = false;
        return this;
    }

    void p(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        g(new a(i2, fragment));
    }

    public s q(Fragment fragment) {
        g(new a(3, fragment));
        return this;
    }

    public s r(int i, Fragment fragment) {
        s(i, fragment, null);
        return this;
    }

    public s s(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        p(i, fragment, str, 2);
        return this;
    }

    public s t(Fragment fragment, androidx.lifecycle.g.b bVar) {
        g(new a(10, fragment, bVar));
        return this;
    }

    public s u(boolean z) {
        this.p = z;
        return this;
    }

    public s v(int i) {
        this.f1665f = i;
        return this;
    }
}
