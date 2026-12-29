package b.d.a.d.v;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: ExpandableWidgetHelper.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2662b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2663c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.f2661a = (View) aVar;
    }

    private void a() {
        ViewParent parent = this.f2661a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).g(this.f2661a);
        }
    }

    public int b() {
        return this.f2663c;
    }

    public boolean c() {
        return this.f2662b;
    }

    public void d(Bundle bundle) {
        this.f2662b = bundle.getBoolean("expanded", false);
        this.f2663c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f2662b) {
            a();
        }
    }

    public Bundle e() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f2662b);
        bundle.putInt("expandedComponentIdHint", this.f2663c);
        return bundle;
    }

    public void f(int i) {
        this.f2663c = i;
    }
}
