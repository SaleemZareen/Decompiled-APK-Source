package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final RecyclerView.o f2028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f2030c;

    /* JADX INFO: compiled from: OrientationHelper.java */
    static class a extends p {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.p
        public int d(View view) {
            return this.f2028a.T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f2028a.S(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f2028a.R(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int g(View view) {
            return this.f2028a.Q(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int h() {
            return this.f2028a.o0();
        }

        @Override // androidx.recyclerview.widget.p
        public int i() {
            return this.f2028a.o0() - this.f2028a.f0();
        }

        @Override // androidx.recyclerview.widget.p
        public int j() {
            return this.f2028a.f0();
        }

        @Override // androidx.recyclerview.widget.p
        public int k() {
            return this.f2028a.p0();
        }

        @Override // androidx.recyclerview.widget.p
        public int l() {
            return this.f2028a.X();
        }

        @Override // androidx.recyclerview.widget.p
        public int m() {
            return this.f2028a.e0();
        }

        @Override // androidx.recyclerview.widget.p
        public int n() {
            return (this.f2028a.o0() - this.f2028a.e0()) - this.f2028a.f0();
        }

        @Override // androidx.recyclerview.widget.p
        public int p(View view) {
            this.f2028a.n0(view, true, this.f2030c);
            return this.f2030c.right;
        }

        @Override // androidx.recyclerview.widget.p
        public int q(View view) {
            this.f2028a.n0(view, true, this.f2030c);
            return this.f2030c.left;
        }

        @Override // androidx.recyclerview.widget.p
        public void r(int i) {
            this.f2028a.C0(i);
        }
    }

    /* JADX INFO: compiled from: OrientationHelper.java */
    static class b extends p {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.p
        public int d(View view) {
            return this.f2028a.O(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f2028a.R(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f2028a.S(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int g(View view) {
            return this.f2028a.U(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.p
        public int h() {
            return this.f2028a.W();
        }

        @Override // androidx.recyclerview.widget.p
        public int i() {
            return this.f2028a.W() - this.f2028a.d0();
        }

        @Override // androidx.recyclerview.widget.p
        public int j() {
            return this.f2028a.d0();
        }

        @Override // androidx.recyclerview.widget.p
        public int k() {
            return this.f2028a.X();
        }

        @Override // androidx.recyclerview.widget.p
        public int l() {
            return this.f2028a.p0();
        }

        @Override // androidx.recyclerview.widget.p
        public int m() {
            return this.f2028a.g0();
        }

        @Override // androidx.recyclerview.widget.p
        public int n() {
            return (this.f2028a.W() - this.f2028a.g0()) - this.f2028a.d0();
        }

        @Override // androidx.recyclerview.widget.p
        public int p(View view) {
            this.f2028a.n0(view, true, this.f2030c);
            return this.f2030c.bottom;
        }

        @Override // androidx.recyclerview.widget.p
        public int q(View view) {
            this.f2028a.n0(view, true, this.f2030c);
            return this.f2030c.top;
        }

        @Override // androidx.recyclerview.widget.p
        public void r(int i) {
            this.f2028a.D0(i);
        }
    }

    /* synthetic */ p(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }

    public static p a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static p b(RecyclerView.o oVar, int i) {
        if (i == 0) {
            return a(oVar);
        }
        if (i == 1) {
            return c(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static p c(RecyclerView.o oVar) {
        return new b(oVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f2029b) {
            return 0;
        }
        return n() - this.f2029b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i);

    public void s() {
        this.f2029b = n();
    }

    private p(RecyclerView.o oVar) {
        this.f2029b = Integer.MIN_VALUE;
        this.f2030c = new Rect();
        this.f2028a = oVar;
    }
}
