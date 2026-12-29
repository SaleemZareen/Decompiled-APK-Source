package b.d.a.d.z;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import b.d.a.d.b0.g;
import b.d.a.d.b0.k;
import b.d.a.d.b0.n;

/* JADX INFO: compiled from: RippleDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements n, androidx.core.graphics.drawable.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f2679f;

    public a a() {
        this.f2679f = new b(this.f2679f);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f2679f;
        if (bVar.f2681b) {
            bVar.f2680a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2679f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2679f.f2680a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable mutate() {
        a();
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f2679f.f2680a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f2679f.f2680a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zE = b.d.a.d.z.b.e(iArr);
        b bVar = this.f2679f;
        if (bVar.f2681b == zE) {
            return zOnStateChange;
        }
        bVar.f2681b = zE;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f2679f.f2680a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2679f.f2680a.setColorFilter(colorFilter);
    }

    @Override // b.d.a.d.b0.n
    public void setShapeAppearanceModel(k kVar) {
        this.f2679f.f2680a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTint(int i) {
        this.f2679f.f2680a.setTint(i);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        this.f2679f.f2680a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2679f.f2680a.setTintMode(mode);
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }

    /* JADX INFO: compiled from: RippleDrawableCompat.java */
    static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f2680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f2681b;

        public b(g gVar) {
            this.f2680a = gVar;
            this.f2681b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f2680a = (g) bVar.f2680a.getConstantState().newDrawable();
            this.f2681b = bVar.f2681b;
        }
    }

    private a(b bVar) {
        this.f2679f = bVar;
    }
}
