package com.google.android.material.badge;

import a.h.l.u;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import b.d.a.d.b;
import b.d.a.d.b0.g;
import b.d.a.d.d;
import b.d.a.d.f;
import b.d.a.d.i;
import b.d.a.d.j;
import b.d.a.d.k;
import b.d.a.d.l;
import b.d.a.d.y.c;
import com.google.android.material.internal.m;
import com.google.android.material.internal.o;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class BadgeDrawable extends Drawable implements m.b {
    private static final int v = k.o;
    private static final int w = b.f2508c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final WeakReference<Context> f7295f;
    private final g g;
    private final m h;
    private final Rect i;
    private final float j;
    private final float k;
    private final float l;
    private final SavedState m;
    private float n;
    private float o;
    private int p;
    private float q;
    private float r;
    private float s;
    private WeakReference<View> t;
    private WeakReference<FrameLayout> u;

    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f7297f;
        final /* synthetic */ FrameLayout g;

        a(View view, FrameLayout frameLayout) {
            this.f7297f = view;
            this.g = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            BadgeDrawable.this.y(this.f7297f, this.g);
        }
    }

    private BadgeDrawable(Context context) {
        this.f7295f = new WeakReference<>(context);
        o.c(context);
        Resources resources = context.getResources();
        this.i = new Rect();
        this.g = new g();
        this.j = resources.getDimensionPixelSize(d.A);
        this.l = resources.getDimensionPixelSize(d.z);
        this.k = resources.getDimensionPixelSize(d.C);
        m mVar = new m(this);
        this.h = mVar;
        mVar.e().setTextAlign(Paint.Align.CENTER);
        this.m = new SavedState(context);
        u(k.f2614d);
    }

    private void A() {
        double dI = i();
        Double.isNaN(dI);
        this.p = ((int) Math.pow(10.0d, dI - 1.0d)) - 1;
    }

    private void b(Context context, Rect rect, View view) {
        int i = this.m.n;
        if (i == 8388691 || i == 8388693) {
            this.o = rect.bottom - this.m.q;
        } else {
            this.o = rect.top + this.m.q;
        }
        if (j() <= 9) {
            float f2 = !k() ? this.j : this.k;
            this.q = f2;
            this.s = f2;
            this.r = f2;
        } else {
            float f3 = this.k;
            this.q = f3;
            this.s = f3;
            this.r = (this.h.f(f()) / 2.0f) + this.l;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(k() ? d.B : d.y);
        int i2 = this.m.n;
        if (i2 == 8388659 || i2 == 8388691) {
            this.n = u.B(view) == 0 ? (rect.left - this.r) + dimensionPixelSize + this.m.p : ((rect.right + this.r) - dimensionPixelSize) - this.m.p;
        } else {
            this.n = u.B(view) == 0 ? ((rect.right + this.r) - dimensionPixelSize) - this.m.p : (rect.left - this.r) + dimensionPixelSize + this.m.p;
        }
    }

    public static BadgeDrawable c(Context context) {
        return d(context, null, w, v);
    }

    private static BadgeDrawable d(Context context, AttributeSet attributeSet, int i, int i2) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.l(context, attributeSet, i, i2);
        return badgeDrawable;
    }

    private void e(Canvas canvas) {
        Rect rect = new Rect();
        String strF = f();
        this.h.e().getTextBounds(strF, 0, strF.length(), rect);
        canvas.drawText(strF, this.n, this.o + (rect.height() / 2), this.h.e());
    }

    private String f() {
        if (j() <= this.p) {
            return NumberFormat.getInstance().format(j());
        }
        Context context = this.f7295f.get();
        return context == null ? BuildConfig.FLAVOR : context.getString(j.l, Integer.valueOf(this.p), "+");
    }

    private void l(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayH = o.h(context, attributeSet, l.m, i, i2, new int[0]);
        r(typedArrayH.getInt(l.r, 4));
        int i3 = l.s;
        if (typedArrayH.hasValue(i3)) {
            s(typedArrayH.getInt(i3, 0));
        }
        n(m(context, typedArrayH, l.n));
        int i4 = l.p;
        if (typedArrayH.hasValue(i4)) {
            p(m(context, typedArrayH, i4));
        }
        o(typedArrayH.getInt(l.o, 8388661));
        q(typedArrayH.getDimensionPixelOffset(l.q, 0));
        v(typedArrayH.getDimensionPixelOffset(l.t, 0));
        typedArrayH.recycle();
    }

    private static int m(Context context, TypedArray typedArray, int i) {
        return c.a(context, typedArray, i).getDefaultColor();
    }

    private void t(b.d.a.d.y.d dVar) {
        Context context;
        if (this.h.d() == dVar || (context = this.f7295f.get()) == null) {
            return;
        }
        this.h.h(dVar, context);
        z();
    }

    private void u(int i) {
        Context context = this.f7295f.get();
        if (context == null) {
            return;
        }
        t(new b.d.a.d.y.d(context, i));
    }

    private void w(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != f.t) {
            WeakReference<FrameLayout> weakReference = this.u;
            if (weakReference == null || weakReference.get() != viewGroup) {
                x(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(f.t);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.u = new WeakReference<>(frameLayout);
                frameLayout.post(new a(view, frameLayout));
            }
        }
    }

    private static void x(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void z() {
        Context context = this.f7295f.get();
        WeakReference<View> weakReference = this.t;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.i);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<FrameLayout> weakReference2 = this.u;
        FrameLayout frameLayout = weakReference2 != null ? weakReference2.get() : null;
        if (frameLayout != null || com.google.android.material.badge.a.f7298a) {
            if (frameLayout == null) {
                frameLayout = (ViewGroup) view.getParent();
            }
            frameLayout.offsetDescendantRectToMyCoords(view, rect2);
        }
        b(context, rect2, view);
        com.google.android.material.badge.a.d(this.i, this.n, this.o, this.r, this.s);
        this.g.U(this.q);
        if (rect.equals(this.i)) {
            return;
        }
        this.g.setBounds(this.i);
    }

    @Override // com.google.android.material.internal.m.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.g.draw(canvas);
        if (k()) {
            e(canvas);
        }
    }

    public CharSequence g() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!k()) {
            return this.m.k;
        }
        if (this.m.l <= 0 || (context = this.f7295f.get()) == null) {
            return null;
        }
        return j() <= this.p ? context.getResources().getQuantityString(this.m.l, j(), Integer.valueOf(j())) : context.getString(this.m.m, Integer.valueOf(this.p));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.m.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.i.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.i.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public FrameLayout h() {
        WeakReference<FrameLayout> weakReference = this.u;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int i() {
        return this.m.j;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public int j() {
        if (k()) {
            return this.m.i;
        }
        return 0;
    }

    public boolean k() {
        return this.m.i != -1;
    }

    public void n(int i) {
        this.m.f7296f = i;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        if (this.g.x() != colorStateListValueOf) {
            this.g.X(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public void o(int i) {
        if (this.m.n != i) {
            this.m.n = i;
            WeakReference<View> weakReference = this.t;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.t.get();
            WeakReference<FrameLayout> weakReference2 = this.u;
            y(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.m.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void p(int i) {
        this.m.g = i;
        if (this.h.e().getColor() != i) {
            this.h.e().setColor(i);
            invalidateSelf();
        }
    }

    public void q(int i) {
        this.m.p = i;
        z();
    }

    public void r(int i) {
        if (this.m.j != i) {
            this.m.j = i;
            A();
            this.h.i(true);
            z();
            invalidateSelf();
        }
    }

    public void s(int i) {
        int iMax = Math.max(0, i);
        if (this.m.i != iMax) {
            this.m.i = iMax;
            this.h.i(true);
            z();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.m.h = i;
        this.h.e().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void v(int i) {
        this.m.q = i;
        z();
    }

    public void y(View view, FrameLayout frameLayout) {
        this.t = new WeakReference<>(view);
        boolean z = com.google.android.material.badge.a.f7298a;
        if (z && frameLayout == null) {
            w(view);
        } else {
            this.u = new WeakReference<>(frameLayout);
        }
        if (!z) {
            x(view);
        }
        z();
        invalidateSelf();
    }

    public static final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f7296f;
        private int g;
        private int h;
        private int i;
        private int j;
        private CharSequence k;
        private int l;
        private int m;
        private int n;
        private boolean o;
        private int p;
        private int q;

        static class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Context context) {
            this.h = 255;
            this.i = -1;
            this.g = new b.d.a.d.y.d(context, k.f2614d).f2667a.getDefaultColor();
            this.k = context.getString(j.i);
            this.l = i.f2604a;
            this.m = j.k;
            this.o = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f7296f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeString(this.k.toString());
            parcel.writeInt(this.l);
            parcel.writeInt(this.n);
            parcel.writeInt(this.p);
            parcel.writeInt(this.q);
            parcel.writeInt(this.o ? 1 : 0);
        }

        protected SavedState(Parcel parcel) {
            this.h = 255;
            this.i = -1;
            this.f7296f = parcel.readInt();
            this.g = parcel.readInt();
            this.h = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readString();
            this.l = parcel.readInt();
            this.n = parcel.readInt();
            this.p = parcel.readInt();
            this.q = parcel.readInt();
            this.o = parcel.readInt() != 0;
        }
    }
}
