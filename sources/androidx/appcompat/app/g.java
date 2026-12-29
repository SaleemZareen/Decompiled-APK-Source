package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: AppCompatDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f886f = -100;
    private static final a.e.b<WeakReference<g>> g = new a.e.b<>();
    private static final Object h = new Object();

    g() {
    }

    static void c(g gVar) {
        synchronized (h) {
            z(gVar);
            g.add(new WeakReference<>(gVar));
        }
    }

    public static g g(Activity activity, f fVar) {
        return new h(activity, fVar);
    }

    public static g h(Dialog dialog, f fVar) {
        return new h(dialog, fVar);
    }

    public static int j() {
        return f886f;
    }

    static void y(g gVar) {
        synchronized (h) {
            z(gVar);
        }
    }

    private static void z(g gVar) {
        synchronized (h) {
            Iterator<WeakReference<g>> it = g.iterator();
            while (it.hasNext()) {
                g gVar2 = it.next().get();
                if (gVar2 == gVar || gVar2 == null) {
                    it.remove();
                }
            }
        }
    }

    public abstract boolean A(int i);

    public abstract void B(int i);

    public abstract void C(View view);

    public abstract void D(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void E(Toolbar toolbar);

    public void F(int i) {
    }

    public abstract void G(CharSequence charSequence);

    public abstract a.a.o.b H(a.a.o.b.a aVar);

    public abstract void d(View view, ViewGroup.LayoutParams layoutParams);

    @Deprecated
    public void e(Context context) {
    }

    public Context f(Context context) {
        e(context);
        return context;
    }

    public abstract <T extends View> T i(int i);

    public abstract b.InterfaceC0045b k();

    public int l() {
        return -100;
    }

    public abstract MenuInflater m();

    public abstract a n();

    public abstract void o();

    public abstract void p();

    public abstract void q(Configuration configuration);

    public abstract void r(Bundle bundle);

    public abstract void s();

    public abstract void t(Bundle bundle);

    public abstract void u();

    public abstract void v(Bundle bundle);

    public abstract void w();

    public abstract void x();
}
