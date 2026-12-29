package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: LayoutState.java */
/* JADX INFO: loaded from: classes.dex */
class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2024e;
    boolean h;
    boolean i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f2020a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2025f = 0;
    int g = 0;

    k() {
    }

    boolean a(RecyclerView.z zVar) {
        int i = this.f2022c;
        return i >= 0 && i < zVar.b();
    }

    View b(RecyclerView.v vVar) {
        View viewO = vVar.o(this.f2022c);
        this.f2022c += this.f2023d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f2021b + ", mCurrentPosition=" + this.f2022c + ", mItemDirection=" + this.f2023d + ", mLayoutDirection=" + this.f2024e + ", mStartLine=" + this.f2025f + ", mEndLine=" + this.g + '}';
    }
}
