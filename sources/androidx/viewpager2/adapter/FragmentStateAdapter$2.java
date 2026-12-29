package androidx.viewpager2.adapter;

import androidx.lifecycle.g;
import androidx.lifecycle.i;
import androidx.lifecycle.k;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$2 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b f2112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ a f2113b;

    @Override // androidx.lifecycle.i
    public void d(k kVar, g.a aVar) {
        if (this.f2113b.a()) {
            return;
        }
        kVar.getLifecycle().c(this);
        this.f2112a.a();
        throw null;
    }
}
