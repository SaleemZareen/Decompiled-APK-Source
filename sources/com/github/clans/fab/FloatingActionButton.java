package com.github.clans.fab;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
public class FloatingActionButton extends ImageButton {
    private static final Xfermode d0 = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
    private int A;
    private int B;
    private boolean C;
    private float D;
    private float E;
    private boolean F;
    private RectF G;
    private Paint H;
    private Paint I;
    private boolean J;
    private long K;
    private float L;
    private long M;
    private double N;
    private boolean O;
    private int P;
    private float Q;
    private float R;
    private float S;
    private int T;
    private boolean U;
    private boolean V;
    private boolean W;
    private int a0;
    private boolean b0;
    GestureDetector c0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f4341f;
    boolean g;
    int h;
    int i;
    int j;
    int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private Drawable p;
    private int q;
    private Animation r;
    private Animation s;
    private String t;
    private View.OnClickListener u;
    private Drawable v;
    private boolean w;
    private boolean x;
    private boolean y;
    private int z;

    static class ProgressSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<ProgressSavedState> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f4342f;
        float g;
        float h;
        int i;
        int j;
        int k;
        int l;
        boolean m;
        boolean n;
        boolean o;
        boolean p;
        boolean q;
        boolean r;
        boolean s;

        static class a implements Parcelable.Creator<ProgressSavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ProgressSavedState createFromParcel(Parcel parcel) {
                return new ProgressSavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ProgressSavedState[] newArray(int i) {
                return new ProgressSavedState[i];
            }
        }

        /* synthetic */ ProgressSavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.f4342f);
            parcel.writeFloat(this.g);
            parcel.writeInt(this.m ? 1 : 0);
            parcel.writeFloat(this.h);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeInt(this.n ? 1 : 0);
            parcel.writeInt(this.o ? 1 : 0);
            parcel.writeInt(this.p ? 1 : 0);
            parcel.writeInt(this.q ? 1 : 0);
            parcel.writeInt(this.r ? 1 : 0);
            parcel.writeInt(this.s ? 1 : 0);
        }

        ProgressSavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private ProgressSavedState(Parcel parcel) {
            super(parcel);
            this.f4342f = parcel.readFloat();
            this.g = parcel.readFloat();
            this.m = parcel.readInt() != 0;
            this.h = parcel.readFloat();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.n = parcel.readInt() != 0;
            this.o = parcel.readInt() != 0;
            this.p = parcel.readInt() != 0;
            this.q = parcel.readInt() != 0;
            this.r = parcel.readInt() != 0;
            this.s = parcel.readInt() != 0;
        }
    }

    class a extends ViewOutlineProvider {
        a(FloatingActionButton floatingActionButton) {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    class b extends GestureDetector.SimpleOnGestureListener {
        b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            com.github.clans.fab.a aVar = (com.github.clans.fab.a) FloatingActionButton.this.getTag(com.github.clans.fab.e.f4381a);
            if (aVar != null) {
                aVar.s();
            }
            FloatingActionButton.this.z();
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            com.github.clans.fab.a aVar = (com.github.clans.fab.a) FloatingActionButton.this.getTag(com.github.clans.fab.e.f4381a);
            if (aVar != null) {
                aVar.t();
            }
            FloatingActionButton.this.A();
            return super.onSingleTapUp(motionEvent);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FloatingActionButton.this.u != null) {
                FloatingActionButton.this.u.onClick(FloatingActionButton.this);
            }
        }
    }

    private class d extends ShapeDrawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4346b;

        /* synthetic */ d(FloatingActionButton floatingActionButton, Shape shape, a aVar) {
            this(shape);
        }

        @Override // android.graphics.drawable.ShapeDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            setBounds(this.f4345a, this.f4346b, FloatingActionButton.this.o() - this.f4345a, FloatingActionButton.this.n() - this.f4346b);
            super.draw(canvas);
        }

        private d(Shape shape) {
            super(shape);
            this.f4345a = FloatingActionButton.this.t() ? FloatingActionButton.this.i + Math.abs(FloatingActionButton.this.j) : 0;
            this.f4346b = FloatingActionButton.this.t() ? Math.abs(FloatingActionButton.this.k) + FloatingActionButton.this.i : 0;
            if (FloatingActionButton.this.y) {
                this.f4345a += FloatingActionButton.this.z;
                this.f4346b += FloatingActionButton.this.z;
            }
        }
    }

    private class e extends Drawable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Paint f4348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Paint f4349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f4350c;

        /* synthetic */ e(FloatingActionButton floatingActionButton, a aVar) {
            this();
        }

        private void a() {
            FloatingActionButton.this.setLayerType(1, null);
            this.f4348a.setStyle(Paint.Style.FILL);
            this.f4348a.setColor(FloatingActionButton.this.l);
            this.f4349b.setXfermode(FloatingActionButton.d0);
            if (!FloatingActionButton.this.isInEditMode()) {
                Paint paint = this.f4348a;
                FloatingActionButton floatingActionButton = FloatingActionButton.this;
                paint.setShadowLayer(floatingActionButton.i, floatingActionButton.j, floatingActionButton.k, floatingActionButton.h);
            }
            this.f4350c = FloatingActionButton.this.getCircleSize() / 2;
            if (FloatingActionButton.this.y && FloatingActionButton.this.b0) {
                this.f4350c += FloatingActionButton.this.z;
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawCircle(FloatingActionButton.this.l(), FloatingActionButton.this.m(), this.f4350c, this.f4348a);
            canvas.drawCircle(FloatingActionButton.this.l(), FloatingActionButton.this.m(), this.f4350c, this.f4349b);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }

        private e() {
            this.f4348a = new Paint(1);
            this.f4349b = new Paint(1);
            a();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private void D() {
        if (this.F) {
            return;
        }
        if (this.D == -1.0f) {
            this.D = getX();
        }
        if (this.E == -1.0f) {
            this.E = getY();
        }
        this.F = true;
    }

    private void G() {
        this.H.setColor(this.B);
        this.H.setStyle(Paint.Style.STROKE);
        this.H.setStrokeWidth(this.z);
        this.I.setColor(this.A);
        this.I.setStyle(Paint.Style.STROKE);
        this.I.setStrokeWidth(this.z);
    }

    private void H() {
        int shadowX = t() ? getShadowX() : 0;
        int shadowY = t() ? getShadowY() : 0;
        int i = this.z;
        this.G = new RectF((i / 2) + shadowX, (i / 2) + shadowY, (o() - shadowX) - (this.z / 2), (n() - shadowY) - (this.z / 2));
    }

    private void K() {
        float x;
        float y;
        if (this.y) {
            x = this.D > getX() ? getX() + this.z : getX() - this.z;
            y = this.E > getY() ? getY() + this.z : getY() - this.z;
        } else {
            x = this.D;
            y = this.E;
        }
        setX(x);
        setY(y);
    }

    private void L(long j) {
        long j2 = this.M;
        if (j2 < 200) {
            this.M = j2 + j;
            return;
        }
        double d2 = this.N;
        double d3 = j;
        Double.isNaN(d3);
        double d4 = d2 + d3;
        this.N = d4;
        if (d4 > 500.0d) {
            this.N = d4 - 500.0d;
            this.M = 0L;
            this.O = !this.O;
        }
        float fCos = (((float) Math.cos(((this.N / 500.0d) + 1.0d) * 3.141592653589793d)) / 2.0f) + 0.5f;
        float f2 = 270 - this.P;
        if (this.O) {
            this.Q = fCos * f2;
            return;
        }
        float f3 = f2 * (1.0f - fCos);
        this.R += this.Q - f3;
        this.Q = f3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCircleSize() {
        return getResources().getDimensionPixelSize(this.f4341f == 0 ? com.github.clans.fab.c.f4378b : com.github.clans.fab.c.f4377a);
    }

    private int getShadowX() {
        return this.i + Math.abs(this.j);
    }

    private int getShadowY() {
        return this.i + Math.abs(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float l() {
        return getMeasuredWidth() / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float m() {
        return getMeasuredHeight() / 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n() {
        int circleSize = getCircleSize() + p();
        return this.y ? circleSize + (this.z * 2) : circleSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o() {
        int circleSize = getCircleSize() + q();
        return this.y ? circleSize + (this.z * 2) : circleSize;
    }

    private Drawable r(int i) {
        d dVar = new d(this, new OvalShape(), null);
        dVar.getPaint().setColor(i);
        return dVar;
    }

    @TargetApi(21)
    private Drawable s() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, r(this.n));
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, r(this.m));
        stateListDrawable.addState(new int[0], r(this.l));
        if (!g.c()) {
            this.v = stateListDrawable;
            return stateListDrawable;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(new ColorStateList(new int[][]{new int[0]}, new int[]{this.o}), stateListDrawable, null);
        setOutlineProvider(new a(this));
        setClipToOutline(true);
        this.v = rippleDrawable;
        return rippleDrawable;
    }

    @TargetApi(16)
    private void setBackgroundCompat(Drawable drawable) {
        if (g.b()) {
            setBackground(drawable);
        } else {
            setBackgroundDrawable(drawable);
        }
    }

    private void v(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.f4382a, i, 0);
        this.l = typedArrayObtainStyledAttributes.getColor(f.f4384c, -2473162);
        this.m = typedArrayObtainStyledAttributes.getColor(f.f4385d, -1617853);
        this.n = typedArrayObtainStyledAttributes.getColor(f.f4383b, -5592406);
        this.o = typedArrayObtainStyledAttributes.getColor(f.f4386e, -1711276033);
        this.g = typedArrayObtainStyledAttributes.getBoolean(f.t, true);
        this.h = typedArrayObtainStyledAttributes.getColor(f.o, 1711276032);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelSize(f.p, this.i);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(f.q, this.j);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelSize(f.r, this.k);
        this.f4341f = typedArrayObtainStyledAttributes.getInt(f.u, 0);
        this.t = typedArrayObtainStyledAttributes.getString(f.h);
        this.V = typedArrayObtainStyledAttributes.getBoolean(f.l, false);
        this.A = typedArrayObtainStyledAttributes.getColor(f.k, -16738680);
        this.B = typedArrayObtainStyledAttributes.getColor(f.j, 1291845632);
        this.a0 = typedArrayObtainStyledAttributes.getInt(f.m, this.a0);
        this.b0 = typedArrayObtainStyledAttributes.getBoolean(f.n, true);
        int i2 = f.i;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            this.T = typedArrayObtainStyledAttributes.getInt(i2, 0);
            this.W = true;
        }
        int i3 = f.f4387f;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(i3, 0);
            if (isInEditMode()) {
                setElevation(dimensionPixelOffset);
            } else {
                setElevationCompat(dimensionPixelOffset);
            }
        }
        x(typedArrayObtainStyledAttributes);
        w(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        if (isInEditMode()) {
            if (this.V) {
                setIndeterminate(true);
            } else if (this.W) {
                D();
                F(this.T, false);
            }
        }
        setClickable(true);
    }

    private void w(TypedArray typedArray) {
        this.s = AnimationUtils.loadAnimation(getContext(), typedArray.getResourceId(f.g, com.github.clans.fab.b.f4371a));
    }

    private void x(TypedArray typedArray) {
        this.r = AnimationUtils.loadAnimation(getContext(), typedArray.getResourceId(f.s, com.github.clans.fab.b.f4372b));
    }

    @TargetApi(21)
    void A() {
        Drawable drawable = this.v;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[]{R.attr.state_enabled});
        } else if (g.c()) {
            RippleDrawable rippleDrawable = (RippleDrawable) this.v;
            rippleDrawable.setState(new int[]{R.attr.state_enabled});
            rippleDrawable.setHotspot(l(), m());
            rippleDrawable.setVisible(true, true);
        }
    }

    void B() {
        this.r.cancel();
        startAnimation(this.s);
    }

    void C() {
        this.s.cancel();
        startAnimation(this.r);
    }

    void E(int i, int i2, int i3) {
        this.l = i;
        this.m = i2;
        this.o = i3;
    }

    public synchronized void F(int i, boolean z) {
        if (this.J) {
            return;
        }
        this.T = i;
        this.U = z;
        if (!this.F) {
            this.W = true;
            return;
        }
        this.y = true;
        this.C = true;
        H();
        D();
        J();
        if (i < 0) {
            i = 0;
        } else {
            int i2 = this.a0;
            if (i > i2) {
                i = i2;
            }
        }
        float f2 = i;
        if (f2 == this.S) {
            return;
        }
        int i3 = this.a0;
        this.S = i3 > 0 ? (f2 / i3) * 360.0f : 0.0f;
        this.K = SystemClock.uptimeMillis();
        if (!z) {
            this.R = this.S;
        }
        invalidate();
    }

    public void I(boolean z) {
        if (y()) {
            if (z) {
                C();
            }
            super.setVisibility(0);
        }
    }

    void J() {
        LayerDrawable layerDrawable = t() ? new LayerDrawable(new Drawable[]{new e(this, null), s(), getIconDrawable()}) : new LayerDrawable(new Drawable[]{s(), getIconDrawable()});
        int iMax = getIconDrawable() != null ? Math.max(getIconDrawable().getIntrinsicWidth(), getIconDrawable().getIntrinsicHeight()) : -1;
        int circleSize = getCircleSize();
        if (iMax <= 0) {
            iMax = this.q;
        }
        int i = (circleSize - iMax) / 2;
        int iAbs = t() ? this.i + Math.abs(this.j) : 0;
        int iAbs2 = t() ? this.i + Math.abs(this.k) : 0;
        if (this.y) {
            int i2 = this.z;
            iAbs += i2;
            iAbs2 += i2;
        }
        int i3 = iAbs + i;
        int i4 = iAbs2 + i;
        layerDrawable.setLayerInset(t() ? 2 : 1, i3, i4, i3, i4);
        setBackgroundCompat(layerDrawable);
    }

    public int getButtonSize() {
        return this.f4341f;
    }

    public int getColorDisabled() {
        return this.n;
    }

    public int getColorNormal() {
        return this.l;
    }

    public int getColorPressed() {
        return this.m;
    }

    public int getColorRipple() {
        return this.o;
    }

    Animation getHideAnimation() {
        return this.s;
    }

    protected Drawable getIconDrawable() {
        Drawable drawable = this.p;
        return drawable != null ? drawable : new ColorDrawable(0);
    }

    public String getLabelText() {
        return this.t;
    }

    com.github.clans.fab.a getLabelView() {
        return (com.github.clans.fab.a) getTag(com.github.clans.fab.e.f4381a);
    }

    public int getLabelVisibility() {
        com.github.clans.fab.a labelView = getLabelView();
        if (labelView != null) {
            return labelView.getVisibility();
        }
        return -1;
    }

    public synchronized int getMax() {
        return this.a0;
    }

    View.OnClickListener getOnClickListener() {
        return this.u;
    }

    public synchronized int getProgress() {
        return this.J ? 0 : this.T;
    }

    public int getShadowColor() {
        return this.h;
    }

    public int getShadowRadius() {
        return this.i;
    }

    public int getShadowXOffset() {
        return this.j;
    }

    public int getShadowYOffset() {
        return this.k;
    }

    Animation getShowAnimation() {
        return this.r;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        float f2;
        float f3;
        super.onDraw(canvas);
        if (this.y) {
            if (this.b0) {
                canvas.drawArc(this.G, 360.0f, 360.0f, false, this.H);
            }
            boolean z = false;
            boolean z2 = true;
            if (this.J) {
                long jUptimeMillis = SystemClock.uptimeMillis() - this.K;
                float f4 = (jUptimeMillis * this.L) / 1000.0f;
                L(jUptimeMillis);
                float f5 = this.R + f4;
                this.R = f5;
                if (f5 > 360.0f) {
                    this.R = f5 - 360.0f;
                }
                this.K = SystemClock.uptimeMillis();
                float f6 = this.R - 90.0f;
                float f7 = this.P + this.Q;
                if (isInEditMode()) {
                    f2 = 0.0f;
                    f3 = 135.0f;
                } else {
                    f2 = f6;
                    f3 = f7;
                }
                canvas.drawArc(this.G, f2, f3, false, this.I);
            } else {
                if (this.R != this.S) {
                    float fUptimeMillis = ((SystemClock.uptimeMillis() - this.K) / 1000.0f) * this.L;
                    float f8 = this.R;
                    float f9 = this.S;
                    if (f8 > f9) {
                        this.R = Math.max(f8 - fUptimeMillis, f9);
                    } else {
                        this.R = Math.min(f8 + fUptimeMillis, f9);
                    }
                    this.K = SystemClock.uptimeMillis();
                    z = true;
                }
                canvas.drawArc(this.G, -90.0f, this.R, false, this.I);
                z2 = z;
            }
            if (z2) {
                invalidate();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(o(), n());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ProgressSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ProgressSavedState progressSavedState = (ProgressSavedState) parcelable;
        super.onRestoreInstanceState(progressSavedState.getSuperState());
        this.R = progressSavedState.f4342f;
        this.S = progressSavedState.g;
        this.L = progressSavedState.h;
        this.z = progressSavedState.j;
        this.A = progressSavedState.k;
        this.B = progressSavedState.l;
        this.V = progressSavedState.p;
        this.W = progressSavedState.q;
        this.T = progressSavedState.i;
        this.U = progressSavedState.r;
        this.b0 = progressSavedState.s;
        this.K = SystemClock.uptimeMillis();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        ProgressSavedState progressSavedState = new ProgressSavedState(super.onSaveInstanceState());
        progressSavedState.f4342f = this.R;
        progressSavedState.g = this.S;
        progressSavedState.h = this.L;
        progressSavedState.j = this.z;
        progressSavedState.k = this.A;
        progressSavedState.l = this.B;
        boolean z = this.J;
        progressSavedState.p = z;
        progressSavedState.q = this.y && this.T > 0 && !z;
        progressSavedState.i = this.T;
        progressSavedState.r = this.U;
        progressSavedState.s = this.b0;
        return progressSavedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        D();
        if (this.V) {
            setIndeterminate(true);
            this.V = false;
        } else if (this.W) {
            F(this.T, this.U);
            this.W = false;
        } else if (this.C) {
            K();
            this.C = false;
        }
        super.onSizeChanged(i, i2, i3, i4);
        H();
        G();
        J();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.u != null && isEnabled()) {
            com.github.clans.fab.a aVar = (com.github.clans.fab.a) getTag(com.github.clans.fab.e.f4381a);
            if (aVar == null) {
                return super.onTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            if (action == 1) {
                if (aVar != null) {
                    aVar.t();
                }
                A();
            } else if (action == 3) {
                if (aVar != null) {
                    aVar.t();
                }
                A();
            }
            this.c0.onTouchEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    int p() {
        if (t()) {
            return getShadowY() * 2;
        }
        return 0;
    }

    int q() {
        if (t()) {
            return getShadowX() * 2;
        }
        return 0;
    }

    public void setButtonSize(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Use @FabSize constants only!");
        }
        if (this.f4341f != i) {
            this.f4341f = i;
            J();
        }
    }

    public void setColorDisabled(int i) {
        if (i != this.n) {
            this.n = i;
            J();
        }
    }

    public void setColorDisabledResId(int i) {
        setColorDisabled(getResources().getColor(i));
    }

    public void setColorNormal(int i) {
        if (this.l != i) {
            this.l = i;
            J();
        }
    }

    public void setColorNormalResId(int i) {
        setColorNormal(getResources().getColor(i));
    }

    public void setColorPressed(int i) {
        if (i != this.m) {
            this.m = i;
            J();
        }
    }

    public void setColorPressedResId(int i) {
        setColorPressed(getResources().getColor(i));
    }

    public void setColorRipple(int i) {
        if (i != this.o) {
            this.o = i;
            J();
        }
    }

    public void setColorRippleResId(int i) {
        setColorRipple(getResources().getColor(i));
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        if (!g.c() || f2 <= 0.0f) {
            return;
        }
        super.setElevation(f2);
        if (!isInEditMode()) {
            this.w = true;
            this.g = false;
        }
        J();
    }

    @TargetApi(21)
    public void setElevationCompat(float f2) {
        this.h = 637534208;
        float f3 = f2 / 2.0f;
        this.i = Math.round(f3);
        this.j = 0;
        if (this.f4341f == 0) {
            f3 = f2;
        }
        this.k = Math.round(f3);
        if (!g.c()) {
            this.g = true;
            J();
            return;
        }
        super.setElevation(f2);
        this.x = true;
        this.g = false;
        J();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        com.github.clans.fab.a aVar = (com.github.clans.fab.a) getTag(com.github.clans.fab.e.f4381a);
        if (aVar != null) {
            aVar.setEnabled(z);
        }
    }

    public void setHideAnimation(Animation animation) {
        this.s = animation;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.p != drawable) {
            this.p = drawable;
            J();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        Drawable drawable = getResources().getDrawable(i);
        if (this.p != drawable) {
            this.p = drawable;
            J();
        }
    }

    public synchronized void setIndeterminate(boolean z) {
        if (!z) {
            this.R = 0.0f;
        }
        this.y = z;
        this.C = true;
        this.J = z;
        this.K = SystemClock.uptimeMillis();
        H();
        J();
    }

    public void setLabelText(String str) {
        this.t = str;
        com.github.clans.fab.a labelView = getLabelView();
        if (labelView != null) {
            labelView.setText(str);
        }
    }

    public void setLabelTextColor(int i) {
        getLabelView().setTextColor(i);
    }

    public void setLabelVisibility(int i) {
        com.github.clans.fab.a labelView = getLabelView();
        if (labelView != null) {
            labelView.setVisibility(i);
            labelView.setHandleVisibilityChanges(i == 0);
        }
    }

    @Override // android.view.View
    @TargetApi(21)
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && this.x) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin += getShadowX();
            marginLayoutParams.topMargin += getShadowY();
            marginLayoutParams.rightMargin += getShadowX();
            marginLayoutParams.bottomMargin += getShadowY();
        }
        super.setLayoutParams(layoutParams);
    }

    public synchronized void setMax(int i) {
        this.a0 = i;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.u = onClickListener;
        View view = (View) getTag(com.github.clans.fab.e.f4381a);
        if (view != null) {
            view.setOnClickListener(new c());
        }
    }

    public void setShadowColor(int i) {
        if (this.h != i) {
            this.h = i;
            J();
        }
    }

    public void setShadowColorResource(int i) {
        int color = getResources().getColor(i);
        if (this.h != color) {
            this.h = color;
            J();
        }
    }

    public void setShadowRadius(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        if (this.i != dimensionPixelSize) {
            this.i = dimensionPixelSize;
            requestLayout();
            J();
        }
    }

    public void setShadowXOffset(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        if (this.j != dimensionPixelSize) {
            this.j = dimensionPixelSize;
            requestLayout();
            J();
        }
    }

    public void setShadowYOffset(int i) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i);
        if (this.k != dimensionPixelSize) {
            this.k = dimensionPixelSize;
            requestLayout();
            J();
        }
    }

    public void setShowAnimation(Animation animation) {
        this.r = animation;
    }

    public synchronized void setShowProgressBackground(boolean z) {
        this.b0 = z;
    }

    public void setShowShadow(boolean z) {
        if (this.g != z) {
            this.g = z;
            J();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        com.github.clans.fab.a aVar = (com.github.clans.fab.a) getTag(com.github.clans.fab.e.f4381a);
        if (aVar != null) {
            aVar.setVisibility(i);
        }
    }

    public boolean t() {
        return !this.w && this.g;
    }

    public void u(boolean z) {
        if (y()) {
            return;
        }
        if (z) {
            B();
        }
        super.setVisibility(4);
    }

    public boolean y() {
        return getVisibility() == 4;
    }

    @TargetApi(21)
    void z() {
        Drawable drawable = this.v;
        if (drawable instanceof StateListDrawable) {
            ((StateListDrawable) drawable).setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
        } else if (g.c()) {
            RippleDrawable rippleDrawable = (RippleDrawable) this.v;
            rippleDrawable.setState(new int[]{R.attr.state_enabled, R.attr.state_pressed});
            rippleDrawable.setHotspot(l(), m());
            rippleDrawable.setVisible(true, true);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setLabelTextColor(ColorStateList colorStateList) {
        getLabelView().setTextColor(colorStateList);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = g.a(getContext(), 4.0f);
        this.j = g.a(getContext(), 1.0f);
        this.k = g.a(getContext(), 3.0f);
        this.q = g.a(getContext(), 24.0f);
        this.z = g.a(getContext(), 6.0f);
        this.D = -1.0f;
        this.E = -1.0f;
        this.G = new RectF();
        this.H = new Paint(1);
        this.I = new Paint(1);
        this.L = 195.0f;
        this.M = 0L;
        this.O = true;
        this.P = 16;
        this.a0 = 100;
        this.c0 = new GestureDetector(getContext(), new b());
        v(context, attributeSet, i);
    }

    public void setShadowRadius(float f2) {
        this.i = g.a(getContext(), f2);
        requestLayout();
        J();
    }

    public void setShadowXOffset(float f2) {
        this.j = g.a(getContext(), f2);
        requestLayout();
        J();
    }

    public void setShadowYOffset(float f2) {
        this.k = g.a(getContext(), f2);
        requestLayout();
        J();
    }
}
