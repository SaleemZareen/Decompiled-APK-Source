package androidx.fragment.app;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.lifecycle.a0;

/* JADX INFO: compiled from: FragmentController.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<?> f1613a;

    private g(i<?> iVar) {
        this.f1613a = iVar;
    }

    public static g b(i<?> iVar) {
        a.h.k.h.d(iVar, "callbacks == null");
        return new g(iVar);
    }

    public void a(Fragment fragment) {
        i<?> iVar = this.f1613a;
        iVar.i.h(iVar, iVar, fragment);
    }

    public void c() {
        this.f1613a.i.s();
    }

    public void d(Configuration configuration) {
        this.f1613a.i.t(configuration);
    }

    public boolean e(MenuItem menuItem) {
        return this.f1613a.i.u(menuItem);
    }

    public void f() {
        this.f1613a.i.v();
    }

    public boolean g(Menu menu, MenuInflater menuInflater) {
        return this.f1613a.i.w(menu, menuInflater);
    }

    public void h() {
        this.f1613a.i.x();
    }

    public void i() {
        this.f1613a.i.z();
    }

    public void j(boolean z) {
        this.f1613a.i.A(z);
    }

    public boolean k(MenuItem menuItem) {
        return this.f1613a.i.B(menuItem);
    }

    public void l(Menu menu) {
        this.f1613a.i.C(menu);
    }

    public void m() {
        this.f1613a.i.E();
    }

    public void n(boolean z) {
        this.f1613a.i.F(z);
    }

    public boolean o(Menu menu) {
        return this.f1613a.i.G(menu);
    }

    public void p() {
        this.f1613a.i.I();
    }

    public void q() {
        this.f1613a.i.J();
    }

    public void r() {
        this.f1613a.i.L();
    }

    public boolean s() {
        return this.f1613a.i.R(true);
    }

    public Fragment t(String str) {
        return this.f1613a.i.a0(str);
    }

    public l u() {
        return this.f1613a.i;
    }

    public void v() {
        this.f1613a.i.G0();
    }

    public View w(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f1613a.i.k0().onCreateView(view, str, context, attributeSet);
    }

    public void x(Parcelable parcelable) {
        i<?> iVar = this.f1613a;
        if (!(iVar instanceof a0)) {
            throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
        }
        iVar.i.U0(parcelable);
    }

    public Parcelable y() {
        return this.f1613a.i.W0();
    }
}
