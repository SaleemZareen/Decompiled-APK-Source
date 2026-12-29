package a.t;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* JADX INFO: compiled from: ChangeBounds.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends m {
    private static final String[] R = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property<Drawable, PointF> S = new b(PointF.class, "boundsOrigin");
    private static final Property<k, PointF> T = new C0035c(PointF.class, "topLeft");
    private static final Property<k, PointF> U = new d(PointF.class, "bottomRight");
    private static final Property<View, PointF> V = new e(PointF.class, "bottomRight");
    private static final Property<View, PointF> W = new f(PointF.class, "topLeft");
    private static final Property<View, PointF> X = new g(PointF.class, "position");
    private static a.t.k Y = new a.t.k();
    private int[] O = new int[2];
    private boolean P = false;
    private boolean Q = false;

    /* JADX INFO: compiled from: ChangeBounds.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f643a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BitmapDrawable f644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f645c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f646d;

        a(c cVar, ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f2) {
            this.f643a = viewGroup;
            this.f644b = bitmapDrawable;
            this.f645c = view;
            this.f646d = f2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            c0.b(this.f643a).d(this.f644b);
            c0.g(this.f645c, this.f646d);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class b extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f647a;

        b(Class cls, String str) {
            super(cls, str);
            this.f647a = new Rect();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f647a);
            Rect rect = this.f647a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(Drawable drawable, PointF pointF) {
            drawable.copyBounds(this.f647a);
            this.f647a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
            drawable.setBounds(this.f647a);
        }
    }

    /* JADX INFO: renamed from: a.t.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeBounds.java */
    static class C0035c extends Property<k, PointF> {
        C0035c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.c(pointF);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class d extends Property<k, PointF> {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(k kVar) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(k kVar, PointF pointF) {
            kVar.a(pointF);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class e extends Property<View, PointF> {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            c0.f(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class f extends Property<View, PointF> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            c0.f(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    static class g extends Property<View, PointF> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int iRound = Math.round(pointF.x);
            int iRound2 = Math.round(pointF.y);
            c0.f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f648a;
        private k mViewBounds;

        h(c cVar, k kVar) {
            this.f648a = kVar;
            this.mViewBounds = kVar;
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class i extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Rect f651c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f652d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f653e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f654f;
        final /* synthetic */ int g;

        i(c cVar, View view, Rect rect, int i, int i2, int i3, int i4) {
            this.f650b = view;
            this.f651c = rect;
            this.f652d = i;
            this.f653e = i2;
            this.f654f = i3;
            this.g = i4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f649a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f649a) {
                return;
            }
            a.h.l.u.s0(this.f650b, this.f651c);
            c0.f(this.f650b, this.f652d, this.f653e, this.f654f, this.g);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    class j extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f655a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f656b;

        j(c cVar, ViewGroup viewGroup) {
            this.f656b = viewGroup;
        }

        @Override // a.t.n, a.t.m.f
        public void b(m mVar) {
            x.c(this.f656b, false);
            this.f655a = true;
        }

        @Override // a.t.n, a.t.m.f
        public void c(m mVar) {
            x.c(this.f656b, false);
        }

        @Override // a.t.n, a.t.m.f
        public void d(m mVar) {
            x.c(this.f656b, true);
        }

        @Override // a.t.m.f
        public void e(m mVar) {
            if (!this.f655a) {
                x.c(this.f656b, false);
            }
            mVar.a0(this);
        }
    }

    /* JADX INFO: compiled from: ChangeBounds.java */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f659c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f660d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private View f661e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f662f;
        private int g;

        k(View view) {
            this.f661e = view;
        }

        private void b() {
            c0.f(this.f661e, this.f657a, this.f658b, this.f659c, this.f660d);
            this.f662f = 0;
            this.g = 0;
        }

        void a(PointF pointF) {
            this.f659c = Math.round(pointF.x);
            this.f660d = Math.round(pointF.y);
            int i = this.g + 1;
            this.g = i;
            if (this.f662f == i) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f657a = Math.round(pointF.x);
            this.f658b = Math.round(pointF.y);
            int i = this.f662f + 1;
            this.f662f = i;
            if (i == this.g) {
                b();
            }
        }
    }

    private void q0(s sVar) {
        View view = sVar.f734b;
        if (!a.h.l.u.S(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        sVar.f733a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        sVar.f733a.put("android:changeBounds:parent", sVar.f734b.getParent());
        if (this.Q) {
            sVar.f734b.getLocationInWindow(this.O);
            sVar.f733a.put("android:changeBounds:windowX", Integer.valueOf(this.O[0]));
            sVar.f733a.put("android:changeBounds:windowY", Integer.valueOf(this.O[1]));
        }
        if (this.P) {
            sVar.f733a.put("android:changeBounds:clip", a.h.l.u.u(view));
        }
    }

    private boolean s0(View view, View view2) {
        if (!this.Q) {
            return true;
        }
        s sVarY = y(view, true);
        if (sVarY == null) {
            if (view == view2) {
                return true;
            }
        } else if (view2 == sVarY.f734b) {
            return true;
        }
        return false;
    }

    @Override // a.t.m
    public String[] L() {
        return R;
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
        int i2;
        View view;
        ObjectAnimator objectAnimatorA;
        int i3;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        if (sVar == null || sVar2 == null) {
            return null;
        }
        Map<String, Object> map = sVar.f733a;
        Map<String, Object> map2 = sVar2.f733a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = sVar2.f734b;
        if (!s0(viewGroup2, viewGroup3)) {
            int iIntValue = ((Integer) sVar.f733a.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) sVar.f733a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) sVar2.f733a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) sVar2.f733a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue == iIntValue3 && iIntValue2 == iIntValue4) {
                return null;
            }
            viewGroup.getLocationInWindow(this.O);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap.Config.ARGB_8888);
            view2.draw(new Canvas(bitmapCreateBitmap));
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            float fC = c0.c(view2);
            c0.g(view2, 0.0f);
            c0.b(viewGroup).b(bitmapDrawable);
            a.t.g gVarA = A();
            int[] iArr = this.O;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, a.t.i.a(S, gVarA.a(iIntValue - iArr[0], iIntValue2 - iArr[1], iIntValue3 - iArr[0], iIntValue4 - iArr[1])));
            objectAnimatorOfPropertyValuesHolder.addListener(new a(this, viewGroup, bitmapDrawable, view2, fC));
            return objectAnimatorOfPropertyValuesHolder;
        }
        Rect rect2 = (Rect) sVar.f733a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) sVar2.f733a.get("android:changeBounds:bounds");
        int i4 = rect2.left;
        int i5 = rect3.left;
        int i6 = rect2.top;
        int i7 = rect3.top;
        int i8 = rect2.right;
        int i9 = rect3.right;
        int i10 = rect2.bottom;
        int i11 = rect3.bottom;
        int i12 = i8 - i4;
        int i13 = i10 - i6;
        int i14 = i9 - i5;
        int i15 = i11 - i7;
        Rect rect4 = (Rect) sVar.f733a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) sVar2.f733a.get("android:changeBounds:clip");
        if ((i12 == 0 || i13 == 0) && (i14 == 0 || i15 == 0)) {
            i2 = 0;
        } else {
            i2 = (i4 == i5 && i6 == i7) ? 0 : 1;
            if (i8 != i9 || i10 != i11) {
                i2++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        if (this.P) {
            c0.f(view, i4, i6, Math.max(i12, i14) + i4, Math.max(i13, i15) + i6);
            if (i4 == i5 && i6 == i7) {
                objectAnimatorA = null;
            } else {
                view = view2;
                objectAnimatorA = a.t.f.a(view, X, A().a(i4, i6, i5, i7));
            }
            if (rect4 == null) {
                i3 = 0;
                rect = new Rect(0, 0, i12, i13);
            } else {
                i3 = 0;
                rect = rect4;
            }
            Rect rect6 = rect5 == null ? new Rect(i3, i3, i14, i15) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                a.h.l.u.s0(view, rect);
                a.t.k kVar = Y;
                Object[] objArr = new Object[2];
                objArr[i3] = rect;
                objArr[1] = rect6;
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view, "clipBounds", kVar, objArr);
                objectAnimatorOfObject.addListener(new i(this, view, rect5, i5, i7, i9, i11));
                objectAnimator = objectAnimatorOfObject;
            }
            animatorC = r.c(objectAnimatorA, objectAnimator);
        } else {
            c0.f(view, i4, i6, i8, i10);
            if (i2 != 2) {
                animatorC = (i4 == i5 && i6 == i7) ? a.t.f.a(view, V, A().a(i8, i10, i9, i11)) : a.t.f.a(view, W, A().a(i4, i6, i5, i7));
            } else if (i12 == i14 && i13 == i15) {
                animatorC = a.t.f.a(view, X, A().a(i4, i6, i5, i7));
            } else {
                k kVar2 = new k(view);
                ObjectAnimator objectAnimatorA2 = a.t.f.a(kVar2, T, A().a(i4, i6, i5, i7));
                ObjectAnimator objectAnimatorA3 = a.t.f.a(kVar2, U, A().a(i8, i10, i9, i11));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new h(this, kVar2));
                animatorC = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            x.c(viewGroup4, true);
            a(new j(this, viewGroup4));
        }
        return animatorC;
    }
}
