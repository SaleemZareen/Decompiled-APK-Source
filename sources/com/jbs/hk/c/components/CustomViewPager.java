package com.jbs.hk.c.components;

import a.h.l.u;
import a.h.l.v;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.os.g;
import androidx.core.os.h;
import androidx.core.widget.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CustomViewPager extends ViewGroup {
    private static final Interpolator C = new a();
    private c A;
    private int B;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayList<b> f10153f;
    private androidx.viewpager.widget.a g;
    private int h;
    private int i;
    private Parcelable j;
    private ClassLoader k;
    private Scroller l;
    private int m;
    private Drawable n;
    private int o;
    private int p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private int u;
    private float v;
    private float w;
    private d x;
    private d y;
    private boolean z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = g.a(new a());

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f10154f;
        Parcelable g;
        ClassLoader h;

        class a implements h<SavedState> {
            a() {
            }

            @Override // androidx.core.os.h
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // androidx.core.os.h
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f10154f + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f10154f);
            parcel.writeParcelable(this.g, i);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.f10154f = parcel.readInt();
            this.g = parcel.readParcelable(classLoader);
            this.h = classLoader;
        }
    }

    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3) + 1.0f;
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f10155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f10157c;

        b() {
        }
    }

    public interface c {
        void a(int i, float f2, int i2);

        void b(int i);

        void c(int i);
    }

    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10153f = new ArrayList<>();
        this.i = -1;
        this.j = null;
        this.k = null;
        this.u = 0;
        this.z = true;
        this.B = 0;
        g();
    }

    private void c() {
        boolean z = this.t;
        if (z) {
            setScrollingCacheEnabled(false);
            this.l.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.l.getCurrX();
            int currY = this.l.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
            }
            setScrollState(0);
        }
        this.s = false;
        this.t = false;
        for (int i = 0; i < this.f10153f.size(); i++) {
            b bVar = this.f10153f.get(i);
            if (bVar.f10157c) {
                bVar.f10157c = false;
                z = true;
            }
        }
        if (z) {
            j();
        }
    }

    private void k(int i, int i2, int i3, int i4) {
        int i5 = i + i3;
        if (i2 <= 0) {
            int i6 = this.h * i5;
            if (i6 != getScrollX()) {
                c();
                scrollTo(i6, getScrollY());
                return;
            }
            return;
        }
        int scrollX = getScrollX();
        int i7 = i2 + i4;
        int i8 = (int) (((scrollX / i7) + ((scrollX % i7) / i7)) * i5);
        scrollTo(i8, getScrollY());
        if (this.l.isFinished()) {
            return;
        }
        this.l.startScroll(i8, 0, this.h * i5, 0, this.l.getDuration() - this.l.timePassed());
    }

    private void setScrollState(int i) {
        if (this.B == i) {
            return;
        }
        this.B = i;
        c cVar = this.A;
        if (cVar != null) {
            cVar.b(i);
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.r != z) {
            this.r = z;
        }
    }

    void a(int i, int i2) {
        b bVar = new b();
        bVar.f10156b = i;
        bVar.f10155a = this.g.i(this, i);
        if (i2 < 0) {
            this.f10153f.add(bVar);
        } else {
            this.f10153f.add(i2, bVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        b bVarF;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (bVarF = f(childAt)) != null && bVarF.f10156b == this.h) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if (((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        b bVarF;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (bVarF = f(childAt)) != null && bVarF.f10156b == this.h) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!this.q) {
            super.addView(view, i, layoutParams);
        } else {
            addViewInLayout(view, i, layoutParams);
            view.measure(this.o, this.p);
        }
    }

    public boolean b(int i) {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        }
        boolean zH = false;
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i == 17 || i == 1) {
                zH = h();
            } else if (i == 66 || i == 2) {
                zH = i();
            }
        } else if (i == 17) {
            zH = (viewFindFocus == null || viewFindNextFocus.getLeft() < viewFindFocus.getLeft()) ? viewFindNextFocus.requestFocus() : h();
        } else if (i == 66) {
            zH = (viewFindFocus == null || viewFindNextFocus.getLeft() > viewFindFocus.getLeft()) ? viewFindNextFocus.requestFocus() : i();
        }
        if (zH) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zH;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.l.isFinished() || !this.l.computeScrollOffset()) {
            c();
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.l.getCurrX();
        int currY = this.l.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
        }
        if (this.A != null) {
            int width = getWidth() + this.m;
            int i = currX / width;
            int i2 = currX % width;
            this.A.a(i, i2 / width, i2);
        }
        invalidate();
    }

    public boolean d(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return b(17);
            }
            if (keyCode == 22) {
                return b(66);
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || d(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        b bVarF;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (bVarF = f(childAt)) != null && bVarF.f10156b == this.h && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int iF = u.F(this);
        boolean zA = false;
        if (iF == 0 || (iF == 1 && (aVar = this.g) != null && aVar.d() > 1)) {
            if (!this.x.c()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), 0.0f);
                this.x.e(height, getWidth());
                zA = false | this.x.a(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.y.c()) {
                int iSave2 = canvas.save();
                int width = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                androidx.viewpager.widget.a aVar2 = this.g;
                int iD = aVar2 != null ? aVar2.d() : 1;
                canvas.rotate(90.0f);
                float f2 = -getPaddingTop();
                int i = this.m;
                canvas.translate(f2, ((-iD) * (width + i)) + i);
                this.y.e(height2, width);
                zA |= this.y.a(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.x.b();
            this.y.b();
        }
        if (zA) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.n;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    b e(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return f(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    b f(View view) {
        for (int i = 0; i < this.f10153f.size(); i++) {
            b bVar = this.f10153f.get(i);
            if (this.g.j(view, bVar.f10155a)) {
                return bVar;
            }
        }
        return null;
    }

    void g() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.l = new Scroller(context, C);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        v.d(viewConfiguration);
        viewConfiguration.getScaledMinimumFlingVelocity();
        viewConfiguration.getScaledMaximumFlingVelocity();
        this.x = new d(context);
        this.y = new d(context);
        this.v = context.getResources().getDisplayMetrics().density * 2500.0f;
        this.w = 0.4f;
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.g;
    }

    public int getCurrentItem() {
        return this.h;
    }

    public int getOffscreenPageLimit() {
        return this.u;
    }

    public int getPageMargin() {
        return this.m;
    }

    boolean h() {
        int i = this.h;
        if (i <= 0) {
            return false;
        }
        l(i - 1, true);
        return true;
    }

    boolean i() {
        androidx.viewpager.widget.a aVar = this.g;
        if (aVar == null || this.h >= aVar.d() - 1) {
            return false;
        }
        l(this.h + 1, true);
        return true;
    }

    void j() {
        int i;
        b bVar;
        if (this.g == null || this.s || getWindowToken() == null) {
            return;
        }
        this.g.s(this);
        int i2 = this.u;
        int iMax = Math.max(0, this.h - i2);
        int iMin = Math.min(this.g.d() - 1, this.h + i2);
        int i3 = 0;
        int i4 = -1;
        while (i3 < this.f10153f.size()) {
            b bVar2 = this.f10153f.get(i3);
            int i5 = bVar2.f10156b;
            if ((i5 < iMax || i5 > iMin) && !bVar2.f10157c) {
                this.f10153f.remove(i3);
                i3--;
                this.g.a(this, bVar2.f10156b, bVar2.f10155a);
            } else if (i4 < iMin && i5 > iMax) {
                int i6 = i4 + 1;
                if (i6 < iMax) {
                    i6 = iMax;
                }
                while (i6 <= iMin && i6 < bVar2.f10156b) {
                    a(i6, i3);
                    i6++;
                    i3++;
                }
            }
            i4 = bVar2.f10156b;
            i3++;
        }
        if (this.f10153f.size() > 0) {
            ArrayList<b> arrayList = this.f10153f;
            i = arrayList.get(arrayList.size() - 1).f10156b;
        } else {
            i = -1;
        }
        if (i < iMin) {
            int i7 = i + 1;
            if (i7 > iMax) {
                iMax = i7;
            }
            while (iMax <= iMin) {
                a(iMax, -1);
                iMax++;
            }
        }
        int i8 = 0;
        while (true) {
            if (i8 >= this.f10153f.size()) {
                bVar = null;
                break;
            } else {
                if (this.f10153f.get(i8).f10156b == this.h) {
                    bVar = this.f10153f.get(i8);
                    break;
                }
                i8++;
            }
        }
        this.g.p(this, this.h, bVar != null ? bVar.f10155a : null);
        this.g.c(this);
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            b bVarE = viewFindFocus != null ? e(viewFindFocus) : null;
            if (bVarE == null || bVarE.f10156b != this.h) {
                for (int i9 = 0; i9 < getChildCount(); i9++) {
                    View childAt = getChildAt(i9);
                    b bVarF = f(childAt);
                    if (bVarF != null && bVarF.f10156b == this.h && childAt.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void l(int i, boolean z) {
        this.s = false;
        m(i, z, false);
    }

    void m(int i, boolean z, boolean z2) {
        n(i, z, z2, 0);
    }

    void n(int i, boolean z, boolean z2, int i2) {
        c cVar;
        c cVar2;
        androidx.viewpager.widget.a aVar = this.g;
        if (aVar == null || aVar.d() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.h == i && this.f10153f.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.g.d()) {
            i = this.g.d() - 1;
        }
        int i3 = this.u;
        int i4 = this.h;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.f10153f.size(); i5++) {
                this.f10153f.get(i5).f10157c = true;
            }
        }
        boolean z3 = this.h != i;
        this.h = i;
        j();
        int width = (getWidth() + this.m) * i;
        if (z) {
            o(width, 0, i2);
            if (!z3 || (cVar2 = this.A) == null) {
                return;
            }
            cVar2.c(i);
            return;
        }
        if (z3 && (cVar = this.A) != null) {
            cVar.c(i);
        }
        c();
        scrollTo(width, 0);
    }

    void o(int i, int i2, int i3) {
        int i4;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i5 = i - scrollX;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            c();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        this.t = true;
        setScrollState(2);
        int iAbs = (int) ((Math.abs(i5) / (getWidth() + this.m)) * 100.0f);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            float f2 = iAbs;
            i4 = (int) (f2 + ((f2 / (iAbs2 / this.v)) * this.w));
        } else {
            i4 = iAbs + 100;
        }
        this.l.startScroll(scrollX, scrollY, i5, i6, Math.min(i4, 600));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z = true;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.m <= 0 || this.n == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        int i = this.m;
        int i2 = scrollX % (width + i);
        if (i2 != 0) {
            int i3 = (scrollX - i2) + width;
            this.n.setBounds(i3, 0, i + i3, getHeight());
            this.n.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b bVarF;
        this.q = true;
        j();
        this.q = false;
        int childCount = getChildCount();
        int i5 = i3 - i;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (bVarF = f(childAt)) != null) {
                int paddingLeft = getPaddingLeft() + ((this.m + i5) * bVarF.f10156b);
                int paddingTop = getPaddingTop();
                childAt.layout(paddingLeft, paddingTop, childAt.getMeasuredWidth() + paddingLeft, childAt.getMeasuredHeight() + paddingTop);
            }
        }
        this.z = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(ViewGroup.getDefaultSize(0, i), ViewGroup.getDefaultSize(0, i2));
        this.o = View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824);
        this.p = View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824);
        this.q = true;
        j();
        this.q = false;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                childAt.measure(this.o, this.p);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        b bVarF;
        int childCount = getChildCount();
        int i4 = -1;
        if ((i & 2) != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (bVarF = f(childAt)) != null && bVarF.f10156b == this.h && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        androidx.viewpager.widget.a aVar = this.g;
        if (aVar != null) {
            aVar.m(savedState.g, savedState.h);
            m(savedState.f10154f, false, true);
        } else {
            this.i = savedState.f10154f;
            this.j = savedState.g;
            this.k = savedState.h;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f10154f = this.h;
        androidx.viewpager.widget.a aVar = this.g;
        if (aVar != null) {
            savedState.g = aVar.n();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.m;
            k(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.g;
        if (aVar2 != null) {
            aVar2.s(this);
            for (int i = 0; i < this.f10153f.size(); i++) {
                b bVar = this.f10153f.get(i);
                this.g.a(this, bVar.f10156b, bVar.f10155a);
            }
            this.g.c(this);
            this.f10153f.clear();
            removeAllViews();
            this.h = 0;
            scrollTo(0, 0);
        }
        this.g = aVar;
        if (aVar != null) {
            this.s = false;
            if (this.i < 0) {
                j();
                return;
            }
            aVar.m(this.j, this.k);
            m(this.i, false, true);
            this.i = -1;
            this.j = null;
            this.k = null;
        }
    }

    public void setCurrentItem(int i) {
        this.s = false;
        m(i, !this.z, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 0");
            i = 0;
        }
        if (i != this.u) {
            this.u = i;
            j();
        }
    }

    public void setOnPageChangeListener(c cVar) {
        this.A = cVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.m;
        this.m = i;
        int width = getWidth();
        k(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.n = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.n;
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }
}
