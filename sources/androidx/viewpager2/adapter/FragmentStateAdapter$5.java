package androidx.viewpager2.adapter;

import android.os.Handler;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import androidx.lifecycle.k;

/* JADX INFO: loaded from: classes.dex */
class FragmentStateAdapter$5 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Handler f2114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f2115b;

    @Override // androidx.lifecycle.i
    public void d(k kVar, g.a aVar) {
        if (aVar == g.a.ON_DESTROY) {
            this.f2114a.removeCallbacks(this.f2115b);
            kVar.getLifecycle().c(this);
        }
    }
}
