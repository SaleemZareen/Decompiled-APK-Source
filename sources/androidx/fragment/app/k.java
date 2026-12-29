package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CopyOnWriteArrayList<a> f1616a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f1617b;

    /* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l.g f1618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f1619b;
    }

    k(l lVar) {
        this.f1617b = lVar;
    }

    void a(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().a(fragment, bundle, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.a(this.f1617b, fragment, bundle);
            }
        }
    }

    void b(Fragment fragment, Context context, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().b(fragment, context, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.b(this.f1617b, fragment, context);
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().c(fragment, bundle, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.c(this.f1617b, fragment, bundle);
            }
        }
    }

    void d(Fragment fragment, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().d(fragment, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.d(this.f1617b, fragment);
            }
        }
    }

    void e(Fragment fragment, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().e(fragment, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.e(this.f1617b, fragment);
            }
        }
    }

    void f(Fragment fragment, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().f(fragment, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.f(this.f1617b, fragment);
            }
        }
    }

    void g(Fragment fragment, Context context, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().g(fragment, context, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.g(this.f1617b, fragment, context);
            }
        }
    }

    void h(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().h(fragment, bundle, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.h(this.f1617b, fragment, bundle);
            }
        }
    }

    void i(Fragment fragment, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().i(fragment, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.i(this.f1617b, fragment);
            }
        }
    }

    void j(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().j(fragment, bundle, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.j(this.f1617b, fragment, bundle);
            }
        }
    }

    void k(Fragment fragment, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().k(fragment, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.k(this.f1617b, fragment);
            }
        }
    }

    void l(Fragment fragment, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().l(fragment, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.l(this.f1617b, fragment);
            }
        }
    }

    void m(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().m(fragment, view, bundle, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.m(this.f1617b, fragment, view, bundle);
            }
        }
    }

    void n(Fragment fragment, boolean z) {
        Fragment fragmentM0 = this.f1617b.m0();
        if (fragmentM0 != null) {
            fragmentM0.getParentFragmentManager().l0().n(fragment, true);
        }
        for (a aVar : this.f1616a) {
            if (!z || aVar.f1619b) {
                aVar.f1618a.n(this.f1617b, fragment);
            }
        }
    }
}
