package b.d.a.d.o;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import b.d.a.d.b0.k;
import b.d.a.d.b0.n;

/* JADX INFO: compiled from: MaterialCardView.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends CardView implements Checkable, n {
    private static final int[] t = {R.attr.state_checkable};
    private static final int[] u = {R.attr.state_checked};
    private static final int[] v = {b.d.a.d.b.H};
    private final b o;
    private boolean p;
    private boolean q;
    private boolean r;
    private InterfaceC0087a s;

    /* JADX INFO: renamed from: b.d.a.d.o.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MaterialCardView.java */
    public interface InterfaceC0087a {
        void a(a aVar, boolean z);
    }

    private void g() {
        if (Build.VERSION.SDK_INT > 26) {
            this.o.a();
        }
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.o.b().getBounds());
        return rectF;
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.o.c();
    }

    public ColorStateList getCardForegroundColor() {
        return this.o.d();
    }

    float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.o.e();
    }

    public int getCheckedIconMargin() {
        return this.o.f();
    }

    public int getCheckedIconSize() {
        return this.o.g();
    }

    public ColorStateList getCheckedIconTint() {
        return this.o.h();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.o.p().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.o.p().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.o.p().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.o.p().top;
    }

    public float getProgress() {
        return this.o.j();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.o.i();
    }

    public ColorStateList getRippleColor() {
        return this.o.k();
    }

    public k getShapeAppearanceModel() {
        return this.o.l();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.o.m();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.o.n();
    }

    public int getStrokeWidth() {
        return this.o.o();
    }

    public boolean h() {
        b bVar = this.o;
        return bVar != null && bVar.r();
    }

    public boolean i() {
        return this.r;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.q;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o.b();
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 3);
        if (h()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, t);
        }
        if (isChecked()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, u);
        }
        if (i()) {
            FrameLayout.mergeDrawableStates(iArrOnCreateDrawableState, v);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(h());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.o.s(getMeasuredWidth(), getMeasuredHeight());
        throw null;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.p) {
            if (!this.o.q()) {
                Log.i("MaterialCardView", "Setting a custom background is not supported.");
                this.o.t(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i) {
        this.o.u(ColorStateList.valueOf(i));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f2) {
        super.setCardElevation(f2);
        this.o.J();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.o.v(colorStateList);
    }

    public void setCheckable(boolean z) {
        this.o.w(z);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.q != z) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.o.x(drawable);
    }

    public void setCheckedIconMargin(int i) {
        this.o.y(i);
    }

    public void setCheckedIconMarginResource(int i) {
        if (i != -1) {
            this.o.y(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconResource(int i) {
        this.o.x(a.a.k.a.a.d(getContext(), i));
        throw null;
    }

    public void setCheckedIconSize(int i) {
        this.o.z(i);
    }

    public void setCheckedIconSizeResource(int i) {
        if (i != 0) {
            this.o.z(getResources().getDimensionPixelSize(i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.o.A(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        b bVar = this.o;
        if (bVar != null) {
            bVar.H();
        }
    }

    public void setDragged(boolean z) {
        if (this.r != z) {
            this.r = z;
            refreshDrawableState();
            g();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f2) {
        super.setMaxCardElevation(f2);
        this.o.K();
    }

    public void setOnCheckedChangeListener(InterfaceC0087a interfaceC0087a) {
        this.s = interfaceC0087a;
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z) {
        super.setPreventCornerOverlap(z);
        this.o.K();
        this.o.I();
    }

    public void setProgress(float f2) {
        this.o.C(f2);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f2) {
        super.setRadius(f2);
        this.o.B(f2);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.o.D(colorStateList);
    }

    public void setRippleColorResource(int i) {
        this.o.D(a.a.k.a.a.c(getContext(), i));
        throw null;
    }

    @Override // b.d.a.d.b0.n
    public void setShapeAppearanceModel(k kVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            setClipToOutline(kVar.u(getBoundsAsRectF()));
        }
        this.o.E(kVar);
        throw null;
    }

    public void setStrokeColor(int i) {
        this.o.F(ColorStateList.valueOf(i));
    }

    public void setStrokeWidth(int i) {
        this.o.G(i);
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z) {
        super.setUseCompatPadding(z);
        this.o.K();
        this.o.I();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (h() && isEnabled()) {
            this.q = !this.q;
            refreshDrawableState();
            g();
            InterfaceC0087a interfaceC0087a = this.s;
            if (interfaceC0087a != null) {
                interfaceC0087a.a(this, this.q);
            }
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.o.u(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.o.F(colorStateList);
    }
}
