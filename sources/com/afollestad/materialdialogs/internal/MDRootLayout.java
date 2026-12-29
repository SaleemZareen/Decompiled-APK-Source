package com.afollestad.materialdialogs.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.e;
import com.afollestad.materialdialogs.f;
import com.afollestad.materialdialogs.h;
import com.afollestad.materialdialogs.j;
import com.afollestad.materialdialogs.m;
import com.afollestad.materialdialogs.n;

/* JADX INFO: loaded from: classes.dex */
public class MDRootLayout extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f2978f;
    private View g;
    private boolean h;
    private boolean i;
    private final MDButton[] j;
    private n k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private e s;
    private int t;
    private Paint u;
    private ViewTreeObserver.OnScrollChangedListener v;
    private ViewTreeObserver.OnScrollChangedListener w;
    private int x;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ View f2979f;
        final /* synthetic */ boolean g;
        final /* synthetic */ boolean h;

        a(View view, boolean z, boolean z2) {
            this.f2979f = view;
            this.g = z;
            this.h = z2;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (this.f2979f.getMeasuredHeight() == 0) {
                return true;
            }
            if (MDRootLayout.l((WebView) this.f2979f)) {
                MDRootLayout.this.h((ViewGroup) this.f2979f, this.g, this.h);
            } else {
                if (this.g) {
                    MDRootLayout.this.h = false;
                }
                if (this.h) {
                    MDRootLayout.this.i = false;
                }
            }
            this.f2979f.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    class b implements ViewTreeObserver.OnScrollChangedListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2980f;
        final /* synthetic */ boolean g;
        final /* synthetic */ boolean h;

        b(ViewGroup viewGroup, boolean z, boolean z2) {
            this.f2980f = viewGroup;
            this.g = z;
            this.h = z2;
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            boolean z = false;
            for (MDButton mDButton : MDRootLayout.this.j) {
                if (mDButton != null && mDButton.getVisibility() != 8) {
                    z = true;
                    break;
                }
            }
            ViewGroup viewGroup = this.f2980f;
            if (viewGroup instanceof WebView) {
                MDRootLayout.this.q((WebView) viewGroup, this.g, this.h, z);
            } else {
                MDRootLayout.this.p(viewGroup, this.g, this.h, z);
            }
            MDRootLayout.this.invalidate();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2981a;

        static {
            int[] iArr = new int[e.values().length];
            f2981a = iArr;
            try {
                iArr[e.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2981a[e.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MDRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = false;
        this.i = false;
        this.j = new MDButton[3];
        this.k = n.ADAPTIVE;
        this.l = false;
        this.m = true;
        this.s = e.START;
        o(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(ViewGroup viewGroup, boolean z, boolean z2) {
        if ((z2 || this.v != null) && !(z2 && this.w == null)) {
            return;
        }
        b bVar = new b(viewGroup, z, z2);
        if (z2) {
            this.w = bVar;
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.w);
        } else {
            this.v = bVar;
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(this.v);
        }
        bVar.onScrollChanged();
    }

    private static boolean i(AdapterView adapterView) {
        if (adapterView.getLastVisiblePosition() == -1) {
            return false;
        }
        return !(adapterView.getFirstVisiblePosition() == 0) || !(adapterView.getLastVisiblePosition() == adapterView.getCount() - 1) || adapterView.getChildCount() <= 0 || adapterView.getChildAt(0).getTop() < adapterView.getPaddingTop() || adapterView.getChildAt(adapterView.getChildCount() - 1).getBottom() > adapterView.getHeight() - adapterView.getPaddingBottom();
    }

    public static boolean j(RecyclerView recyclerView) {
        if (recyclerView == null || recyclerView.getAdapter() == null || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.o layoutManager = recyclerView.getLayoutManager();
        int itemCount = recyclerView.getAdapter().getItemCount();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            throw new MaterialDialog.k("Material Dialogs currently only supports LinearLayoutManager. Please report any new layout managers.");
        }
        int iC2 = ((LinearLayoutManager) layoutManager).c2();
        if (iC2 == -1) {
            return false;
        }
        return !(iC2 == itemCount - 1) || (recyclerView.getChildCount() > 0 && recyclerView.getChildAt(recyclerView.getChildCount() - 1).getBottom() > recyclerView.getHeight() - recyclerView.getPaddingBottom());
    }

    private static boolean k(ScrollView scrollView) {
        if (scrollView.getChildCount() == 0) {
            return false;
        }
        return (scrollView.getMeasuredHeight() - scrollView.getPaddingTop()) - scrollView.getPaddingBottom() < scrollView.getChildAt(0).getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean l(WebView webView) {
        return ((float) webView.getMeasuredHeight()) < ((float) webView.getContentHeight()) * webView.getScale();
    }

    private static View m(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return null;
        }
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt.getBottom() == viewGroup.getMeasuredHeight()) {
                return childAt;
            }
        }
        return null;
    }

    private static View n(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() == 0) {
            return null;
        }
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt.getVisibility() == 0 && childAt.getTop() == 0) {
                return childAt;
            }
        }
        return null;
    }

    private void o(Context context, AttributeSet attributeSet, int i) {
        Resources resources = context.getResources();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f3002a, i, 0);
        this.n = typedArrayObtainStyledAttributes.getBoolean(m.f3003b, true);
        typedArrayObtainStyledAttributes.recycle();
        this.p = resources.getDimensionPixelSize(h.k);
        this.q = resources.getDimensionPixelSize(h.f2970b);
        this.t = resources.getDimensionPixelSize(h.f2972d);
        this.r = resources.getDimensionPixelSize(h.f2971c);
        this.u = new Paint();
        this.x = resources.getDimensionPixelSize(h.h);
        this.u.setColor(com.afollestad.materialdialogs.p.a.l(context, f.q));
        setWillNotDraw(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(ViewGroup viewGroup, boolean z, boolean z2, boolean z3) {
        if (z && viewGroup.getChildCount() > 0) {
            View view = this.f2978f;
            this.h = (view == null || view.getVisibility() == 8 || viewGroup.getScrollY() + viewGroup.getPaddingTop() <= viewGroup.getChildAt(0).getTop()) ? false : true;
        }
        if (!z2 || viewGroup.getChildCount() <= 0) {
            return;
        }
        this.i = z3 && (viewGroup.getScrollY() + viewGroup.getHeight()) - viewGroup.getPaddingBottom() < viewGroup.getChildAt(viewGroup.getChildCount() - 1).getBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(WebView webView, boolean z, boolean z2, boolean z3) {
        if (z) {
            View view = this.f2978f;
            this.h = (view == null || view.getVisibility() == 8 || webView.getScrollY() + webView.getPaddingTop() <= 0) ? false : true;
        }
        if (z2) {
            this.i = z3 && ((float) ((webView.getScrollY() + webView.getMeasuredHeight()) - webView.getPaddingBottom())) < ((float) webView.getContentHeight()) * webView.getScale();
        }
    }

    private void r() {
        if (Build.VERSION.SDK_INT >= 17 && getResources().getConfiguration().getLayoutDirection() == 1) {
            int i = c.f2981a[this.s.ordinal()];
            if (i == 1) {
                this.s = e.END;
            } else {
                if (i != 2) {
                    return;
                }
                this.s = e.START;
            }
        }
    }

    private static boolean s(View view) {
        boolean z = (view == null || view.getVisibility() == 8) ? false : true;
        if (z && (view instanceof MDButton)) {
            return ((MDButton) view).getText().toString().trim().length() > 0;
        }
        return z;
    }

    private void u(View view, boolean z, boolean z2) {
        if (view == null) {
            return;
        }
        if (view instanceof ScrollView) {
            ScrollView scrollView = (ScrollView) view;
            if (k(scrollView)) {
                h(scrollView, z, z2);
                return;
            }
            if (z) {
                this.h = false;
            }
            if (z2) {
                this.i = false;
                return;
            }
            return;
        }
        if (view instanceof AdapterView) {
            AdapterView adapterView = (AdapterView) view;
            if (i(adapterView)) {
                h(adapterView, z, z2);
                return;
            }
            if (z) {
                this.h = false;
            }
            if (z2) {
                this.i = false;
                return;
            }
            return;
        }
        if (view instanceof WebView) {
            view.getViewTreeObserver().addOnPreDrawListener(new a(view, z, z2));
            return;
        }
        if (view instanceof RecyclerView) {
            boolean zJ = j((RecyclerView) view);
            if (z) {
                this.h = zJ;
            }
            if (z2) {
                this.i = zJ;
                return;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            View viewN = n(viewGroup);
            u(viewN, z, z2);
            View viewM = m(viewGroup);
            if (viewM != viewN) {
                u(viewM, false, true);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        View view = this.g;
        if (view != null) {
            if (this.h) {
                int top = view.getTop();
                canvas.drawRect(0.0f, top - this.x, getMeasuredWidth(), top, this.u);
            }
            if (this.i) {
                int bottom = this.g.getBottom();
                canvas.drawRect(0.0f, bottom, getMeasuredWidth(), bottom + this.x, this.u);
            }
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() == j.n) {
                this.f2978f = childAt;
            } else if (childAt.getId() == j.f2989b) {
                this.j[0] = (MDButton) childAt;
            } else if (childAt.getId() == j.f2988a) {
                this.j[1] = (MDButton) childAt;
            } else if (childAt.getId() == j.f2990c) {
                this.j[2] = (MDButton) childAt;
            } else {
                this.g = childAt;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int measuredWidth;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        int measuredWidth5;
        int measuredWidth6;
        int measuredWidth7;
        int measuredWidth8;
        if (s(this.f2978f)) {
            int measuredHeight = this.f2978f.getMeasuredHeight() + i2;
            this.f2978f.layout(i, i2, i3, measuredHeight);
            i2 = measuredHeight;
        } else if (!this.o && this.m) {
            i2 += this.p;
        }
        if (s(this.g)) {
            View view = this.g;
            view.layout(i, i2, i3, view.getMeasuredHeight() + i2);
        }
        if (this.l) {
            int measuredHeight2 = i4 - this.q;
            for (MDButton mDButton : this.j) {
                if (s(mDButton)) {
                    mDButton.layout(i, measuredHeight2 - mDButton.getMeasuredHeight(), i3, measuredHeight2);
                    measuredHeight2 -= mDButton.getMeasuredHeight();
                }
            }
        } else {
            if (this.m) {
                i4 -= this.q;
            }
            int i6 = i4 - this.r;
            int measuredWidth9 = this.t;
            if (s(this.j[2])) {
                if (this.s == e.END) {
                    measuredWidth7 = i + measuredWidth9;
                    measuredWidth8 = this.j[2].getMeasuredWidth() + measuredWidth7;
                    i5 = -1;
                } else {
                    int i7 = i3 - measuredWidth9;
                    measuredWidth7 = i7 - this.j[2].getMeasuredWidth();
                    measuredWidth8 = i7;
                    i5 = measuredWidth7;
                }
                this.j[2].layout(measuredWidth7, i6, measuredWidth8, i4);
                measuredWidth9 += this.j[2].getMeasuredWidth();
            } else {
                i5 = -1;
            }
            if (s(this.j[1])) {
                e eVar = this.s;
                if (eVar == e.END) {
                    measuredWidth5 = measuredWidth9 + i;
                    measuredWidth6 = this.j[1].getMeasuredWidth() + measuredWidth5;
                } else {
                    if (eVar == e.START) {
                        measuredWidth6 = i3 - measuredWidth9;
                        measuredWidth5 = measuredWidth6 - this.j[1].getMeasuredWidth();
                    } else {
                        measuredWidth5 = this.t + i;
                        measuredWidth6 = this.j[1].getMeasuredWidth() + measuredWidth5;
                        measuredWidth = measuredWidth6;
                    }
                    this.j[1].layout(measuredWidth5, i6, measuredWidth6, i4);
                }
                measuredWidth = -1;
                this.j[1].layout(measuredWidth5, i6, measuredWidth6, i4);
            } else {
                measuredWidth = -1;
            }
            if (s(this.j[0])) {
                e eVar2 = this.s;
                if (eVar2 == e.END) {
                    measuredWidth3 = i3 - this.t;
                    measuredWidth4 = measuredWidth3 - this.j[0].getMeasuredWidth();
                } else if (eVar2 == e.START) {
                    measuredWidth4 = i + this.t;
                    measuredWidth3 = this.j[0].getMeasuredWidth() + measuredWidth4;
                } else {
                    if (measuredWidth != -1 || i5 == -1) {
                        if (i5 == -1 && measuredWidth != -1) {
                            measuredWidth2 = this.j[0].getMeasuredWidth();
                        } else if (i5 == -1) {
                            measuredWidth = ((i3 - i) / 2) - (this.j[0].getMeasuredWidth() / 2);
                            measuredWidth2 = this.j[0].getMeasuredWidth();
                        }
                        i5 = measuredWidth + measuredWidth2;
                    } else {
                        measuredWidth = i5 - this.j[0].getMeasuredWidth();
                    }
                    measuredWidth3 = i5;
                    measuredWidth4 = measuredWidth;
                }
                this.j[0].layout(measuredWidth4, i6, measuredWidth3, i4);
            }
        }
        u(this.g, true, true);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0108  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x0057, please report this as an issue */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        int measuredHeight;
        int i3;
        int measuredHeight2;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        this.m = true;
        n nVar = this.k;
        int measuredHeight3 = 0;
        if (nVar != n.ALWAYS) {
            if (nVar == n.NEVER) {
                z2 = false;
            } else {
                int measuredWidth = 0;
                z = false;
                for (MDButton mDButton : this.j) {
                    if (mDButton != null && s(mDButton)) {
                        mDButton.b(false, false);
                        measureChild(mDButton, i, i2);
                        measuredWidth += mDButton.getMeasuredWidth();
                        z = true;
                    }
                }
                z2 = measuredWidth > size - (getContext().getResources().getDimensionPixelSize(h.j) * 2);
            }
            this.l = z2;
            if (z2) {
                measuredHeight = 0;
                for (MDButton mDButton2 : this.j) {
                    if (mDButton2 == null && s(mDButton2)) {
                        mDButton2.b(true, false);
                        measureChild(mDButton2, i, i2);
                        measuredHeight += mDButton2.getMeasuredHeight();
                        z = true;
                    }
                }
            } else {
                measuredHeight = 0;
            }
            if (z) {
                if (this.l) {
                    measuredHeight2 = size2 - measuredHeight;
                    int i6 = this.q;
                    i3 = (i6 * 2) + 0;
                    i4 = (i6 * 2) + 0;
                } else {
                    measuredHeight2 = size2 - this.r;
                    i3 = (this.q * 2) + 0;
                }
                if (s(this.f2978f)) {
                    this.f2978f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
                    measuredHeight2 -= this.f2978f.getMeasuredHeight();
                } else if (!this.o) {
                    i3 += this.p;
                }
                if (s(this.g)) {
                    this.g.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2 - i4, Integer.MIN_VALUE));
                    if (this.g.getMeasuredHeight() <= measuredHeight2 - i3) {
                        this.m = false;
                    } else if (this.n || s(this.f2978f) || z) {
                        this.m = true;
                        measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i3);
                    } else {
                        this.m = false;
                        measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i4);
                    }
                } else {
                    measuredHeight3 = measuredHeight2;
                }
                setMeasuredDimension(size, size2 - measuredHeight3);
            }
            i3 = (this.q * 2) + 0;
            measuredHeight2 = size2;
            i4 = 0;
            if (s(this.f2978f)) {
                this.f2978f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
                measuredHeight2 -= this.f2978f.getMeasuredHeight();
            } else if (!this.o) {
                i3 += this.p;
            }
            if (s(this.g)) {
                this.g.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2 - i4, Integer.MIN_VALUE));
                if (this.g.getMeasuredHeight() <= measuredHeight2 - i3) {
                    this.m = false;
                } else if (this.n) {
                    this.m = true;
                    measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i3);
                } else {
                    this.m = true;
                    measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i3);
                }
            } else {
                measuredHeight3 = measuredHeight2;
            }
            setMeasuredDimension(size, size2 - measuredHeight3);
        }
        z2 = true;
        z = false;
        this.l = z2;
        if (z2) {
            measuredHeight = 0;
            while (i5 < r4) {
                if (mDButton2 == null) {
                }
            }
        } else {
            measuredHeight = 0;
        }
        if (z) {
            if (this.l) {
                measuredHeight2 = size2 - measuredHeight;
                int i7 = this.q;
                i3 = (i7 * 2) + 0;
                i4 = (i7 * 2) + 0;
            } else {
                measuredHeight2 = size2 - this.r;
                i3 = (this.q * 2) + 0;
            }
            if (s(this.f2978f)) {
                this.f2978f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
                measuredHeight2 -= this.f2978f.getMeasuredHeight();
            } else if (!this.o) {
                i3 += this.p;
            }
            if (s(this.g)) {
                this.g.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2 - i4, Integer.MIN_VALUE));
                if (this.g.getMeasuredHeight() <= measuredHeight2 - i3) {
                    this.m = false;
                } else if (this.n) {
                    this.m = true;
                    measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i3);
                } else {
                    this.m = true;
                    measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i3);
                }
            } else {
                measuredHeight3 = measuredHeight2;
            }
            setMeasuredDimension(size, size2 - measuredHeight3);
        }
        i3 = (this.q * 2) + 0;
        measuredHeight2 = size2;
        i4 = 0;
        if (s(this.f2978f)) {
            this.f2978f.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            measuredHeight2 -= this.f2978f.getMeasuredHeight();
        } else if (!this.o) {
            i3 += this.p;
        }
        if (s(this.g)) {
            this.g.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight2 - i4, Integer.MIN_VALUE));
            if (this.g.getMeasuredHeight() <= measuredHeight2 - i3) {
                this.m = false;
            } else if (this.n) {
                this.m = true;
                measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i3);
            } else {
                this.m = true;
                measuredHeight3 = measuredHeight2 - (this.g.getMeasuredHeight() + i3);
            }
        } else {
            measuredHeight3 = measuredHeight2;
        }
        setMeasuredDimension(size, size2 - measuredHeight3);
    }

    public void setButtonGravity(e eVar) {
        this.s = eVar;
        r();
    }

    public void setButtonStackedGravity(e eVar) {
        for (MDButton mDButton : this.j) {
            if (mDButton != null) {
                mDButton.setStackedGravity(eVar);
            }
        }
    }

    public void setDividerColor(int i) {
        this.u.setColor(i);
        invalidate();
    }

    public void setStackingBehavior(n nVar) {
        this.k = nVar;
        invalidate();
    }

    public void t() {
        this.o = true;
    }
}
