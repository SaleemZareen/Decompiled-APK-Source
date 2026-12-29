package androidx.constraintlayout.widget;

import a.f.b.k.k;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    SparseArray<View> f1335f;
    private ArrayList<androidx.constraintlayout.widget.b> g;
    protected a.f.b.k.f h;
    private int i;
    private int j;
    private int k;
    private int l;
    protected boolean m;
    private int n;
    private d o;
    protected androidx.constraintlayout.widget.c p;
    private int q;
    private HashMap<String, Integer> r;
    private int s;
    private int t;
    private SparseArray<a.f.b.k.e> u;
    c v;
    private int w;
    private int x;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1336a;

        static {
            int[] iArr = new int[a.f.b.k.e.b.values().length];
            f1336a = iArr;
            try {
                iArr[a.f.b.k.e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1336a[a.f.b.k.e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1336a[a.f.b.k.e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1336a[a.f.b.k.e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    class c implements a.f.b.k.m.b.InterfaceC0006b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ConstraintLayout f1344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1347d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1348e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1349f;
        int g;

        public c(ConstraintLayout constraintLayout) {
            this.f1344a = constraintLayout;
        }

        private boolean d(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            View.MeasureSpec.getSize(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
            }
            return false;
        }

        @Override // a.f.b.k.m.b.InterfaceC0006b
        @SuppressLint({"WrongCall"})
        public final void a(a.f.b.k.e eVar, a.f.b.k.m.b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int iMakeMeasureSpec3;
            int i;
            if (eVar == null) {
                return;
            }
            if (eVar.Q() == 8 && !eVar.a0()) {
                aVar.f262e = 0;
                aVar.f263f = 0;
                aVar.g = 0;
                return;
            }
            if (eVar.I() == null) {
                return;
            }
            a.f.b.k.e.b bVar = aVar.f258a;
            a.f.b.k.e.b bVar2 = aVar.f259b;
            int i2 = aVar.f260c;
            int i3 = aVar.f261d;
            int i4 = this.f1345b + this.f1346c;
            int i5 = this.f1347d;
            View view = (View) eVar.q();
            int[] iArr = a.f1336a;
            int i6 = iArr[bVar.ordinal()];
            if (i6 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
            } else if (i6 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1349f, i5, -2);
            } else if (i6 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1349f, i5 + eVar.z(), -1);
            } else if (i6 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1349f, i5, -2);
                boolean z = eVar.n == 1;
                int i7 = aVar.j;
                if (i7 == a.f.b.k.m.b.a.l || i7 == a.f.b.k.m.b.a.m) {
                    if (aVar.j == a.f.b.k.m.b.a.m || !z || (z && (view.getMeasuredHeight() == eVar.v())) || (view instanceof g) || eVar.e0()) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.R(), 1073741824);
                    }
                }
            }
            int i8 = iArr[bVar2.ordinal()];
            if (i8 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            } else if (i8 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
            } else if (i8 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4 + eVar.P(), -1);
            } else if (i8 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i4, -2);
                boolean z2 = eVar.o == 1;
                int i9 = aVar.j;
                if (i9 == a.f.b.k.m.b.a.l || i9 == a.f.b.k.m.b.a.m) {
                    if (aVar.j == a.f.b.k.m.b.a.m || !z2 || (z2 && (view.getMeasuredWidth() == eVar.R())) || (view instanceof g) || eVar.f0()) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.v(), 1073741824);
                    }
                }
            }
            a.f.b.k.f fVar = (a.f.b.k.f) eVar.I();
            if (fVar != null && a.f.b.k.j.b(ConstraintLayout.this.n, 256) && view.getMeasuredWidth() == eVar.R() && view.getMeasuredWidth() < fVar.R() && view.getMeasuredHeight() == eVar.v() && view.getMeasuredHeight() < fVar.v() && view.getBaseline() == eVar.n() && !eVar.d0()) {
                if (d(eVar.A(), iMakeMeasureSpec, eVar.R()) && d(eVar.B(), iMakeMeasureSpec2, eVar.v())) {
                    aVar.f262e = eVar.R();
                    aVar.f263f = eVar.v();
                    aVar.g = eVar.n();
                    return;
                }
            }
            a.f.b.k.e.b bVar3 = a.f.b.k.e.b.MATCH_CONSTRAINT;
            boolean z3 = bVar == bVar3;
            boolean z4 = bVar2 == bVar3;
            a.f.b.k.e.b bVar4 = a.f.b.k.e.b.MATCH_PARENT;
            boolean z5 = bVar2 == bVar4 || bVar2 == a.f.b.k.e.b.FIXED;
            boolean z6 = bVar == bVar4 || bVar == a.f.b.k.e.b.FIXED;
            boolean z7 = z3 && eVar.U > 0.0f;
            boolean z8 = z4 && eVar.U > 0.0f;
            if (view == null) {
                return;
            }
            b bVar5 = (b) view.getLayoutParams();
            int i10 = aVar.j;
            if (i10 != a.f.b.k.m.b.a.l && i10 != a.f.b.k.m.b.a.m && z3 && eVar.n == 0 && z4 && eVar.o == 0) {
                i = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof j) && (eVar instanceof k)) {
                    ((j) view).o((k) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                eVar.F0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i11 = eVar.q;
                iMax = i11 > 0 ? Math.max(i11, measuredWidth) : measuredWidth;
                int i12 = eVar.r;
                if (i12 > 0) {
                    iMax = Math.min(i12, iMax);
                }
                int i13 = eVar.t;
                iMax2 = i13 > 0 ? Math.max(i13, measuredHeight) : measuredHeight;
                int i14 = eVar.u;
                if (i14 > 0) {
                    iMax2 = Math.min(i14, iMax2);
                }
                if (!a.f.b.k.j.b(ConstraintLayout.this.n, 1)) {
                    if (z7 && z5) {
                        iMax = (int) ((iMax2 * eVar.U) + 0.5f);
                    } else if (z8 && z6) {
                        iMax2 = (int) ((iMax / eVar.U) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec3 = iMakeMeasureSpec;
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    iMakeMeasureSpec3 = iMakeMeasureSpec;
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    eVar.F0(iMakeMeasureSpec3, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i = -1;
            }
            boolean z9 = baseline != i;
            aVar.i = (iMax == aVar.f260c && iMax2 == aVar.f261d) ? false : true;
            if (bVar5.X) {
                z9 = true;
            }
            if (z9 && baseline != -1 && eVar.n() != baseline) {
                aVar.i = true;
            }
            aVar.f262e = iMax;
            aVar.f263f = iMax2;
            aVar.h = z9;
            aVar.g = baseline;
        }

        @Override // a.f.b.k.m.b.InterfaceC0006b
        public final void b() {
            int childCount = this.f1344a.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.f1344a.getChildAt(i);
                if (childAt instanceof g) {
                    ((g) childAt).a(this.f1344a);
                }
            }
            int size = this.f1344a.g.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((androidx.constraintlayout.widget.b) this.f1344a.g.get(i2)).k(this.f1344a);
                }
            }
        }

        public void c(int i, int i2, int i3, int i4, int i5, int i6) {
            this.f1345b = i3;
            this.f1346c = i4;
            this.f1347d = i5;
            this.f1348e = i6;
            this.f1349f = i;
            this.g = i2;
        }
    }

    public ConstraintLayout(Context context) {
        super(context);
        this.f1335f = new SparseArray<>();
        this.g = new ArrayList<>(4);
        this.h = new a.f.b.k.f();
        this.i = 0;
        this.j = 0;
        this.k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.m = true;
        this.n = 257;
        this.o = null;
        this.p = null;
        this.q = -1;
        this.r = new HashMap<>();
        this.s = -1;
        this.t = -1;
        this.u = new SparseArray<>();
        this.v = new c(this);
        this.w = 0;
        this.x = 0;
        k(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = 0;
        int iMax2 = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        if (Build.VERSION.SDK_INT >= 17) {
            iMax = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        }
        return iMax > 0 ? iMax : iMax2;
    }

    private final a.f.b.k.e h(int i) {
        if (i == 0) {
            return this.h;
        }
        View viewFindViewById = this.f1335f.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.h;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((b) viewFindViewById.getLayoutParams()).m0;
    }

    private void k(AttributeSet attributeSet, int i, int i2) {
        this.h.l0(this);
        this.h.D1(this.v);
        this.f1335f.put(getId(), this);
        this.o = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.J0, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == i.O0) {
                    this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.i);
                } else if (index == i.P0) {
                    this.j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.j);
                } else if (index == i.M0) {
                    this.k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.k);
                } else if (index == i.N0) {
                    this.l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.l);
                } else if (index == i.W1) {
                    this.n = typedArrayObtainStyledAttributes.getInt(index, this.n);
                } else if (index == i.X0) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            n(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.p = null;
                        }
                    }
                } else if (index == i.U0) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        d dVar = new d();
                        this.o = dVar;
                        dVar.m(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.o = null;
                    }
                    this.q = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.h.E1(this.n);
    }

    private void m() {
        this.m = true;
        this.s = -1;
        this.t = -1;
    }

    private void q() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            a.f.b.k.e eVarJ = j(getChildAt(i));
            if (eVarJ != null) {
                eVarJ.h0();
            }
        }
        if (zIsInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    r(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    h(childAt.getId()).m0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.q != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.q && (childAt2 instanceof e)) {
                    this.o = ((e) childAt2).getConstraintSet();
                }
            }
        }
        d dVar = this.o;
        if (dVar != null) {
            dVar.d(this, true);
        }
        this.h.d1();
        int size = this.g.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.g.get(i4).m(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof g) {
                ((g) childAt3).b(this);
            }
        }
        this.u.clear();
        this.u.put(0, this.h);
        this.u.put(getId(), this.h);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.u.put(childAt4.getId(), j(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            a.f.b.k.e eVarJ2 = j(childAt5);
            if (eVarJ2 != null) {
                b bVar = (b) childAt5.getLayoutParams();
                this.h.a(eVarJ2);
                d(zIsInEditMode, childAt5, eVarJ2, bVar, this.u);
            }
        }
    }

    private boolean t() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
        }
        if (z) {
            q();
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (Build.VERSION.SDK_INT < 14) {
            onViewAdded(view);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof b;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0212  */
    /* JADX WARN: Code duplicated, block: B:110:0x0216  */
    /* JADX WARN: Code duplicated, block: B:112:0x021a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0220  */
    /* JADX WARN: Code duplicated, block: B:115:0x023a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0243  */
    /* JADX WARN: Code duplicated, block: B:118:0x0251  */
    /* JADX WARN: Code duplicated, block: B:121:0x025a  */
    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0262  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:128:0x0282  */
    /* JADX WARN: Code duplicated, block: B:129:0x028b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0299  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x0106  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:62:0x011c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0136  */
    /* JADX WARN: Code duplicated, block: B:70:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:78:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0173  */
    /* JADX WARN: Code duplicated, block: B:81:0x0181  */
    /* JADX WARN: Code duplicated, block: B:88:0x019e  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fb  */
    protected void d(boolean z, View view, a.f.b.k.e eVar, b bVar, SparseArray<a.f.b.k.e> sparseArray) {
        int i;
        int i2;
        int i3;
        float f2;
        int i4;
        float f3;
        a.f.b.k.e eVar2;
        a.f.b.k.e eVar3;
        int i5;
        int i6;
        a.f.b.k.e eVar4;
        int i7;
        int i8;
        a.f.b.k.e eVar5;
        int i9;
        float f4;
        float f5;
        View view2;
        a.f.b.k.e eVar6;
        a.f.b.k.e eVar7;
        a.f.b.k.e eVar8;
        a.f.b.k.e eVar9;
        a.f.b.k.e eVar10;
        int i10;
        a.f.b.k.e eVar11;
        bVar.a();
        bVar.n0 = false;
        eVar.T0(view.getVisibility());
        if (bVar.a0) {
            eVar.D0(true);
            eVar.T0(8);
        }
        eVar.l0(view);
        if (view instanceof androidx.constraintlayout.widget.b) {
            ((androidx.constraintlayout.widget.b) view).i(eVar, this.h.x1());
        }
        if (bVar.Y) {
            a.f.b.k.g gVar = (a.f.b.k.g) eVar;
            int i11 = bVar.j0;
            int i12 = bVar.k0;
            float f6 = bVar.l0;
            if (Build.VERSION.SDK_INT < 17) {
                i11 = bVar.f1337a;
                i12 = bVar.f1338b;
                f6 = bVar.f1339c;
            }
            if (f6 != -1.0f) {
                gVar.i1(f6);
                return;
            } else if (i11 != -1) {
                gVar.g1(i11);
                return;
            } else {
                if (i12 != -1) {
                    gVar.h1(i12);
                    return;
                }
                return;
            }
        }
        int i13 = bVar.c0;
        int i14 = bVar.d0;
        int i15 = bVar.e0;
        int i16 = bVar.f0;
        int i17 = bVar.g0;
        int i18 = bVar.h0;
        float f7 = bVar.i0;
        if (Build.VERSION.SDK_INT < 17) {
            i13 = bVar.f1340d;
            int i19 = bVar.f1341e;
            int i20 = bVar.f1342f;
            i16 = bVar.g;
            int i21 = bVar.t;
            int i22 = bVar.v;
            f7 = bVar.z;
            if (i13 == -1 && i19 == -1) {
                int i23 = bVar.q;
                if (i23 != -1) {
                    i13 = i23;
                } else {
                    int i24 = bVar.p;
                    if (i24 != -1) {
                        i19 = i24;
                    }
                }
            }
            if (i20 == -1 && i16 == -1) {
                i2 = bVar.r;
                if (i2 == -1) {
                    int i25 = bVar.s;
                    if (i25 != -1) {
                        i = i22;
                        f2 = f7;
                        i17 = i21;
                        i3 = i25;
                        i14 = i19;
                        i2 = i20;
                    } else {
                        i2 = i20;
                        i = i22;
                        i17 = i21;
                        i14 = i19;
                    }
                } else {
                    i = i22;
                    i17 = i21;
                    i14 = i19;
                }
            } else {
                i2 = i20;
                i = i22;
                i17 = i21;
                i14 = i19;
            }
            i4 = bVar.m;
            if (i4 != -1) {
                eVar11 = sparseArray.get(i4);
                if (eVar11 != null) {
                    eVar.j(eVar11, bVar.o, bVar.n);
                }
            } else {
                if (i13 != -1) {
                    eVar10 = sparseArray.get(i13);
                    if (eVar10 != null) {
                        a.f.b.k.d.b bVar2 = a.f.b.k.d.b.LEFT;
                        f3 = f2;
                        eVar.X(bVar2, eVar10, bVar2, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                    } else {
                        f3 = f2;
                    }
                } else {
                    f3 = f2;
                    if (i14 != -1 && (eVar2 = sparseArray.get(i14)) != null) {
                        eVar.X(a.f.b.k.d.b.LEFT, eVar2, a.f.b.k.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                    }
                }
                if (i2 != -1) {
                    eVar9 = sparseArray.get(i2);
                    if (eVar9 != null) {
                        eVar.X(a.f.b.k.d.b.RIGHT, eVar9, a.f.b.k.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i);
                    }
                } else if (i3 != -1 && (eVar3 = sparseArray.get(i3)) != null) {
                    a.f.b.k.d.b bVar3 = a.f.b.k.d.b.RIGHT;
                    eVar.X(bVar3, eVar3, bVar3, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i);
                }
                i5 = bVar.h;
                if (i5 != -1) {
                    eVar8 = sparseArray.get(i5);
                    if (eVar8 != null) {
                        a.f.b.k.d.b bVar4 = a.f.b.k.d.b.TOP;
                        eVar.X(bVar4, eVar8, bVar4, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.u);
                    }
                } else {
                    i6 = bVar.i;
                    if (i6 != -1 && (eVar4 = sparseArray.get(i6)) != null) {
                        eVar.X(a.f.b.k.d.b.TOP, eVar4, a.f.b.k.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.u);
                    }
                }
                i7 = bVar.j;
                if (i7 != -1) {
                    eVar7 = sparseArray.get(i7);
                    if (eVar7 != null) {
                        eVar.X(a.f.b.k.d.b.BOTTOM, eVar7, a.f.b.k.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.w);
                    }
                } else {
                    i8 = bVar.k;
                    if (i8 != -1 && (eVar5 = sparseArray.get(i8)) != null) {
                        a.f.b.k.d.b bVar5 = a.f.b.k.d.b.BOTTOM;
                        eVar.X(bVar5, eVar5, bVar5, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.w);
                    }
                }
                i9 = bVar.l;
                if (i9 != -1) {
                    view2 = this.f1335f.get(i9);
                    eVar6 = sparseArray.get(bVar.l);
                    if (eVar6 != null && view2 != null && (view2.getLayoutParams() instanceof b)) {
                        b bVar6 = (b) view2.getLayoutParams();
                        bVar.X = true;
                        bVar6.X = true;
                        a.f.b.k.d.b bVar7 = a.f.b.k.d.b.BASELINE;
                        eVar.m(bVar7).a(eVar6.m(bVar7), 0, -1, true);
                        eVar.u0(true);
                        bVar6.m0.u0(true);
                        eVar.m(a.f.b.k.d.b.TOP).p();
                        eVar.m(a.f.b.k.d.b.BOTTOM).p();
                    }
                }
                f4 = f3;
                if (f4 >= 0.0f) {
                    eVar.w0(f4);
                }
                f5 = bVar.A;
                if (f5 >= 0.0f) {
                    eVar.N0(f5);
                }
            }
            if (z && ((i10 = bVar.P) != -1 || bVar.Q != -1)) {
                eVar.L0(i10, bVar.Q);
            }
            if (!bVar.V) {
                eVar.z0(a.f.b.k.e.b.FIXED);
                eVar.U0(((ViewGroup.MarginLayoutParams) bVar).width);
                if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                    eVar.z0(a.f.b.k.e.b.WRAP_CONTENT);
                }
            } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
                if (bVar.S) {
                    eVar.z0(a.f.b.k.e.b.MATCH_CONSTRAINT);
                } else {
                    eVar.z0(a.f.b.k.e.b.MATCH_PARENT);
                }
                eVar.m(a.f.b.k.d.b.LEFT).g = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
                eVar.m(a.f.b.k.d.b.RIGHT).g = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
            } else {
                eVar.z0(a.f.b.k.e.b.MATCH_CONSTRAINT);
                eVar.U0(0);
            }
            if (!bVar.W) {
                eVar.Q0(a.f.b.k.e.b.FIXED);
                eVar.v0(((ViewGroup.MarginLayoutParams) bVar).height);
                if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                    eVar.Q0(a.f.b.k.e.b.WRAP_CONTENT);
                }
            } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
                if (bVar.T) {
                    eVar.Q0(a.f.b.k.e.b.MATCH_CONSTRAINT);
                } else {
                    eVar.Q0(a.f.b.k.e.b.MATCH_PARENT);
                }
                eVar.m(a.f.b.k.d.b.TOP).g = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
                eVar.m(a.f.b.k.d.b.BOTTOM).g = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
            } else {
                eVar.Q0(a.f.b.k.e.b.MATCH_CONSTRAINT);
                eVar.v0(0);
            }
            eVar.n0(bVar.B);
            eVar.B0(bVar.D);
            eVar.S0(bVar.E);
            eVar.x0(bVar.F);
            eVar.O0(bVar.G);
            eVar.A0(bVar.H, bVar.J, bVar.L, bVar.N);
            eVar.R0(bVar.I, bVar.K, bVar.M, bVar.O);
        }
        i = i18;
        i2 = i15;
        float f8 = f7;
        i3 = i16;
        f2 = f8;
        i4 = bVar.m;
        if (i4 != -1) {
            eVar11 = sparseArray.get(i4);
            if (eVar11 != null) {
                eVar.j(eVar11, bVar.o, bVar.n);
            }
        } else {
            if (i13 != -1) {
                eVar10 = sparseArray.get(i13);
                if (eVar10 != null) {
                    a.f.b.k.d.b bVar8 = a.f.b.k.d.b.LEFT;
                    f3 = f2;
                    eVar.X(bVar8, eVar10, bVar8, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                } else {
                    f3 = f2;
                }
            } else {
                f3 = f2;
                if (i14 != -1) {
                    eVar.X(a.f.b.k.d.b.LEFT, eVar2, a.f.b.k.d.b.RIGHT, ((ViewGroup.MarginLayoutParams) bVar).leftMargin, i17);
                }
            }
            if (i2 != -1) {
                eVar9 = sparseArray.get(i2);
                if (eVar9 != null) {
                    eVar.X(a.f.b.k.d.b.RIGHT, eVar9, a.f.b.k.d.b.LEFT, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i);
                }
            } else if (i3 != -1) {
                a.f.b.k.d.b bVar9 = a.f.b.k.d.b.RIGHT;
                eVar.X(bVar9, eVar3, bVar9, ((ViewGroup.MarginLayoutParams) bVar).rightMargin, i);
            }
            i5 = bVar.h;
            if (i5 != -1) {
                eVar8 = sparseArray.get(i5);
                if (eVar8 != null) {
                    a.f.b.k.d.b bVar10 = a.f.b.k.d.b.TOP;
                    eVar.X(bVar10, eVar8, bVar10, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.u);
                }
            } else {
                i6 = bVar.i;
                if (i6 != -1) {
                    eVar.X(a.f.b.k.d.b.TOP, eVar4, a.f.b.k.d.b.BOTTOM, ((ViewGroup.MarginLayoutParams) bVar).topMargin, bVar.u);
                }
            }
            i7 = bVar.j;
            if (i7 != -1) {
                eVar7 = sparseArray.get(i7);
                if (eVar7 != null) {
                    eVar.X(a.f.b.k.d.b.BOTTOM, eVar7, a.f.b.k.d.b.TOP, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.w);
                }
            } else {
                i8 = bVar.k;
                if (i8 != -1) {
                    a.f.b.k.d.b bVar11 = a.f.b.k.d.b.BOTTOM;
                    eVar.X(bVar11, eVar5, bVar11, ((ViewGroup.MarginLayoutParams) bVar).bottomMargin, bVar.w);
                }
            }
            i9 = bVar.l;
            if (i9 != -1) {
                view2 = this.f1335f.get(i9);
                eVar6 = sparseArray.get(bVar.l);
                if (eVar6 != null) {
                    b bVar12 = (b) view2.getLayoutParams();
                    bVar.X = true;
                    bVar12.X = true;
                    a.f.b.k.d.b bVar13 = a.f.b.k.d.b.BASELINE;
                    eVar.m(bVar13).a(eVar6.m(bVar13), 0, -1, true);
                    eVar.u0(true);
                    bVar12.m0.u0(true);
                    eVar.m(a.f.b.k.d.b.TOP).p();
                    eVar.m(a.f.b.k.d.b.BOTTOM).p();
                }
            }
            f4 = f3;
            if (f4 >= 0.0f) {
                eVar.w0(f4);
            }
            f5 = bVar.A;
            if (f5 >= 0.0f) {
                eVar.N0(f5);
            }
        }
        if (z) {
            eVar.L0(i10, bVar.Q);
        }
        if (!bVar.V) {
            eVar.z0(a.f.b.k.e.b.FIXED);
            eVar.U0(((ViewGroup.MarginLayoutParams) bVar).width);
            if (((ViewGroup.MarginLayoutParams) bVar).width == -2) {
                eVar.z0(a.f.b.k.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).width == -1) {
            if (bVar.S) {
                eVar.z0(a.f.b.k.e.b.MATCH_CONSTRAINT);
            } else {
                eVar.z0(a.f.b.k.e.b.MATCH_PARENT);
            }
            eVar.m(a.f.b.k.d.b.LEFT).g = ((ViewGroup.MarginLayoutParams) bVar).leftMargin;
            eVar.m(a.f.b.k.d.b.RIGHT).g = ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        } else {
            eVar.z0(a.f.b.k.e.b.MATCH_CONSTRAINT);
            eVar.U0(0);
        }
        if (!bVar.W) {
            eVar.Q0(a.f.b.k.e.b.FIXED);
            eVar.v0(((ViewGroup.MarginLayoutParams) bVar).height);
            if (((ViewGroup.MarginLayoutParams) bVar).height == -2) {
                eVar.Q0(a.f.b.k.e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) bVar).height == -1) {
            if (bVar.T) {
                eVar.Q0(a.f.b.k.e.b.MATCH_CONSTRAINT);
            } else {
                eVar.Q0(a.f.b.k.e.b.MATCH_PARENT);
            }
            eVar.m(a.f.b.k.d.b.TOP).g = ((ViewGroup.MarginLayoutParams) bVar).topMargin;
            eVar.m(a.f.b.k.d.b.BOTTOM).g = ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        } else {
            eVar.Q0(a.f.b.k.e.b.MATCH_CONSTRAINT);
            eVar.v0(0);
        }
        eVar.n0(bVar.B);
        eVar.B0(bVar.D);
        eVar.S0(bVar.E);
        eVar.x0(bVar.F);
        eVar.O0(bVar.G);
        eVar.A0(bVar.H, bVar.J, bVar.L, bVar.N);
        eVar.R0(bVar.I, bVar.K, bVar.M, bVar.O);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.b> arrayList = this.g;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.g.get(i).l(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = i6;
                        float f3 = i7;
                        float f4 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f2, f3, f4, f3, paint);
                        float f5 = i7 + i8;
                        canvas.drawLine(f4, f3, f4, f5, paint);
                        canvas.drawLine(f4, f5, f2, f5, paint);
                        canvas.drawLine(f2, f5, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f4, f5, paint);
                        canvas.drawLine(f2, f5, f4, f3, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b generateDefaultLayoutParams() {
        return new b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // android.view.View
    public void forceLayout() {
        m();
        super.forceLayout();
    }

    public Object g(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.r;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.r.get(str);
    }

    public int getMaxHeight() {
        return this.l;
    }

    public int getMaxWidth() {
        return this.k;
    }

    public int getMinHeight() {
        return this.j;
    }

    public int getMinWidth() {
        return this.i;
    }

    public int getOptimizationLevel() {
        return this.h.s1();
    }

    public View i(int i) {
        return this.f1335f.get(i);
    }

    public final a.f.b.k.e j(View view) {
        if (view == this) {
            return this.h;
        }
        if (view == null) {
            return null;
        }
        return ((b) view.getLayoutParams()).m0;
    }

    protected boolean l() {
        if (Build.VERSION.SDK_INT >= 17) {
            return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
        }
        return false;
    }

    protected void n(int i) {
        this.p = new androidx.constraintlayout.widget.c(getContext(), this, i);
    }

    protected void o(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        c cVar = this.v;
        int i5 = cVar.f1348e;
        int i6 = i3 + cVar.f1347d;
        int i7 = i4 + i5;
        if (Build.VERSION.SDK_INT < 11) {
            setMeasuredDimension(i6, i7);
            this.s = i6;
            this.t = i7;
            return;
        }
        int iResolveSizeAndState = ViewGroup.resolveSizeAndState(i6, i, 0);
        int iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(i7, i2, 0) & 16777215;
        int iMin = Math.min(this.k, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.l, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.s = iMin;
        this.t = iMin2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            b bVar = (b) childAt.getLayoutParams();
            a.f.b.k.e eVar = bVar.m0;
            if ((childAt.getVisibility() != 8 || bVar.Y || bVar.Z || bVar.b0 || zIsInEditMode) && !bVar.a0) {
                int iS = eVar.S();
                int iT = eVar.T();
                int iR = eVar.R() + iS;
                int iV = eVar.v() + iT;
                childAt.layout(iS, iT, iR, iV);
                if ((childAt instanceof g) && (content = ((g) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iS, iT, iR, iV);
                }
            }
        }
        int size = this.g.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.g.get(i6).j(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (!this.m) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (getChildAt(i3).isLayoutRequested()) {
                    this.m = true;
                    break;
                }
            }
        }
        if (!this.m) {
            int i4 = this.w;
            if (i4 == i && this.x == i2) {
                o(i, i2, this.h.R(), this.h.v(), this.h.y1(), this.h.w1());
                return;
            }
            if (i4 == i && View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.x) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i2) >= this.h.v()) {
                this.w = i;
                this.x = i2;
                o(i, i2, this.h.R(), this.h.v(), this.h.y1(), this.h.w1());
                return;
            }
        }
        this.w = i;
        this.x = i2;
        this.h.F1(l());
        if (this.m) {
            this.m = false;
            if (t()) {
                this.h.H1();
            }
        }
        p(this.h, this.n, i, i2);
        o(i, i2, this.h.R(), this.h.v(), this.h.y1(), this.h.w1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewAdded(view);
        }
        a.f.b.k.e eVarJ = j(view);
        if ((view instanceof Guideline) && !(eVarJ instanceof a.f.b.k.g)) {
            b bVar = (b) view.getLayoutParams();
            a.f.b.k.g gVar = new a.f.b.k.g();
            bVar.m0 = gVar;
            bVar.Y = true;
            gVar.j1(bVar.R);
        }
        if (view instanceof androidx.constraintlayout.widget.b) {
            androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) view;
            bVar2.n();
            ((b) view.getLayoutParams()).Z = true;
            if (!this.g.contains(bVar2)) {
                this.g.add(bVar2);
            }
        }
        this.f1335f.put(view.getId(), view);
        this.m = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (Build.VERSION.SDK_INT >= 14) {
            super.onViewRemoved(view);
        }
        this.f1335f.remove(view.getId());
        this.h.c1(j(view));
        this.g.remove(view);
        this.m = true;
    }

    protected void p(a.f.b.k.f fVar, int i, int i2, int i3) {
        int iMax;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax2 = Math.max(0, getPaddingTop());
        int iMax3 = Math.max(0, getPaddingBottom());
        int i4 = iMax2 + iMax3;
        int paddingWidth = getPaddingWidth();
        this.v.c(i2, i3, iMax2, iMax3, paddingWidth, i4);
        if (Build.VERSION.SDK_INT >= 17) {
            int iMax4 = Math.max(0, getPaddingStart());
            int iMax5 = Math.max(0, getPaddingEnd());
            if (iMax4 <= 0 && iMax5 <= 0) {
                iMax4 = Math.max(0, getPaddingLeft());
            } else if (l()) {
                iMax4 = iMax5;
            }
            iMax = iMax4;
        } else {
            iMax = Math.max(0, getPaddingLeft());
        }
        int i5 = size - paddingWidth;
        int i6 = size2 - i4;
        s(fVar, mode, i5, mode2, i6);
        fVar.z1(i, mode, i5, mode2, i6, this.s, this.t, iMax, iMax2);
    }

    public void r(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.r == null) {
                this.r = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.r.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
        if (Build.VERSION.SDK_INT < 14) {
            onViewRemoved(view);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m();
        super.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 a.f.b.k.e$b) = (r2v3 a.f.b.k.e$b), (r2v0 a.f.b.k.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    protected void s(a.f.b.k.f fVar, int i, int i2, int i3, int i4) {
        a.f.b.k.e.b bVar;
        c cVar = this.v;
        int i5 = cVar.f1348e;
        int i6 = cVar.f1347d;
        a.f.b.k.e.b bVar2 = a.f.b.k.e.b.FIXED;
        int childCount = getChildCount();
        if (i == Integer.MIN_VALUE) {
            bVar = a.f.b.k.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.i);
            }
        } else if (i == 0) {
            bVar = a.f.b.k.e.b.WRAP_CONTENT;
            i2 = childCount == 0 ? Math.max(0, this.i) : 0;
        } else if (i != 1073741824) {
            bVar = bVar2;
        } else {
            i2 = Math.min(this.k - i6, i2);
            bVar = bVar2;
        }
        if (i3 == Integer.MIN_VALUE) {
            bVar2 = a.f.b.k.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.j);
            }
        } else if (i3 == 0) {
            bVar2 = a.f.b.k.e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.j);
            } else {
                i4 = 0;
            }
        } else if (i3 != 1073741824) {
            i4 = 0;
        } else {
            i4 = Math.min(this.l - i5, i4);
        }
        if (i2 != fVar.R() || i4 != fVar.v()) {
            fVar.v1();
        }
        fVar.V0(0);
        fVar.W0(0);
        fVar.H0(this.k - i6);
        fVar.G0(this.l - i5);
        fVar.K0(0);
        fVar.J0(0);
        fVar.z0(bVar);
        fVar.U0(i2);
        fVar.Q0(bVar2);
        fVar.v0(i4);
        fVar.K0(this.i - i6);
        fVar.J0(this.j - i5);
    }

    public void setConstraintSet(d dVar) {
        this.o = dVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.f1335f.remove(getId());
        super.setId(i);
        this.f1335f.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.l) {
            return;
        }
        this.l = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.k) {
            return;
        }
        this.k = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.j) {
            return;
        }
        this.j = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.i) {
            return;
        }
        this.i = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(f fVar) {
        androidx.constraintlayout.widget.c cVar = this.p;
        if (cVar != null) {
            cVar.c(fVar);
        }
    }

    public void setOptimizationLevel(int i) {
        this.n = i;
        this.h.E1(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1335f = new SparseArray<>();
        this.g = new ArrayList<>(4);
        this.h = new a.f.b.k.f();
        this.i = 0;
        this.j = 0;
        this.k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.m = true;
        this.n = 257;
        this.o = null;
        this.p = null;
        this.q = -1;
        this.r = new HashMap<>();
        this.s = -1;
        this.t = -1;
        this.u = new SparseArray<>();
        this.v = new c(this);
        this.w = 0;
        this.x = 0;
        k(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1335f = new SparseArray<>();
        this.g = new ArrayList<>(4);
        this.h = new a.f.b.k.f();
        this.i = 0;
        this.j = 0;
        this.k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.m = true;
        this.n = 257;
        this.o = null;
        this.p = null;
        this.q = -1;
        this.r = new HashMap<>();
        this.s = -1;
        this.t = -1;
        this.u = new SparseArray<>();
        this.v = new c(this);
        this.w = 0;
        this.x = 0;
        k(attributeSet, i, 0);
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public String U;
        boolean V;
        boolean W;
        boolean X;
        boolean Y;
        boolean Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1337a;
        boolean a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1338b;
        boolean b0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1339c;
        int c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1340d;
        int d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1341e;
        int e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1342f;
        int f0;
        public int g;
        int g0;
        public int h;
        int h0;
        public int i;
        float i0;
        public int j;
        int j0;
        public int k;
        int k0;
        public int l;
        float l0;
        public int m;
        a.f.b.k.e m0;
        public int n;
        public boolean n0;
        public float o;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;
        public int w;
        public int x;
        public int y;
        public float z;

        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f1343a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1343a = sparseIntArray;
                sparseIntArray.append(i.w1, 8);
                sparseIntArray.append(i.x1, 9);
                sparseIntArray.append(i.z1, 10);
                sparseIntArray.append(i.A1, 11);
                sparseIntArray.append(i.G1, 12);
                sparseIntArray.append(i.F1, 13);
                sparseIntArray.append(i.e1, 14);
                sparseIntArray.append(i.d1, 15);
                sparseIntArray.append(i.b1, 16);
                sparseIntArray.append(i.f1, 2);
                sparseIntArray.append(i.h1, 3);
                sparseIntArray.append(i.g1, 4);
                sparseIntArray.append(i.O1, 49);
                sparseIntArray.append(i.P1, 50);
                sparseIntArray.append(i.l1, 5);
                sparseIntArray.append(i.m1, 6);
                sparseIntArray.append(i.n1, 7);
                sparseIntArray.append(i.K0, 1);
                sparseIntArray.append(i.B1, 17);
                sparseIntArray.append(i.C1, 18);
                sparseIntArray.append(i.k1, 19);
                sparseIntArray.append(i.j1, 20);
                sparseIntArray.append(i.S1, 21);
                sparseIntArray.append(i.V1, 22);
                sparseIntArray.append(i.T1, 23);
                sparseIntArray.append(i.Q1, 24);
                sparseIntArray.append(i.U1, 25);
                sparseIntArray.append(i.R1, 26);
                sparseIntArray.append(i.s1, 29);
                sparseIntArray.append(i.H1, 30);
                sparseIntArray.append(i.i1, 44);
                sparseIntArray.append(i.u1, 45);
                sparseIntArray.append(i.J1, 46);
                sparseIntArray.append(i.t1, 47);
                sparseIntArray.append(i.I1, 48);
                sparseIntArray.append(i.Z0, 27);
                sparseIntArray.append(i.Y0, 28);
                sparseIntArray.append(i.K1, 31);
                sparseIntArray.append(i.o1, 32);
                sparseIntArray.append(i.M1, 33);
                sparseIntArray.append(i.L1, 34);
                sparseIntArray.append(i.N1, 35);
                sparseIntArray.append(i.q1, 36);
                sparseIntArray.append(i.p1, 37);
                sparseIntArray.append(i.r1, 38);
                sparseIntArray.append(i.v1, 39);
                sparseIntArray.append(i.E1, 40);
                sparseIntArray.append(i.y1, 41);
                sparseIntArray.append(i.c1, 42);
                sparseIntArray.append(i.a1, 43);
                f1343a.append(i.D1, 51);
            }
        }

        public b(Context context, AttributeSet attributeSet) {
            int i;
            super(context, attributeSet);
            this.f1337a = -1;
            this.f1338b = -1;
            this.f1339c = -1.0f;
            this.f1340d = -1;
            this.f1341e = -1;
            this.f1342f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.b0 = false;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = 0.5f;
            this.m0 = new a.f.b.k.e();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.J0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int i3 = a.f1343a.get(index);
                switch (i3) {
                    case 1:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.m);
                        this.m = resourceId;
                        if (resourceId == -1) {
                            this.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.n);
                        break;
                    case 4:
                        float f2 = typedArrayObtainStyledAttributes.getFloat(index, this.o) % 360.0f;
                        this.o = f2;
                        if (f2 < 0.0f) {
                            this.o = (360.0f - f2) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f1337a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1337a);
                        break;
                    case 6:
                        this.f1338b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1338b);
                        break;
                    case 7:
                        this.f1339c = typedArrayObtainStyledAttributes.getFloat(index, this.f1339c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1340d);
                        this.f1340d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f1340d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1341e);
                        this.f1341e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f1341e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1342f);
                        this.f1342f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f1342f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.g);
                        this.g = resourceId5;
                        if (resourceId5 == -1) {
                            this.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.h);
                        this.h = resourceId6;
                        if (resourceId6 == -1) {
                            this.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.i);
                        this.i = resourceId7;
                        if (resourceId7 == -1) {
                            this.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.j);
                        this.j = resourceId8;
                        if (resourceId8 == -1) {
                            this.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.k);
                        this.k = resourceId9;
                        if (resourceId9 == -1) {
                            this.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.l);
                        this.l = resourceId10;
                        if (resourceId10 == -1) {
                            this.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.p);
                        this.p = resourceId11;
                        if (resourceId11 == -1) {
                            this.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.q);
                        this.q = resourceId12;
                        if (resourceId12 == -1) {
                            this.q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.r);
                        this.r = resourceId13;
                        if (resourceId13 == -1) {
                            this.r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.s);
                        this.s = resourceId14;
                        if (resourceId14 == -1) {
                            this.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        break;
                    case 22:
                        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.u);
                        break;
                    case 23:
                        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.v);
                        break;
                    case 24:
                        this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.w);
                        break;
                    case 25:
                        this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.x);
                        break;
                    case 26:
                        this.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.y);
                        break;
                    case 27:
                        this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                        break;
                    case 28:
                        this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                        break;
                    case 29:
                        this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
                        break;
                    case R.styleable.AppCompatTheme_actionOverflowButtonStyle /* 30 */:
                        this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                        break;
                    case R.styleable.AppCompatTheme_actionOverflowMenuStyle /* 31 */:
                        int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.H = i4;
                        if (i4 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case R.styleable.AppCompatTheme_activityChooserViewStyle /* 32 */:
                        int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.I = i5;
                        if (i5 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case R.styleable.AppCompatTheme_alertDialogButtonGroupStyle /* 33 */:
                        try {
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                            }
                        }
                        break;
                    case R.styleable.AppCompatTheme_alertDialogCenterButtons /* 34 */:
                        try {
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                        break;
                    case R.styleable.AppCompatTheme_alertDialogStyle /* 35 */:
                        this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                        this.H = 2;
                        break;
                    case R.styleable.AppCompatTheme_alertDialogTheme /* 36 */:
                        try {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                        break;
                    case R.styleable.AppCompatTheme_autoCompleteTextViewStyle /* 37 */:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                        break;
                    case R.styleable.AppCompatTheme_borderlessButtonStyle /* 38 */:
                        this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        break;
                    default:
                        switch (i3) {
                            case R.styleable.AppCompatTheme_buttonStyle /* 44 */:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i = 0;
                                    } else {
                                        String strSubstring = this.B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.B.substring(i);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                        }
                                    } else {
                                        String strSubstring3 = this.B.substring(i, iIndexOf2);
                                        String strSubstring4 = this.B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f3 = Float.parseFloat(strSubstring3);
                                                float f4 = Float.parseFloat(strSubstring4);
                                                if (f3 > 0.0f && f4 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(f4 / f3);
                                                    } else {
                                                        Math.abs(f3 / f4);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case R.styleable.AppCompatTheme_buttonStyleSmall /* 45 */:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case R.styleable.AppCompatTheme_checkedTextViewStyle /* 47 */:
                                this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                                this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
                                this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
                                this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                            case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                                this.U = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public void a() {
            this.Y = false;
            this.V = true;
            this.W = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.S) {
                this.V = false;
                if (this.H == 0) {
                    this.H = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.V = false;
                if (i == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.W = false;
                if (i2 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.f1339c == -1.0f && this.f1337a == -1 && this.f1338b == -1) {
                return;
            }
            this.Y = true;
            this.V = true;
            this.W = true;
            if (!(this.m0 instanceof a.f.b.k.g)) {
                this.m0 = new a.f.b.k.g();
            }
            ((a.f.b.k.g) this.m0).j1(this.R);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0052  */
        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:25:0x0060  */
        /* JADX WARN: Code duplicated, block: B:28:0x0066  */
        /* JADX WARN: Code duplicated, block: B:31:0x006c  */
        /* JADX WARN: Code duplicated, block: B:38:0x007e  */
        /* JADX WARN: Code duplicated, block: B:39:0x0086 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0088  */
        /* JADX WARN: Code duplicated, block: B:41:0x008f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x0091  */
        /* JADX WARN: Code duplicated, block: B:7:0x0017  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        public void resolveLayoutDirection(int i) {
            boolean z;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i7 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            boolean z2 = false;
            if (Build.VERSION.SDK_INT >= 17) {
                super.resolveLayoutDirection(i);
                if (1 == getLayoutDirection()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.e0 = -1;
            this.f0 = -1;
            this.c0 = -1;
            this.d0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.g0 = this.t;
            this.h0 = this.v;
            float f2 = this.z;
            this.i0 = f2;
            int i8 = this.f1337a;
            this.j0 = i8;
            int i9 = this.f1338b;
            this.k0 = i9;
            float f3 = this.f1339c;
            this.l0 = f3;
            if (z) {
                int i10 = this.p;
                if (i10 != -1) {
                    this.e0 = i10;
                } else {
                    int i11 = this.q;
                    if (i11 != -1) {
                        this.f0 = i11;
                    } else {
                        i2 = this.r;
                        if (i2 != -1) {
                            this.d0 = i2;
                            z2 = true;
                        }
                        i3 = this.s;
                        if (i3 != -1) {
                            this.c0 = i3;
                            z2 = true;
                        }
                        i4 = this.x;
                        if (i4 != -1) {
                            this.h0 = i4;
                        }
                        i5 = this.y;
                        if (i5 != -1) {
                            this.g0 = i5;
                        }
                        if (z2) {
                            this.i0 = 1.0f - f2;
                        }
                        if (this.Y && this.R == 1) {
                            if (f3 != -1.0f) {
                                this.l0 = 1.0f - f3;
                                this.j0 = -1;
                                this.k0 = -1;
                            } else if (i8 != -1) {
                                this.k0 = i8;
                                this.j0 = -1;
                                this.l0 = -1.0f;
                            } else if (i9 != -1) {
                                this.j0 = i9;
                                this.k0 = -1;
                                this.l0 = -1.0f;
                            }
                        }
                    }
                }
                z2 = true;
                i2 = this.r;
                if (i2 != -1) {
                    this.d0 = i2;
                    z2 = true;
                }
                i3 = this.s;
                if (i3 != -1) {
                    this.c0 = i3;
                    z2 = true;
                }
                i4 = this.x;
                if (i4 != -1) {
                    this.h0 = i4;
                }
                i5 = this.y;
                if (i5 != -1) {
                    this.g0 = i5;
                }
                if (z2) {
                    this.i0 = 1.0f - f2;
                }
                if (this.Y) {
                    if (f3 != -1.0f) {
                        this.l0 = 1.0f - f3;
                        this.j0 = -1;
                        this.k0 = -1;
                    } else if (i8 != -1) {
                        this.k0 = i8;
                        this.j0 = -1;
                        this.l0 = -1.0f;
                    } else if (i9 != -1) {
                        this.j0 = i9;
                        this.k0 = -1;
                        this.l0 = -1.0f;
                    }
                }
            } else {
                int i12 = this.p;
                if (i12 != -1) {
                    this.d0 = i12;
                }
                int i13 = this.q;
                if (i13 != -1) {
                    this.c0 = i13;
                }
                int i14 = this.r;
                if (i14 != -1) {
                    this.e0 = i14;
                }
                int i15 = this.s;
                if (i15 != -1) {
                    this.f0 = i15;
                }
                int i16 = this.x;
                if (i16 != -1) {
                    this.g0 = i16;
                }
                int i17 = this.y;
                if (i17 != -1) {
                    this.h0 = i17;
                }
            }
            if (this.r == -1 && this.s == -1 && this.q == -1 && this.p == -1) {
                int i18 = this.f1342f;
                if (i18 != -1) {
                    this.e0 = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                    }
                } else {
                    int i19 = this.g;
                    if (i19 != -1) {
                        this.f0 = i19;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                        }
                    }
                }
                int i20 = this.f1340d;
                if (i20 != -1) {
                    this.c0 = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                    return;
                }
                int i21 = this.f1341e;
                if (i21 != -1) {
                    this.d0 = i21;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
                }
            }
        }

        public b(int i, int i2) {
            super(i, i2);
            this.f1337a = -1;
            this.f1338b = -1;
            this.f1339c = -1.0f;
            this.f1340d = -1;
            this.f1341e = -1;
            this.f1342f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.b0 = false;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = 0.5f;
            this.m0 = new a.f.b.k.e();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1337a = -1;
            this.f1338b = -1;
            this.f1339c = -1.0f;
            this.f1340d = -1;
            this.f1341e = -1;
            this.f1342f = -1;
            this.g = -1;
            this.h = -1;
            this.i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.n = 0;
            this.o = 0.0f;
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.s = -1;
            this.t = -1;
            this.u = -1;
            this.v = -1;
            this.w = -1;
            this.x = -1;
            this.y = -1;
            this.z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.a0 = false;
            this.b0 = false;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.g0 = -1;
            this.h0 = -1;
            this.i0 = 0.5f;
            this.m0 = new a.f.b.k.e();
        }
    }
}
