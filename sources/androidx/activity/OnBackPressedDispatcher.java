package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayDeque<b> f835b = new ArrayDeque<>();

    private class LifecycleOnBackPressedCancellable implements i, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.activity.a f838c;

        LifecycleOnBackPressedCancellable(g gVar, b bVar) {
            this.f836a = gVar;
            this.f837b = bVar;
            gVar.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f836a.c(this);
            this.f837b.removeCancellable(this);
            androidx.activity.a aVar = this.f838c;
            if (aVar != null) {
                aVar.cancel();
                this.f838c = null;
            }
        }

        @Override // androidx.lifecycle.i
        public void d(k kVar, g.a aVar) {
            if (aVar == g.a.ON_START) {
                this.f838c = OnBackPressedDispatcher.this.b(this.f837b);
                return;
            }
            if (aVar != g.a.ON_STOP) {
                if (aVar == g.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar2 = this.f838c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }
    }

    private class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f840a;

        a(b bVar) {
            this.f840a = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f835b.remove(this.f840a);
            this.f840a.removeCancellable(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f834a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    public void a(k kVar, b bVar) {
        g lifecycle = kVar.getLifecycle();
        if (lifecycle.b() == g.b.DESTROYED) {
            return;
        }
        bVar.addCancellable(new LifecycleOnBackPressedCancellable(lifecycle, bVar));
    }

    androidx.activity.a b(b bVar) {
        this.f835b.add(bVar);
        a aVar = new a(bVar);
        bVar.addCancellable(aVar);
        return aVar;
    }

    public void c() {
        Iterator<b> itDescendingIterator = this.f835b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.isEnabled()) {
                next.handleOnBackPressed();
                return;
            }
        }
        Runnable runnable = this.f834a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
