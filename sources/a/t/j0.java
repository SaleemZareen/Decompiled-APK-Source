package a.t;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Visibility.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 extends m {
    private static final String[] P = {"android:visibility:visibility", "android:visibility:parent"};
    private int O = 3;

    /* JADX INFO: compiled from: Visibility.java */
    class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f694c;

        a(ViewGroup viewGroup, View view, View view2) {
            this.f692a = viewGroup;
            this.f693b = view;
            this.f694c = view2;
        }

        @Override // a.t.n, a.t.m.f
        public void c(m mVar) {
            x.a(this.f692a).c(this.f693b);
        }

        @Override // a.t.n, a.t.m.f
        public void d(m mVar) {
            if (this.f693b.getParent() == null) {
                x.a(this.f692a).a(this.f693b);
            } else {
                j0.this.cancel();
            }
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            this.f694c.setTag(j.f689b, null);
            x.a(this.f692a).c(this.f693b);
            mVar.a0(this);
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class b extends AnimatorListenerAdapter implements m.f, a.t.a.InterfaceC0034a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ViewGroup f698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f700e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f701f = false;

        b(View view, int i, boolean z) {
            this.f696a = view;
            this.f697b = i;
            this.f698c = (ViewGroup) view.getParent();
            this.f699d = z;
            g(true);
        }

        private void f() {
            if (!this.f701f) {
                c0.h(this.f696a, this.f697b);
                ViewGroup viewGroup = this.f698c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        private void g(boolean z) {
            ViewGroup viewGroup;
            if (!this.f699d || this.f700e == z || (viewGroup = this.f698c) == null) {
                return;
            }
            this.f700e = z;
            x.c(viewGroup, z);
        }

        @Override // a.t.m.f
        public void a(m mVar) {
        }

        @Override // a.t.m.f
        public void b(m mVar) {
        }

        @Override // a.t.m.f
        public void c(m mVar) {
            g(false);
        }

        @Override // a.t.m.f
        public void d(m mVar) {
            g(true);
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            f();
            mVar.a0(this);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f701f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, a.t.a.InterfaceC0034a
        public void onAnimationPause(Animator animator) {
            if (this.f701f) {
                return;
            }
            c0.h(this.f696a, this.f697b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, a.t.a.InterfaceC0034a
        public void onAnimationResume(Animator animator) {
            if (this.f701f) {
                return;
            }
            c0.h(this.f696a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Visibility.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ViewGroup f706e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ViewGroup f707f;

        c() {
        }
    }

    private void q0(s sVar) {
        sVar.f733a.put("android:visibility:visibility", Integer.valueOf(sVar.f734b.getVisibility()));
        sVar.f733a.put("android:visibility:parent", sVar.f734b.getParent());
        int[] iArr = new int[2];
        sVar.f734b.getLocationOnScreen(iArr);
        sVar.f733a.put("android:visibility:screenLocation", iArr);
    }

    private c s0(s sVar, s sVar2) {
        c cVar = new c();
        cVar.f702a = false;
        cVar.f703b = false;
        if (sVar == null || !sVar.f733a.containsKey("android:visibility:visibility")) {
            cVar.f704c = -1;
            cVar.f706e = null;
        } else {
            cVar.f704c = ((Integer) sVar.f733a.get("android:visibility:visibility")).intValue();
            cVar.f706e = (ViewGroup) sVar.f733a.get("android:visibility:parent");
        }
        if (sVar2 == null || !sVar2.f733a.containsKey("android:visibility:visibility")) {
            cVar.f705d = -1;
            cVar.f707f = null;
        } else {
            cVar.f705d = ((Integer) sVar2.f733a.get("android:visibility:visibility")).intValue();
            cVar.f707f = (ViewGroup) sVar2.f733a.get("android:visibility:parent");
        }
        if (sVar != null && sVar2 != null) {
            int i = cVar.f704c;
            int i2 = cVar.f705d;
            if (i == i2 && cVar.f706e == cVar.f707f) {
                return cVar;
            }
            if (i != i2) {
                if (i == 0) {
                    cVar.f703b = false;
                    cVar.f702a = true;
                } else if (i2 == 0) {
                    cVar.f703b = true;
                    cVar.f702a = true;
                }
            } else if (cVar.f707f == null) {
                cVar.f703b = false;
                cVar.f702a = true;
            } else if (cVar.f706e == null) {
                cVar.f703b = true;
                cVar.f702a = true;
            }
        } else if (sVar == null && cVar.f705d == 0) {
            cVar.f703b = true;
            cVar.f702a = true;
        } else if (sVar2 == null && cVar.f704c == 0) {
            cVar.f703b = false;
            cVar.f702a = true;
        }
        return cVar;
    }

    @Override // a.t.m
    public String[] L() {
        return P;
    }

    @Override // a.t.m
    public boolean O(s sVar, s sVar2) {
        if (sVar == null && sVar2 == null) {
            return false;
        }
        if (sVar != null && sVar2 != null && sVar2.f733a.containsKey("android:visibility:visibility") != sVar.f733a.containsKey("android:visibility:visibility")) {
            return false;
        }
        c cVarS0 = s0(sVar, sVar2);
        if (cVarS0.f702a) {
            return cVarS0.f704c == 0 || cVarS0.f705d == 0;
        }
        return false;
    }

    @Override // a.t.m
    public void h(s sVar) {
        q0(sVar);
    }

    @Override // a.t.m
    public void l(s sVar) {
        q0(sVar);
    }

    @Override // a.t.m
    public Animator r(ViewGroup viewGroup, s sVar, s sVar2) {
        c cVarS0 = s0(sVar, sVar2);
        if (!cVarS0.f702a) {
            return null;
        }
        if (cVarS0.f706e == null && cVarS0.f707f == null) {
            return null;
        }
        return cVarS0.f703b ? u0(viewGroup, sVar, cVarS0.f704c, sVar2, cVarS0.f705d) : w0(viewGroup, sVar, cVarS0.f704c, sVar2, cVarS0.f705d);
    }

    public abstract Animator t0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    public Animator u0(ViewGroup viewGroup, s sVar, int i, s sVar2, int i2) {
        if ((this.O & 1) != 1 || sVar2 == null) {
            return null;
        }
        if (sVar == null) {
            View view = (View) sVar2.f734b.getParent();
            if (s0(y(view, false), N(view, false)).f702a) {
                return null;
            }
        }
        return t0(viewGroup, sVar2.f734b, sVar, sVar2);
    }

    public abstract Animator v0(ViewGroup viewGroup, View view, s sVar, s sVar2);

    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    public Animator w0(ViewGroup viewGroup, s sVar, int i, s sVar2, int i2) {
        View view;
        boolean z;
        boolean z2;
        View view2;
        if ((this.O & 2) != 2 || sVar == null) {
            return null;
        }
        View view3 = sVar.f734b;
        View viewA = sVar2 != null ? sVar2.f734b : null;
        int i3 = j.f689b;
        View view4 = (View) view3.getTag(i3);
        if (view4 != null) {
            view2 = null;
            z2 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z = false;
                } else {
                    viewA = null;
                    view = null;
                    z = true;
                }
            } else if (i2 == 4 || view3 == viewA) {
                view = viewA;
                z = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z = true;
            }
            if (z) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (s0(N(view5, true), y(view5, true)).f702a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.A) {
                            }
                        } else {
                            viewA = r.a(viewGroup, view3, view5);
                        }
                    }
                    z2 = false;
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                }
                view2 = view;
                z2 = false;
                view4 = view3;
            } else {
                z2 = false;
                View view7 = view;
                view4 = viewA;
                view2 = view7;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            c0.h(view2, 0);
            Animator animatorV0 = v0(viewGroup, view2, sVar, sVar2);
            if (animatorV0 != null) {
                b bVar = new b(view2, i2, true);
                animatorV0.addListener(bVar);
                a.t.a.a(animatorV0, bVar);
                a(bVar);
            } else {
                c0.h(view2, visibility);
            }
            return animatorV0;
        }
        if (!z2) {
            int[] iArr = (int[]) sVar.f733a.get("android:visibility:screenLocation");
            int i4 = iArr[0];
            int i5 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i4 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i5 - iArr2[1]) - view4.getTop());
            x.a(viewGroup).a(view4);
        }
        Animator animatorV1 = v0(viewGroup, view4, sVar, sVar2);
        if (!z2) {
            if (animatorV1 == null) {
                x.a(viewGroup).c(view4);
            } else {
                view3.setTag(i3, view4);
                a(new a(viewGroup, view4, view3));
            }
        }
        return animatorV1;
    }

    public void x0(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.O = i;
    }
}
