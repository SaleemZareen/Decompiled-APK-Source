package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements a.h.l.k {
    private static final int[] D0 = {R.attr.nestedScrollingEnabled};
    static final boolean E0;
    static final boolean F0;
    static final boolean G0;
    static final boolean H0;
    private static final boolean I0;
    private static final boolean J0;
    private static final Class<?>[] K0;
    static final Interpolator L0;
    private int A;
    final List<c0> A0;
    boolean B;
    private Runnable B0;
    boolean C;
    private final androidx.recyclerview.widget.w.b C0;
    private boolean D;
    private int E;
    boolean F;
    private final AccessibilityManager G;
    private List<q> H;
    boolean I;
    boolean J;
    private int K;
    private int L;
    private k M;
    private EdgeEffect N;
    private EdgeEffect O;
    private EdgeEffect P;
    private EdgeEffect Q;
    l R;
    private int S;
    private int T;
    private VelocityTracker U;
    private int V;
    private int W;
    private int a0;
    private int b0;
    private int c0;
    private r d0;
    private final int e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f1829f;
    private final int f0;
    final v g;
    private float g0;
    private SavedState h;
    private float h0;
    androidx.recyclerview.widget.a i;
    private boolean i0;
    androidx.recyclerview.widget.f j;
    final b0 j0;
    final androidx.recyclerview.widget.w k;
    androidx.recyclerview.widget.j k0;
    boolean l;
    androidx.recyclerview.widget.j.b l0;
    final Runnable m;
    final z m0;
    final Rect n;
    private t n0;
    private final Rect o;
    private List<t> o0;
    final RectF p;
    boolean p0;
    g q;
    boolean q0;
    o r;
    private l.b r0;
    w s;
    boolean s0;
    final ArrayList<n> t;
    androidx.recyclerview.widget.r t0;
    private final ArrayList<s> u;
    private j u0;
    private s v;
    private final int[] v0;
    boolean w;
    private a.h.l.l w0;
    boolean x;
    private final int[] x0;
    boolean y;
    private final int[] y0;
    boolean z;
    final int[] z0;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.z || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.w) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.C) {
                recyclerView2.B = true;
            } else {
                recyclerView2.u();
            }
        }
    }

    public static abstract class a0 {
        public abstract View a(v vVar, int i, int i2);
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l lVar = RecyclerView.this.R;
            if (lVar != null) {
                lVar.runPendingAnimations();
            }
            RecyclerView.this.s0 = false;
        }
    }

    class b0 implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f1832f;
        private int g;
        OverScroller h;
        Interpolator i;
        private boolean j;
        private boolean k;

        b0() {
            Interpolator interpolator = RecyclerView.L0;
            this.i = interpolator;
            this.j = false;
            this.k = false;
            this.h = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        private int a(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i3 * i3) + (i4 * i4));
            int iSqrt2 = (int) Math.sqrt((i * i) + (i2 * i2));
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            int i5 = width / 2;
            float f2 = width;
            float f3 = i5;
            float fB = f3 + (b(Math.min(1.0f, (iSqrt2 * 1.0f) / f2)) * f3);
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fB / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f2) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, 2000);
        }

        private float b(float f2) {
            return (float) Math.sin((f2 - 0.5f) * 0.47123894f);
        }

        private void d() {
            RecyclerView.this.removeCallbacks(this);
            a.h.l.u.e0(RecyclerView.this, this);
        }

        public void c(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.g = 0;
            this.f1832f = 0;
            Interpolator interpolator = this.i;
            Interpolator interpolator2 = RecyclerView.L0;
            if (interpolator != interpolator2) {
                this.i = interpolator2;
                this.h = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.h.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            e();
        }

        void e() {
            if (this.j) {
                this.k = true;
            } else {
                d();
            }
        }

        public void f(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = a(i, i2, 0, 0);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.L0;
            }
            if (this.i != interpolator) {
                this.i = interpolator;
                this.h = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.g = 0;
            this.f1832f = 0;
            RecyclerView.this.setScrollState(2);
            this.h.startScroll(0, 0, i, i2, i4);
            if (Build.VERSION.SDK_INT < 23) {
                this.h.computeScrollOffset();
            }
            e();
        }

        public void g() {
            RecyclerView.this.removeCallbacks(this);
            this.h.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.r == null) {
                g();
                return;
            }
            this.k = false;
            this.j = true;
            recyclerView.u();
            OverScroller overScroller = this.h;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.f1832f;
                int i5 = currY - this.g;
                this.f1832f = currX;
                this.g = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.z0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.F(i4, i5, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.z0;
                    i4 -= iArr2[0];
                    i5 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.t(i4, i5);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.q != null) {
                    int[] iArr3 = recyclerView3.z0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.f1(i4, i5, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.z0;
                    i2 = iArr4[0];
                    i = iArr4[1];
                    i4 -= i2;
                    i5 -= i;
                    y yVar = recyclerView4.r.g;
                    if (yVar != null && !yVar.g() && yVar.h()) {
                        int iB = RecyclerView.this.m0.b();
                        if (iB == 0) {
                            yVar.r();
                        } else if (yVar.f() >= iB) {
                            yVar.p(iB - 1);
                            yVar.j(i2, i);
                        } else {
                            yVar.j(i2, i);
                        }
                    }
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (!RecyclerView.this.t.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.z0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.G(i2, i, i4, i5, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.z0;
                int i6 = i4 - iArr6[0];
                int i7 = i5 - iArr6[1];
                if (i2 != 0 || i != 0) {
                    recyclerView6.I(i2, i);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i6 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i7 != 0));
                y yVar2 = RecyclerView.this.r.g;
                if ((yVar2 != null && yVar2.g()) || !z) {
                    e();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    androidx.recyclerview.widget.j jVar = recyclerView7.k0;
                    if (jVar != null) {
                        jVar.f(recyclerView7, i2, i);
                    }
                } else {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i6 < 0) {
                            i3 = -currVelocity;
                        } else {
                            i3 = i6 > 0 ? currVelocity : 0;
                        }
                        if (i7 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i7 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.a(i3, currVelocity);
                    }
                    if (RecyclerView.H0) {
                        RecyclerView.this.l0.b();
                    }
                }
            }
            y yVar3 = RecyclerView.this.r.g;
            if (yVar3 != null && yVar3.g()) {
                yVar3.j(0, 0);
            }
            this.j = false;
            if (this.k) {
                d();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.s1(1);
            }
        }
    }

    static class c implements Interpolator {
        c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    public static abstract class c0 {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.emptyList();
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        c0 mShadowedHolder = null;
        c0 mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        v mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public c0(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(FLAG_ADAPTER_FULLUPDATE);
            } else if ((FLAG_ADAPTER_FULLUPDATE & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && a.h.l.u.P(this.itemView);
        }

        void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        public final int getAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.b0(this);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & FLAG_ADAPTER_FULLUPDATE) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        boolean isAdapterPositionUnknown() {
            return (this.mFlags & FLAG_ADAPTER_POSITION_UNKNOWN) != 0 || isInvalid();
        }

        boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !a.h.l.u.P(this.itemView);
        }

        boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        boolean isScrap() {
            return this.mScrapContainer != null;
        }

        boolean isTmpDetached() {
            return (this.mFlags & FLAG_TMP_DETACHED) != 0;
        }

        boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((p) this.itemView.getLayoutParams()).f1853c = true;
            }
        }

        void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = a.h.l.u.z(this.itemView);
            }
            recyclerView.i1(this, 4);
        }

        void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.i1(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.r(this);
        }

        void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (i2 ^ (-1)));
        }

        public final void setIsRecyclable(boolean z) {
            int i = this.mIsRecyclableCount;
            int i2 = z ? i - 1 : i + 1;
            this.mIsRecyclableCount = i2;
            if (i2 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.mFlags |= 16;
            } else if (z && i2 == 0) {
                this.mFlags &= -17;
            }
        }

        void setScrapContainer(v vVar, boolean z) {
            this.mScrapContainer = vVar;
            this.mInChangeScrap = z;
        }

        boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        boolean shouldIgnore() {
            return (this.mFlags & FLAG_IGNORE) != 0;
        }

        void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        void unScrap() {
            this.mScrapContainer.J(this);
        }

        boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    class d implements androidx.recyclerview.widget.w.b {
        d() {
        }

        @Override // androidx.recyclerview.widget.w.b
        public void a(c0 c0Var) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.r.m1(c0Var.itemView, recyclerView.g);
        }

        @Override // androidx.recyclerview.widget.w.b
        public void b(c0 c0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.l(c0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.w.b
        public void c(c0 c0Var, l.c cVar, l.c cVar2) {
            RecyclerView.this.g.J(c0Var);
            RecyclerView.this.n(c0Var, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.w.b
        public void d(c0 c0Var, l.c cVar, l.c cVar2) {
            c0Var.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.I) {
                if (recyclerView.R.animateChange(c0Var, c0Var, cVar, cVar2)) {
                    RecyclerView.this.L0();
                }
            } else if (recyclerView.R.animatePersistence(c0Var, cVar, cVar2)) {
                RecyclerView.this.L0();
            }
        }
    }

    class e implements androidx.recyclerview.widget.f.b {
        e() {
        }

        @Override // androidx.recyclerview.widget.f.b
        public void A() {
            int iS = s();
            for (int i = 0; i < iS; i++) {
                View viewT = t(i);
                RecyclerView.this.z(viewT);
                viewT.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.f.b
        public void B(View view, int i, ViewGroup.LayoutParams layoutParams) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                if (!c0VarF0.isTmpDetached() && !c0VarF0.shouldIgnore()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + c0VarF0 + RecyclerView.this.P());
                }
                c0VarF0.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i, layoutParams);
        }

        @Override // androidx.recyclerview.widget.f.b
        public int C(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public int s() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.f.b
        public View t(int i) {
            return RecyclerView.this.getChildAt(i);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void u(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                c0VarF0.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public c0 v(View view) {
            return RecyclerView.f0(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void w(int i) {
            c0 c0VarF0;
            View viewT = t(i);
            if (viewT != null && (c0VarF0 = RecyclerView.f0(viewT)) != null) {
                if (c0VarF0.isTmpDetached() && !c0VarF0.shouldIgnore()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + c0VarF0 + RecyclerView.this.P());
                }
                c0VarF0.addFlags(256);
            }
            RecyclerView.this.detachViewFromParent(i);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void x(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 != null) {
                c0VarF0.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.f.b
        public void y(View view, int i) {
            RecyclerView.this.addView(view, i);
            RecyclerView.this.y(view);
        }

        @Override // androidx.recyclerview.widget.f.b
        public void z(int i) {
            View childAt = RecyclerView.this.getChildAt(i);
            if (childAt != null) {
                RecyclerView.this.z(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i);
        }
    }

    class f implements androidx.recyclerview.widget.a.InterfaceC0069a {
        f() {
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public void a(int i, int i2) {
            RecyclerView.this.B0(i, i2);
            RecyclerView.this.p0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public void b(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public c0 c(int i) {
            c0 c0VarZ = RecyclerView.this.Z(i, true);
            if (c0VarZ == null || RecyclerView.this.j.n(c0VarZ.itemView)) {
                return null;
            }
            return c0VarZ;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public void d(int i, int i2) {
            RecyclerView.this.C0(i, i2, false);
            RecyclerView.this.p0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public void e(int i, int i2) {
            RecyclerView.this.A0(i, i2);
            RecyclerView.this.p0 = true;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public void f(int i, int i2) {
            RecyclerView.this.C0(i, i2, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.p0 = true;
            recyclerView.m0.f1883d += i2;
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public void g(androidx.recyclerview.widget.a.b bVar) {
            i(bVar);
        }

        @Override // androidx.recyclerview.widget.a.InterfaceC0069a
        public void h(int i, int i2, Object obj) {
            RecyclerView.this.v1(i, i2, obj);
            RecyclerView.this.q0 = true;
        }

        void i(androidx.recyclerview.widget.a.b bVar) {
            int i = bVar.f1911a;
            if (i == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.r.R0(recyclerView, bVar.f1912b, bVar.f1914d);
                return;
            }
            if (i == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.r.U0(recyclerView2, bVar.f1912b, bVar.f1914d);
            } else if (i == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.r.W0(recyclerView3, bVar.f1912b, bVar.f1914d, bVar.f1913c);
            } else {
                if (i != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.r.T0(recyclerView4, bVar.f1912b, bVar.f1914d, 1);
            }
        }
    }

    public static abstract class g<VH extends c0> {
        private final h mObservable = new h();
        private boolean mHasStableIds = false;

        public final void bindViewHolder(VH vh, int i) {
            vh.mPosition = i;
            if (hasStableIds()) {
                vh.mItemId = getItemId(i);
            }
            vh.setFlags(1, 519);
            androidx.core.os.i.a("RV OnBindView");
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            vh.clearPayload();
            ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
            if (layoutParams instanceof p) {
                ((p) layoutParams).f1853c = true;
            }
            androidx.core.os.i.b();
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                androidx.core.os.i.a("RV CreateView");
                VH vh = (VH) onCreateViewHolder(viewGroup, i);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i;
                androidx.core.os.i.b();
                return vh;
            } catch (Throwable th) {
                androidx.core.os.i.b();
                throw th;
            }
        }

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public final boolean hasObservers() {
            return this.mObservable.a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.b();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.d(i, 1);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.f(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.c(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.d(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.f(i, i2);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.g(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.g(i, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh, int i);

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(VH vh) {
            return false;
        }

        public void onViewAttachedToWindow(VH vh) {
        }

        public void onViewDetachedFromWindow(VH vh) {
        }

        public void onViewRecycled(VH vh) {
        }

        public void registerAdapterDataObserver(i iVar) {
            this.mObservable.registerObserver(iVar);
        }

        public void setHasStableIds(boolean z) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z;
        }

        public void unregisterAdapterDataObserver(i iVar) {
            this.mObservable.unregisterObserver(iVar);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.e(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.e(i, i2, obj);
        }
    }

    static class h extends Observable<i> {
        h() {
        }

        public boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public void c(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).e(i, i2, 1);
            }
        }

        public void d(int i, int i2) {
            e(i, i2, null);
        }

        public void e(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).c(i, i2, obj);
            }
        }

        public void f(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).d(i, i2);
            }
        }

        public void g(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((i) ((Observable) this).mObservers.get(size)).f(i, i2);
            }
        }
    }

    public static abstract class i {
        public void a() {
        }

        public void b(int i, int i2) {
        }

        public void c(int i, int i2, Object obj) {
            b(i, i2);
        }

        public void d(int i, int i2) {
        }

        public void e(int i, int i2, int i3) {
        }

        public void f(int i, int i2) {
        }
    }

    public interface j {
        int a(int i, int i2);
    }

    public static class k {
        protected EdgeEffect a(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class l {
        public static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        public static final int FLAG_CHANGED = 2;
        public static final int FLAG_INVALIDATED = 4;
        public static final int FLAG_MOVED = 2048;
        public static final int FLAG_REMOVED = 8;
        private b mListener = null;
        private ArrayList<a> mFinishedListeners = new ArrayList<>();
        private long mAddDuration = 120;
        private long mRemoveDuration = 120;
        private long mMoveDuration = 250;
        private long mChangeDuration = 250;

        public interface a {
            void a();
        }

        interface b {
            void a(c0 c0Var);
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1836a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1837b;

            public c a(c0 c0Var) {
                b(c0Var, 0);
                return this;
            }

            public c b(c0 c0Var, int i) {
                View view = c0Var.itemView;
                this.f1836a = view.getLeft();
                this.f1837b = view.getTop();
                view.getRight();
                view.getBottom();
                return this;
            }
        }

        static int buildAdapterChangeFlagsForAnimations(c0 c0Var) {
            int i = c0Var.mFlags & 14;
            if (c0Var.isInvalid()) {
                return 4;
            }
            if ((i & 4) != 0) {
                return i;
            }
            int oldPosition = c0Var.getOldPosition();
            int adapterPosition = c0Var.getAdapterPosition();
            return (oldPosition == -1 || adapterPosition == -1 || oldPosition == adapterPosition) ? i : i | FLAG_MOVED;
        }

        public abstract boolean animateAppearance(c0 c0Var, c cVar, c cVar2);

        public abstract boolean animateChange(c0 c0Var, c0 c0Var2, c cVar, c cVar2);

        public abstract boolean animateDisappearance(c0 c0Var, c cVar, c cVar2);

        public abstract boolean animatePersistence(c0 c0Var, c cVar, c cVar2);

        public abstract boolean canReuseUpdatedViewHolder(c0 c0Var);

        public boolean canReuseUpdatedViewHolder(c0 c0Var, List<Object> list) {
            return canReuseUpdatedViewHolder(c0Var);
        }

        public final void dispatchAnimationFinished(c0 c0Var) {
            onAnimationFinished(c0Var);
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.a(c0Var);
            }
        }

        public final void dispatchAnimationStarted(c0 c0Var) {
            onAnimationStarted(c0Var);
        }

        public final void dispatchAnimationsFinished() {
            int size = this.mFinishedListeners.size();
            for (int i = 0; i < size; i++) {
                this.mFinishedListeners.get(i).a();
            }
            this.mFinishedListeners.clear();
        }

        public abstract void endAnimation(c0 c0Var);

        public abstract void endAnimations();

        public long getAddDuration() {
            return this.mAddDuration;
        }

        public long getChangeDuration() {
            return this.mChangeDuration;
        }

        public long getMoveDuration() {
            return this.mMoveDuration;
        }

        public long getRemoveDuration() {
            return this.mRemoveDuration;
        }

        public abstract boolean isRunning();

        public final boolean isRunning(a aVar) {
            boolean zIsRunning = isRunning();
            if (aVar != null) {
                if (zIsRunning) {
                    this.mFinishedListeners.add(aVar);
                } else {
                    aVar.a();
                }
            }
            return zIsRunning;
        }

        public c obtainHolderInfo() {
            return new c();
        }

        public void onAnimationFinished(c0 c0Var) {
        }

        public void onAnimationStarted(c0 c0Var) {
        }

        public c recordPostLayoutInformation(z zVar, c0 c0Var) {
            c cVarObtainHolderInfo = obtainHolderInfo();
            cVarObtainHolderInfo.a(c0Var);
            return cVarObtainHolderInfo;
        }

        public c recordPreLayoutInformation(z zVar, c0 c0Var, int i, List<Object> list) {
            c cVarObtainHolderInfo = obtainHolderInfo();
            cVarObtainHolderInfo.a(c0Var);
            return cVarObtainHolderInfo;
        }

        public abstract void runPendingAnimations();

        public void setAddDuration(long j) {
            this.mAddDuration = j;
        }

        public void setChangeDuration(long j) {
            this.mChangeDuration = j;
        }

        void setListener(b bVar) {
            this.mListener = bVar;
        }

        public void setMoveDuration(long j) {
            this.mMoveDuration = j;
        }

        public void setRemoveDuration(long j) {
            this.mRemoveDuration = j;
        }
    }

    private class m implements l.b {
        m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l.b
        public void a(c0 c0Var) {
            c0Var.setIsRecyclable(true);
            if (c0Var.mShadowedHolder != null && c0Var.mShadowingHolder == null) {
                c0Var.mShadowedHolder = null;
            }
            c0Var.mShadowingHolder = null;
            if (c0Var.shouldBeKeptAsChild() || RecyclerView.this.U0(c0Var.itemView) || !c0Var.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(c0Var.itemView, false);
        }
    }

    public static abstract class n {
        @Deprecated
        public void d(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        public void e(Rect rect, View view, RecyclerView recyclerView, z zVar) {
            d(rect, ((p) view.getLayoutParams()).a(), recyclerView);
        }

        @Deprecated
        public void f(Canvas canvas, RecyclerView recyclerView) {
        }

        public void g(Canvas canvas, RecyclerView recyclerView, z zVar) {
            f(canvas, recyclerView);
        }

        @Deprecated
        public void h(Canvas canvas, RecyclerView recyclerView) {
        }

        public void i(Canvas canvas, RecyclerView recyclerView, z zVar) {
            h(canvas, recyclerView);
        }
    }

    public static abstract class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        androidx.recyclerview.widget.f f1839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView f1840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.recyclerview.widget.v.b f1841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.recyclerview.widget.v.b f1842d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.recyclerview.widget.v f1843e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.recyclerview.widget.v f1844f;
        y g;
        boolean h;
        boolean i;
        boolean j;
        private boolean k;
        private boolean l;
        int m;
        boolean n;
        private int o;
        private int p;
        private int q;
        private int r;

        class a implements androidx.recyclerview.widget.v.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.v.b
            public int a() {
                return o.this.o0() - o.this.f0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int b(View view) {
                return o.this.Q(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.v.b
            public int c() {
                return o.this.e0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int d(View view) {
                return o.this.T(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).rightMargin;
            }

            @Override // androidx.recyclerview.widget.v.b
            public View t(int i) {
                return o.this.I(i);
            }
        }

        class b implements androidx.recyclerview.widget.v.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.v.b
            public int a() {
                return o.this.W() - o.this.d0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int b(View view) {
                return o.this.U(view) - ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.v.b
            public int c() {
                return o.this.g0();
            }

            @Override // androidx.recyclerview.widget.v.b
            public int d(View view) {
                return o.this.O(view) + ((ViewGroup.MarginLayoutParams) ((p) view.getLayoutParams())).bottomMargin;
            }

            @Override // androidx.recyclerview.widget.v.b
            public View t(int i) {
                return o.this.I(i);
            }
        }

        public interface c {
            void a(int i, int i2);
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1847a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1848b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f1849c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f1850d;
        }

        public o() {
            a aVar = new a();
            this.f1841c = aVar;
            b bVar = new b();
            this.f1842d = bVar;
            this.f1843e = new androidx.recyclerview.widget.v(aVar);
            this.f1844f = new androidx.recyclerview.widget.v(bVar);
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = true;
            this.l = true;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x001c  */
        /* JADX WARN: Code duplicated, block: B:21:0x002f  */
        public static int K(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else {
                if (i4 != -1) {
                    if (i4 == -2) {
                        i2 = (i2 == Integer.MIN_VALUE || i2 == 1073741824) ? Integer.MIN_VALUE : 0;
                    } else {
                        i2 = 0;
                        i4 = 0;
                    }
                }
                i4 = iMax;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        private int[] L(View view, Rect rect) {
            int[] iArr = new int[2];
            int iE0 = e0();
            int iG0 = g0();
            int iO0 = o0() - f0();
            int iW = W() - d0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iE0;
            int iMin = Math.min(0, i);
            int i2 = top - iG0;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iO0;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iW);
            if (Z() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            iArr[0] = iMax;
            iArr[1] = iMin2;
            return iArr;
        }

        private void f(View view, int i, boolean z) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (z || c0VarF0.isRemoved()) {
                this.f1840b.k.b(c0VarF0);
            } else {
                this.f1840b.k.p(c0VarF0);
            }
            p pVar = (p) view.getLayoutParams();
            if (c0VarF0.wasReturnedFromScrap() || c0VarF0.isScrap()) {
                if (c0VarF0.isScrap()) {
                    c0VarF0.unScrap();
                } else {
                    c0VarF0.clearReturnedFromScrapFlag();
                }
                this.f1839a.c(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f1840b) {
                int iM = this.f1839a.m(view);
                if (i == -1) {
                    i = this.f1839a.g();
                }
                if (iM == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f1840b.indexOfChild(view) + this.f1840b.P());
                }
                if (iM != i) {
                    this.f1840b.r.B0(iM, i);
                }
            } else {
                this.f1839a.a(view, i, false);
                pVar.f1853c = true;
                y yVar = this.g;
                if (yVar != null && yVar.h()) {
                    this.g.k(view);
                }
            }
            if (pVar.f1854d) {
                c0VarF0.itemView.invalidate();
                pVar.f1854d = false;
            }
        }

        public static d i0(Context context, AttributeSet attributeSet, int i, int i2) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.s.c.f636a, i, i2);
            dVar.f1847a = typedArrayObtainStyledAttributes.getInt(a.s.c.f637b, 1);
            dVar.f1848b = typedArrayObtainStyledAttributes.getInt(a.s.c.l, 1);
            dVar.f1849c = typedArrayObtainStyledAttributes.getBoolean(a.s.c.k, false);
            dVar.f1850d = typedArrayObtainStyledAttributes.getBoolean(a.s.c.m, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static int n(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        private boolean t0(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iE0 = e0();
            int iG0 = g0();
            int iO0 = o0() - f0();
            int iW = W() - d0();
            Rect rect = this.f1840b.n;
            P(focusedChild, rect);
            return rect.left - i < iO0 && rect.right - i > iE0 && rect.top - i2 < iW && rect.bottom - i2 > iG0;
        }

        private void v1(v vVar, int i, View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.shouldIgnore()) {
                return;
            }
            if (c0VarF0.isInvalid() && !c0VarF0.isRemoved() && !this.f1840b.q.hasStableIds()) {
                q1(i);
                vVar.C(c0VarF0);
            } else {
                x(i);
                vVar.D(view);
                this.f1840b.k.k(c0VarF0);
            }
        }

        private static boolean w0(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        private void y(int i, View view) {
            this.f1839a.d(i);
        }

        void A(RecyclerView recyclerView, v vVar) {
            this.i = false;
            I0(recyclerView, vVar);
        }

        public void A0(View view, int i, int i2) {
            p pVar = (p) view.getLayoutParams();
            Rect rectJ0 = this.f1840b.j0(view);
            int i3 = i + rectJ0.left + rectJ0.right;
            int i4 = i2 + rectJ0.top + rectJ0.bottom;
            int iK = K(o0(), p0(), e0() + f0() + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin + i3, ((ViewGroup.MarginLayoutParams) pVar).width, k());
            int iK2 = K(W(), X(), g0() + d0() + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) pVar).height, l());
            if (F1(view, iK, iK2, pVar)) {
                view.measure(iK, iK2);
            }
        }

        void A1(int i, int i2) {
            this.q = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.o = mode;
            if (mode == 0 && !RecyclerView.F0) {
                this.q = 0;
            }
            this.r = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.p = mode2;
            if (mode2 != 0 || RecyclerView.F0) {
                return;
            }
            this.r = 0;
        }

        public View B(View view) {
            View viewR;
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView == null || (viewR = recyclerView.R(view)) == null || this.f1839a.n(viewR)) {
                return null;
            }
            return viewR;
        }

        public void B0(int i, int i2) {
            View viewI = I(i);
            if (viewI != null) {
                x(i);
                h(viewI, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f1840b.toString());
            }
        }

        public void B1(int i, int i2) {
            this.f1840b.setMeasuredDimension(i, i2);
        }

        public View C(int i) {
            int iJ = J();
            for (int i2 = 0; i2 < iJ; i2++) {
                View viewI = I(i2);
                c0 c0VarF0 = RecyclerView.f0(viewI);
                if (c0VarF0 != null && c0VarF0.getLayoutPosition() == i && !c0VarF0.shouldIgnore() && (this.f1840b.m0.e() || !c0VarF0.isRemoved())) {
                    return viewI;
                }
            }
            return null;
        }

        public void C0(int i) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                recyclerView.y0(i);
            }
        }

        public void C1(Rect rect, int i, int i2) {
            B1(n(i, rect.width() + e0() + f0(), c0()), n(i2, rect.height() + g0() + d0(), b0()));
        }

        public abstract p D();

        public void D0(int i) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                recyclerView.z0(i);
            }
        }

        void D1(int i, int i2) {
            int iJ = J();
            if (iJ == 0) {
                this.f1840b.w(i, i2);
                return;
            }
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            int i5 = Integer.MAX_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iJ; i7++) {
                View viewI = I(i7);
                Rect rect = this.f1840b.n;
                P(viewI, rect);
                int i8 = rect.left;
                if (i8 < i5) {
                    i5 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i6) {
                    i6 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i4) {
                    i4 = i11;
                }
            }
            this.f1840b.n.set(i5, i6, i3, i4);
            C1(this.f1840b.n, i, i2);
        }

        public p E(Context context, AttributeSet attributeSet) {
            return new p(context, attributeSet);
        }

        public void E0(g gVar, g gVar2) {
        }

        void E1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f1840b = null;
                this.f1839a = null;
                this.q = 0;
                this.r = 0;
            } else {
                this.f1840b = recyclerView;
                this.f1839a = recyclerView.j;
                this.q = recyclerView.getWidth();
                this.r = recyclerView.getHeight();
            }
            this.o = 1073741824;
            this.p = 1073741824;
        }

        public p F(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof p) {
                return new p((p) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new p((ViewGroup.MarginLayoutParams) layoutParams) : new p(layoutParams);
        }

        public boolean F0(RecyclerView recyclerView, ArrayList<View> arrayList, int i, int i2) {
            return false;
        }

        boolean F1(View view, int i, int i2, p pVar) {
            return (!view.isLayoutRequested() && this.k && w0(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) pVar).width) && w0(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public int G() {
            return -1;
        }

        public void G0(RecyclerView recyclerView) {
        }

        boolean G1() {
            return false;
        }

        public int H(View view) {
            return ((p) view.getLayoutParams()).f1852b.bottom;
        }

        @Deprecated
        public void H0(RecyclerView recyclerView) {
        }

        boolean H1(View view, int i, int i2, p pVar) {
            return (this.k && w0(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) pVar).width) && w0(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) pVar).height)) ? false : true;
        }

        public View I(int i) {
            androidx.recyclerview.widget.f fVar = this.f1839a;
            if (fVar != null) {
                return fVar.f(i);
            }
            return null;
        }

        public void I0(RecyclerView recyclerView, v vVar) {
            H0(recyclerView);
        }

        public void I1(RecyclerView recyclerView, z zVar, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public int J() {
            androidx.recyclerview.widget.f fVar = this.f1839a;
            if (fVar != null) {
                return fVar.g();
            }
            return 0;
        }

        public View J0(View view, int i, v vVar, z zVar) {
            return null;
        }

        public void J1(y yVar) {
            y yVar2 = this.g;
            if (yVar2 != null && yVar != yVar2 && yVar2.h()) {
                this.g.r();
            }
            this.g = yVar;
            yVar.q(this.f1840b, this);
        }

        public void K0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1840b;
            L0(recyclerView.g, recyclerView.m0, accessibilityEvent);
        }

        void K1() {
            y yVar = this.g;
            if (yVar != null) {
                yVar.r();
            }
        }

        public void L0(v vVar, z zVar, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.f1840b.canScrollVertically(-1) && !this.f1840b.canScrollHorizontally(-1) && !this.f1840b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            g gVar = this.f1840b.q;
            if (gVar != null) {
                accessibilityEvent.setItemCount(gVar.getItemCount());
            }
        }

        public boolean L1() {
            return false;
        }

        public boolean M() {
            RecyclerView recyclerView = this.f1840b;
            return recyclerView != null && recyclerView.l;
        }

        void M0(a.h.l.d0.c cVar) {
            RecyclerView recyclerView = this.f1840b;
            N0(recyclerView.g, recyclerView.m0, cVar);
        }

        public int N(v vVar, z zVar) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView == null || recyclerView.q == null || !k()) {
                return 1;
            }
            return this.f1840b.q.getItemCount();
        }

        public void N0(v vVar, z zVar, a.h.l.d0.c cVar) {
            if (this.f1840b.canScrollVertically(-1) || this.f1840b.canScrollHorizontally(-1)) {
                cVar.a(8192);
                cVar.u0(true);
            }
            if (this.f1840b.canScrollVertically(1) || this.f1840b.canScrollHorizontally(1)) {
                cVar.a(l.FLAG_APPEARED_IN_PRE_LAYOUT);
                cVar.u0(true);
            }
            cVar.c0(a.h.l.d0.c.b.b(k0(vVar, zVar), N(vVar, zVar), v0(vVar, zVar), l0(vVar, zVar)));
        }

        public int O(View view) {
            return view.getBottom() + H(view);
        }

        void O0(View view, a.h.l.d0.c cVar) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0 == null || c0VarF0.isRemoved() || this.f1839a.n(c0VarF0.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.f1840b;
            P0(recyclerView.g, recyclerView.m0, view, cVar);
        }

        public void P(View view, Rect rect) {
            RecyclerView.g0(view, rect);
        }

        public void P0(v vVar, z zVar, View view, a.h.l.d0.c cVar) {
            cVar.d0(a.h.l.d0.c.C0015c.a(l() ? h0(view) : 0, 1, k() ? h0(view) : 0, 1, false, false));
        }

        public int Q(View view) {
            return view.getLeft() - a0(view);
        }

        public View Q0(View view, int i) {
            return null;
        }

        public int R(View view) {
            Rect rect = ((p) view.getLayoutParams()).f1852b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public void R0(RecyclerView recyclerView, int i, int i2) {
        }

        public int S(View view) {
            Rect rect = ((p) view.getLayoutParams()).f1852b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public void S0(RecyclerView recyclerView) {
        }

        public int T(View view) {
            return view.getRight() + j0(view);
        }

        public void T0(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        public int U(View view) {
            return view.getTop() - m0(view);
        }

        public void U0(RecyclerView recyclerView, int i, int i2) {
        }

        public View V() {
            View focusedChild;
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f1839a.n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public void V0(RecyclerView recyclerView, int i, int i2) {
        }

        public int W() {
            return this.r;
        }

        public void W0(RecyclerView recyclerView, int i, int i2, Object obj) {
            V0(recyclerView, i, i2);
        }

        public int X() {
            return this.p;
        }

        public void X0(v vVar, z zVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public int Y() {
            RecyclerView recyclerView = this.f1840b;
            g adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public void Y0(z zVar) {
        }

        public int Z() {
            return a.h.l.u.B(this.f1840b);
        }

        public void Z0(v vVar, z zVar, int i, int i2) {
            this.f1840b.w(i, i2);
        }

        public int a0(View view) {
            return ((p) view.getLayoutParams()).f1852b.left;
        }

        @Deprecated
        public boolean a1(RecyclerView recyclerView, View view, View view2) {
            return x0() || recyclerView.t0();
        }

        public void b(View view) {
            c(view, -1);
        }

        public int b0() {
            return a.h.l.u.C(this.f1840b);
        }

        public boolean b1(RecyclerView recyclerView, z zVar, View view, View view2) {
            return a1(recyclerView, view, view2);
        }

        public void c(View view, int i) {
            f(view, i, true);
        }

        public int c0() {
            return a.h.l.u.D(this.f1840b);
        }

        public void c1(Parcelable parcelable) {
        }

        public void d(View view) {
            e(view, -1);
        }

        public int d0() {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public Parcelable d1() {
            return null;
        }

        public void e(View view, int i) {
            f(view, i, false);
        }

        public int e0() {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public void e1(int i) {
        }

        public int f0() {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        void f1(y yVar) {
            if (this.g == yVar) {
                this.g = null;
            }
        }

        public void g(String str) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                recyclerView.o(str);
            }
        }

        public int g0() {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        boolean g1(int i, Bundle bundle) {
            RecyclerView recyclerView = this.f1840b;
            return h1(recyclerView.g, recyclerView.m0, i, bundle);
        }

        public void h(View view, int i) {
            i(view, i, (p) view.getLayoutParams());
        }

        public int h0(View view) {
            return ((p) view.getLayoutParams()).a();
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0071 A[PHI: r8
          0x0071: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:22:0x005e, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean h1(v vVar, z zVar, int i, Bundle bundle) {
            int iW;
            int iO0;
            int i2;
            int i3;
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                iW = recyclerView.canScrollVertically(1) ? (W() - g0()) - d0() : 0;
                if (this.f1840b.canScrollHorizontally(1)) {
                    iO0 = (o0() - e0()) - f0();
                    i2 = iW;
                    i3 = iO0;
                } else {
                    i2 = iW;
                    i3 = 0;
                }
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iW = recyclerView.canScrollVertically(-1) ? -((W() - g0()) - d0()) : 0;
                if (this.f1840b.canScrollHorizontally(-1)) {
                    iO0 = -((o0() - e0()) - f0());
                    i2 = iW;
                    i3 = iO0;
                } else {
                    i2 = iW;
                    i3 = 0;
                }
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f1840b.n1(i3, i2, null, Integer.MIN_VALUE, true);
            return true;
        }

        public void i(View view, int i, p pVar) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.isRemoved()) {
                this.f1840b.k.b(c0VarF0);
            } else {
                this.f1840b.k.p(c0VarF0);
            }
            this.f1839a.c(view, i, pVar, c0VarF0.isRemoved());
        }

        boolean i1(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.f1840b;
            return j1(recyclerView.g, recyclerView.m0, view, i, bundle);
        }

        public void j(View view, Rect rect) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.j0(view));
            }
        }

        public int j0(View view) {
            return ((p) view.getLayoutParams()).f1852b.right;
        }

        public boolean j1(v vVar, z zVar, View view, int i, Bundle bundle) {
            return false;
        }

        public boolean k() {
            return false;
        }

        public int k0(v vVar, z zVar) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView == null || recyclerView.q == null || !l()) {
                return 1;
            }
            return this.f1840b.q.getItemCount();
        }

        public void k1(v vVar) {
            for (int iJ = J() - 1; iJ >= 0; iJ--) {
                if (!RecyclerView.f0(I(iJ)).shouldIgnore()) {
                    n1(iJ, vVar);
                }
            }
        }

        public boolean l() {
            return false;
        }

        public int l0(v vVar, z zVar) {
            return 0;
        }

        void l1(v vVar) {
            int iJ = vVar.j();
            for (int i = iJ - 1; i >= 0; i--) {
                View viewN = vVar.n(i);
                c0 c0VarF0 = RecyclerView.f0(viewN);
                if (!c0VarF0.shouldIgnore()) {
                    c0VarF0.setIsRecyclable(false);
                    if (c0VarF0.isTmpDetached()) {
                        this.f1840b.removeDetachedView(viewN, false);
                    }
                    l lVar = this.f1840b.R;
                    if (lVar != null) {
                        lVar.endAnimation(c0VarF0);
                    }
                    c0VarF0.setIsRecyclable(true);
                    vVar.y(viewN);
                }
            }
            vVar.e();
            if (iJ > 0) {
                this.f1840b.invalidate();
            }
        }

        public boolean m(p pVar) {
            return pVar != null;
        }

        public int m0(View view) {
            return ((p) view.getLayoutParams()).f1852b.top;
        }

        public void m1(View view, v vVar) {
            p1(view);
            vVar.B(view);
        }

        public void n0(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((p) view.getLayoutParams()).f1852b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f1840b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f1840b.p;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public void n1(int i, v vVar) {
            View viewI = I(i);
            q1(i);
            vVar.B(viewI);
        }

        public void o(int i, int i2, z zVar, c cVar) {
        }

        public int o0() {
            return this.q;
        }

        public boolean o1(Runnable runnable) {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void p(int i, c cVar) {
        }

        public int p0() {
            return this.o;
        }

        public void p1(View view) {
            this.f1839a.p(view);
        }

        public int q(z zVar) {
            return 0;
        }

        boolean q0() {
            int iJ = J();
            for (int i = 0; i < iJ; i++) {
                ViewGroup.LayoutParams layoutParams = I(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public void q1(int i) {
            if (I(i) != null) {
                this.f1839a.q(i);
            }
        }

        public int r(z zVar) {
            return 0;
        }

        public boolean r0() {
            return this.i;
        }

        public boolean r1(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return s1(recyclerView, view, rect, z, false);
        }

        public int s(z zVar) {
            return 0;
        }

        public boolean s0() {
            return this.j;
        }

        public boolean s1(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrL = L(view, rect);
            int i = iArrL[0];
            int i2 = iArrL[1];
            if ((z2 && !t0(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.k1(i, i2);
            }
            return true;
        }

        public int t(z zVar) {
            return 0;
        }

        public void t1() {
            RecyclerView recyclerView = this.f1840b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public int u(z zVar) {
            return 0;
        }

        public final boolean u0() {
            return this.l;
        }

        public void u1() {
            this.h = true;
        }

        public int v(z zVar) {
            return 0;
        }

        public boolean v0(v vVar, z zVar) {
            return false;
        }

        public void w(v vVar) {
            for (int iJ = J() - 1; iJ >= 0; iJ--) {
                v1(vVar, iJ, I(iJ));
            }
        }

        public int w1(int i, v vVar, z zVar) {
            return 0;
        }

        public void x(int i) {
            y(i, I(i));
        }

        public boolean x0() {
            y yVar = this.g;
            return yVar != null && yVar.h();
        }

        public void x1(int i) {
        }

        public boolean y0(View view, boolean z, boolean z2) {
            boolean z3 = this.f1843e.b(view, 24579) && this.f1844f.b(view, 24579);
            return z ? z3 : !z3;
        }

        public int y1(int i, v vVar, z zVar) {
            return 0;
        }

        void z(RecyclerView recyclerView) {
            this.i = true;
            G0(recyclerView);
        }

        public void z0(View view, int i, int i2, int i3, int i4) {
            p pVar = (p) view.getLayoutParams();
            Rect rect = pVar.f1852b;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) pVar).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) pVar).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) pVar).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
        }

        void z1(RecyclerView recyclerView) {
            A1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }
    }

    public interface q {
        void a(View view);

        void b(View view);
    }

    public static abstract class r {
        public abstract boolean a(int i, int i2);
    }

    public interface s {
        boolean a(RecyclerView recyclerView, MotionEvent motionEvent);

        void b(RecyclerView recyclerView, MotionEvent motionEvent);

        void c(boolean z);
    }

    public static abstract class t {
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        }

        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        }
    }

    public static class u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SparseArray<a> f1855a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1856b = 0;

        static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ArrayList<c0> f1857a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f1858b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            long f1859c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            long f1860d = 0;

            a() {
            }
        }

        private a g(int i) {
            a aVar = this.f1855a.get(i);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f1855a.put(i, aVar2);
            return aVar2;
        }

        void a() {
            this.f1856b++;
        }

        public void b() {
            for (int i = 0; i < this.f1855a.size(); i++) {
                this.f1855a.valueAt(i).f1857a.clear();
            }
        }

        void c() {
            this.f1856b--;
        }

        void d(int i, long j) {
            a aVarG = g(i);
            aVarG.f1860d = j(aVarG.f1860d, j);
        }

        void e(int i, long j) {
            a aVarG = g(i);
            aVarG.f1859c = j(aVarG.f1859c, j);
        }

        public c0 f(int i) {
            a aVar = this.f1855a.get(i);
            if (aVar == null || aVar.f1857a.isEmpty()) {
                return null;
            }
            ArrayList<c0> arrayList = aVar.f1857a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        void h(g gVar, g gVar2, boolean z) {
            if (gVar != null) {
                c();
            }
            if (!z && this.f1856b == 0) {
                b();
            }
            if (gVar2 != null) {
                a();
            }
        }

        public void i(c0 c0Var) {
            int itemViewType = c0Var.getItemViewType();
            ArrayList<c0> arrayList = g(itemViewType).f1857a;
            if (this.f1855a.get(itemViewType).f1858b <= arrayList.size()) {
                return;
            }
            c0Var.resetInternal();
            arrayList.add(c0Var);
        }

        long j(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        boolean k(int i, long j, long j2) {
            long j3 = g(i).f1860d;
            return j3 == 0 || j + j3 < j2;
        }

        boolean l(int i, long j, long j2) {
            long j3 = g(i).f1859c;
            return j3 == 0 || j + j3 < j2;
        }
    }

    public final class v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ArrayList<c0> f1861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ArrayList<c0> f1862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList<c0> f1863c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<c0> f1864d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1865e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1866f;
        u g;
        private a0 h;

        public v() {
            ArrayList<c0> arrayList = new ArrayList<>();
            this.f1861a = arrayList;
            this.f1862b = null;
            this.f1863c = new ArrayList<>();
            this.f1864d = Collections.unmodifiableList(arrayList);
            this.f1865e = 2;
            this.f1866f = 2;
        }

        private boolean H(c0 c0Var, int i, int i2, long j) {
            c0Var.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = c0Var.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.g.k(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.q.bindViewHolder(c0Var, i);
            this.g.d(c0Var.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            b(c0Var);
            if (!RecyclerView.this.m0.e()) {
                return true;
            }
            c0Var.mPreLayoutPosition = i2;
            return true;
        }

        private void b(c0 c0Var) {
            if (RecyclerView.this.s0()) {
                View view = c0Var.itemView;
                if (a.h.l.u.z(view) == 0) {
                    a.h.l.u.w0(view, 1);
                }
                androidx.recyclerview.widget.r rVar = RecyclerView.this.t0;
                if (rVar == null) {
                    return;
                }
                a.h.l.a aVarN = rVar.n();
                if (aVarN instanceof androidx.recyclerview.widget.r.a) {
                    ((androidx.recyclerview.widget.r.a) aVarN).o(view);
                }
                a.h.l.u.m0(view, aVarN);
            }
        }

        private void q(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    q((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        private void r(c0 c0Var) {
            View view = c0Var.itemView;
            if (view instanceof ViewGroup) {
                q((ViewGroup) view, false);
            }
        }

        void A(int i) {
            a(this.f1863c.get(i), true);
            this.f1863c.remove(i);
        }

        public void B(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (c0VarF0.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (c0VarF0.isScrap()) {
                c0VarF0.unScrap();
            } else if (c0VarF0.wasReturnedFromScrap()) {
                c0VarF0.clearReturnedFromScrapFlag();
            }
            C(c0VarF0);
            if (RecyclerView.this.R == null || c0VarF0.isRecyclable()) {
                return;
            }
            RecyclerView.this.R.endAnimation(c0VarF0);
        }

        void C(c0 c0Var) {
            boolean z;
            boolean z2 = false;
            boolean z3 = true;
            if (c0Var.isScrap() || c0Var.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(c0Var.isScrap());
                sb.append(" isAttached:");
                sb.append(c0Var.itemView.getParent() != null);
                sb.append(RecyclerView.this.P());
                throw new IllegalArgumentException(sb.toString());
            }
            if (c0Var.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + c0Var + RecyclerView.this.P());
            }
            if (c0Var.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.P());
            }
            boolean zDoesTransientStatePreventRecycling = c0Var.doesTransientStatePreventRecycling();
            g gVar = RecyclerView.this.q;
            if ((gVar != null && zDoesTransientStatePreventRecycling && gVar.onFailedToRecycleView(c0Var)) || c0Var.isRecyclable()) {
                if (this.f1866f <= 0 || c0Var.hasAnyOfTheFlags(526)) {
                    z = false;
                } else {
                    int size = this.f1863c.size();
                    if (size >= this.f1866f && size > 0) {
                        A(0);
                        size--;
                    }
                    if (RecyclerView.H0 && size > 0 && !RecyclerView.this.l0.d(c0Var.mPosition)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.l0.d(this.f1863c.get(i).mPosition)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.f1863c.add(size, c0Var);
                    z = true;
                }
                if (z) {
                    z2 = z;
                    z3 = false;
                } else {
                    a(c0Var, true);
                    z2 = z;
                }
            } else {
                z3 = false;
            }
            RecyclerView.this.k.q(c0Var);
            if (z2 || z3 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            c0Var.mOwnerRecyclerView = null;
        }

        void D(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            if (!c0VarF0.hasAnyOfTheFlags(12) && c0VarF0.isUpdated() && !RecyclerView.this.p(c0VarF0)) {
                if (this.f1862b == null) {
                    this.f1862b = new ArrayList<>();
                }
                c0VarF0.setScrapContainer(this, true);
                this.f1862b.add(c0VarF0);
                return;
            }
            if (!c0VarF0.isInvalid() || c0VarF0.isRemoved() || RecyclerView.this.q.hasStableIds()) {
                c0VarF0.setScrapContainer(this, false);
                this.f1861a.add(c0VarF0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.P());
            }
        }

        void E(u uVar) {
            u uVar2 = this.g;
            if (uVar2 != null) {
                uVar2.c();
            }
            this.g = uVar;
            if (uVar == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.g.a();
        }

        void F(a0 a0Var) {
        }

        public void G(int i) {
            this.f1865e = i;
            K();
        }

        /* JADX WARN: Code duplicated, block: B:100:0x020c  */
        /* JADX WARN: Code duplicated, block: B:102:0x0214  */
        /* JADX WARN: Code duplicated, block: B:103:0x0222  */
        /* JADX WARN: Code duplicated, block: B:106:0x0228 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:108:0x022b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:73:0x0181 A[PHI: r1 r4
          0x0181: PHI (r1v12 androidx.recyclerview.widget.RecyclerView$c0) = (r1v11 androidx.recyclerview.widget.RecyclerView$c0), (r1v31 androidx.recyclerview.widget.RecyclerView$c0) binds: [B:28:0x005d, B:59:0x0102] A[DONT_GENERATE, DONT_INLINE]
          0x0181: PHI (r4v3 boolean) = (r4v2 boolean), (r4v7 boolean) binds: [B:28:0x005d, B:59:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:82:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:88:0x01ce  */
        /* JADX WARN: Code duplicated, block: B:90:0x01d4  */
        /* JADX WARN: Code duplicated, block: B:99:0x01fe  */
        c0 I(int i, boolean z, long j) {
            c0 c0VarE0;
            boolean z2;
            c0 c0Var;
            boolean z3;
            ViewGroup.LayoutParams layoutParams;
            p pVar;
            int iM;
            RecyclerView recyclerViewV;
            a0 a0Var;
            View viewA;
            if (i < 0 || i >= RecyclerView.this.m0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.m0.b() + RecyclerView.this.P());
            }
            if (RecyclerView.this.m0.e()) {
                c0VarE0 = h(i);
                z2 = c0VarE0 != null;
                if (c0VarE0 == null && (c0VarE0 = m(i, z)) != null) {
                    if (L(c0VarE0)) {
                        z2 = true;
                    } else {
                        if (!z) {
                            c0VarE0.addFlags(4);
                            if (c0VarE0.isScrap()) {
                                RecyclerView.this.removeDetachedView(c0VarE0.itemView, false);
                                c0VarE0.unScrap();
                            } else if (c0VarE0.wasReturnedFromScrap()) {
                                c0VarE0.clearReturnedFromScrapFlag();
                            }
                            C(c0VarE0);
                        }
                        c0VarE0 = null;
                    }
                }
                if (c0VarE0 == null) {
                    c0Var = c0VarE0;
                } else {
                    iM = RecyclerView.this.i.m(i);
                    if (iM >= 0 || iM >= RecyclerView.this.q.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM + ").state:" + RecyclerView.this.m0.b() + RecyclerView.this.P());
                    }
                    int itemViewType = RecyclerView.this.q.getItemViewType(iM);
                    if (RecyclerView.this.q.hasStableIds() && (c0VarE0 = l(RecyclerView.this.q.getItemId(iM), itemViewType, z)) != null) {
                        c0VarE0.mPosition = iM;
                        z2 = true;
                    }
                    if (c0VarE0 == null && (a0Var = this.h) != null && (viewA = a0Var.a(this, i, itemViewType)) != null) {
                        c0VarE0 = RecyclerView.this.e0(viewA);
                        if (c0VarE0 == null) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + RecyclerView.this.P());
                        }
                        if (c0VarE0.shouldIgnore()) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + RecyclerView.this.P());
                        }
                    }
                    if (c0VarE0 == null) {
                        c0 c0VarF = i().f(itemViewType);
                        if (c0VarF != null) {
                            c0VarF.resetInternal();
                            if (RecyclerView.E0) {
                                r(c0VarF);
                            }
                        }
                        c0VarE0 = c0VarF;
                    }
                    if (c0VarE0 == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j != Long.MAX_VALUE && !this.g.l(itemViewType, nanoTime, j)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        c0 c0VarCreateViewHolder = recyclerView.q.createViewHolder(recyclerView, itemViewType);
                        if (RecyclerView.H0 && (recyclerViewV = RecyclerView.V(c0VarCreateViewHolder.itemView)) != null) {
                            c0VarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewV);
                        }
                        this.g.e(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                        c0Var = c0VarCreateViewHolder;
                    } else {
                        c0Var = c0VarE0;
                    }
                }
                z3 = z2;
                if (z3 && !RecyclerView.this.m0.e() && c0Var.hasAnyOfTheFlags(8192)) {
                    c0Var.setFlags(0, 8192);
                    if (RecyclerView.this.m0.k) {
                        int iBuildAdapterChangeFlagsForAnimations = l.buildAdapterChangeFlagsForAnimations(c0Var) | l.FLAG_APPEARED_IN_PRE_LAYOUT;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.Q0(c0Var, recyclerView2.R.recordPreLayoutInformation(recyclerView2.m0, c0Var, iBuildAdapterChangeFlagsForAnimations, c0Var.getUnmodifiedPayloads()));
                    }
                }
                if (RecyclerView.this.m0.e() || !c0Var.isBound()) {
                    boolean zH = (c0Var.isBound() || c0Var.needsUpdate() || c0Var.isInvalid()) ? H(c0Var, RecyclerView.this.i.m(i), i, j) : false;
                    layoutParams = c0Var.itemView.getLayoutParams();
                    if (layoutParams == null) {
                        pVar = (p) RecyclerView.this.generateDefaultLayoutParams();
                        c0Var.itemView.setLayoutParams(pVar);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        pVar = (p) layoutParams;
                    } else {
                        pVar = (p) RecyclerView.this.generateLayoutParams(layoutParams);
                        c0Var.itemView.setLayoutParams(pVar);
                    }
                    pVar.f1851a = c0Var;
                    pVar.f1854d = !z3 && zH;
                    return c0Var;
                }
                c0Var.mPreLayoutPosition = i;
                layoutParams = c0Var.itemView.getLayoutParams();
                if (layoutParams == null) {
                    pVar = (p) RecyclerView.this.generateDefaultLayoutParams();
                    c0Var.itemView.setLayoutParams(pVar);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    pVar = (p) RecyclerView.this.generateLayoutParams(layoutParams);
                    c0Var.itemView.setLayoutParams(pVar);
                } else {
                    pVar = (p) layoutParams;
                }
                pVar.f1851a = c0Var;
                pVar.f1854d = !z3 && zH;
                return c0Var;
            }
            c0VarE0 = null;
            if (c0VarE0 == null) {
                if (L(c0VarE0)) {
                    if (!z) {
                        c0VarE0.addFlags(4);
                        if (c0VarE0.isScrap()) {
                            RecyclerView.this.removeDetachedView(c0VarE0.itemView, false);
                            c0VarE0.unScrap();
                        } else if (c0VarE0.wasReturnedFromScrap()) {
                            c0VarE0.clearReturnedFromScrapFlag();
                        }
                        C(c0VarE0);
                    }
                    c0VarE0 = null;
                } else {
                    z2 = true;
                }
            }
            if (c0VarE0 == null) {
                iM = RecyclerView.this.i.m(i);
                if (iM >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM + ").state:" + RecyclerView.this.m0.b() + RecyclerView.this.P());
            }
            c0Var = c0VarE0;
            z3 = z2;
            if (z3) {
                c0Var.setFlags(0, 8192);
                if (RecyclerView.this.m0.k) {
                    int iBuildAdapterChangeFlagsForAnimations2 = l.buildAdapterChangeFlagsForAnimations(c0Var) | l.FLAG_APPEARED_IN_PRE_LAYOUT;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.Q0(c0Var, recyclerView3.R.recordPreLayoutInformation(recyclerView3.m0, c0Var, iBuildAdapterChangeFlagsForAnimations2, c0Var.getUnmodifiedPayloads()));
                }
            }
            if (RecyclerView.this.m0.e()) {
                if (c0Var.isBound()) {
                }
            } else {
                if (c0Var.isBound()) {
                }
            }
            layoutParams = c0Var.itemView.getLayoutParams();
            if (layoutParams == null) {
                pVar = (p) RecyclerView.this.generateDefaultLayoutParams();
                c0Var.itemView.setLayoutParams(pVar);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                pVar = (p) RecyclerView.this.generateLayoutParams(layoutParams);
                c0Var.itemView.setLayoutParams(pVar);
            } else {
                pVar = (p) layoutParams;
            }
            pVar.f1851a = c0Var;
            pVar.f1854d = !z3 && zH;
            return c0Var;
        }

        void J(c0 c0Var) {
            if (c0Var.mInChangeScrap) {
                this.f1862b.remove(c0Var);
            } else {
                this.f1861a.remove(c0Var);
            }
            c0Var.mScrapContainer = null;
            c0Var.mInChangeScrap = false;
            c0Var.clearReturnedFromScrapFlag();
        }

        void K() {
            o oVar = RecyclerView.this.r;
            this.f1866f = this.f1865e + (oVar != null ? oVar.m : 0);
            for (int size = this.f1863c.size() - 1; size >= 0 && this.f1863c.size() > this.f1866f; size--) {
                A(size);
            }
        }

        boolean L(c0 c0Var) {
            if (c0Var.isRemoved()) {
                return RecyclerView.this.m0.e();
            }
            int i = c0Var.mPosition;
            if (i >= 0 && i < RecyclerView.this.q.getItemCount()) {
                if (RecyclerView.this.m0.e() || RecyclerView.this.q.getItemViewType(c0Var.mPosition) == c0Var.getItemViewType()) {
                    return !RecyclerView.this.q.hasStableIds() || c0Var.getItemId() == RecyclerView.this.q.getItemId(c0Var.mPosition);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + c0Var + RecyclerView.this.P());
        }

        void M(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f1863c.size() - 1; size >= 0; size--) {
                c0 c0Var = this.f1863c.get(size);
                if (c0Var != null && (i3 = c0Var.mPosition) >= i && i3 < i4) {
                    c0Var.addFlags(2);
                    A(size);
                }
            }
        }

        void a(c0 c0Var, boolean z) {
            RecyclerView.r(c0Var);
            View view = c0Var.itemView;
            androidx.recyclerview.widget.r rVar = RecyclerView.this.t0;
            if (rVar != null) {
                a.h.l.a aVarN = rVar.n();
                a.h.l.u.m0(view, aVarN instanceof androidx.recyclerview.widget.r.a ? ((androidx.recyclerview.widget.r.a) aVarN).n(view) : null);
            }
            if (z) {
                g(c0Var);
            }
            c0Var.mOwnerRecyclerView = null;
            i().i(c0Var);
        }

        public void c() {
            this.f1861a.clear();
            z();
        }

        void d() {
            int size = this.f1863c.size();
            for (int i = 0; i < size; i++) {
                this.f1863c.get(i).clearOldPosition();
            }
            int size2 = this.f1861a.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f1861a.get(i2).clearOldPosition();
            }
            ArrayList<c0> arrayList = this.f1862b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    this.f1862b.get(i3).clearOldPosition();
                }
            }
        }

        void e() {
            this.f1861a.clear();
            ArrayList<c0> arrayList = this.f1862b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        public int f(int i) {
            if (i >= 0 && i < RecyclerView.this.m0.b()) {
                return !RecyclerView.this.m0.e() ? i : RecyclerView.this.i.m(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.m0.b() + RecyclerView.this.P());
        }

        void g(c0 c0Var) {
            w wVar = RecyclerView.this.s;
            if (wVar != null) {
                wVar.a(c0Var);
            }
            g gVar = RecyclerView.this.q;
            if (gVar != null) {
                gVar.onViewRecycled(c0Var);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.m0 != null) {
                recyclerView.k.q(c0Var);
            }
        }

        c0 h(int i) {
            int size;
            int iM;
            ArrayList<c0> arrayList = this.f1862b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    c0 c0Var = this.f1862b.get(i2);
                    if (!c0Var.wasReturnedFromScrap() && c0Var.getLayoutPosition() == i) {
                        c0Var.addFlags(32);
                        return c0Var;
                    }
                }
                if (RecyclerView.this.q.hasStableIds() && (iM = RecyclerView.this.i.m(i)) > 0 && iM < RecyclerView.this.q.getItemCount()) {
                    long itemId = RecyclerView.this.q.getItemId(iM);
                    for (int i3 = 0; i3 < size; i3++) {
                        c0 c0Var2 = this.f1862b.get(i3);
                        if (!c0Var2.wasReturnedFromScrap() && c0Var2.getItemId() == itemId) {
                            c0Var2.addFlags(32);
                            return c0Var2;
                        }
                    }
                }
            }
            return null;
        }

        u i() {
            if (this.g == null) {
                this.g = new u();
            }
            return this.g;
        }

        int j() {
            return this.f1861a.size();
        }

        public List<c0> k() {
            return this.f1864d;
        }

        c0 l(long j, int i, boolean z) {
            for (int size = this.f1861a.size() - 1; size >= 0; size--) {
                c0 c0Var = this.f1861a.get(size);
                if (c0Var.getItemId() == j && !c0Var.wasReturnedFromScrap()) {
                    if (i == c0Var.getItemViewType()) {
                        c0Var.addFlags(32);
                        if (c0Var.isRemoved() && !RecyclerView.this.m0.e()) {
                            c0Var.setFlags(2, 14);
                        }
                        return c0Var;
                    }
                    if (!z) {
                        this.f1861a.remove(size);
                        RecyclerView.this.removeDetachedView(c0Var.itemView, false);
                        y(c0Var.itemView);
                    }
                }
            }
            int size2 = this.f1863c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                c0 c0Var2 = this.f1863c.get(size2);
                if (c0Var2.getItemId() == j && !c0Var2.isAttachedToTransitionOverlay()) {
                    if (i == c0Var2.getItemViewType()) {
                        if (!z) {
                            this.f1863c.remove(size2);
                        }
                        return c0Var2;
                    }
                    if (!z) {
                        A(size2);
                        return null;
                    }
                }
            }
        }

        c0 m(int i, boolean z) {
            View viewE;
            int size = this.f1861a.size();
            for (int i2 = 0; i2 < size; i2++) {
                c0 c0Var = this.f1861a.get(i2);
                if (!c0Var.wasReturnedFromScrap() && c0Var.getLayoutPosition() == i && !c0Var.isInvalid() && (RecyclerView.this.m0.h || !c0Var.isRemoved())) {
                    c0Var.addFlags(32);
                    return c0Var;
                }
            }
            if (z || (viewE = RecyclerView.this.j.e(i)) == null) {
                int size2 = this.f1863c.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    c0 c0Var2 = this.f1863c.get(i3);
                    if (!c0Var2.isInvalid() && c0Var2.getLayoutPosition() == i && !c0Var2.isAttachedToTransitionOverlay()) {
                        if (!z) {
                            this.f1863c.remove(i3);
                        }
                        return c0Var2;
                    }
                }
                return null;
            }
            c0 c0VarF0 = RecyclerView.f0(viewE);
            RecyclerView.this.j.s(viewE);
            int iM = RecyclerView.this.j.m(viewE);
            if (iM != -1) {
                RecyclerView.this.j.d(iM);
                D(viewE);
                c0VarF0.addFlags(8224);
                return c0VarF0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + c0VarF0 + RecyclerView.this.P());
        }

        View n(int i) {
            return this.f1861a.get(i).itemView;
        }

        public View o(int i) {
            return p(i, false);
        }

        View p(int i, boolean z) {
            return I(i, z, Long.MAX_VALUE).itemView;
        }

        void s() {
            int size = this.f1863c.size();
            for (int i = 0; i < size; i++) {
                p pVar = (p) this.f1863c.get(i).itemView.getLayoutParams();
                if (pVar != null) {
                    pVar.f1853c = true;
                }
            }
        }

        void t() {
            int size = this.f1863c.size();
            for (int i = 0; i < size; i++) {
                c0 c0Var = this.f1863c.get(i);
                if (c0Var != null) {
                    c0Var.addFlags(6);
                    c0Var.addChangePayload(null);
                }
            }
            g gVar = RecyclerView.this.q;
            if (gVar == null || !gVar.hasStableIds()) {
                z();
            }
        }

        void u(int i, int i2) {
            int size = this.f1863c.size();
            for (int i3 = 0; i3 < size; i3++) {
                c0 c0Var = this.f1863c.get(i3);
                if (c0Var != null && c0Var.mPosition >= i) {
                    c0Var.offsetPosition(i2, true);
                }
            }
        }

        void v(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.f1863c.size();
            for (int i7 = 0; i7 < size; i7++) {
                c0 c0Var = this.f1863c.get(i7);
                if (c0Var != null && (i6 = c0Var.mPosition) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        c0Var.offsetPosition(i2 - i, false);
                    } else {
                        c0Var.offsetPosition(i3, false);
                    }
                }
            }
        }

        void w(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f1863c.size() - 1; size >= 0; size--) {
                c0 c0Var = this.f1863c.get(size);
                if (c0Var != null) {
                    int i4 = c0Var.mPosition;
                    if (i4 >= i3) {
                        c0Var.offsetPosition(-i2, z);
                    } else if (i4 >= i) {
                        c0Var.addFlags(8);
                        A(size);
                    }
                }
            }
        }

        void x(g gVar, g gVar2, boolean z) {
            c();
            i().h(gVar, gVar2, z);
        }

        void y(View view) {
            c0 c0VarF0 = RecyclerView.f0(view);
            c0VarF0.mScrapContainer = null;
            c0VarF0.mInChangeScrap = false;
            c0VarF0.clearReturnedFromScrapFlag();
            C(c0VarF0);
        }

        void z() {
            for (int size = this.f1863c.size() - 1; size >= 0; size--) {
                A(size);
            }
            this.f1863c.clear();
            if (RecyclerView.H0) {
                RecyclerView.this.l0.b();
            }
        }
    }

    public interface w {
        void a(c0 c0Var);
    }

    private class x extends i {
        x() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void a() {
            RecyclerView.this.o(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.m0.g = true;
            recyclerView.O0(true);
            if (RecyclerView.this.i.p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void c(int i, int i2, Object obj) {
            RecyclerView.this.o(null);
            if (RecyclerView.this.i.r(i, i2, obj)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i, int i2) {
            RecyclerView.this.o(null);
            if (RecyclerView.this.i.s(i, i2)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void e(int i, int i2, int i3) {
            RecyclerView.this.o(null);
            if (RecyclerView.this.i.t(i, i2, i3)) {
                g();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i, int i2) {
            RecyclerView.this.o(null);
            if (RecyclerView.this.i.u(i, i2)) {
                g();
            }
        }

        void g() {
            if (RecyclerView.G0) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.x && recyclerView.w) {
                    a.h.l.u.e0(recyclerView, recyclerView.m);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.F = true;
            recyclerView2.requestLayout();
        }
    }

    public static abstract class y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RecyclerView f1869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o f1870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1872e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View f1873f;
        private boolean h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1868a = -1;
        private final a g = new a(0, 0);

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f1874a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f1875b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f1876c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f1877d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private Interpolator f1878e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private boolean f1879f;
            private int g;

            public a(int i, int i2) {
                this(i, i2, Integer.MIN_VALUE, null);
            }

            private void e() {
                if (this.f1878e != null && this.f1876c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f1876c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            boolean a() {
                return this.f1877d >= 0;
            }

            public void b(int i) {
                this.f1877d = i;
            }

            void c(RecyclerView recyclerView) {
                int i = this.f1877d;
                if (i >= 0) {
                    this.f1877d = -1;
                    recyclerView.v0(i);
                    this.f1879f = false;
                } else {
                    if (!this.f1879f) {
                        this.g = 0;
                        return;
                    }
                    e();
                    recyclerView.j0.f(this.f1874a, this.f1875b, this.f1876c, this.f1878e);
                    int i2 = this.g + 1;
                    this.g = i2;
                    if (i2 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f1879f = false;
                }
            }

            public void d(int i, int i2, int i3, Interpolator interpolator) {
                this.f1874a = i;
                this.f1875b = i2;
                this.f1876c = i3;
                this.f1878e = interpolator;
                this.f1879f = true;
            }

            public a(int i, int i2, int i3, Interpolator interpolator) {
                this.f1877d = -1;
                this.f1879f = false;
                this.g = 0;
                this.f1874a = i;
                this.f1875b = i2;
                this.f1876c = i3;
                this.f1878e = interpolator;
            }
        }

        public interface b {
            PointF a(int i);
        }

        public PointF a(int i) {
            Object objE = e();
            if (objE instanceof b) {
                return ((b) objE).a(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View b(int i) {
            return this.f1869b.r.C(i);
        }

        public int c() {
            return this.f1869b.r.J();
        }

        public int d(View view) {
            return this.f1869b.d0(view);
        }

        public o e() {
            return this.f1870c;
        }

        public int f() {
            return this.f1868a;
        }

        public boolean g() {
            return this.f1871d;
        }

        public boolean h() {
            return this.f1872e;
        }

        protected void i(PointF pointF) {
            float f2 = pointF.x;
            float f3 = pointF.y;
            float fSqrt = (float) Math.sqrt((f2 * f2) + (f3 * f3));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        void j(int i, int i2) {
            PointF pointFA;
            RecyclerView recyclerView = this.f1869b;
            if (this.f1868a == -1 || recyclerView == null) {
                r();
            }
            if (this.f1871d && this.f1873f == null && this.f1870c != null && (pointFA = a(this.f1868a)) != null) {
                float f2 = pointFA.x;
                if (f2 != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.f1((int) Math.signum(f2), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f1871d = false;
            View view = this.f1873f;
            if (view != null) {
                if (d(view) == this.f1868a) {
                    o(this.f1873f, recyclerView.m0, this.g);
                    this.g.c(recyclerView);
                    r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f1873f = null;
                }
            }
            if (this.f1872e) {
                l(i, i2, recyclerView.m0, this.g);
                boolean zA = this.g.a();
                this.g.c(recyclerView);
                if (zA && this.f1872e) {
                    this.f1871d = true;
                    recyclerView.j0.e();
                }
            }
        }

        protected void k(View view) {
            if (d(view) == f()) {
                this.f1873f = view;
            }
        }

        protected abstract void l(int i, int i2, z zVar, a aVar);

        protected abstract void m();

        protected abstract void n();

        protected abstract void o(View view, z zVar, a aVar);

        public void p(int i) {
            this.f1868a = i;
        }

        void q(RecyclerView recyclerView, o oVar) {
            recyclerView.j0.g();
            if (this.h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f1869b = recyclerView;
            this.f1870c = oVar;
            int i = this.f1868a;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.m0.f1880a = i;
            this.f1872e = true;
            this.f1871d = true;
            this.f1873f = b(f());
            m();
            this.f1869b.j0.e();
            this.h = true;
        }

        protected final void r() {
            if (this.f1872e) {
                this.f1872e = false;
                n();
                this.f1869b.m0.f1880a = -1;
                this.f1873f = null;
                this.f1868a = -1;
                this.f1871d = false;
                this.f1870c.f1(this);
                this.f1870c = null;
                this.f1869b = null;
            }
        }
    }

    public static class z {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<Object> f1881b;
        int m;
        long n;
        int o;
        int p;
        int q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1880a = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1882c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1883d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1884e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1885f = 0;
        boolean g = false;
        boolean h = false;
        boolean i = false;
        boolean j = false;
        boolean k = false;
        boolean l = false;

        void a(int i) {
            if ((this.f1884e & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f1884e));
        }

        public int b() {
            return this.h ? this.f1882c - this.f1883d : this.f1885f;
        }

        public int c() {
            return this.f1880a;
        }

        public boolean d() {
            return this.f1880a != -1;
        }

        public boolean e() {
            return this.h;
        }

        void f(g gVar) {
            this.f1884e = 1;
            this.f1885f = gVar.getItemCount();
            this.h = false;
            this.i = false;
            this.j = false;
        }

        public boolean g() {
            return this.l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f1880a + ", mData=" + this.f1881b + ", mItemCount=" + this.f1885f + ", mIsMeasuring=" + this.j + ", mPreviousLayoutItemCount=" + this.f1882c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f1883d + ", mStructureChanged=" + this.g + ", mInPreLayout=" + this.h + ", mRunSimpleAnimations=" + this.k + ", mRunPredictiveAnimations=" + this.l + '}';
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        E0 = i2 == 18 || i2 == 19 || i2 == 20;
        F0 = i2 >= 23;
        G0 = i2 >= 16;
        H0 = i2 >= 21;
        I0 = i2 <= 15;
        J0 = i2 <= 15;
        Class<?> cls = Integer.TYPE;
        K0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        L0 = new c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.s.a.f632a);
    }

    private void A() {
        int i2 = this.E;
        this.E = 0;
        if (i2 == 0 || !s0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(l.FLAG_MOVED);
        a.h.l.d0.b.b(accessibilityEventObtain, i2);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void C() {
        this.m0.a(1);
        Q(this.m0);
        this.m0.j = false;
        p1();
        this.k.f();
        F0();
        N0();
        c1();
        z zVar = this.m0;
        zVar.i = zVar.k && this.q0;
        this.q0 = false;
        this.p0 = false;
        zVar.h = zVar.l;
        zVar.f1885f = this.q.getItemCount();
        U(this.v0);
        if (this.m0.k) {
            int iG = this.j.g();
            for (int i2 = 0; i2 < iG; i2++) {
                c0 c0VarF0 = f0(this.j.f(i2));
                if (!c0VarF0.shouldIgnore() && (!c0VarF0.isInvalid() || this.q.hasStableIds())) {
                    this.k.e(c0VarF0, this.R.recordPreLayoutInformation(this.m0, c0VarF0, l.buildAdapterChangeFlagsForAnimations(c0VarF0), c0VarF0.getUnmodifiedPayloads()));
                    if (this.m0.i && c0VarF0.isUpdated() && !c0VarF0.isRemoved() && !c0VarF0.shouldIgnore() && !c0VarF0.isInvalid()) {
                        this.k.c(c0(c0VarF0), c0VarF0);
                    }
                }
            }
        }
        if (this.m0.l) {
            d1();
            z zVar2 = this.m0;
            boolean z2 = zVar2.g;
            zVar2.g = false;
            this.r.X0(this.g, zVar2);
            this.m0.g = z2;
            for (int i3 = 0; i3 < this.j.g(); i3++) {
                c0 c0VarF1 = f0(this.j.f(i3));
                if (!c0VarF1.shouldIgnore() && !this.k.i(c0VarF1)) {
                    int iBuildAdapterChangeFlagsForAnimations = l.buildAdapterChangeFlagsForAnimations(c0VarF1);
                    boolean zHasAnyOfTheFlags = c0VarF1.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iBuildAdapterChangeFlagsForAnimations |= l.FLAG_APPEARED_IN_PRE_LAYOUT;
                    }
                    l.c cVarRecordPreLayoutInformation = this.R.recordPreLayoutInformation(this.m0, c0VarF1, iBuildAdapterChangeFlagsForAnimations, c0VarF1.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        Q0(c0VarF1, cVarRecordPreLayoutInformation);
                    } else {
                        this.k.a(c0VarF1, cVarRecordPreLayoutInformation);
                    }
                }
            }
            s();
        } else {
            s();
        }
        G0();
        r1(false);
        this.m0.f1884e = 2;
    }

    private void D() {
        p1();
        F0();
        this.m0.a(6);
        this.i.j();
        this.m0.f1885f = this.q.getItemCount();
        z zVar = this.m0;
        zVar.f1883d = 0;
        zVar.h = false;
        this.r.X0(this.g, zVar);
        z zVar2 = this.m0;
        zVar2.g = false;
        this.h = null;
        zVar2.k = zVar2.k && this.R != null;
        zVar2.f1884e = 4;
        G0();
        r1(false);
    }

    private void E() {
        this.m0.a(4);
        p1();
        F0();
        z zVar = this.m0;
        zVar.f1884e = 1;
        if (zVar.k) {
            for (int iG = this.j.g() - 1; iG >= 0; iG--) {
                c0 c0VarF0 = f0(this.j.f(iG));
                if (!c0VarF0.shouldIgnore()) {
                    long jC0 = c0(c0VarF0);
                    l.c cVarRecordPostLayoutInformation = this.R.recordPostLayoutInformation(this.m0, c0VarF0);
                    c0 c0VarG = this.k.g(jC0);
                    if (c0VarG == null || c0VarG.shouldIgnore()) {
                        this.k.d(c0VarF0, cVarRecordPostLayoutInformation);
                    } else {
                        boolean zH = this.k.h(c0VarG);
                        boolean zH2 = this.k.h(c0VarF0);
                        if (zH && c0VarG == c0VarF0) {
                            this.k.d(c0VarF0, cVarRecordPostLayoutInformation);
                        } else {
                            l.c cVarN = this.k.n(c0VarG);
                            this.k.d(c0VarF0, cVarRecordPostLayoutInformation);
                            l.c cVarM = this.k.m(c0VarF0);
                            if (cVarN == null) {
                                k0(jC0, c0VarF0, c0VarG);
                            } else {
                                m(c0VarG, c0VarF0, cVarN, cVarM, zH, zH2);
                            }
                        }
                    }
                }
            }
            this.k.o(this.C0);
        }
        this.r.l1(this.g);
        z zVar2 = this.m0;
        zVar2.f1882c = zVar2.f1885f;
        this.I = false;
        this.J = false;
        zVar2.k = false;
        zVar2.l = false;
        this.r.h = false;
        ArrayList<c0> arrayList = this.g.f1862b;
        if (arrayList != null) {
            arrayList.clear();
        }
        o oVar = this.r;
        if (oVar.n) {
            oVar.m = 0;
            oVar.n = false;
            this.g.K();
        }
        this.r.Y0(this.m0);
        G0();
        r1(false);
        this.k.f();
        int[] iArr = this.v0;
        if (x(iArr[0], iArr[1])) {
            I(0, 0);
        }
        R0();
        a1();
    }

    private void I0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.T) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.T = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.a0 = x2;
            this.V = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.b0 = y2;
            this.W = y2;
        }
    }

    private boolean K(MotionEvent motionEvent) {
        s sVar = this.v;
        if (sVar == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return T(motionEvent);
        }
        sVar.b(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.v = null;
        }
        return true;
    }

    private boolean M0() {
        return this.R != null && this.r.L1();
    }

    private void N0() {
        boolean z2;
        if (this.I) {
            this.i.y();
            if (this.J) {
                this.r.S0(this);
            }
        }
        if (M0()) {
            this.i.w();
        } else {
            this.i.j();
        }
        boolean z3 = false;
        boolean z4 = this.p0 || this.q0;
        this.m0.k = this.z && this.R != null && ((z2 = this.I) || z4 || this.r.h) && (!z2 || this.q.hasStableIds());
        z zVar = this.m0;
        if (zVar.k && z4 && !this.I && M0()) {
            z3 = true;
        }
        zVar.l = z3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void P0(float f2, float f3, float f4, float f5) {
        boolean z2;
        boolean z3 = true;
        if (f3 >= 0.0f) {
            if (f3 > 0.0f) {
                N();
                androidx.core.widget.d.d(this.P, f3 / getWidth(), f4 / getHeight());
            } else {
                z2 = false;
            }
            if (f5 < 0.0f) {
                O();
                androidx.core.widget.d.d(this.O, (-f5) / getHeight(), f2 / getWidth());
            } else if (f5 > 0.0f) {
                L();
                androidx.core.widget.d.d(this.Q, f5 / getHeight(), 1.0f - (f2 / getWidth()));
            } else {
                z3 = z2;
            }
            if (z3 && f3 == 0.0f && f5 == 0.0f) {
                return;
            }
            a.h.l.u.d0(this);
        }
        M();
        androidx.core.widget.d.d(this.N, (-f3) / getWidth(), 1.0f - (f4 / getHeight()));
        z2 = true;
        if (f5 < 0.0f) {
            O();
            androidx.core.widget.d.d(this.O, (-f5) / getHeight(), f2 / getWidth());
        } else if (f5 > 0.0f) {
            L();
            androidx.core.widget.d.d(this.Q, f5 / getHeight(), 1.0f - (f2 / getWidth()));
        } else {
            z3 = z2;
        }
        if (z3) {
        }
        a.h.l.u.d0(this);
    }

    private void R0() {
        View viewFindViewById;
        if (!this.i0 || this.q == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!J0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.j.n(focusedChild)) {
                    return;
                }
            } else if (this.j.g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewW = null;
        c0 c0VarY = (this.m0.n == -1 || !this.q.hasStableIds()) ? null : Y(this.m0.n);
        if (c0VarY != null && !this.j.n(c0VarY.itemView) && c0VarY.itemView.hasFocusable()) {
            viewW = c0VarY.itemView;
        } else if (this.j.g() > 0) {
            viewW = W();
        }
        if (viewW != null) {
            int i2 = this.m0.o;
            if (i2 != -1 && (viewFindViewById = viewW.findViewById(i2)) != null && viewFindViewById.isFocusable()) {
                viewW = viewFindViewById;
            }
            viewW.requestFocus();
        }
    }

    private void S0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.N;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.N.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.O;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.O.isFinished();
        }
        EdgeEffect edgeEffect3 = this.P;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        EdgeEffect edgeEffect4 = this.Q;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        if (zIsFinished) {
            a.h.l.u.d0(this);
        }
    }

    private boolean T(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.u.size();
        for (int i2 = 0; i2 < size; i2++) {
            s sVar = this.u.get(i2);
            if (sVar.a(this, motionEvent) && action != 3) {
                this.v = sVar;
                return true;
            }
        }
        return false;
    }

    private void U(int[] iArr) {
        int iG = this.j.g();
        if (iG == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Integer.MAX_VALUE;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < iG; i4++) {
            c0 c0VarF0 = f0(this.j.f(i4));
            if (!c0VarF0.shouldIgnore()) {
                int layoutPosition = c0VarF0.getLayoutPosition();
                if (layoutPosition < i2) {
                    i2 = layoutPosition;
                }
                if (layoutPosition > i3) {
                    i3 = layoutPosition;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    static RecyclerView V(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView recyclerViewV = V(viewGroup.getChildAt(i2));
            if (recyclerViewV != null) {
                return recyclerViewV;
            }
        }
        return null;
    }

    private View W() {
        c0 c0VarX;
        z zVar = this.m0;
        int i2 = zVar.m;
        if (i2 == -1) {
            i2 = 0;
        }
        int iB = zVar.b();
        for (int i3 = i2; i3 < iB; i3++) {
            c0 c0VarX2 = X(i3);
            if (c0VarX2 == null) {
                break;
            }
            if (c0VarX2.itemView.hasFocusable()) {
                return c0VarX2.itemView;
            }
        }
        int iMin = Math.min(iB, i2);
        do {
            iMin--;
            if (iMin < 0 || (c0VarX = X(iMin)) == null) {
                return null;
            }
        } while (!c0VarX.itemView.hasFocusable());
        return c0VarX.itemView;
    }

    private void Z0(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.n.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof p) {
            p pVar = (p) layoutParams;
            if (!pVar.f1853c) {
                Rect rect = pVar.f1852b;
                Rect rect2 = this.n;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.n);
            offsetRectIntoDescendantCoords(view, this.n);
        }
        this.r.s1(this, view, this.n, !this.z, view2 == null);
    }

    private void a1() {
        z zVar = this.m0;
        zVar.n = -1L;
        zVar.m = -1;
        zVar.o = -1;
    }

    private void b1() {
        VelocityTracker velocityTracker = this.U;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        s1(0);
        S0();
    }

    private void c1() {
        int adapterPosition;
        View focusedChild = (this.i0 && hasFocus() && this.q != null) ? getFocusedChild() : null;
        c0 c0VarS = focusedChild != null ? S(focusedChild) : null;
        if (c0VarS == null) {
            a1();
            return;
        }
        this.m0.n = this.q.hasStableIds() ? c0VarS.getItemId() : -1L;
        z zVar = this.m0;
        if (this.I) {
            adapterPosition = -1;
        } else {
            adapterPosition = c0VarS.isRemoved() ? c0VarS.mOldPosition : c0VarS.getAdapterPosition();
        }
        zVar.m = adapterPosition;
        this.m0.o = h0(c0VarS.itemView);
    }

    static c0 f0(View view) {
        if (view == null) {
            return null;
        }
        return ((p) view.getLayoutParams()).f1851a;
    }

    private void g(c0 c0Var) {
        View view = c0Var.itemView;
        boolean z2 = view.getParent() == this;
        this.g.J(e0(view));
        if (c0Var.isTmpDetached()) {
            this.j.c(view, -1, view.getLayoutParams(), true);
        } else if (z2) {
            this.j.k(view);
        } else {
            this.j.b(view, true);
        }
    }

    static void g0(View view, Rect rect) {
        p pVar = (p) view.getLayoutParams();
        Rect rect2 = pVar.f1852b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin);
    }

    private a.h.l.l getScrollingChildHelper() {
        if (this.w0 == null) {
            this.w0 = new a.h.l.l(this);
        }
        return this.w0;
    }

    private int h0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    private void h1(g gVar, boolean z2, boolean z3) {
        g gVar2 = this.q;
        if (gVar2 != null) {
            gVar2.unregisterAdapterDataObserver(this.f1829f);
            this.q.onDetachedFromRecyclerView(this);
        }
        if (!z2 || z3) {
            T0();
        }
        this.i.y();
        g gVar3 = this.q;
        this.q = gVar;
        if (gVar != null) {
            gVar.registerAdapterDataObserver(this.f1829f);
            gVar.onAttachedToRecyclerView(this);
        }
        o oVar = this.r;
        if (oVar != null) {
            oVar.E0(gVar3, this.q);
        }
        this.g.x(gVar3, this.q, z2);
        this.m0.g = true;
    }

    private String i0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void k0(long j2, c0 c0Var, c0 c0Var2) {
        int iG = this.j.g();
        for (int i2 = 0; i2 < iG; i2++) {
            c0 c0VarF0 = f0(this.j.f(i2));
            if (c0VarF0 != c0Var && c0(c0VarF0) == j2) {
                g gVar = this.q;
                if (gVar == null || !gVar.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + c0VarF0 + " \n View Holder 2:" + c0Var + P());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + c0VarF0 + " \n View Holder 2:" + c0Var + P());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + c0Var2 + " cannot be found but it is necessary for " + c0Var + P());
    }

    private void m(c0 c0Var, c0 c0Var2, l.c cVar, l.c cVar2, boolean z2, boolean z3) {
        c0Var.setIsRecyclable(false);
        if (z2) {
            g(c0Var);
        }
        if (c0Var != c0Var2) {
            if (z3) {
                g(c0Var2);
            }
            c0Var.mShadowedHolder = c0Var2;
            g(c0Var);
            this.g.J(c0Var);
            c0Var2.setIsRecyclable(false);
            c0Var2.mShadowingHolder = c0Var;
        }
        if (this.R.animateChange(c0Var, c0Var2, cVar, cVar2)) {
            L0();
        }
    }

    private boolean m0() {
        int iG = this.j.g();
        for (int i2 = 0; i2 < iG; i2++) {
            c0 c0VarF0 = f0(this.j.f(i2));
            if (c0VarF0 != null && !c0VarF0.shouldIgnore() && c0VarF0.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void o0() {
        if (a.h.l.u.A(this) == 0) {
            a.h.l.u.x0(this, 8);
        }
    }

    private void p0() {
        this.j = new androidx.recyclerview.widget.f(new e());
    }

    private void q() {
        b1();
        setScrollState(0);
    }

    static void r(c0 c0Var) {
        WeakReference<RecyclerView> weakReference = c0Var.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == c0Var.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            c0Var.mNestedRecyclerView = null;
        }
    }

    private boolean u0(View view, View view2, int i2) {
        int i3;
        if (view2 == null || view2 == this || R(view2) == null) {
            return false;
        }
        if (view == null || R(view) == null) {
            return true;
        }
        this.n.set(0, 0, view.getWidth(), view.getHeight());
        this.o.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.n);
        offsetDescendantRectToMyCoords(view2, this.o);
        byte b2 = -1;
        int i4 = this.r.Z() == 1 ? -1 : 1;
        Rect rect = this.n;
        int i5 = rect.left;
        Rect rect2 = this.o;
        int i6 = rect2.left;
        if ((i5 < i6 || rect.right <= i6) && rect.right < rect2.right) {
            i3 = 1;
        } else {
            int i7 = rect.right;
            int i8 = rect2.right;
            i3 = ((i7 > i8 || i5 >= i8) && i5 > i6) ? -1 : 0;
        }
        int i9 = rect.top;
        int i10 = rect2.top;
        if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
            b2 = 1;
        } else {
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            if ((i11 <= i12 && i9 < i12) || i9 <= i10) {
                b2 = 0;
            }
        }
        if (i2 == 1) {
            return b2 < 0 || (b2 == 0 && i3 * i4 <= 0);
        }
        if (i2 == 2) {
            return b2 > 0 || (b2 == 0 && i3 * i4 >= 0);
        }
        if (i2 == 17) {
            return i3 < 0;
        }
        if (i2 == 33) {
            return b2 < 0;
        }
        if (i2 == 66) {
            return i3 > 0;
        }
        if (i2 == 130) {
            return b2 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i2 + P());
    }

    private void u1() {
        this.j0.g();
        o oVar = this.r;
        if (oVar != null) {
            oVar.K1();
        }
    }

    private void v(Context context, String str, AttributeSet attributeSet, int i2, int i3) {
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strI0 = i0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strI0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(o.class);
                Object[] objArr = null;
                try {
                    constructor = clsAsSubclass.getConstructor(K0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i2), Integer.valueOf(i3)};
                } catch (NoSuchMethodException e2) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                    } catch (NoSuchMethodException e3) {
                        e3.initCause(e2);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strI0, e3);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((o) constructor.newInstance(objArr));
            } catch (ClassCastException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strI0, e4);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strI0, e5);
            } catch (IllegalAccessException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strI0, e6);
            } catch (InstantiationException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strI0, e7);
            } catch (InvocationTargetException e8) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strI0, e8);
            }
        }
    }

    private boolean x(int i2, int i3) {
        U(this.v0);
        int[] iArr = this.v0;
        return (iArr[0] == i2 && iArr[1] == i3) ? false : true;
    }

    void A0(int i2, int i3) {
        int iJ = this.j.j();
        for (int i4 = 0; i4 < iJ; i4++) {
            c0 c0VarF0 = f0(this.j.i(i4));
            if (c0VarF0 != null && !c0VarF0.shouldIgnore() && c0VarF0.mPosition >= i2) {
                c0VarF0.offsetPosition(i3, false);
                this.m0.g = true;
            }
        }
        this.g.u(i2, i3);
        requestLayout();
    }

    void B() {
        if (this.q == null) {
            Log.e("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.r == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        z zVar = this.m0;
        zVar.j = false;
        if (zVar.f1884e == 1) {
            C();
            this.r.z1(this);
            D();
        } else if (!this.i.q() && this.r.o0() == getWidth() && this.r.W() == getHeight()) {
            this.r.z1(this);
        } else {
            this.r.z1(this);
            D();
        }
        E();
    }

    void B0(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int iJ = this.j.j();
        if (i2 < i3) {
            i6 = -1;
            i5 = i2;
            i4 = i3;
        } else {
            i4 = i2;
            i5 = i3;
            i6 = 1;
        }
        for (int i8 = 0; i8 < iJ; i8++) {
            c0 c0VarF0 = f0(this.j.i(i8));
            if (c0VarF0 != null && (i7 = c0VarF0.mPosition) >= i5 && i7 <= i4) {
                if (i7 == i2) {
                    c0VarF0.offsetPosition(i3 - i2, false);
                } else {
                    c0VarF0.offsetPosition(i6, false);
                }
                this.m0.g = true;
            }
        }
        this.g.v(i2, i3);
        requestLayout();
    }

    void C0(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int iJ = this.j.j();
        for (int i5 = 0; i5 < iJ; i5++) {
            c0 c0VarF0 = f0(this.j.i(i5));
            if (c0VarF0 != null && !c0VarF0.shouldIgnore()) {
                int i6 = c0VarF0.mPosition;
                if (i6 >= i4) {
                    c0VarF0.offsetPosition(-i3, z2);
                    this.m0.g = true;
                } else if (i6 >= i2) {
                    c0VarF0.flagRemovedAndOffsetPosition(i2 - 1, -i3, z2);
                    this.m0.g = true;
                }
            }
        }
        this.g.w(i2, i3, z2);
        requestLayout();
    }

    public void D0(View view) {
    }

    public void E0(View view) {
    }

    public boolean F(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().d(i2, i3, iArr, iArr2, i4);
    }

    void F0() {
        this.K++;
    }

    public final void G(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().e(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    void G0() {
        H0(true);
    }

    void H(int i2) {
        o oVar = this.r;
        if (oVar != null) {
            oVar.e1(i2);
        }
        J0(i2);
        t tVar = this.n0;
        if (tVar != null) {
            tVar.onScrollStateChanged(this, i2);
        }
        List<t> list = this.o0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.o0.get(size).onScrollStateChanged(this, i2);
            }
        }
    }

    void H0(boolean z2) {
        int i2 = this.K - 1;
        this.K = i2;
        if (i2 < 1) {
            this.K = 0;
            if (z2) {
                A();
                J();
            }
        }
    }

    void I(int i2, int i3) {
        this.L++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        K0(i2, i3);
        t tVar = this.n0;
        if (tVar != null) {
            tVar.onScrolled(this, i2, i3);
        }
        List<t> list = this.o0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.o0.get(size).onScrolled(this, i2, i3);
            }
        }
        this.L--;
    }

    void J() {
        int i2;
        for (int size = this.A0.size() - 1; size >= 0; size--) {
            c0 c0Var = this.A0.get(size);
            if (c0Var.itemView.getParent() == this && !c0Var.shouldIgnore() && (i2 = c0Var.mPendingAccessibilityState) != -1) {
                a.h.l.u.w0(c0Var.itemView, i2);
                c0Var.mPendingAccessibilityState = -1;
            }
        }
        this.A0.clear();
    }

    public void J0(int i2) {
    }

    public void K0(int i2, int i3) {
    }

    void L() {
        if (this.Q != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 3);
        this.Q = edgeEffectA;
        if (this.l) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void L0() {
        if (this.s0 || !this.w) {
            return;
        }
        a.h.l.u.e0(this, this.B0);
        this.s0 = true;
    }

    void M() {
        if (this.N != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 0);
        this.N = edgeEffectA;
        if (this.l) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void N() {
        if (this.P != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 2);
        this.P = edgeEffectA;
        if (this.l) {
            edgeEffectA.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectA.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    void O() {
        if (this.O != null) {
            return;
        }
        EdgeEffect edgeEffectA = this.M.a(this, 1);
        this.O = edgeEffectA;
        if (this.l) {
            edgeEffectA.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectA.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    void O0(boolean z2) {
        this.J = z2 | this.J;
        this.I = true;
        x0();
    }

    String P() {
        return " " + super.toString() + ", adapter:" + this.q + ", layout:" + this.r + ", context:" + getContext();
    }

    final void Q(z zVar) {
        if (getScrollState() != 2) {
            zVar.p = 0;
            zVar.q = 0;
        } else {
            OverScroller overScroller = this.j0.h;
            zVar.p = overScroller.getFinalX() - overScroller.getCurrX();
            zVar.q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    void Q0(c0 c0Var, l.c cVar) {
        c0Var.setFlags(0, 8192);
        if (this.m0.i && c0Var.isUpdated() && !c0Var.isRemoved() && !c0Var.shouldIgnore()) {
            this.k.c(c0(c0Var), c0Var);
        }
        this.k.e(c0Var, cVar);
    }

    public View R(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public c0 S(View view) {
        View viewR = R(view);
        if (viewR == null) {
            return null;
        }
        return e0(viewR);
    }

    void T0() {
        l lVar = this.R;
        if (lVar != null) {
            lVar.endAnimations();
        }
        o oVar = this.r;
        if (oVar != null) {
            oVar.k1(this.g);
            this.r.l1(this.g);
        }
        this.g.c();
    }

    boolean U0(View view) {
        p1();
        boolean zR = this.j.r(view);
        if (zR) {
            c0 c0VarF0 = f0(view);
            this.g.J(c0VarF0);
            this.g.C(c0VarF0);
        }
        r1(!zR);
        return zR;
    }

    public void V0(n nVar) {
        o oVar = this.r;
        if (oVar != null) {
            oVar.g("Cannot remove item decoration during a scroll  or layout");
        }
        this.t.remove(nVar);
        if (this.t.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        w0();
        requestLayout();
    }

    public void W0(s sVar) {
        this.u.remove(sVar);
        if (this.v == sVar) {
            this.v = null;
        }
    }

    public c0 X(int i2) {
        c0 c0Var = null;
        if (this.I) {
            return null;
        }
        int iJ = this.j.j();
        for (int i3 = 0; i3 < iJ; i3++) {
            c0 c0VarF0 = f0(this.j.i(i3));
            if (c0VarF0 != null && !c0VarF0.isRemoved() && b0(c0VarF0) == i2) {
                if (!this.j.n(c0VarF0.itemView)) {
                    return c0VarF0;
                }
                c0Var = c0VarF0;
            }
        }
        return c0Var;
    }

    public void X0(t tVar) {
        List<t> list = this.o0;
        if (list != null) {
            list.remove(tVar);
        }
    }

    public c0 Y(long j2) {
        g gVar = this.q;
        c0 c0Var = null;
        if (gVar != null && gVar.hasStableIds()) {
            int iJ = this.j.j();
            for (int i2 = 0; i2 < iJ; i2++) {
                c0 c0VarF0 = f0(this.j.i(i2));
                if (c0VarF0 != null && !c0VarF0.isRemoved() && c0VarF0.getItemId() == j2) {
                    if (!this.j.n(c0VarF0.itemView)) {
                        return c0VarF0;
                    }
                    c0Var = c0VarF0;
                }
            }
        }
        return c0Var;
    }

    void Y0() {
        c0 c0Var;
        int iG = this.j.g();
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = this.j.f(i2);
            c0 c0VarE0 = e0(viewF);
            if (c0VarE0 != null && (c0Var = c0VarE0.mShadowingHolder) != null) {
                View view = c0Var.itemView;
                int left = viewF.getLeft();
                int top = viewF.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    c0 Z(int i2, boolean z2) {
        int iJ = this.j.j();
        c0 c0Var = null;
        for (int i3 = 0; i3 < iJ; i3++) {
            c0 c0VarF0 = f0(this.j.i(i3));
            if (c0VarF0 != null && !c0VarF0.isRemoved()) {
                if (z2) {
                    if (c0VarF0.mPosition != i2) {
                        continue;
                    } else {
                        if (this.j.n(c0VarF0.itemView)) {
                            return c0VarF0;
                        }
                        c0Var = c0VarF0;
                    }
                } else if (c0VarF0.getLayoutPosition() != i2) {
                    continue;
                } else {
                    if (this.j.n(c0VarF0.itemView)) {
                        return c0VarF0;
                    }
                    c0Var = c0VarF0;
                }
            }
        }
        return c0Var;
    }

    void a(int i2, int i3) {
        if (i2 < 0) {
            M();
            if (this.N.isFinished()) {
                this.N.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            N();
            if (this.P.isFinished()) {
                this.P.onAbsorb(i2);
            }
        }
        if (i3 < 0) {
            O();
            if (this.O.isFinished()) {
                this.O.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            L();
            if (this.Q.isFinished()) {
                this.Q.onAbsorb(i3);
            }
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        a.h.l.u.d0(this);
    }

    public boolean a0(int i2, int i3) {
        o oVar = this.r;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.C) {
            return false;
        }
        boolean zK = oVar.k();
        boolean zL = this.r.l();
        if (!zK || Math.abs(i2) < this.e0) {
            i2 = 0;
        }
        if (!zL || Math.abs(i3) < this.e0) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        float f2 = i2;
        float f3 = i3;
        if (!dispatchNestedPreFling(f2, f3)) {
            boolean z2 = zK || zL;
            dispatchNestedFling(f2, f3, z2);
            r rVar = this.d0;
            if (rVar != null && rVar.a(i2, i3)) {
                return true;
            }
            if (z2) {
                int i4 = zK ? 1 : 0;
                if (zL) {
                    i4 |= 2;
                }
                q1(i4, 1);
                int i5 = this.f0;
                int iMax = Math.max(-i5, Math.min(i2, i5));
                int i6 = this.f0;
                this.j0.c(iMax, Math.max(-i6, Math.min(i3, i6)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        o oVar = this.r;
        if (oVar == null || !oVar.F0(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    int b0(c0 c0Var) {
        if (c0Var.hasAnyOfTheFlags(524) || !c0Var.isBound()) {
            return -1;
        }
        return this.i.e(c0Var.mPosition);
    }

    long c0(c0 c0Var) {
        return this.q.hasStableIds() ? c0Var.getItemId() : c0Var.mPosition;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof p) && this.r.m((p) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        o oVar = this.r;
        if (oVar != null && oVar.k()) {
            return this.r.q(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        o oVar = this.r;
        if (oVar != null && oVar.k()) {
            return this.r.r(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        o oVar = this.r;
        if (oVar != null && oVar.k()) {
            return this.r.s(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        o oVar = this.r;
        if (oVar != null && oVar.l()) {
            return this.r.t(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        o oVar = this.r;
        if (oVar != null && oVar.l()) {
            return this.r.u(this.m0);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        o oVar = this.r;
        if (oVar != null && oVar.l()) {
            return this.r.v(this.m0);
        }
        return 0;
    }

    public int d0(View view) {
        c0 c0VarF0 = f0(view);
        if (c0VarF0 != null) {
            return c0VarF0.getLayoutPosition();
        }
        return -1;
    }

    void d1() {
        int iJ = this.j.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            c0 c0VarF0 = f0(this.j.i(i2));
            if (!c0VarF0.shouldIgnore()) {
                c0VarF0.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().f(i2, i3, i4, i5, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z2;
        super.draw(canvas);
        int size = this.t.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.t.get(i2).i(canvas, this, this.m0);
        }
        EdgeEffect edgeEffect = this.N;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.l ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.N;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.O;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.l) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.O;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.P;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.l ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.P;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.Q;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.l) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.Q;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(iSave4);
        }
        if ((z2 || this.R == null || this.t.size() <= 0 || !this.R.isRunning()) ? z2 : true) {
            a.h.l.u.d0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public c0 e0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return f0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    boolean e1(int i2, int i3, MotionEvent motionEvent) {
        int i4;
        int i5;
        int i6;
        int i7;
        u();
        if (this.q != null) {
            int[] iArr = this.z0;
            iArr[0] = 0;
            iArr[1] = 0;
            f1(i2, i3, iArr);
            int[] iArr2 = this.z0;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i4 = i9;
            i5 = i8;
            i6 = i2 - i8;
            i7 = i3 - i9;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.t.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.z0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        G(i5, i4, i6, i7, this.x0, 0, iArr3);
        int[] iArr4 = this.z0;
        int i10 = i6 - iArr4[0];
        int i11 = i7 - iArr4[1];
        boolean z2 = (iArr4[0] == 0 && iArr4[1] == 0) ? false : true;
        int i12 = this.a0;
        int[] iArr5 = this.x0;
        this.a0 = i12 - iArr5[0];
        this.b0 -= iArr5[1];
        int[] iArr6 = this.y0;
        iArr6[0] = iArr6[0] + iArr5[0];
        iArr6[1] = iArr6[1] + iArr5[1];
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !a.h.l.j.a(motionEvent, 8194)) {
                P0(motionEvent.getX(), i10, motionEvent.getY(), i11);
            }
            t(i2, i3);
        }
        if (i5 != 0 || i4 != 0) {
            I(i5, i4);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z2 && i5 == 0 && i4 == 0) ? false : true;
    }

    void f1(int i2, int i3, int[] iArr) {
        p1();
        F0();
        androidx.core.os.i.a("RV Scroll");
        Q(this.m0);
        int iW1 = i2 != 0 ? this.r.w1(i2, this.g, this.m0) : 0;
        int iY1 = i3 != 0 ? this.r.y1(i3, this.g, this.m0) : 0;
        androidx.core.os.i.b();
        Y0();
        G0();
        r1(false);
        if (iArr != null) {
            iArr[0] = iW1;
            iArr[1] = iY1;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i2) {
        View viewJ0;
        boolean z2;
        View viewQ0 = this.r.Q0(view, i2);
        if (viewQ0 != null) {
            return viewQ0;
        }
        boolean z3 = (this.q == null || this.r == null || t0() || this.C) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z3 && (i2 == 2 || i2 == 1)) {
            if (this.r.l()) {
                int i3 = i2 == 2 ? 130 : 33;
                z2 = focusFinder.findNextFocus(this, view, i3) == null;
                if (I0) {
                    i2 = i3;
                }
            } else {
                z2 = false;
            }
            if (!z2 && this.r.k()) {
                int i4 = (this.r.Z() == 1) ^ (i2 == 2) ? 66 : 17;
                boolean z4 = focusFinder.findNextFocus(this, view, i4) == null;
                if (I0) {
                    i2 = i4;
                }
                z2 = z4;
            }
            if (z2) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                this.r.J0(view, i2, this.g, this.m0);
                r1(false);
            }
            viewJ0 = focusFinder.findNextFocus(this, view, i2);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i2);
            if (viewFindNextFocus == null && z3) {
                u();
                if (R(view) == null) {
                    return null;
                }
                p1();
                viewJ0 = this.r.J0(view, i2, this.g, this.m0);
                r1(false);
            } else {
                viewJ0 = viewFindNextFocus;
            }
        }
        if (viewJ0 == null || viewJ0.hasFocusable()) {
            return u0(view, viewJ0, i2) ? viewJ0 : super.focusSearch(view, i2);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i2);
        }
        Z0(viewJ0, null);
        return view;
    }

    public void g1(int i2) {
        if (this.C) {
            return;
        }
        t1();
        o oVar = this.r;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.x1(i2);
            awakenScrollBars();
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        o oVar = this.r;
        if (oVar != null) {
            return oVar.D();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        o oVar = this.r;
        if (oVar != null) {
            return oVar.E(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public g getAdapter() {
        return this.q;
    }

    @Override // android.view.View
    public int getBaseline() {
        o oVar = this.r;
        return oVar != null ? oVar.G() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        j jVar = this.u0;
        return jVar == null ? super.getChildDrawingOrder(i2, i3) : jVar.a(i2, i3);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.l;
    }

    public androidx.recyclerview.widget.r getCompatAccessibilityDelegate() {
        return this.t0;
    }

    public k getEdgeEffectFactory() {
        return this.M;
    }

    public l getItemAnimator() {
        return this.R;
    }

    public int getItemDecorationCount() {
        return this.t.size();
    }

    public o getLayoutManager() {
        return this.r;
    }

    public int getMaxFlingVelocity() {
        return this.f0;
    }

    public int getMinFlingVelocity() {
        return this.e0;
    }

    long getNanoTime() {
        if (H0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public r getOnFlingListener() {
        return this.d0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.i0;
    }

    public u getRecycledViewPool() {
        return this.g.i();
    }

    public int getScrollState() {
        return this.S;
    }

    public void h(n nVar) {
        i(nVar, -1);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().j();
    }

    public void i(n nVar, int i2) {
        o oVar = this.r;
        if (oVar != null) {
            oVar.g("Cannot add item decoration during a scroll  or layout");
        }
        if (this.t.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.t.add(nVar);
        } else {
            this.t.add(i2, nVar);
        }
        w0();
        requestLayout();
    }

    boolean i1(c0 c0Var, int i2) {
        if (!t0()) {
            a.h.l.u.w0(c0Var.itemView, i2);
            return true;
        }
        c0Var.mPendingAccessibilityState = i2;
        this.A0.add(c0Var);
        return false;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.w;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.C;
    }

    @Override // android.view.View, a.h.l.k
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().l();
    }

    public void j(s sVar) {
        this.u.add(sVar);
    }

    Rect j0(View view) {
        p pVar = (p) view.getLayoutParams();
        if (!pVar.f1853c) {
            return pVar.f1852b;
        }
        if (this.m0.e() && (pVar.b() || pVar.d())) {
            return pVar.f1852b;
        }
        Rect rect = pVar.f1852b;
        rect.set(0, 0, 0, 0);
        int size = this.t.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.n.set(0, 0, 0, 0);
            this.t.get(i2).e(this.n, view, this, this.m0);
            int i3 = rect.left;
            Rect rect2 = this.n;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        pVar.f1853c = false;
        return rect;
    }

    boolean j1(AccessibilityEvent accessibilityEvent) {
        if (!t0()) {
            return false;
        }
        int iA = accessibilityEvent != null ? a.h.l.d0.b.a(accessibilityEvent) : 0;
        this.E |= iA != 0 ? iA : 0;
        return true;
    }

    public void k(t tVar) {
        if (this.o0 == null) {
            this.o0 = new ArrayList();
        }
        this.o0.add(tVar);
    }

    public void k1(int i2, int i3) {
        l1(i2, i3, null);
    }

    void l(c0 c0Var, l.c cVar, l.c cVar2) {
        c0Var.setIsRecyclable(false);
        if (this.R.animateAppearance(c0Var, cVar, cVar2)) {
            L0();
        }
    }

    public boolean l0() {
        return !this.z || this.I || this.i.p();
    }

    public void l1(int i2, int i3, Interpolator interpolator) {
        m1(i2, i3, interpolator, Integer.MIN_VALUE);
    }

    public void m1(int i2, int i3, Interpolator interpolator, int i4) {
        n1(i2, i3, interpolator, i4, false);
    }

    void n(c0 c0Var, l.c cVar, l.c cVar2) {
        g(c0Var);
        c0Var.setIsRecyclable(false);
        if (this.R.animateDisappearance(c0Var, cVar, cVar2)) {
            L0();
        }
    }

    void n0() {
        this.i = new androidx.recyclerview.widget.a(new f());
    }

    void n1(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        o oVar = this.r;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.C) {
            return;
        }
        if (!oVar.k()) {
            i2 = 0;
        }
        if (!this.r.l()) {
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return;
        }
        if (!(i4 == Integer.MIN_VALUE || i4 > 0)) {
            scrollBy(i2, i3);
            return;
        }
        if (z2) {
            int i5 = i2 != 0 ? 1 : 0;
            if (i3 != 0) {
                i5 |= 2;
            }
            q1(i5, 1);
        }
        this.j0.f(i2, i3, i4, interpolator);
    }

    void o(String str) {
        if (t0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + P());
        }
        if (this.L > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(BuildConfig.FLAVOR + P()));
        }
    }

    public void o1(int i2) {
        if (this.C) {
            return;
        }
        o oVar = this.r;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            oVar.I1(this, this.m0, i2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = 0;
        this.w = true;
        this.z = this.z && !isLayoutRequested();
        o oVar = this.r;
        if (oVar != null) {
            oVar.z(this);
        }
        this.s0 = false;
        if (H0) {
            ThreadLocal<androidx.recyclerview.widget.j> threadLocal = androidx.recyclerview.widget.j.j;
            androidx.recyclerview.widget.j jVar = threadLocal.get();
            this.k0 = jVar;
            if (jVar == null) {
                this.k0 = new androidx.recyclerview.widget.j();
                Display displayV = a.h.l.u.v(this);
                float f2 = 60.0f;
                if (!isInEditMode() && displayV != null) {
                    float refreshRate = displayV.getRefreshRate();
                    if (refreshRate >= 30.0f) {
                        f2 = refreshRate;
                    }
                }
                androidx.recyclerview.widget.j jVar2 = this.k0;
                jVar2.h = (long) (1.0E9f / f2);
                threadLocal.set(jVar2);
            }
            this.k0.a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        androidx.recyclerview.widget.j jVar;
        super.onDetachedFromWindow();
        l lVar = this.R;
        if (lVar != null) {
            lVar.endAnimations();
        }
        t1();
        this.w = false;
        o oVar = this.r;
        if (oVar != null) {
            oVar.A(this, this.g);
        }
        this.A0.clear();
        removeCallbacks(this.B0);
        this.k.j();
        if (!H0 || (jVar = this.k0) == null) {
            return;
        }
        jVar.j(this);
        this.k0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.t.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.t.get(i2).g(canvas, this, this.m0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.r != null && !this.C && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.r.l() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.r.k() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.r.l()) {
                    f2 = -axisValue2;
                } else if (this.r.k()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
            } else {
                f2 = 0.0f;
            }
            if (f2 != 0.0f || axisValue != 0.0f) {
                e1((int) (axisValue * this.g0), (int) (f2 * this.h0), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        if (this.C) {
            return false;
        }
        this.v = null;
        if (T(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.r;
        if (oVar == null) {
            return false;
        }
        boolean zK = oVar.k();
        boolean zL = this.r.l();
        if (this.U == null) {
            this.U = VelocityTracker.obtain();
        }
        this.U.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.D) {
                this.D = false;
            }
            this.T = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.a0 = x2;
            this.V = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.b0 = y2;
            this.W = y2;
            if (this.S == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                s1(1);
            }
            int[] iArr = this.y0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i2 = zK;
            if (zL) {
                i2 = (zK ? 1 : 0) | 2;
            }
            q1(i2, 0);
        } else if (actionMasked == 1) {
            this.U.clear();
            s1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.T);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.T + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.S != 1) {
                int i3 = x3 - this.V;
                int i4 = y3 - this.W;
                if (!zK || Math.abs(i3) <= this.c0) {
                    z2 = false;
                } else {
                    this.a0 = x3;
                    z2 = true;
                }
                if (zL && Math.abs(i4) > this.c0) {
                    this.b0 = y3;
                    z2 = true;
                }
                if (z2) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.T = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.a0 = x4;
            this.V = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.b0 = y4;
            this.W = y4;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        return this.S == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        androidx.core.os.i.a("RV OnLayout");
        B();
        androidx.core.os.i.b();
        this.z = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        o oVar = this.r;
        if (oVar == null) {
            w(i2, i3);
            return;
        }
        boolean z2 = false;
        if (oVar.s0()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.r.Z0(this.g, this.m0, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            if (z2 || this.q == null) {
                return;
            }
            if (this.m0.f1884e == 1) {
                C();
            }
            this.r.A1(i2, i3);
            this.m0.j = true;
            D();
            this.r.D1(i2, i3);
            if (this.r.G1()) {
                this.r.A1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.m0.j = true;
                D();
                this.r.D1(i2, i3);
                return;
            }
            return;
        }
        if (this.x) {
            this.r.Z0(this.g, this.m0, i2, i3);
            return;
        }
        if (this.F) {
            p1();
            F0();
            N0();
            G0();
            z zVar = this.m0;
            if (zVar.l) {
                zVar.h = true;
            } else {
                this.i.j();
                this.m0.h = false;
            }
            this.F = false;
            r1(false);
        } else if (this.m0.l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        g gVar = this.q;
        if (gVar != null) {
            this.m0.f1885f = gVar.getItemCount();
        } else {
            this.m0.f1885f = 0;
        }
        p1();
        this.r.Z0(this.g, this.m0, i2, i3);
        r1(false);
        this.m0.h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (t0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.h = savedState;
        super.onRestoreInstanceState(savedState.a());
        o oVar = this.r;
        if (oVar == null || (parcelable2 = this.h.h) == null) {
            return;
        }
        oVar.c1(parcelable2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.h;
        if (savedState2 != null) {
            savedState.b(savedState2);
        } else {
            o oVar = this.r;
            if (oVar != null) {
                savedState.h = oVar.d1();
            } else {
                savedState.h = null;
            }
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == i4 && i3 == i5) {
            return;
        }
        r0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r0
      0x00df: PHI (r0v36 int) = (r0v26 int), (r0v40 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i2;
        boolean z2;
        boolean z3 = false;
        if (this.C || this.D) {
            return false;
        }
        if (K(motionEvent)) {
            q();
            return true;
        }
        o oVar = this.r;
        if (oVar == null) {
            return false;
        }
        boolean zK = oVar.k();
        boolean zL = this.r.l();
        if (this.U == null) {
            this.U = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.y0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.y0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked == 0) {
            this.T = motionEvent.getPointerId(0);
            int x2 = (int) (motionEvent.getX() + 0.5f);
            this.a0 = x2;
            this.V = x2;
            int y2 = (int) (motionEvent.getY() + 0.5f);
            this.b0 = y2;
            this.W = y2;
            if (zL) {
                i2 = zK;
                i2 = (zK ? 1 : 0) | 2;
            }
            i2 = zK;
            q1(i2, 0);
        } else if (actionMasked == 1) {
            this.U.addMovement(motionEventObtain);
            this.U.computeCurrentVelocity(com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS, this.f0);
            float f2 = zK ? -this.U.getXVelocity(this.T) : 0.0f;
            float f3 = zL ? -this.U.getYVelocity(this.T) : 0.0f;
            if ((f2 == 0.0f && f3 == 0.0f) || !a0((int) f2, (int) f3)) {
                setScrollState(0);
            }
            b1();
            z3 = true;
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.T);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.T + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            int iMax = this.a0 - x3;
            int iMax2 = this.b0 - y3;
            if (this.S != 1) {
                if (zK) {
                    iMax = iMax > 0 ? Math.max(0, iMax - this.c0) : Math.min(0, iMax + this.c0);
                    if (iMax != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (zL) {
                    iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.c0) : Math.min(0, iMax2 + this.c0);
                    if (iMax2 != 0) {
                        z2 = true;
                    }
                }
                if (z2) {
                    setScrollState(1);
                }
            }
            int i3 = iMax;
            int i4 = iMax2;
            if (this.S == 1) {
                int[] iArr3 = this.z0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                if (F(zK ? i3 : 0, zL ? i4 : 0, iArr3, this.x0, 0)) {
                    int[] iArr4 = this.z0;
                    i3 -= iArr4[0];
                    i4 -= iArr4[1];
                    int[] iArr5 = this.y0;
                    int i5 = iArr5[0];
                    int[] iArr6 = this.x0;
                    iArr5[0] = i5 + iArr6[0];
                    iArr5[1] = iArr5[1] + iArr6[1];
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                int i6 = i4;
                int[] iArr7 = this.x0;
                this.a0 = x3 - iArr7[0];
                this.b0 = y3 - iArr7[1];
                if (e1(zK ? i3 : 0, zL ? i6 : 0, motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                androidx.recyclerview.widget.j jVar = this.k0;
                if (jVar != null && (i3 != 0 || i6 != 0)) {
                    jVar.f(this, i3, i6);
                }
            }
        } else if (actionMasked == 3) {
            q();
        } else if (actionMasked == 5) {
            this.T = motionEvent.getPointerId(actionIndex);
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.a0 = x4;
            this.V = x4;
            int y4 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.b0 = y4;
            this.W = y4;
        } else if (actionMasked == 6) {
            I0(motionEvent);
        }
        if (!z3) {
            this.U.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return true;
    }

    boolean p(c0 c0Var) {
        l lVar = this.R;
        return lVar == null || lVar.canReuseUpdatedViewHolder(c0Var, c0Var.getUnmodifiedPayloads());
    }

    void p1() {
        int i2 = this.A + 1;
        this.A = i2;
        if (i2 != 1 || this.C) {
            return;
        }
        this.B = false;
    }

    void q0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new androidx.recyclerview.widget.i(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(a.s.b.f633a), resources.getDimensionPixelSize(a.s.b.f635c), resources.getDimensionPixelOffset(a.s.b.f634b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + P());
        }
    }

    public boolean q1(int i2, int i3) {
        return getScrollingChildHelper().p(i2, i3);
    }

    void r0() {
        this.Q = null;
        this.O = null;
        this.P = null;
        this.N = null;
    }

    void r1(boolean z2) {
        if (this.A < 1) {
            this.A = 1;
        }
        if (!z2 && !this.C) {
            this.B = false;
        }
        if (this.A == 1) {
            if (z2 && this.B && !this.C && this.r != null && this.q != null) {
                B();
            }
            if (!this.C) {
                this.B = false;
            }
        }
        this.A--;
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z2) {
        c0 c0VarF0 = f0(view);
        if (c0VarF0 != null) {
            if (c0VarF0.isTmpDetached()) {
                c0VarF0.clearTmpDetachFlag();
            } else if (!c0VarF0.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + c0VarF0 + P());
            }
        }
        view.clearAnimation();
        z(view);
        super.removeDetachedView(view, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.r.b1(this, this.m0, view, view2) && view2 != null) {
            Z0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.r.r1(this, view, rect, z2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z2) {
        int size = this.u.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.u.get(i2).c(z2);
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.A != 0 || this.C) {
            this.B = true;
        } else {
            super.requestLayout();
        }
    }

    void s() {
        int iJ = this.j.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            c0 c0VarF0 = f0(this.j.i(i2));
            if (!c0VarF0.shouldIgnore()) {
                c0VarF0.clearOldPosition();
            }
        }
        this.g.d();
    }

    boolean s0() {
        AccessibilityManager accessibilityManager = this.G;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public void s1(int i2) {
        getScrollingChildHelper().r(i2);
    }

    @Override // android.view.View
    public void scrollBy(int i2, int i3) {
        o oVar = this.r;
        if (oVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.C) {
            return;
        }
        boolean zK = oVar.k();
        boolean zL = this.r.l();
        if (zK || zL) {
            if (!zK) {
                i2 = 0;
            }
            if (!zL) {
                i3 = 0;
            }
            e1(i2, i3, null);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (j1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.r rVar) {
        this.t0 = rVar;
        a.h.l.u.m0(this, rVar);
    }

    public void setAdapter(g gVar) {
        setLayoutFrozen(false);
        h1(gVar, false, true);
        O0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(j jVar) {
        if (jVar == this.u0) {
            return;
        }
        this.u0 = jVar;
        setChildrenDrawingOrderEnabled(jVar != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z2) {
        if (z2 != this.l) {
            r0();
        }
        this.l = z2;
        super.setClipToPadding(z2);
        if (this.z) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(k kVar) {
        a.h.k.h.c(kVar);
        this.M = kVar;
        r0();
    }

    public void setHasFixedSize(boolean z2) {
        this.x = z2;
    }

    public void setItemAnimator(l lVar) {
        l lVar2 = this.R;
        if (lVar2 != null) {
            lVar2.endAnimations();
            this.R.setListener(null);
        }
        this.R = lVar;
        if (lVar != null) {
            lVar.setListener(this.r0);
        }
    }

    public void setItemViewCacheSize(int i2) {
        this.g.G(i2);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(o oVar) {
        if (oVar == this.r) {
            return;
        }
        t1();
        if (this.r != null) {
            l lVar = this.R;
            if (lVar != null) {
                lVar.endAnimations();
            }
            this.r.k1(this.g);
            this.r.l1(this.g);
            this.g.c();
            if (this.w) {
                this.r.A(this, this.g);
            }
            this.r.E1(null);
            this.r = null;
        } else {
            this.g.c();
        }
        this.j.o();
        this.r = oVar;
        if (oVar != null) {
            if (oVar.f1840b != null) {
                throw new IllegalArgumentException("LayoutManager " + oVar + " is already attached to a RecyclerView:" + oVar.f1840b.P());
            }
            oVar.E1(this);
            if (this.w) {
                this.r.z(this);
            }
        }
        this.g.K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (Build.VERSION.SDK_INT < 18) {
            if (layoutTransition == null) {
                suppressLayout(false);
                return;
            } else if (layoutTransition.getAnimator(0) == null && layoutTransition.getAnimator(1) == null && layoutTransition.getAnimator(2) == null && layoutTransition.getAnimator(3) == null && layoutTransition.getAnimator(4) == null) {
                suppressLayout(true);
                return;
            }
        }
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z2) {
        getScrollingChildHelper().m(z2);
    }

    public void setOnFlingListener(r rVar) {
        this.d0 = rVar;
    }

    @Deprecated
    public void setOnScrollListener(t tVar) {
        this.n0 = tVar;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.i0 = z2;
    }

    public void setRecycledViewPool(u uVar) {
        this.g.E(uVar);
    }

    public void setRecyclerListener(w wVar) {
        this.s = wVar;
    }

    void setScrollState(int i2) {
        if (i2 == this.S) {
            return;
        }
        this.S = i2;
        if (i2 != 2) {
            u1();
        }
        H(i2);
    }

    public void setScrollingTouchSlop(int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 == 1) {
                this.c0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
        }
        this.c0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(a0 a0Var) {
        this.g.F(a0Var);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().o(i2);
    }

    @Override // android.view.View, a.h.l.k
    public void stopNestedScroll() {
        getScrollingChildHelper().q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z2) {
        if (z2 != this.C) {
            o("Do not suppressLayout in layout or scroll");
            if (z2) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.C = true;
                this.D = true;
                t1();
                return;
            }
            this.C = false;
            if (this.B && this.r != null && this.q != null) {
                requestLayout();
            }
            this.B = false;
        }
    }

    void t(int i2, int i3) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.N;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            zIsFinished = false;
        } else {
            this.N.onRelease();
            zIsFinished = this.N.isFinished();
        }
        EdgeEffect edgeEffect2 = this.P;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.P.onRelease();
            zIsFinished |= this.P.isFinished();
        }
        EdgeEffect edgeEffect3 = this.O;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.O.onRelease();
            zIsFinished |= this.O.isFinished();
        }
        EdgeEffect edgeEffect4 = this.Q;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.Q.onRelease();
            zIsFinished |= this.Q.isFinished();
        }
        if (zIsFinished) {
            a.h.l.u.d0(this);
        }
    }

    public boolean t0() {
        return this.K > 0;
    }

    public void t1() {
        setScrollState(0);
        u1();
    }

    void u() {
        if (!this.z || this.I) {
            androidx.core.os.i.a("RV FullInvalidate");
            B();
            androidx.core.os.i.b();
            return;
        }
        if (this.i.p()) {
            if (!this.i.o(4) || this.i.o(11)) {
                if (this.i.p()) {
                    androidx.core.os.i.a("RV FullInvalidate");
                    B();
                    androidx.core.os.i.b();
                    return;
                }
                return;
            }
            androidx.core.os.i.a("RV PartialInvalidate");
            p1();
            F0();
            this.i.w();
            if (!this.B) {
                if (m0()) {
                    B();
                } else {
                    this.i.i();
                }
            }
            r1(true);
            G0();
            androidx.core.os.i.b();
        }
    }

    void v0(int i2) {
        if (this.r == null) {
            return;
        }
        setScrollState(2);
        this.r.x1(i2);
        awakenScrollBars();
    }

    void v1(int i2, int i3, Object obj) {
        int i4;
        int iJ = this.j.j();
        int i5 = i2 + i3;
        for (int i6 = 0; i6 < iJ; i6++) {
            View viewI = this.j.i(i6);
            c0 c0VarF0 = f0(viewI);
            if (c0VarF0 != null && !c0VarF0.shouldIgnore() && (i4 = c0VarF0.mPosition) >= i2 && i4 < i5) {
                c0VarF0.addFlags(2);
                c0VarF0.addChangePayload(obj);
                ((p) viewI.getLayoutParams()).f1853c = true;
            }
        }
        this.g.M(i2, i3);
    }

    void w(int i2, int i3) {
        setMeasuredDimension(o.n(i2, getPaddingLeft() + getPaddingRight(), a.h.l.u.D(this)), o.n(i3, getPaddingTop() + getPaddingBottom(), a.h.l.u.C(this)));
    }

    void w0() {
        int iJ = this.j.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            ((p) this.j.i(i2).getLayoutParams()).f1853c = true;
        }
        this.g.s();
    }

    void x0() {
        int iJ = this.j.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            c0 c0VarF0 = f0(this.j.i(i2));
            if (c0VarF0 != null && !c0VarF0.shouldIgnore()) {
                c0VarF0.addFlags(6);
            }
        }
        w0();
        this.g.t();
    }

    void y(View view) {
        c0 c0VarF0 = f0(view);
        D0(view);
        g gVar = this.q;
        if (gVar != null && c0VarF0 != null) {
            gVar.onViewAttachedToWindow(c0VarF0);
        }
        List<q> list = this.H;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.H.get(size).a(view);
            }
        }
    }

    public void y0(int i2) {
        int iG = this.j.g();
        for (int i3 = 0; i3 < iG; i3++) {
            this.j.f(i3).offsetLeftAndRight(i2);
        }
    }

    void z(View view) {
        c0 c0VarF0 = f0(view);
        E0(view);
        g gVar = this.q;
        if (gVar != null && c0VarF0 != null) {
            gVar.onViewDetachedFromWindow(c0VarF0);
        }
        List<q> list = this.H;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.H.get(size).b(view);
            }
        }
    }

    public void z0(int i2) {
        int iG = this.j.g();
        for (int i3 = 0; i3 < iG; i3++) {
            this.j.f(i3).offsetTopAndBottom(i2);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f1829f = new x();
        this.g = new v();
        this.k = new androidx.recyclerview.widget.w();
        this.m = new a();
        this.n = new Rect();
        this.o = new Rect();
        this.p = new RectF();
        this.t = new ArrayList<>();
        this.u = new ArrayList<>();
        this.A = 0;
        this.I = false;
        this.J = false;
        this.K = 0;
        this.L = 0;
        this.M = new k();
        this.R = new androidx.recyclerview.widget.g();
        this.S = 0;
        this.T = -1;
        this.g0 = Float.MIN_VALUE;
        this.h0 = Float.MIN_VALUE;
        boolean z2 = true;
        this.i0 = true;
        this.j0 = new b0();
        this.l0 = H0 ? new androidx.recyclerview.widget.j.b() : null;
        this.m0 = new z();
        this.p0 = false;
        this.q0 = false;
        this.r0 = new m();
        this.s0 = false;
        this.v0 = new int[2];
        this.x0 = new int[2];
        this.y0 = new int[2];
        this.z0 = new int[2];
        this.A0 = new ArrayList();
        this.B0 = new b();
        this.C0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.c0 = viewConfiguration.getScaledTouchSlop();
        this.g0 = a.h.l.v.b(viewConfiguration, context);
        this.h0 = a.h.l.v.e(viewConfiguration, context);
        this.e0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.R.setListener(this.r0);
        n0();
        p0();
        o0();
        if (a.h.l.u.z(this) == 0) {
            a.h.l.u.w0(this, 1);
        }
        this.G = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.r(this));
        int[] iArr = a.s.c.f636a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i2, 0);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i2, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(a.s.c.j);
        if (typedArrayObtainStyledAttributes.getInt(a.s.c.f639d, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.l = typedArrayObtainStyledAttributes.getBoolean(a.s.c.f638c, true);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(a.s.c.f640e, false);
        this.y = z3;
        if (z3) {
            q0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(a.s.c.h), typedArrayObtainStyledAttributes.getDrawable(a.s.c.i), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(a.s.c.f641f), typedArrayObtainStyledAttributes.getDrawable(a.s.c.g));
        }
        typedArrayObtainStyledAttributes.recycle();
        v(context, string, attributeSet, i2, 0);
        if (i3 >= 21) {
            int[] iArr2 = D0;
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i2, 0);
            if (i3 >= 29) {
                saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i2, 0);
            }
            z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
            typedArrayObtainStyledAttributes2.recycle();
        }
        setNestedScrollingEnabled(z2);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        Parcelable h;

        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.h = parcel.readParcelable(classLoader == null ? o.class.getClassLoader() : classLoader);
        }

        void b(SavedState savedState) {
            this.h = savedState.h;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.h, 0);
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class p extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c0 f1851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Rect f1852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1854d;

        public p(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1852b = new Rect();
            this.f1853c = true;
            this.f1854d = false;
        }

        public int a() {
            return this.f1851a.getLayoutPosition();
        }

        public boolean b() {
            return this.f1851a.isUpdated();
        }

        public boolean c() {
            return this.f1851a.isRemoved();
        }

        public boolean d() {
            return this.f1851a.isInvalid();
        }

        public p(int i, int i2) {
            super(i, i2);
            this.f1852b = new Rect();
            this.f1853c = true;
            this.f1854d = false;
        }

        public p(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1852b = new Rect();
            this.f1853c = true;
            this.f1854d = false;
        }

        public p(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1852b = new Rect();
            this.f1853c = true;
            this.f1854d = false;
        }

        public p(p pVar) {
            super((ViewGroup.LayoutParams) pVar);
            this.f1852b = new Rect();
            this.f1853c = true;
            this.f1854d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        o oVar = this.r;
        if (oVar != null) {
            return oVar.F(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + P());
    }
}
