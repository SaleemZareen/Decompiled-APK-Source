package a.u.a.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: VectorDrawableCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends a.u.a.a.h {
    static final PorterDuff.Mode o = PorterDuff.Mode.SRC_IN;
    private h g;
    private PorterDuffColorFilter h;
    private ColorFilter i;
    private boolean j;
    private boolean k;
    private final float[] l;
    private final Matrix m;
    private final Rect n;

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class b extends f {
        b() {
        }

        private void f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f776b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f775a = a.h.e.c.d(string2);
            }
            this.f777c = androidx.core.content.d.g.k(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // a.u.a.a.i.f
        public boolean c() {
            return true;
        }

        public void e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (androidx.core.content.d.g.r(xmlPullParser, "pathData")) {
                TypedArray typedArrayS = androidx.core.content.d.g.s(resources, theme, attributeSet, a.u.a.a.a.f752d);
                f(typedArrayS, xmlPullParser);
                typedArrayS.recycle();
            }
        }

        b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class e {
        private e() {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        g f786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorStateList f787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        PorterDuff.Mode f788d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f789e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Bitmap f790f;
        ColorStateList g;
        PorterDuff.Mode h;
        int i;
        boolean j;
        boolean k;
        Paint l;

        public h(h hVar) {
            this.f787c = null;
            this.f788d = i.o;
            if (hVar != null) {
                this.f785a = hVar.f785a;
                g gVar = new g(hVar.f786b);
                this.f786b = gVar;
                if (hVar.f786b.f783e != null) {
                    gVar.f783e = new Paint(hVar.f786b.f783e);
                }
                if (hVar.f786b.f782d != null) {
                    this.f786b.f782d = new Paint(hVar.f786b.f782d);
                }
                this.f787c = hVar.f787c;
                this.f788d = hVar.f788d;
                this.f789e = hVar.f789e;
            }
        }

        public boolean a(int i, int i2) {
            return i == this.f790f.getWidth() && i2 == this.f790f.getHeight();
        }

        public boolean b() {
            return !this.k && this.g == this.f787c && this.h == this.f788d && this.j == this.f789e && this.i == this.f786b.getRootAlpha();
        }

        public void c(int i, int i2) {
            if (this.f790f == null || !a(i, i2)) {
                this.f790f = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                this.k = true;
            }
        }

        public void d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f790f, (Rect) null, rect, e(colorFilter));
        }

        public Paint e(ColorFilter colorFilter) {
            if (!f() && colorFilter == null) {
                return null;
            }
            if (this.l == null) {
                Paint paint = new Paint();
                this.l = paint;
                paint.setFilterBitmap(true);
            }
            this.l.setAlpha(this.f786b.getRootAlpha());
            this.l.setColorFilter(colorFilter);
            return this.l;
        }

        public boolean f() {
            return this.f786b.getRootAlpha() < 255;
        }

        public boolean g() {
            return this.f786b.f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f785a;
        }

        public boolean h(int[] iArr) {
            boolean zG = this.f786b.g(iArr);
            this.k |= zG;
            return zG;
        }

        public void i() {
            this.g = this.f787c;
            this.h = this.f788d;
            this.i = this.f786b.getRootAlpha();
            this.j = this.f789e;
            this.k = false;
        }

        public void j(int i, int i2) {
            this.f790f.eraseColor(0);
            this.f786b.b(new Canvas(this.f790f), i, i2, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new i(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new i(this);
        }

        public h() {
            this.f787c = null;
            this.f788d = i.o;
            this.f786b = new g();
        }
    }

    i() {
        this.k = true;
        this.l = new float[9];
        this.m = new Matrix();
        this.n = new Rect();
        this.g = new h();
    }

    static int a(int i, float f2) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f2)) << 24);
    }

    public static i b(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            i iVar = new i();
            iVar.f766f = androidx.core.content.d.f.a(resources, i, theme);
            new C0038i(iVar.f766f.getConstantState());
            return iVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return c(resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("VectorDrawableCompat", "parser error", e3);
            return null;
        }
    }

    public static i c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        i iVar = new i();
        iVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return iVar;
    }

    private void e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.g;
        g gVar = hVar.f786b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if ("path".equals(name)) {
                    c cVar = new c();
                    cVar.g(resources, attributeSet, theme, xmlPullParser);
                    dVar.f770b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar.p.put(cVar.getPathName(), cVar);
                    }
                    z = false;
                    hVar.f785a = cVar.f778d | hVar.f785a;
                } else if ("clip-path".equals(name)) {
                    b bVar = new b();
                    bVar.e(resources, attributeSet, theme, xmlPullParser);
                    dVar.f770b.add(bVar);
                    if (bVar.getPathName() != null) {
                        gVar.p.put(bVar.getPathName(), bVar);
                    }
                    hVar.f785a = bVar.f778d | hVar.f785a;
                } else if ("group".equals(name)) {
                    d dVar2 = new d();
                    dVar2.c(resources, attributeSet, theme, xmlPullParser);
                    dVar.f770b.add(dVar2);
                    arrayDeque.push(dVar2);
                    if (dVar2.getGroupName() != null) {
                        gVar.p.put(dVar2.getGroupName(), dVar2);
                    }
                    hVar.f785a = dVar2.k | hVar.f785a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    private boolean f() {
        return Build.VERSION.SDK_INT >= 17 && isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1;
    }

    private static PorterDuff.Mode g(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    private void i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.g;
        g gVar = hVar.f786b;
        hVar.f788d = g(androidx.core.content.d.g.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListG = androidx.core.content.d.g.g(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListG != null) {
            hVar.f787c = colorStateListG;
        }
        hVar.f789e = androidx.core.content.d.g.e(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f789e);
        gVar.k = androidx.core.content.d.g.j(typedArray, xmlPullParser, "viewportWidth", 7, gVar.k);
        float fJ = androidx.core.content.d.g.j(typedArray, xmlPullParser, "viewportHeight", 8, gVar.l);
        gVar.l = fJ;
        if (gVar.k <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fJ <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.i = typedArray.getDimension(3, gVar.i);
        float dimension = typedArray.getDimension(2, gVar.j);
        gVar.j = dimension;
        if (gVar.i <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(androidx.core.content.d.g.j(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.n = string;
            gVar.p.put(string, gVar);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f766f;
        if (drawable == null) {
            return false;
        }
        androidx.core.graphics.drawable.a.b(drawable);
        return false;
    }

    Object d(String str) {
        return this.g.f786b.p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.n);
        if (this.n.width() <= 0 || this.n.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.i;
        if (colorFilter == null) {
            colorFilter = this.h;
        }
        canvas.getMatrix(this.m);
        this.m.getValues(this.l);
        float fAbs = Math.abs(this.l[0]);
        float fAbs2 = Math.abs(this.l[4]);
        float fAbs3 = Math.abs(this.l[1]);
        float fAbs4 = Math.abs(this.l[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.n.width() * fAbs);
        int iHeight = (int) (this.n.height() * fAbs2);
        int iMin = Math.min(RecyclerView.l.FLAG_MOVED, iWidth);
        int iMin2 = Math.min(RecyclerView.l.FLAG_MOVED, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.n;
        canvas.translate(rect.left, rect.top);
        if (f()) {
            canvas.translate(this.n.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.n.offsetTo(0, 0);
        this.g.c(iMin, iMin2);
        if (!this.k) {
            this.g.j(iMin, iMin2);
        } else if (!this.g.b()) {
            this.g.j(iMin, iMin2);
            this.g.i();
        }
        this.g.d(canvas, colorFilter, this.n);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f766f;
        return drawable != null ? androidx.core.graphics.drawable.a.d(drawable) : this.g.f786b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f766f;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.g.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f766f;
        return drawable != null ? androidx.core.graphics.drawable.a.e(drawable) : this.i;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f766f != null && Build.VERSION.SDK_INT >= 24) {
            return new C0038i(this.f766f.getConstantState());
        }
        this.g.f785a = getChangingConfigurations();
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f766f;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.g.f786b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f766f;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.g.f786b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    void h(boolean z) {
        this.k = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f766f;
        return drawable != null ? androidx.core.graphics.drawable.a.h(drawable) : this.g.f789e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f766f;
        if (drawable != null) {
            return drawable.isStateful();
        }
        return super.isStateful() || ((hVar = this.g) != null && (hVar.g() || ((colorStateList = this.g.f787c) != null && colorStateList.isStateful())));
    }

    PorterDuffColorFilter j(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.j && super.mutate() == this) {
            this.g = new h(this.g);
            this.j = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f766f;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z = false;
        h hVar = this.g;
        ColorStateList colorStateList = hVar.f787c;
        if (colorStateList != null && (mode = hVar.f788d) != null) {
            this.h = j(this.h, colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!hVar.g() || !hVar.h(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.g.f786b.getRootAlpha() != i) {
            this.g.f786b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.j(drawable, z);
        } else {
            this.g.f789e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTint(int i) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.n(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            return;
        }
        h hVar = this.g;
        if (hVar.f787c != colorStateList) {
            hVar.f787c = colorStateList;
            this.h = j(this.h, colorStateList, hVar.f788d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.b
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.p(drawable, mode);
            return;
        }
        h hVar = this.g;
        if (hVar.f788d != mode) {
            hVar.f788d = mode;
            this.h = j(this.h, hVar.f787c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f766f;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: a.u.a.a.i$i, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class C0038i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Drawable.ConstantState f791a;

        public C0038i(Drawable.ConstantState constantState) {
            this.f791a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f791a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f791a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            i iVar = new i();
            iVar.f766f = (VectorDrawable) this.f791a.newDrawable();
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            i iVar = new i();
            iVar.f766f = (VectorDrawable) this.f791a.newDrawable(resources);
            return iVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            i iVar = new i();
            iVar.f766f = (VectorDrawable) this.f791a.newDrawable(resources, theme);
            return iVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.i = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static abstract class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected a.h.e.c.b[] f775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f778d;

        public f() {
            super();
            this.f775a = null;
            this.f777c = 0;
        }

        public boolean c() {
            return false;
        }

        public void d(Path path) {
            path.reset();
            a.h.e.c.b[] bVarArr = this.f775a;
            if (bVarArr != null) {
                a.h.e.c.b.e(bVarArr, path);
            }
        }

        public a.h.e.c.b[] getPathData() {
            return this.f775a;
        }

        public String getPathName() {
            return this.f776b;
        }

        public void setPathData(a.h.e.c.b[] bVarArr) {
            if (a.h.e.c.b(this.f775a, bVarArr)) {
                a.h.e.c.j(this.f775a, bVarArr);
            } else {
                this.f775a = a.h.e.c.f(bVarArr);
            }
        }

        public f(f fVar) {
            super();
            this.f775a = null;
            this.f777c = 0;
            this.f776b = fVar.f776b;
            this.f778d = fVar.f778d;
            this.f775a = a.h.e.c.f(fVar.f775a);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f766f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.g;
        hVar.f786b = new g();
        TypedArray typedArrayS = androidx.core.content.d.g.s(resources, theme, attributeSet, a.u.a.a.a.f749a);
        i(typedArrayS, xmlPullParser, theme);
        typedArrayS.recycle();
        hVar.f785a = getChangingConfigurations();
        hVar.k = true;
        e(resources, xmlPullParser, attributeSet, theme);
        this.h = j(this.h, hVar.f787c, hVar.f788d);
    }

    i(h hVar) {
        this.k = true;
        this.l = new float[9];
        this.m = new Matrix();
        this.n = new Rect();
        this.g = hVar;
        this.h = j(this.h, hVar.f787c, hVar.f788d);
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f767e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        androidx.core.content.d.b f768f;
        float g;
        androidx.core.content.d.b h;
        float i;
        float j;
        float k;
        float l;
        float m;
        Paint.Cap n;
        Paint.Join o;
        float p;

        c() {
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
        }

        private Paint.Cap e(int i, Paint.Cap cap) {
            if (i == 0) {
                return Paint.Cap.BUTT;
            }
            if (i != 1) {
                return i != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        private Paint.Join f(int i, Paint.Join join) {
            if (i == 0) {
                return Paint.Join.MITER;
            }
            if (i != 1) {
                return i != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        private void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f767e = null;
            if (androidx.core.content.d.g.r(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f776b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f775a = a.h.e.c.d(string2);
                }
                this.h = androidx.core.content.d.g.i(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.j = androidx.core.content.d.g.j(typedArray, xmlPullParser, "fillAlpha", 12, this.j);
                this.n = e(androidx.core.content.d.g.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.n);
                this.o = f(androidx.core.content.d.g.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.o);
                this.p = androidx.core.content.d.g.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.p);
                this.f768f = androidx.core.content.d.g.i(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.i = androidx.core.content.d.g.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.i);
                this.g = androidx.core.content.d.g.j(typedArray, xmlPullParser, "strokeWidth", 4, this.g);
                this.l = androidx.core.content.d.g.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.l);
                this.m = androidx.core.content.d.g.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.m);
                this.k = androidx.core.content.d.g.j(typedArray, xmlPullParser, "trimPathStart", 5, this.k);
                this.f777c = androidx.core.content.d.g.k(typedArray, xmlPullParser, "fillType", 13, this.f777c);
            }
        }

        @Override // a.u.a.a.i.e
        public boolean a() {
            return this.h.i() || this.f768f.i();
        }

        @Override // a.u.a.a.i.e
        public boolean b(int[] iArr) {
            return this.f768f.j(iArr) | this.h.j(iArr);
        }

        public void g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayS = androidx.core.content.d.g.s(resources, theme, attributeSet, a.u.a.a.a.f751c);
            h(typedArrayS, xmlPullParser, theme);
            typedArrayS.recycle();
        }

        float getFillAlpha() {
            return this.j;
        }

        int getFillColor() {
            return this.h.e();
        }

        float getStrokeAlpha() {
            return this.i;
        }

        int getStrokeColor() {
            return this.f768f.e();
        }

        float getStrokeWidth() {
            return this.g;
        }

        float getTrimPathEnd() {
            return this.l;
        }

        float getTrimPathOffset() {
            return this.m;
        }

        float getTrimPathStart() {
            return this.k;
        }

        void setFillAlpha(float f2) {
            this.j = f2;
        }

        void setFillColor(int i) {
            this.h.k(i);
        }

        void setStrokeAlpha(float f2) {
            this.i = f2;
        }

        void setStrokeColor(int i) {
            this.f768f.k(i);
        }

        void setStrokeWidth(float f2) {
            this.g = f2;
        }

        void setTrimPathEnd(float f2) {
            this.l = f2;
        }

        void setTrimPathOffset(float f2) {
            this.m = f2;
        }

        void setTrimPathStart(float f2) {
            this.k = f2;
        }

        c(c cVar) {
            super(cVar);
            this.g = 0.0f;
            this.i = 1.0f;
            this.j = 1.0f;
            this.k = 0.0f;
            this.l = 1.0f;
            this.m = 0.0f;
            this.n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.p = 4.0f;
            this.f767e = cVar.f767e;
            this.f768f = cVar.f768f;
            this.g = cVar.g;
            this.i = cVar.i;
            this.h = cVar.h;
            this.f777c = cVar.f777c;
            this.j = cVar.j;
            this.k = cVar.k;
            this.l = cVar.l;
            this.m = cVar.m;
            this.n = cVar.n;
            this.o = cVar.o;
            this.p = cVar.p;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class g {
        private static final Matrix q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Path f779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Path f780b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Matrix f781c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Paint f782d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Paint f783e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private PathMeasure f784f;
        private int g;
        final d h;
        float i;
        float j;
        float k;
        float l;
        int m;
        String n;
        Boolean o;
        final a.e.a<String, Object> p;

        public g() {
            this.f781c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            this.p = new a.e.a<>();
            this.h = new d();
            this.f779a = new Path();
            this.f780b = new Path();
        }

        private static float a(float f2, float f3, float f4, float f5) {
            return (f2 * f5) - (f3 * f4);
        }

        private void c(d dVar, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            dVar.f769a.set(matrix);
            dVar.f769a.preConcat(dVar.j);
            canvas.save();
            for (int i3 = 0; i3 < dVar.f770b.size(); i3++) {
                e eVar = dVar.f770b.get(i3);
                if (eVar instanceof d) {
                    c((d) eVar, dVar.f769a, canvas, i, i2, colorFilter);
                } else if (eVar instanceof f) {
                    d(dVar, (f) eVar, canvas, i, i2, colorFilter);
                }
            }
            canvas.restore();
        }

        private void d(d dVar, f fVar, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            float f2 = i / this.k;
            float f3 = i2 / this.l;
            float fMin = Math.min(f2, f3);
            Matrix matrix = dVar.f769a;
            this.f781c.set(matrix);
            this.f781c.postScale(f2, f3);
            float fE = e(matrix);
            if (fE == 0.0f) {
                return;
            }
            fVar.d(this.f779a);
            Path path = this.f779a;
            this.f780b.reset();
            if (fVar.c()) {
                this.f780b.setFillType(fVar.f777c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f780b.addPath(path, this.f781c);
                canvas.clipPath(this.f780b);
                return;
            }
            c cVar = (c) fVar;
            float f4 = cVar.k;
            if (f4 != 0.0f || cVar.l != 1.0f) {
                float f5 = cVar.m;
                float f6 = (f4 + f5) % 1.0f;
                float f7 = (cVar.l + f5) % 1.0f;
                if (this.f784f == null) {
                    this.f784f = new PathMeasure();
                }
                this.f784f.setPath(this.f779a, false);
                float length = this.f784f.getLength();
                float f8 = f6 * length;
                float f9 = f7 * length;
                path.reset();
                if (f8 > f9) {
                    this.f784f.getSegment(f8, length, path, true);
                    this.f784f.getSegment(0.0f, f9, path, true);
                } else {
                    this.f784f.getSegment(f8, f9, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f780b.addPath(path, this.f781c);
            if (cVar.h.l()) {
                androidx.core.content.d.b bVar = cVar.h;
                if (this.f783e == null) {
                    Paint paint = new Paint(1);
                    this.f783e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f783e;
                if (bVar.h()) {
                    Shader shaderF = bVar.f();
                    shaderF.setLocalMatrix(this.f781c);
                    paint2.setShader(shaderF);
                    paint2.setAlpha(Math.round(cVar.j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(i.a(bVar.e(), cVar.j));
                }
                paint2.setColorFilter(colorFilter);
                this.f780b.setFillType(cVar.f777c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f780b, paint2);
            }
            if (cVar.f768f.l()) {
                androidx.core.content.d.b bVar2 = cVar.f768f;
                if (this.f782d == null) {
                    Paint paint3 = new Paint(1);
                    this.f782d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f782d;
                Paint.Join join = cVar.o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.p);
                if (bVar2.h()) {
                    Shader shaderF2 = bVar2.f();
                    shaderF2.setLocalMatrix(this.f781c);
                    paint4.setShader(shaderF2);
                    paint4.setAlpha(Math.round(cVar.i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(i.a(bVar2.e(), cVar.i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.g * fMin * fE);
                canvas.drawPath(this.f780b, paint4);
            }
        }

        private float e(Matrix matrix) {
            float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fA = a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            if (fMax > 0.0f) {
                return Math.abs(fA) / fMax;
            }
            return 0.0f;
        }

        public void b(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
            c(this.h, q, canvas, i, i2, colorFilter);
        }

        public boolean f() {
            if (this.o == null) {
                this.o = Boolean.valueOf(this.h.a());
            }
            return this.o.booleanValue();
        }

        public boolean g(int[] iArr) {
            return this.h.b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.m;
        }

        public void setAlpha(float f2) {
            setRootAlpha((int) (f2 * 255.0f));
        }

        public void setRootAlpha(int i) {
            this.m = i;
        }

        public g(g gVar) {
            this.f781c = new Matrix();
            this.i = 0.0f;
            this.j = 0.0f;
            this.k = 0.0f;
            this.l = 0.0f;
            this.m = 255;
            this.n = null;
            this.o = null;
            a.e.a<String, Object> aVar = new a.e.a<>();
            this.p = aVar;
            this.h = new d(gVar.h, aVar);
            this.f779a = new Path(gVar.f779a);
            this.f780b = new Path(gVar.f780b);
            this.i = gVar.i;
            this.j = gVar.j;
            this.k = gVar.k;
            this.l = gVar.l;
            this.g = gVar.g;
            this.m = gVar.m;
            this.n = gVar.n;
            String str = gVar.n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.o = gVar.o;
        }
    }

    /* JADX INFO: compiled from: VectorDrawableCompat.java */
    private static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<e> f770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f774f;
        private float g;
        private float h;
        private float i;
        final Matrix j;
        int k;
        private int[] l;
        private String m;

        public d(d dVar, a.e.a<String, Object> aVar) {
            f bVar;
            super();
            this.f769a = new Matrix();
            this.f770b = new ArrayList<>();
            this.f771c = 0.0f;
            this.f772d = 0.0f;
            this.f773e = 0.0f;
            this.f774f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            Matrix matrix = new Matrix();
            this.j = matrix;
            this.m = null;
            this.f771c = dVar.f771c;
            this.f772d = dVar.f772d;
            this.f773e = dVar.f773e;
            this.f774f = dVar.f774f;
            this.g = dVar.g;
            this.h = dVar.h;
            this.i = dVar.i;
            this.l = dVar.l;
            String str = dVar.m;
            this.m = str;
            this.k = dVar.k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.j);
            ArrayList<e> arrayList = dVar.f770b;
            for (int i = 0; i < arrayList.size(); i++) {
                e eVar = arrayList.get(i);
                if (eVar instanceof d) {
                    this.f770b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f770b.add(bVar);
                    String str2 = bVar.f776b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        private void d() {
            this.j.reset();
            this.j.postTranslate(-this.f772d, -this.f773e);
            this.j.postScale(this.f774f, this.g);
            this.j.postRotate(this.f771c, 0.0f, 0.0f);
            this.j.postTranslate(this.h + this.f772d, this.i + this.f773e);
        }

        private void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.l = null;
            this.f771c = androidx.core.content.d.g.j(typedArray, xmlPullParser, "rotation", 5, this.f771c);
            this.f772d = typedArray.getFloat(1, this.f772d);
            this.f773e = typedArray.getFloat(2, this.f773e);
            this.f774f = androidx.core.content.d.g.j(typedArray, xmlPullParser, "scaleX", 3, this.f774f);
            this.g = androidx.core.content.d.g.j(typedArray, xmlPullParser, "scaleY", 4, this.g);
            this.h = androidx.core.content.d.g.j(typedArray, xmlPullParser, "translateX", 6, this.h);
            this.i = androidx.core.content.d.g.j(typedArray, xmlPullParser, "translateY", 7, this.i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.m = string;
            }
            d();
        }

        @Override // a.u.a.a.i.e
        public boolean a() {
            for (int i = 0; i < this.f770b.size(); i++) {
                if (this.f770b.get(i).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // a.u.a.a.i.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i = 0; i < this.f770b.size(); i++) {
                zB |= this.f770b.get(i).b(iArr);
            }
            return zB;
        }

        public void c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayS = androidx.core.content.d.g.s(resources, theme, attributeSet, a.u.a.a.a.f750b);
            e(typedArrayS, xmlPullParser);
            typedArrayS.recycle();
        }

        public String getGroupName() {
            return this.m;
        }

        public Matrix getLocalMatrix() {
            return this.j;
        }

        public float getPivotX() {
            return this.f772d;
        }

        public float getPivotY() {
            return this.f773e;
        }

        public float getRotation() {
            return this.f771c;
        }

        public float getScaleX() {
            return this.f774f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.h;
        }

        public float getTranslateY() {
            return this.i;
        }

        public void setPivotX(float f2) {
            if (f2 != this.f772d) {
                this.f772d = f2;
                d();
            }
        }

        public void setPivotY(float f2) {
            if (f2 != this.f773e) {
                this.f773e = f2;
                d();
            }
        }

        public void setRotation(float f2) {
            if (f2 != this.f771c) {
                this.f771c = f2;
                d();
            }
        }

        public void setScaleX(float f2) {
            if (f2 != this.f774f) {
                this.f774f = f2;
                d();
            }
        }

        public void setScaleY(float f2) {
            if (f2 != this.g) {
                this.g = f2;
                d();
            }
        }

        public void setTranslateX(float f2) {
            if (f2 != this.h) {
                this.h = f2;
                d();
            }
        }

        public void setTranslateY(float f2) {
            if (f2 != this.i) {
                this.i = f2;
                d();
            }
        }

        public d() {
            super();
            this.f769a = new Matrix();
            this.f770b = new ArrayList<>();
            this.f771c = 0.0f;
            this.f772d = 0.0f;
            this.f773e = 0.0f;
            this.f774f = 1.0f;
            this.g = 1.0f;
            this.h = 0.0f;
            this.i = 0.0f;
            this.j = new Matrix();
            this.m = null;
        }
    }
}
