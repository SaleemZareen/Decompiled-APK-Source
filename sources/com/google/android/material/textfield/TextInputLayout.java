package com.google.android.material.textfield;

import a.h.l.u;
import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.s0;
import androidx.appcompat.widget.z;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import b.d.a.d.j;
import b.d.a.d.k;
import b.d.a.d.l;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.o;
import com.google.android.material.internal.p;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    private static final int O0 = k.n;
    private final TextView A;
    private int A0;
    private CharSequence B;
    private ColorStateList B0;
    private final TextView C;
    private int C0;
    private boolean D;
    private int D0;
    private CharSequence E;
    private int E0;
    private boolean F;
    private int F0;
    private b.d.a.d.b0.g G;
    private int G0;
    private b.d.a.d.b0.g H;
    private boolean H0;
    private b.d.a.d.b0.k I;
    final com.google.android.material.internal.a I0;
    private final int J;
    private boolean J0;
    private int K;
    private boolean K0;
    private int L;
    private ValueAnimator L0;
    private int M;
    private boolean M0;
    private int N;
    private boolean N0;
    private int O;
    private int P;
    private int Q;
    private final Rect R;
    private final Rect S;
    private final RectF T;
    private Typeface U;
    private final CheckableImageButton V;
    private ColorStateList W;
    private boolean a0;
    private PorterDuff.Mode b0;
    private boolean c0;
    private Drawable d0;
    private int e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FrameLayout f7622f;
    private View.OnLongClickListener f0;
    private final LinearLayout g;
    private final LinkedHashSet<f> g0;
    private final LinearLayout h;
    private int h0;
    private final FrameLayout i;
    private final SparseArray<com.google.android.material.textfield.e> i0;
    EditText j;
    private final CheckableImageButton j0;
    private CharSequence k;
    private final LinkedHashSet<g> k0;
    private final com.google.android.material.textfield.f l;
    private ColorStateList l0;
    boolean m;
    private boolean m0;
    private int n;
    private PorterDuff.Mode n0;
    private boolean o;
    private boolean o0;
    private TextView p;
    private Drawable p0;
    private int q;
    private int q0;
    private int r;
    private Drawable r0;
    private CharSequence s;
    private View.OnLongClickListener s0;
    private boolean t;
    private View.OnLongClickListener t0;
    private TextView u;
    private final CheckableImageButton u0;
    private ColorStateList v;
    private ColorStateList v0;
    private int w;
    private ColorStateList w0;
    private ColorStateList x;
    private ColorStateList x0;
    private ColorStateList y;
    private int y0;
    private CharSequence z;
    private int z0;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        CharSequence h;
        boolean i;
        CharSequence j;
        CharSequence k;
        CharSequence l;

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

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.h) + " hint=" + ((Object) this.j) + " helperText=" + ((Object) this.k) + " placeholderText=" + ((Object) this.l) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.h, parcel, i);
            parcel.writeInt(this.i ? 1 : 0);
            TextUtils.writeToParcel(this.j, parcel, i);
            TextUtils.writeToParcel(this.k, parcel, i);
            TextUtils.writeToParcel(this.l, parcel, i);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.h = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.i = parcel.readInt() == 1;
            this.j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.k = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.l = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.u0(!textInputLayout.N0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.m) {
                textInputLayout2.n0(editable.length());
            }
            if (TextInputLayout.this.t) {
                TextInputLayout.this.y0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.j0.performClick();
            TextInputLayout.this.j0.jumpDrawablesToCurrentState();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.j.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.I0.d0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends a.h.l.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextInputLayout f7627d;

        public e(TextInputLayout textInputLayout) {
            this.f7627d = textInputLayout;
        }

        @Override // a.h.l.a
        public void g(View view, a.h.l.d0.c cVar) {
            super.g(view, cVar);
            EditText editText = this.f7627d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f7627d.getHint();
            CharSequence error = this.f7627d.getError();
            CharSequence placeholderText = this.f7627d.getPlaceholderText();
            int counterMaxLength = this.f7627d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f7627d.getCounterOverflowDescription();
            boolean z = !TextUtils.isEmpty(text);
            boolean z2 = !TextUtils.isEmpty(hint);
            boolean z3 = !this.f7627d.N();
            boolean z4 = !TextUtils.isEmpty(error);
            boolean z5 = z4 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z2 ? hint.toString() : BuildConfig.FLAVOR;
            if (z) {
                cVar.z0(text);
            } else if (!TextUtils.isEmpty(string)) {
                cVar.z0(string);
                if (z3 && placeholderText != null) {
                    cVar.z0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                cVar.z0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    cVar.l0(string);
                } else {
                    if (z) {
                        string = ((Object) text) + ", " + string;
                    }
                    cVar.z0(string);
                }
                cVar.w0(!z);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            cVar.n0(counterMaxLength);
            if (z5) {
                if (!z4) {
                    error = counterOverflowDescription;
                }
                cVar.h0(error);
            }
            if (Build.VERSION.SDK_INT < 17 || editText == null) {
                return;
            }
            editText.setLabelFor(b.d.a.d.f.M);
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, b.d.a.d.b.M);
    }

    private boolean A() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof com.google.android.material.textfield.c);
    }

    private void A0() {
        this.A.setVisibility((this.z == null || N()) ? 8 : 0);
        q0();
    }

    private void B() {
        Iterator<f> it = this.g0.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void B0(boolean z, boolean z2) {
        int defaultColor = this.B0.getDefaultColor();
        int colorForState = this.B0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.B0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.P = colorForState2;
        } else if (z2) {
            this.P = colorForState;
        } else {
            this.P = defaultColor;
        }
    }

    private void C(int i) {
        Iterator<g> it = this.k0.iterator();
        while (it.hasNext()) {
            it.next().a(this, i);
        }
    }

    private void C0() {
        if (this.j == null) {
            return;
        }
        u.z0(this.C, getContext().getResources().getDimensionPixelSize(b.d.a.d.d.x), this.j.getPaddingTop(), (K() || L()) ? 0 : u.G(this.j), this.j.getPaddingBottom());
    }

    private void D(Canvas canvas) {
        b.d.a.d.b0.g gVar = this.H;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.M;
            this.H.draw(canvas);
        }
    }

    private void D0() {
        int visibility = this.C.getVisibility();
        boolean z = (this.B == null || N()) ? false : true;
        this.C.setVisibility(z ? 0 : 8);
        if (visibility != this.C.getVisibility()) {
            getEndIconDelegate().c(z);
        }
        q0();
    }

    private void E(Canvas canvas) {
        if (this.D) {
            this.I0.j(canvas);
        }
    }

    private void F(boolean z) {
        ValueAnimator valueAnimator = this.L0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.L0.cancel();
        }
        if (z && this.K0) {
            i(0.0f);
        } else {
            this.I0.d0(0.0f);
        }
        if (A() && ((com.google.android.material.textfield.c) this.G).k0()) {
            y();
        }
        this.H0 = true;
        J();
        A0();
        D0();
    }

    private int G(int i, boolean z) {
        int compoundPaddingLeft = i + this.j.getCompoundPaddingLeft();
        return (this.z == null || z) ? compoundPaddingLeft : (compoundPaddingLeft - this.A.getMeasuredWidth()) + this.A.getPaddingLeft();
    }

    private int H(int i, boolean z) {
        int compoundPaddingRight = i - this.j.getCompoundPaddingRight();
        return (this.z == null || !z) ? compoundPaddingRight : compoundPaddingRight + (this.A.getMeasuredWidth() - this.A.getPaddingRight());
    }

    private boolean I() {
        return this.h0 != 0;
    }

    private void J() {
        TextView textView = this.u;
        if (textView == null || !this.t) {
            return;
        }
        textView.setText((CharSequence) null);
        this.u.setVisibility(4);
    }

    private boolean L() {
        return this.u0.getVisibility() == 0;
    }

    private boolean P() {
        return this.K == 1 && (Build.VERSION.SDK_INT < 16 || this.j.getMinLines() <= 1);
    }

    private int[] R(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    private void S() {
        p();
        a0();
        E0();
        k0();
        h();
        if (this.K != 0) {
            t0();
        }
    }

    private void T() {
        if (A()) {
            RectF rectF = this.T;
            this.I0.m(rectF, this.j.getWidth(), this.j.getGravity());
            l(rectF);
            rectF.offset(-getPaddingLeft(), -getPaddingTop());
            ((com.google.android.material.textfield.c) this.G).q0(rectF);
        }
    }

    private static void U(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                U((ViewGroup) childAt, z);
            }
        }
    }

    private void X(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(R(checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = androidx.core.graphics.drawable.a.r(drawable).mutate();
        androidx.core.graphics.drawable.a.o(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    private void Z() {
        TextView textView = this.u;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void a0() {
        if (h0()) {
            u.p0(this.j, this.G);
        }
    }

    private static void b0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zN = u.N(checkableImageButton);
        boolean z = onLongClickListener != null;
        boolean z2 = zN || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zN);
        checkableImageButton.setPressable(zN);
        checkableImageButton.setLongClickable(z);
        u.w0(checkableImageButton, z2 ? 1 : 2);
    }

    private static void c0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    private static void d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    private boolean f0() {
        return (this.u0.getVisibility() == 0 || ((I() && K()) || this.B != null)) && this.h.getMeasuredWidth() > 0;
    }

    private void g() {
        TextView textView = this.u;
        if (textView != null) {
            this.f7622f.addView(textView);
            this.u.setVisibility(0);
        }
    }

    private boolean g0() {
        return !(getStartIconDrawable() == null && this.z == null) && this.g.getMeasuredWidth() > 0;
    }

    private com.google.android.material.textfield.e getEndIconDelegate() {
        com.google.android.material.textfield.e eVar = this.i0.get(this.h0);
        return eVar != null ? eVar : this.i0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.u0.getVisibility() == 0) {
            return this.u0;
        }
        if (I() && K()) {
            return this.j0;
        }
        return null;
    }

    private void h() {
        if (this.j == null || this.K != 1) {
            return;
        }
        if (b.d.a.d.y.c.h(getContext())) {
            EditText editText = this.j;
            u.z0(editText, u.H(editText), getResources().getDimensionPixelSize(b.d.a.d.d.r), u.G(this.j), getResources().getDimensionPixelSize(b.d.a.d.d.q));
        } else if (b.d.a.d.y.c.g(getContext())) {
            EditText editText2 = this.j;
            u.z0(editText2, u.H(editText2), getResources().getDimensionPixelSize(b.d.a.d.d.p), u.G(this.j), getResources().getDimensionPixelSize(b.d.a.d.d.o));
        }
    }

    private boolean h0() {
        EditText editText = this.j;
        return (editText == null || this.G == null || editText.getBackground() != null || this.K == 0) ? false : true;
    }

    private void i0() {
        TextView textView = this.u;
        if (textView == null || !this.t) {
            return;
        }
        textView.setText(this.s);
        this.u.setVisibility(0);
        this.u.bringToFront();
    }

    private void j() {
        b.d.a.d.b0.g gVar = this.G;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.I);
        if (w()) {
            this.G.d0(this.M, this.P);
        }
        int iQ = q();
        this.Q = iQ;
        this.G.X(ColorStateList.valueOf(iQ));
        if (this.h0 == 3) {
            this.j.getBackground().invalidateSelf();
        }
        k();
        invalidate();
    }

    private void j0(boolean z) {
        if (!z || getEndIconDrawable() == null) {
            m();
            return;
        }
        Drawable drawableMutate = androidx.core.graphics.drawable.a.r(getEndIconDrawable()).mutate();
        androidx.core.graphics.drawable.a.n(drawableMutate, this.l.o());
        this.j0.setImageDrawable(drawableMutate);
    }

    private void k() {
        if (this.H == null) {
            return;
        }
        if (x()) {
            this.H.X(ColorStateList.valueOf(this.P));
        }
        invalidate();
    }

    private void k0() {
        if (this.K == 1) {
            if (b.d.a.d.y.c.h(getContext())) {
                this.L = getResources().getDimensionPixelSize(b.d.a.d.d.t);
            } else if (b.d.a.d.y.c.g(getContext())) {
                this.L = getResources().getDimensionPixelSize(b.d.a.d.d.s);
            }
        }
    }

    private void l(RectF rectF) {
        float f2 = rectF.left;
        int i = this.J;
        rectF.left = f2 - i;
        rectF.top -= i;
        rectF.right += i;
        rectF.bottom += i;
    }

    private void l0(Rect rect) {
        b.d.a.d.b0.g gVar = this.H;
        if (gVar != null) {
            int i = rect.bottom;
            gVar.setBounds(rect.left, i - this.O, rect.right, i);
        }
    }

    private void m() {
        n(this.j0, this.m0, this.l0, this.o0, this.n0);
    }

    private void m0() {
        if (this.p != null) {
            EditText editText = this.j;
            n0(editText == null ? 0 : editText.getText().length());
        }
    }

    private void n(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (z) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
            if (z2) {
                androidx.core.graphics.drawable.a.p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private void o() {
        n(this.V, this.a0, this.W, this.c0, this.b0);
    }

    private static void o0(Context context, TextView textView, int i, int i2, boolean z) {
        textView.setContentDescription(context.getString(z ? j.f2607c : j.f2606b, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    private void p() {
        int i = this.K;
        if (i == 0) {
            this.G = null;
            this.H = null;
            return;
        }
        if (i == 1) {
            this.G = new b.d.a.d.b0.g(this.I);
            this.H = new b.d.a.d.b0.g();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(this.K + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.D || (this.G instanceof com.google.android.material.textfield.c)) {
                this.G = new b.d.a.d.b0.g(this.I);
            } else {
                this.G = new com.google.android.material.textfield.c(this.I);
            }
            this.H = null;
        }
    }

    private void p0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.p;
        if (textView != null) {
            e0(textView, this.o ? this.q : this.r);
            if (!this.o && (colorStateList2 = this.x) != null) {
                this.p.setTextColor(colorStateList2);
            }
            if (!this.o || (colorStateList = this.y) == null) {
                return;
            }
            this.p.setTextColor(colorStateList);
        }
    }

    private int q() {
        return this.K == 1 ? b.d.a.d.r.a.f(b.d.a.d.r.a.e(this, b.d.a.d.b.n, 0), this.Q) : this.Q;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    private boolean q0() {
        boolean z;
        if (this.j == null) {
            return false;
        }
        boolean z2 = true;
        if (g0()) {
            int measuredWidth = this.g.getMeasuredWidth() - this.j.getPaddingLeft();
            if (this.d0 == null || this.e0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.d0 = colorDrawable;
                this.e0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = androidx.core.widget.i.a(this.j);
            Drawable drawable = drawableArrA[0];
            Drawable drawable2 = this.d0;
            if (drawable != drawable2) {
                androidx.core.widget.i.l(this.j, drawable2, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z = true;
            } else {
                z = false;
            }
        } else if (this.d0 != null) {
            Drawable[] drawableArrA2 = androidx.core.widget.i.a(this.j);
            androidx.core.widget.i.l(this.j, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
            this.d0 = null;
            z = true;
        } else {
            z = false;
        }
        if (f0()) {
            int measuredWidth2 = this.C.getMeasuredWidth() - this.j.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + a.h.l.h.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] drawableArrA3 = androidx.core.widget.i.a(this.j);
            Drawable drawable3 = this.p0;
            if (drawable3 == null || this.q0 == measuredWidth2) {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.p0 = colorDrawable2;
                    this.q0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = drawableArrA3[2];
                Drawable drawable5 = this.p0;
                if (drawable4 != drawable5) {
                    this.r0 = drawableArrA3[2];
                    androidx.core.widget.i.l(this.j, drawableArrA3[0], drawableArrA3[1], drawable5, drawableArrA3[3]);
                } else {
                    z2 = z;
                }
            } else {
                this.q0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.l(this.j, drawableArrA3[0], drawableArrA3[1], this.p0, drawableArrA3[3]);
            }
        } else {
            if (this.p0 == null) {
                return z;
            }
            Drawable[] drawableArrA4 = androidx.core.widget.i.a(this.j);
            if (drawableArrA4[2] == this.p0) {
                androidx.core.widget.i.l(this.j, drawableArrA4[0], drawableArrA4[1], this.r0, drawableArrA4[3]);
            } else {
                z2 = z;
            }
            this.p0 = null;
        }
        return z2;
    }

    private Rect r(Rect rect) {
        if (this.j == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.S;
        boolean z = u.B(this) == 1;
        rect2.bottom = rect.bottom;
        int i = this.K;
        if (i == 1) {
            rect2.left = G(rect.left, z);
            rect2.top = rect.top + this.L;
            rect2.right = H(rect.right, z);
            return rect2;
        }
        if (i != 2) {
            rect2.left = G(rect.left, z);
            rect2.top = getPaddingTop();
            rect2.right = H(rect.right, z);
            return rect2;
        }
        rect2.left = rect.left + this.j.getPaddingLeft();
        rect2.top = rect.top - v();
        rect2.right = rect.right - this.j.getPaddingRight();
        return rect2;
    }

    private int s(Rect rect, Rect rect2, float f2) {
        return P() ? (int) (rect2.top + f2) : rect.bottom - this.j.getCompoundPaddingBottom();
    }

    private boolean s0() {
        int iMax;
        if (this.j == null || this.j.getMeasuredHeight() >= (iMax = Math.max(this.h.getMeasuredHeight(), this.g.getMeasuredHeight()))) {
            return false;
        }
        this.j.setMinimumHeight(iMax);
        return true;
    }

    private void setEditText(EditText editText) {
        if (this.j != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.h0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.j = editText;
        S();
        setTextInputAccessibilityDelegate(new e(this));
        this.I0.k0(this.j.getTypeface());
        this.I0.a0(this.j.getTextSize());
        int gravity = this.j.getGravity();
        this.I0.R((gravity & (-113)) | 48);
        this.I0.Z(gravity);
        this.j.addTextChangedListener(new a());
        if (this.w0 == null) {
            this.w0 = this.j.getHintTextColors();
        }
        if (this.D) {
            if (TextUtils.isEmpty(this.E)) {
                CharSequence hint = this.j.getHint();
                this.k = hint;
                setHint(hint);
                this.j.setHint((CharSequence) null);
            }
            this.F = true;
        }
        if (this.p != null) {
            n0(this.j.getText().length());
        }
        r0();
        this.l.e();
        this.g.bringToFront();
        this.h.bringToFront();
        this.i.bringToFront();
        this.u0.bringToFront();
        B();
        z0();
        C0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        v0(false, true);
    }

    private void setErrorIconVisible(boolean z) {
        this.u0.setVisibility(z ? 0 : 8);
        this.i.setVisibility(z ? 8 : 0);
        C0();
        if (I()) {
            return;
        }
        q0();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.E)) {
            return;
        }
        this.E = charSequence;
        this.I0.i0(charSequence);
        if (this.H0) {
            return;
        }
        T();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.t == z) {
            return;
        }
        if (z) {
            androidx.appcompat.widget.u uVar = new androidx.appcompat.widget.u(getContext());
            this.u = uVar;
            uVar.setId(b.d.a.d.f.N);
            u.o0(this.u, 1);
            setPlaceholderTextAppearance(this.w);
            setPlaceholderTextColor(this.v);
            g();
        } else {
            Z();
            this.u = null;
        }
        this.t = z;
    }

    private int t(Rect rect, float f2) {
        return P() ? (int) (rect.centerY() - (f2 / 2.0f)) : rect.top + this.j.getCompoundPaddingTop();
    }

    private void t0() {
        if (this.K != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f7622f.getLayoutParams();
            int iV = v();
            if (iV != layoutParams.topMargin) {
                layoutParams.topMargin = iV;
                this.f7622f.requestLayout();
            }
        }
    }

    private Rect u(Rect rect) {
        if (this.j == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.S;
        float fX = this.I0.x();
        rect2.left = rect.left + this.j.getCompoundPaddingLeft();
        rect2.top = t(rect, fX);
        rect2.right = rect.right - this.j.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, fX);
        return rect2;
    }

    private int v() {
        float fP;
        if (!this.D) {
            return 0;
        }
        int i = this.K;
        if (i == 0 || i == 1) {
            fP = this.I0.p();
        } else {
            if (i != 2) {
                return 0;
            }
            fP = this.I0.p() / 2.0f;
        }
        return (int) fP;
    }

    private void v0(boolean z, boolean z2) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.j;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.j;
        boolean z4 = editText2 != null && editText2.hasFocus();
        boolean zK = this.l.k();
        ColorStateList colorStateList2 = this.w0;
        if (colorStateList2 != null) {
            this.I0.Q(colorStateList2);
            this.I0.Y(this.w0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.w0;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.G0) : this.G0;
            this.I0.Q(ColorStateList.valueOf(colorForState));
            this.I0.Y(ColorStateList.valueOf(colorForState));
        } else if (zK) {
            this.I0.Q(this.l.p());
        } else if (this.o && (textView = this.p) != null) {
            this.I0.Q(textView.getTextColors());
        } else if (z4 && (colorStateList = this.x0) != null) {
            this.I0.Q(colorStateList);
        }
        if (z3 || !this.J0 || (isEnabled() && z4)) {
            if (z2 || this.H0) {
                z(z);
                return;
            }
            return;
        }
        if (z2 || !this.H0) {
            F(z);
        }
    }

    private boolean w() {
        return this.K == 2 && x();
    }

    private void w0() {
        EditText editText;
        if (this.u == null || (editText = this.j) == null) {
            return;
        }
        this.u.setGravity(editText.getGravity());
        this.u.setPadding(this.j.getCompoundPaddingLeft(), this.j.getCompoundPaddingTop(), this.j.getCompoundPaddingRight(), this.j.getCompoundPaddingBottom());
    }

    private boolean x() {
        return this.M > -1 && this.P != 0;
    }

    private void x0() {
        EditText editText = this.j;
        y0(editText == null ? 0 : editText.getText().length());
    }

    private void y() {
        if (A()) {
            ((com.google.android.material.textfield.c) this.G).n0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(int i) {
        if (i != 0 || this.H0) {
            J();
        } else {
            i0();
        }
    }

    private void z(boolean z) {
        ValueAnimator valueAnimator = this.L0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.L0.cancel();
        }
        if (z && this.K0) {
            i(1.0f);
        } else {
            this.I0.d0(1.0f);
        }
        this.H0 = false;
        if (A()) {
            T();
        }
        x0();
        A0();
        D0();
    }

    private void z0() {
        if (this.j == null) {
            return;
        }
        u.z0(this.A, Q() ? 0 : u.H(this.j), this.j.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(b.d.a.d.d.x), this.j.getCompoundPaddingBottom());
    }

    void E0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.G == null || this.K == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.j) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.j) != null && editText.isHovered());
        if (!isEnabled()) {
            this.P = this.G0;
        } else if (this.l.k()) {
            if (this.B0 != null) {
                B0(z2, z3);
            } else {
                this.P = this.l.o();
            }
        } else if (!this.o || (textView = this.p) == null) {
            if (z2) {
                this.P = this.A0;
            } else if (z3) {
                this.P = this.z0;
            } else {
                this.P = this.y0;
            }
        } else if (this.B0 != null) {
            B0(z2, z3);
        } else {
            this.P = textView.getCurrentTextColor();
        }
        if (getErrorIconDrawable() != null && this.l.x() && this.l.k()) {
            z = true;
        }
        setErrorIconVisible(z);
        W();
        Y();
        V();
        if (getEndIconDelegate().d()) {
            j0(this.l.k());
        }
        if (z2 && isEnabled()) {
            this.M = this.O;
        } else {
            this.M = this.N;
        }
        if (this.K == 1) {
            if (!isEnabled()) {
                this.Q = this.D0;
            } else if (z3 && !z2) {
                this.Q = this.F0;
            } else if (z2) {
                this.Q = this.E0;
            } else {
                this.Q = this.C0;
            }
        }
        j();
    }

    public boolean K() {
        return this.i.getVisibility() == 0 && this.j0.getVisibility() == 0;
    }

    public boolean M() {
        return this.l.y();
    }

    final boolean N() {
        return this.H0;
    }

    public boolean O() {
        return this.F;
    }

    public boolean Q() {
        return this.V.getVisibility() == 0;
    }

    public void V() {
        X(this.j0, this.l0);
    }

    public void W() {
        X(this.u0, this.v0);
    }

    public void Y() {
        X(this.V, this.W);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f7622f.addView(view, layoutParams2);
        this.f7622f.setLayoutParams(layoutParams);
        t0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.j;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.k != null) {
            boolean z = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.j.setHint(this.k);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.j.setHint(hint);
                this.F = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        viewStructure.setChildCount(this.f7622f.getChildCount());
        for (int i2 = 0; i2 < this.f7622f.getChildCount(); i2++) {
            View childAt = this.f7622f.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.j) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.N0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.N0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.M0) {
            return;
        }
        this.M0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.I0;
        boolean zH0 = aVar != null ? aVar.h0(drawableState) | false : false;
        if (this.j != null) {
            u0(u.S(this) && isEnabled());
        }
        r0();
        E0();
        if (zH0) {
            invalidate();
        }
        this.M0 = false;
    }

    public void e(f fVar) {
        this.g0.add(fVar);
        if (this.j != null) {
            fVar.a(this);
        }
    }

    void e0(TextView textView, int i) {
        boolean z = true;
        try {
            androidx.core.widget.i.q(textView, i);
            if (Build.VERSION.SDK_INT < 23 || textView.getTextColors().getDefaultColor() != -65281) {
                z = false;
            }
        } catch (Exception unused) {
        }
        if (z) {
            androidx.core.widget.i.q(textView, k.f2611a);
            textView.setTextColor(androidx.core.content.a.d(getContext(), b.d.a.d.c.f2572a));
        }
    }

    public void f(g gVar) {
        this.k0.add(gVar);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.j;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    b.d.a.d.b0.g getBoxBackground() {
        int i = this.K;
        if (i == 1 || i == 2) {
            return this.G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.Q;
    }

    public int getBoxBackgroundMode() {
        return this.K;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.G.s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.G.t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.G.G();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.G.F();
    }

    public int getBoxStrokeColor() {
        return this.A0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.B0;
    }

    public int getBoxStrokeWidth() {
        return this.N;
    }

    public int getBoxStrokeWidthFocused() {
        return this.O;
    }

    public int getCounterMaxLength() {
        return this.n;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.m && this.o && (textView = this.p) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.x;
    }

    public ColorStateList getCounterTextColor() {
        return this.x;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.w0;
    }

    public EditText getEditText() {
        return this.j;
    }

    public CharSequence getEndIconContentDescription() {
        return this.j0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.j0.getDrawable();
    }

    public int getEndIconMode() {
        return this.h0;
    }

    CheckableImageButton getEndIconView() {
        return this.j0;
    }

    public CharSequence getError() {
        if (this.l.x()) {
            return this.l.n();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.l.m();
    }

    public int getErrorCurrentTextColors() {
        return this.l.o();
    }

    public Drawable getErrorIconDrawable() {
        return this.u0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.l.o();
    }

    public CharSequence getHelperText() {
        if (this.l.y()) {
            return this.l.q();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.l.r();
    }

    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.I0.p();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.I0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.x0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.j0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.j0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.t) {
            return this.s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.z;
    }

    public ColorStateList getPrefixTextColor() {
        return this.A.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.A;
    }

    public CharSequence getStartIconContentDescription() {
        return this.V.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.V.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.B;
    }

    public ColorStateList getSuffixTextColor() {
        return this.C.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.C;
    }

    public Typeface getTypeface() {
        return this.U;
    }

    void i(float f2) {
        if (this.I0.z() == f2) {
            return;
        }
        if (this.L0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.L0 = valueAnimator;
            valueAnimator.setInterpolator(b.d.a.d.m.a.f2624b);
            this.L0.setDuration(167L);
            this.L0.addUpdateListener(new d());
        }
        this.L0.setFloatValues(this.I0.z(), f2);
        this.L0.start();
    }

    void n0(int i) {
        boolean z = this.o;
        int i2 = this.n;
        if (i2 == -1) {
            this.p.setText(String.valueOf(i));
            this.p.setContentDescription(null);
            this.o = false;
        } else {
            this.o = i > i2;
            o0(getContext(), this.p, i, this.n, this.o);
            if (z != this.o) {
                p0();
            }
            this.p.setText(a.h.j.a.c().j(getContext().getString(j.f2608d, Integer.valueOf(i), Integer.valueOf(this.n))));
        }
        if (this.j == null || z == this.o) {
            return;
        }
        u0(false);
        E0();
        r0();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.j;
        if (editText != null) {
            Rect rect = this.R;
            com.google.android.material.internal.c.a(this, editText, rect);
            l0(rect);
            if (this.D) {
                this.I0.a0(this.j.getTextSize());
                int gravity = this.j.getGravity();
                this.I0.R((gravity & (-113)) | 48);
                this.I0.Z(gravity);
                this.I0.N(r(rect));
                this.I0.V(u(rect));
                this.I0.K();
                if (!A() || this.H0) {
                    return;
                }
                T();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean zS0 = s0();
        boolean zQ0 = q0();
        if (zS0 || zQ0) {
            this.j.post(new c());
        }
        w0();
        z0();
        C0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setError(savedState.h);
        if (savedState.i) {
            this.j0.post(new b());
        }
        setHint(savedState.j);
        setHelperText(savedState.k);
        setPlaceholderText(savedState.l);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.l.k()) {
            savedState.h = getError();
        }
        savedState.i = I() && this.j0.isChecked();
        savedState.j = getHint();
        savedState.k = getHelperText();
        savedState.l = getPlaceholderText();
        return savedState;
    }

    void r0() {
        Drawable background;
        TextView textView;
        EditText editText = this.j;
        if (editText == null || this.K != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (z.a(background)) {
            background = background.mutate();
        }
        if (this.l.k()) {
            background.setColorFilter(androidx.appcompat.widget.h.e(this.l.o(), PorterDuff.Mode.SRC_IN));
        } else if (this.o && (textView = this.p) != null) {
            background.setColorFilter(androidx.appcompat.widget.h.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            androidx.core.graphics.drawable.a.c(background);
            this.j.refreshDrawableState();
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.Q != i) {
            this.Q = i;
            this.C0 = i;
            this.E0 = i;
            this.F0 = i;
            j();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(androidx.core.content.a.d(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.C0 = defaultColor;
        this.Q = defaultColor;
        this.D0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.F0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        j();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.K) {
            return;
        }
        this.K = i;
        if (this.j != null) {
            S();
        }
    }

    public void setBoxStrokeColor(int i) {
        if (this.A0 != i) {
            this.A0 = i;
            E0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.y0 = colorStateList.getDefaultColor();
            this.G0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.z0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.A0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.A0 != colorStateList.getDefaultColor()) {
            this.A0 = colorStateList.getDefaultColor();
        }
        E0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.B0 != colorStateList) {
            this.B0 = colorStateList;
            E0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.N = i;
        E0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.O = i;
        E0();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.m != z) {
            if (z) {
                androidx.appcompat.widget.u uVar = new androidx.appcompat.widget.u(getContext());
                this.p = uVar;
                uVar.setId(b.d.a.d.f.K);
                Typeface typeface = this.U;
                if (typeface != null) {
                    this.p.setTypeface(typeface);
                }
                this.p.setMaxLines(1);
                this.l.d(this.p, 2);
                a.h.l.h.d((ViewGroup.MarginLayoutParams) this.p.getLayoutParams(), getResources().getDimensionPixelOffset(b.d.a.d.d.a0));
                p0();
                m0();
            } else {
                this.l.z(this.p, 2);
                this.p = null;
            }
            this.m = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.n != i) {
            if (i > 0) {
                this.n = i;
            } else {
                this.n = -1;
            }
            if (this.m) {
                m0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.q != i) {
            this.q = i;
            p0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.y != colorStateList) {
            this.y = colorStateList;
            p0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.r != i) {
            this.r = i;
            p0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.x != colorStateList) {
            this.x = colorStateList;
            p0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.w0 = colorStateList;
        this.x0 = colorStateList;
        if (this.j != null) {
            u0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        U(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.j0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.j0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? a.a.k.a.a.d(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        int i2 = this.h0;
        this.h0 = i;
        C(i2);
        setEndIconVisible(i != 0);
        if (getEndIconDelegate().b(this.K)) {
            getEndIconDelegate().a();
            m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.K + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        c0(this.j0, onClickListener, this.s0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.s0 = onLongClickListener;
        d0(this.j0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.l0 != colorStateList) {
            this.l0 = colorStateList;
            this.m0 = true;
            m();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.n0 != mode) {
            this.n0 = mode;
            this.o0 = true;
            m();
        }
    }

    public void setEndIconVisible(boolean z) {
        if (K() != z) {
            this.j0.setVisibility(z ? 0 : 8);
            C0();
            q0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.l.x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.l.t();
        } else {
            this.l.M(charSequence);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.l.B(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.l.C(z);
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? a.a.k.a.a.d(getContext(), i) : null);
        W();
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        c0(this.u0, onClickListener, this.t0);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.t0 = onLongClickListener;
        d0(this.u0, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.v0 = colorStateList;
        Drawable drawable = this.u0.getDrawable();
        if (drawable != null) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
        }
        if (this.u0.getDrawable() != drawable) {
            this.u0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.u0.getDrawable();
        if (drawable != null) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            androidx.core.graphics.drawable.a.p(drawable, mode);
        }
        if (this.u0.getDrawable() != drawable) {
            this.u0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i) {
        this.l.D(i);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.l.E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.J0 != z) {
            this.J0 = z;
            u0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (M()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!M()) {
                setHelperTextEnabled(true);
            }
            this.l.N(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.l.H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.l.G(z);
    }

    public void setHelperTextTextAppearance(int i) {
        this.l.F(i);
    }

    public void setHint(CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(RecyclerView.l.FLAG_MOVED);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.K0 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.D) {
            this.D = z;
            if (z) {
                CharSequence hint = this.j.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.j.setHint((CharSequence) null);
                }
                this.F = true;
            } else {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.j.getHint())) {
                    this.j.setHint(this.E);
                }
                setHintInternal(null);
            }
            if (this.j != null) {
                t0();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        this.I0.O(i);
        this.x0 = this.I0.n();
        if (this.j != null) {
            u0(false);
            t0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.x0 != colorStateList) {
            if (this.w0 == null) {
                this.I0.Q(colorStateList);
            }
            this.x0 = colorStateList;
            if (this.j != null) {
                u0(false);
            }
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? a.a.k.a.a.d(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.h0 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.l0 = colorStateList;
        this.m0 = true;
        m();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.n0 = mode;
        this.o0 = true;
        m();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.t && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.t) {
                setPlaceholderTextEnabled(true);
            }
            this.s = charSequence;
        }
        x0();
    }

    public void setPlaceholderTextAppearance(int i) {
        this.w = i;
        TextView textView = this.u;
        if (textView != null) {
            androidx.core.widget.i.q(textView, i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            TextView textView = this.u;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.A.setText(charSequence);
        A0();
    }

    public void setPrefixTextAppearance(int i) {
        androidx.core.widget.i.q(this.A, i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.V.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? a.a.k.a.a.d(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        c0(this.V, onClickListener, this.f0);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f0 = onLongClickListener;
        d0(this.V, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.W != colorStateList) {
            this.W = colorStateList;
            this.a0 = true;
            o();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.b0 != mode) {
            this.b0 = mode;
            this.c0 = true;
            o();
        }
    }

    public void setStartIconVisible(boolean z) {
        if (Q() != z) {
            this.V.setVisibility(z ? 0 : 8);
            z0();
            q0();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.B = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.C.setText(charSequence);
        D0();
    }

    public void setSuffixTextAppearance(int i) {
        androidx.core.widget.i.q(this.C, i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.C.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.j;
        if (editText != null) {
            u.m0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.U) {
            this.U = typeface;
            this.I0.k0(typeface);
            this.l.J(typeface);
            TextView textView = this.p;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void u0(boolean z) {
        v0(z, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) {
        int i2;
        int i3;
        int i4 = O0;
        super(com.google.android.material.theme.a.a.c(context, attributeSet, i, i4), attributeSet, i);
        this.l = new com.google.android.material.textfield.f(this);
        this.R = new Rect();
        this.S = new Rect();
        this.T = new RectF();
        this.g0 = new LinkedHashSet<>();
        this.h0 = 0;
        this.i0 = new SparseArray<>();
        this.k0 = new LinkedHashSet<>();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.I0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f7622f = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.g = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.h = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.i = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = b.d.a.d.m.a.f2623a;
        aVar.j0(timeInterpolator);
        aVar.g0(timeInterpolator);
        aVar.R(8388659);
        int[] iArr = l.V4;
        int i5 = l.o5;
        int i6 = l.m5;
        int i7 = l.B5;
        int i8 = l.G5;
        int i9 = l.K5;
        s0 s0VarI = o.i(context2, attributeSet, iArr, i, i4, i5, i6, i7, i8, i9);
        this.D = s0VarI.a(l.J5, true);
        setHint(s0VarI.p(l.Y4));
        this.K0 = s0VarI.a(l.I5, true);
        this.J0 = s0VarI.a(l.D5, true);
        this.I = b.d.a.d.b0.k.e(context2, attributeSet, i, i4).m();
        this.J = context2.getResources().getDimensionPixelOffset(b.d.a.d.d.X);
        this.L = s0VarI.e(l.b5, 0);
        this.N = s0VarI.f(l.i5, context2.getResources().getDimensionPixelSize(b.d.a.d.d.Y));
        this.O = s0VarI.f(l.j5, context2.getResources().getDimensionPixelSize(b.d.a.d.d.Z));
        this.M = this.N;
        float fD = s0VarI.d(l.f5, -1.0f);
        float fD2 = s0VarI.d(l.e5, -1.0f);
        float fD3 = s0VarI.d(l.c5, -1.0f);
        float fD4 = s0VarI.d(l.d5, -1.0f);
        b.d.a.d.b0.k.b bVarV = this.I.v();
        if (fD >= 0.0f) {
            bVarV.A(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.E(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.w(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.s(fD4);
        }
        this.I = bVarV.m();
        ColorStateList colorStateListB = b.d.a.d.y.c.b(context2, s0VarI, l.Z4);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.C0 = defaultColor;
            this.Q = defaultColor;
            if (colorStateListB.isStateful()) {
                this.D0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                i2 = 2;
                this.E0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.F0 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                i2 = 2;
                this.E0 = this.C0;
                ColorStateList colorStateListC = a.a.k.a.a.c(context2, b.d.a.d.c.g);
                this.D0 = colorStateListC.getColorForState(new int[]{-16842910}, -1);
                this.F0 = colorStateListC.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            i2 = 2;
            this.Q = 0;
            this.C0 = 0;
            this.D0 = 0;
            this.E0 = 0;
            this.F0 = 0;
        }
        int i10 = l.X4;
        if (s0VarI.s(i10)) {
            ColorStateList colorStateListC2 = s0VarI.c(i10);
            this.x0 = colorStateListC2;
            this.w0 = colorStateListC2;
        }
        int i11 = l.g5;
        ColorStateList colorStateListB2 = b.d.a.d.y.c.b(context2, s0VarI, i11);
        this.A0 = s0VarI.b(i11, 0);
        this.y0 = androidx.core.content.a.d(context2, b.d.a.d.c.h);
        this.G0 = androidx.core.content.a.d(context2, b.d.a.d.c.i);
        this.z0 = androidx.core.content.a.d(context2, b.d.a.d.c.j);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        int i12 = l.h5;
        if (s0VarI.s(i12)) {
            setBoxStrokeErrorColor(b.d.a.d.y.c.b(context2, s0VarI, i12));
        }
        if (s0VarI.n(i9, -1) != -1) {
            setHintTextAppearance(s0VarI.n(i9, 0));
        }
        int iN = s0VarI.n(i7, 0);
        CharSequence charSequenceP = s0VarI.p(l.w5);
        boolean zA = s0VarI.a(l.x5, false);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i13 = b.d.a.d.h.k;
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(i13, (ViewGroup) linearLayout2, false);
        this.u0 = checkableImageButton;
        checkableImageButton.setId(b.d.a.d.f.J);
        checkableImageButton.setVisibility(8);
        if (b.d.a.d.y.c.g(context2)) {
            a.h.l.h.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        int i14 = l.y5;
        if (s0VarI.s(i14)) {
            setErrorIconDrawable(s0VarI.g(i14));
        }
        int i15 = l.z5;
        if (s0VarI.s(i15)) {
            setErrorIconTintList(b.d.a.d.y.c.b(context2, s0VarI, i15));
        }
        int i16 = l.A5;
        if (s0VarI.s(i16)) {
            setErrorIconTintMode(p.e(s0VarI.k(i16, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(j.f2610f));
        u.w0(checkableImageButton, i2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iN2 = s0VarI.n(i8, 0);
        boolean zA2 = s0VarI.a(l.F5, false);
        CharSequence charSequenceP2 = s0VarI.p(l.E5);
        int iN3 = s0VarI.n(l.S5, 0);
        CharSequence charSequenceP3 = s0VarI.p(l.R5);
        int iN4 = s0VarI.n(l.V5, 0);
        CharSequence charSequenceP4 = s0VarI.p(l.U5);
        int iN5 = s0VarI.n(l.d6, 0);
        CharSequence charSequenceP5 = s0VarI.p(l.c6);
        boolean zA3 = s0VarI.a(l.k5, false);
        setCounterMaxLength(s0VarI.k(l.l5, -1));
        this.r = s0VarI.n(i5, 0);
        this.q = s0VarI.n(i6, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(b.d.a.d.h.l, (ViewGroup) this.g, false);
        this.V = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (b.d.a.d.y.c.g(context2)) {
            a.h.l.h.c((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        int i17 = l.Z5;
        if (s0VarI.s(i17)) {
            setStartIconDrawable(s0VarI.g(i17));
            int i18 = l.Y5;
            if (s0VarI.s(i18)) {
                setStartIconContentDescription(s0VarI.p(i18));
            }
            setStartIconCheckable(s0VarI.a(l.X5, true));
        }
        int i19 = l.a6;
        if (s0VarI.s(i19)) {
            setStartIconTintList(b.d.a.d.y.c.b(context2, s0VarI, i19));
        }
        int i20 = l.b6;
        if (s0VarI.s(i20)) {
            setStartIconTintMode(p.e(s0VarI.k(i20, -1), null));
        }
        setBoxBackgroundMode(s0VarI.k(l.a5, 0));
        this.j0 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i13, (ViewGroup) this.i, false);
        this.i.addView(this.j0);
        this.j0.setVisibility(8);
        if (b.d.a.d.y.c.g(context2)) {
            i3 = 0;
            a.h.l.h.d((ViewGroup.MarginLayoutParams) this.j0.getLayoutParams(), 0);
        } else {
            i3 = 0;
        }
        this.i0.append(-1, new com.google.android.material.textfield.b(this));
        this.i0.append(i3, new h(this));
        this.i0.append(1, new i(this));
        this.i0.append(2, new com.google.android.material.textfield.a(this));
        this.i0.append(3, new com.google.android.material.textfield.d(this));
        int i21 = l.t5;
        if (s0VarI.s(i21)) {
            setEndIconMode(s0VarI.k(i21, 0));
            int i22 = l.s5;
            if (s0VarI.s(i22)) {
                setEndIconDrawable(s0VarI.g(i22));
            }
            int i23 = l.r5;
            if (s0VarI.s(i23)) {
                setEndIconContentDescription(s0VarI.p(i23));
            }
            setEndIconCheckable(s0VarI.a(l.q5, true));
        } else {
            int i24 = l.O5;
            if (s0VarI.s(i24)) {
                setEndIconMode(s0VarI.a(i24, false) ? 1 : 0);
                setEndIconDrawable(s0VarI.g(l.N5));
                setEndIconContentDescription(s0VarI.p(l.M5));
                int i25 = l.P5;
                if (s0VarI.s(i25)) {
                    setEndIconTintList(b.d.a.d.y.c.b(context2, s0VarI, i25));
                }
                int i26 = l.Q5;
                if (s0VarI.s(i26)) {
                    setEndIconTintMode(p.e(s0VarI.k(i26, -1), null));
                }
            }
        }
        if (!s0VarI.s(l.O5)) {
            int i27 = l.u5;
            if (s0VarI.s(i27)) {
                setEndIconTintList(b.d.a.d.y.c.b(context2, s0VarI, i27));
            }
            int i28 = l.v5;
            if (s0VarI.s(i28)) {
                setEndIconTintMode(p.e(s0VarI.k(i28, -1), null));
            }
        }
        androidx.appcompat.widget.u uVar = new androidx.appcompat.widget.u(context2);
        this.A = uVar;
        uVar.setId(b.d.a.d.f.O);
        uVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        u.o0(uVar, 1);
        this.g.addView(this.V);
        this.g.addView(uVar);
        androidx.appcompat.widget.u uVar2 = new androidx.appcompat.widget.u(context2);
        this.C = uVar2;
        uVar2.setId(b.d.a.d.f.P);
        uVar2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        u.o0(uVar2, 1);
        this.h.addView(uVar2);
        this.h.addView(this.u0);
        this.h.addView(this.i);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceP2);
        setHelperTextTextAppearance(iN2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iN);
        setErrorContentDescription(charSequenceP);
        setCounterTextAppearance(this.r);
        setCounterOverflowTextAppearance(this.q);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        setPrefixText(charSequenceP4);
        setPrefixTextAppearance(iN4);
        setSuffixText(charSequenceP5);
        setSuffixTextAppearance(iN5);
        int i29 = l.C5;
        if (s0VarI.s(i29)) {
            setErrorTextColor(s0VarI.c(i29));
        }
        int i30 = l.H5;
        if (s0VarI.s(i30)) {
            setHelperTextColor(s0VarI.c(i30));
        }
        int i31 = l.L5;
        if (s0VarI.s(i31)) {
            setHintTextColor(s0VarI.c(i31));
        }
        int i32 = l.p5;
        if (s0VarI.s(i32)) {
            setCounterTextColor(s0VarI.c(i32));
        }
        int i33 = l.n5;
        if (s0VarI.s(i33)) {
            setCounterOverflowTextColor(s0VarI.c(i33));
        }
        int i34 = l.T5;
        if (s0VarI.s(i34)) {
            setPlaceholderTextColor(s0VarI.c(i34));
        }
        int i35 = l.W5;
        if (s0VarI.s(i35)) {
            setPrefixTextColor(s0VarI.c(i35));
        }
        int i36 = l.e6;
        if (s0VarI.s(i36)) {
            setSuffixTextColor(s0VarI.c(i36));
        }
        setCounterEnabled(zA3);
        setEnabled(s0VarI.a(l.W4, true));
        s0VarI.w();
        u.w0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            u.x0(this, 1);
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.j0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.j0.setImageDrawable(drawable);
        V();
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.V.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.V.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            Y();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.u0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.l.x());
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.j0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.j0.setImageDrawable(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
