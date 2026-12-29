package b.d.a.d.b0;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements androidx.core.graphics.drawable.b, n {
    private static final String B = g.class.getSimpleName();
    private static final Paint C = new Paint(1);
    private boolean A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f2516f;
    private final m.g[] g;
    private final m.g[] h;
    private final BitSet i;
    private boolean j;
    private final Matrix k;
    private final Path l;
    private final Path m;
    private final RectF n;
    private final RectF o;
    private final Region p;
    private final Region q;
    private k r;
    private final Paint s;
    private final Paint t;
    private final b.d.a.d.a0.a u;
    private final l.b v;
    private final l w;
    private PorterDuffColorFilter x;
    private PorterDuffColorFilter y;
    private final RectF z;

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class a implements l.b {
        a() {
        }

        @Override // b.d.a.d.b0.l.b
        public void a(m mVar, Matrix matrix, int i) {
            g.this.i.set(i + 4, mVar.e());
            g.this.h[i] = mVar.f(matrix);
        }

        @Override // b.d.a.d.b0.l.b
        public void b(m mVar, Matrix matrix, int i) {
            g.this.i.set(i, mVar.e());
            g.this.g[i] = mVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f2518a;

        b(g gVar, float f2) {
            this.f2518a = f2;
        }

        @Override // b.d.a.d.b0.k.c
        public b.d.a.d.b0.c a(b.d.a.d.b0.c cVar) {
            return cVar instanceof i ? cVar : new b.d.a.d.b0.b(this.f2518a, cVar);
        }
    }

    /* synthetic */ g(c cVar, a aVar) {
        this(cVar);
    }

    private float D() {
        if (L()) {
            return this.t.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean J() {
        c cVar = this.f2516f;
        int i = cVar.q;
        return i != 1 && cVar.r > 0 && (i == 2 || T());
    }

    private boolean K() {
        Paint.Style style = this.f2516f.v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean L() {
        Paint.Style style = this.f2516f.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.t.getStrokeWidth() > 0.0f;
    }

    private void N() {
        super.invalidateSelf();
    }

    private void Q(Canvas canvas) {
        if (J()) {
            canvas.save();
            S(canvas);
            if (!this.A) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.z.width() - getBounds().width());
            int iHeight = (int) (this.z.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.z.width()) + (this.f2516f.r * 2) + iWidth, ((int) this.z.height()) + (this.f2516f.r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f2 = (getBounds().left - this.f2516f.r) - iWidth;
            float f3 = (getBounds().top - this.f2516f.r) - iHeight;
            canvas2.translate(-f2, -f3);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f2, f3, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int R(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private void S(Canvas canvas) {
        int iZ = z();
        int iA = A();
        if (Build.VERSION.SDK_INT < 21 && this.A) {
            Rect clipBounds = canvas.getClipBounds();
            int i = this.f2516f.r;
            clipBounds.inset(-i, -i);
            clipBounds.offset(iZ, iA);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(iZ, iA);
    }

    private PorterDuffColorFilter f(Paint paint, boolean z) {
        int color;
        int iL;
        if (!z || (iL = l((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f2516f.j != 1.0f) {
            this.k.reset();
            Matrix matrix = this.k;
            float f2 = this.f2516f.j;
            matrix.setScale(f2, f2, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.k);
        }
        path.computeBounds(this.z, true);
    }

    private boolean h0(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f2516f.f2522d == null || color2 == (colorForState2 = this.f2516f.f2522d.getColorForState(iArr, (color2 = this.s.getColor())))) {
            z = false;
        } else {
            this.s.setColor(colorForState2);
            z = true;
        }
        if (this.f2516f.f2523e == null || color == (colorForState = this.f2516f.f2523e.getColorForState(iArr, (color = this.t.getColor())))) {
            return z;
        }
        this.t.setColor(colorForState);
        return true;
    }

    private void i() {
        k kVarY = C().y(new b(this, -D()));
        this.r = kVarY;
        this.w.d(kVarY, this.f2516f.k, v(), this.m);
    }

    private boolean i0() {
        PorterDuffColorFilter porterDuffColorFilter = this.x;
        PorterDuffColorFilter porterDuffColorFilter2 = this.y;
        c cVar = this.f2516f;
        this.x = k(cVar.g, cVar.h, this.s, true);
        c cVar2 = this.f2516f;
        this.y = k(cVar2.f2524f, cVar2.h, this.t, false);
        c cVar3 = this.f2516f;
        if (cVar3.u) {
            this.u.d(cVar3.g.getColorForState(getState(), 0));
        }
        return (a.h.k.c.a(porterDuffColorFilter, this.x) && a.h.k.c.a(porterDuffColorFilter2, this.y)) ? false : true;
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = l(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private void j0() {
        float fI = I();
        this.f2516f.r = (int) Math.ceil(0.75f * fI);
        this.f2516f.s = (int) Math.ceil(fI * 0.25f);
        i0();
        N();
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? f(paint, z) : j(colorStateList, mode, z);
    }

    public static g m(Context context, float f2) {
        int iC = b.d.a.d.r.a.c(context, b.d.a.d.b.n, g.class.getSimpleName());
        g gVar = new g();
        gVar.M(context);
        gVar.X(ColorStateList.valueOf(iC));
        gVar.W(f2);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.i.cardinality() > 0) {
            Log.w(B, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f2516f.s != 0) {
            canvas.drawPath(this.l, this.u.c());
        }
        for (int i = 0; i < 4; i++) {
            this.g[i].b(this.u, this.f2516f.r, canvas);
            this.h[i].b(this.u, this.f2516f.r, canvas);
        }
        if (this.A) {
            int iZ = z();
            int iA = A();
            canvas.translate(-iZ, -iA);
            canvas.drawPath(this.l, C);
            canvas.translate(iZ, iA);
        }
    }

    private void o(Canvas canvas) {
        q(canvas, this.s, this.l, this.f2516f.f2519a, u());
    }

    private void q(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f2516f.k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private void r(Canvas canvas) {
        q(canvas, this.t, this.m, this.r, v());
    }

    private RectF v() {
        this.o.set(u());
        float fD = D();
        this.o.inset(fD, fD);
        return this.o;
    }

    public int A() {
        c cVar = this.f2516f;
        double d2 = cVar.s;
        double dCos = Math.cos(Math.toRadians(cVar.t));
        Double.isNaN(d2);
        return (int) (d2 * dCos);
    }

    public int B() {
        return this.f2516f.r;
    }

    public k C() {
        return this.f2516f.f2519a;
    }

    public ColorStateList E() {
        return this.f2516f.g;
    }

    public float F() {
        return this.f2516f.f2519a.r().a(u());
    }

    public float G() {
        return this.f2516f.f2519a.t().a(u());
    }

    public float H() {
        return this.f2516f.p;
    }

    public float I() {
        return w() + H();
    }

    public void M(Context context) {
        this.f2516f.f2520b = new b.d.a.d.u.a(context);
        j0();
    }

    public boolean O() {
        b.d.a.d.u.a aVar = this.f2516f.f2520b;
        return aVar != null && aVar.d();
    }

    public boolean P() {
        return this.f2516f.f2519a.u(u());
    }

    public boolean T() {
        int i = Build.VERSION.SDK_INT;
        return i < 21 || !(P() || this.l.isConvex() || i >= 29);
    }

    public void U(float f2) {
        setShapeAppearanceModel(this.f2516f.f2519a.w(f2));
    }

    public void V(b.d.a.d.b0.c cVar) {
        setShapeAppearanceModel(this.f2516f.f2519a.x(cVar));
    }

    public void W(float f2) {
        c cVar = this.f2516f;
        if (cVar.o != f2) {
            cVar.o = f2;
            j0();
        }
    }

    public void X(ColorStateList colorStateList) {
        c cVar = this.f2516f;
        if (cVar.f2522d != colorStateList) {
            cVar.f2522d = colorStateList;
            onStateChange(getState());
        }
    }

    public void Y(float f2) {
        c cVar = this.f2516f;
        if (cVar.k != f2) {
            cVar.k = f2;
            this.j = true;
            invalidateSelf();
        }
    }

    public void Z(int i, int i2, int i3, int i4) {
        c cVar = this.f2516f;
        if (cVar.i == null) {
            cVar.i = new Rect();
        }
        this.f2516f.i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    public void a0(float f2) {
        c cVar = this.f2516f;
        if (cVar.n != f2) {
            cVar.n = f2;
            j0();
        }
    }

    public void b0(int i) {
        this.u.d(i);
        this.f2516f.u = false;
        N();
    }

    public void c0(int i) {
        c cVar = this.f2516f;
        if (cVar.t != i) {
            cVar.t = i;
            N();
        }
    }

    public void d0(float f2, int i) {
        g0(f2);
        f0(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.s.setColorFilter(this.x);
        int alpha = this.s.getAlpha();
        this.s.setAlpha(R(alpha, this.f2516f.m));
        this.t.setColorFilter(this.y);
        this.t.setStrokeWidth(this.f2516f.l);
        int alpha2 = this.t.getAlpha();
        this.t.setAlpha(R(alpha2, this.f2516f.m));
        if (this.j) {
            i();
            g(u(), this.l);
            this.j = false;
        }
        Q(canvas);
        if (K()) {
            o(canvas);
        }
        if (L()) {
            r(canvas);
        }
        this.s.setAlpha(alpha);
        this.t.setAlpha(alpha2);
    }

    public void e0(float f2, ColorStateList colorStateList) {
        g0(f2);
        f0(colorStateList);
    }

    public void f0(ColorStateList colorStateList) {
        c cVar = this.f2516f;
        if (cVar.f2523e != colorStateList) {
            cVar.f2523e = colorStateList;
            onStateChange(getState());
        }
    }

    public void g0(float f2) {
        this.f2516f.l = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2516f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f2516f.q == 2) {
            return;
        }
        if (P()) {
            outline.setRoundRect(getBounds(), F() * this.f2516f.k);
            return;
        }
        g(u(), this.l);
        if (this.l.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.l);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f2516f.i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.p.set(getBounds());
        g(u(), this.l);
        this.q.setPath(this.l, this.p);
        this.p.op(this.q, Region.Op.DIFFERENCE);
        return this.p;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.w;
        c cVar = this.f2516f;
        lVar.e(cVar.f2519a, cVar.k, rectF, this.v, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.j = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f2516f.g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f2516f.f2524f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f2516f.f2523e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f2516f.f2522d) != null && colorStateList4.isStateful())));
    }

    protected int l(int i) {
        float fI = I() + y();
        b.d.a.d.u.a aVar = this.f2516f.f2520b;
        return aVar != null ? aVar.c(i, fI) : i;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f2516f = new c(this.f2516f);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.j = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z = h0(iArr) || i0();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    protected void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f2516f.f2519a, rectF);
    }

    public float s() {
        return this.f2516f.f2519a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        c cVar = this.f2516f;
        if (cVar.m != i) {
            cVar.m = i;
            N();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2516f.f2521c = colorFilter;
        N();
    }

    @Override // b.d.a.d.b0.n
    public void setShapeAppearanceModel(k kVar) {
        this.f2516f.f2519a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        this.f2516f.g = colorStateList;
        i0();
        N();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f2516f;
        if (cVar.h != mode) {
            cVar.h = mode;
            i0();
            N();
        }
    }

    public float t() {
        return this.f2516f.f2519a.l().a(u());
    }

    protected RectF u() {
        this.n.set(getBounds());
        return this.n;
    }

    public float w() {
        return this.f2516f.o;
    }

    public ColorStateList x() {
        return this.f2516f.f2522d;
    }

    public float y() {
        return this.f2516f.n;
    }

    public int z() {
        c cVar = this.f2516f;
        double d2 = cVar.s;
        double dSin = Math.sin(Math.toRadians(cVar.t));
        Double.isNaN(d2);
        return (int) (d2 * dSin);
    }

    public g() {
        this(new k());
    }

    public g(Context context, AttributeSet attributeSet, int i, int i2) {
        this(k.e(context, attributeSet, i, i2).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    private g(c cVar) {
        this.g = new m.g[4];
        this.h = new m.g[4];
        this.i = new BitSet(8);
        this.k = new Matrix();
        this.l = new Path();
        this.m = new Path();
        this.n = new RectF();
        this.o = new RectF();
        this.p = new Region();
        this.q = new Region();
        Paint paint = new Paint(1);
        this.s = paint;
        Paint paint2 = new Paint(1);
        this.t = paint2;
        this.u = new b.d.a.d.a0.a();
        this.w = Looper.getMainLooper().getThread() == Thread.currentThread() ? l.k() : new l();
        this.z = new RectF();
        this.A = true;
        this.f2516f = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = C;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        i0();
        h0(getState());
        this.v = new a();
    }

    /* JADX INFO: compiled from: MaterialShapeDrawable.java */
    static final class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f2519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b.d.a.d.u.a f2520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f2521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f2522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f2523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f2524f;
        public ColorStateList g;
        public PorterDuff.Mode h;
        public Rect i;
        public float j;
        public float k;
        public float l;
        public int m;
        public float n;
        public float o;
        public float p;
        public int q;
        public int r;
        public int s;
        public int t;
        public boolean u;
        public Paint.Style v;

        public c(k kVar, b.d.a.d.u.a aVar) {
            this.f2522d = null;
            this.f2523e = null;
            this.f2524f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f2519a = kVar;
            this.f2520b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this, null);
            gVar.j = true;
            return gVar;
        }

        public c(c cVar) {
            this.f2522d = null;
            this.f2523e = null;
            this.f2524f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.f2519a = cVar.f2519a;
            this.f2520b = cVar.f2520b;
            this.l = cVar.l;
            this.f2521c = cVar.f2521c;
            this.f2522d = cVar.f2522d;
            this.f2523e = cVar.f2523e;
            this.h = cVar.h;
            this.g = cVar.g;
            this.m = cVar.m;
            this.j = cVar.j;
            this.s = cVar.s;
            this.q = cVar.q;
            this.u = cVar.u;
            this.k = cVar.k;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
            this.r = cVar.r;
            this.t = cVar.t;
            this.f2524f = cVar.f2524f;
            this.v = cVar.v;
            if (cVar.i != null) {
                this.i = new Rect(cVar.i);
            }
        }
    }
}
