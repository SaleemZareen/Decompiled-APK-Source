package com.github.sundeepk.compactcalendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.android.volley.o.k;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: CompactCalendarController.java */
/* JADX INFO: loaded from: classes.dex */
class b {
    private float A;
    private float B;
    private long C;
    private boolean E;
    private boolean F;
    private boolean I;
    private CompactCalendarView.c K;
    private VelocityTracker L;
    private Locale O;
    private Calendar P;
    private Calendar Q;
    private Calendar R;
    private Calendar S;
    private d T;
    private OverScroller V;
    private Paint W;
    private Rect Y;
    private String[] Z;
    private int a0;
    private int b0;
    private int c0;
    private int d0;
    private int e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4425f;
    private int f0;
    private int g;
    private int h;
    private int h0;
    private int i;
    private TimeZone i0;
    private Calendar j0;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private float u;
    private float v;
    private float w;
    private float x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4420a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4421b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4422c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4423d = 40;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4424e = 40;
    private int j = 30;
    private int s = 0;
    private int t = 2;
    private float y = 0.0f;
    private float z = 1.0f;
    private boolean D = false;
    private boolean G = true;
    private boolean H = false;
    private boolean J = true;
    private a M = a.NONE;
    private Date N = new Date();
    private PointF U = new PointF();
    private Paint X = new Paint();
    private int g0 = -1;

    /* JADX INFO: compiled from: CompactCalendarController.java */
    private enum a {
        NONE,
        HORIZONTAL,
        VERTICAL
    }

    b(Paint paint, OverScroller overScroller, Rect rect, AttributeSet attributeSet, Context context, int i, int i2, int i3, VelocityTracker velocityTracker, int i4, d dVar, Locale locale, TimeZone timeZone) {
        this.I = false;
        this.L = null;
        this.W = new Paint();
        this.W = paint;
        this.V = overScroller;
        this.Y = rect;
        this.b0 = i;
        this.d0 = i2;
        this.e0 = i3;
        this.h0 = i2;
        this.L = velocityTracker;
        this.a0 = i4;
        this.T = dVar;
        this.O = locale;
        this.i0 = timeZone;
        this.I = false;
        G(attributeSet, context);
        D(context);
    }

    private void B() {
        C(d());
        this.M = a.NONE;
        S(this.R, this.N, -this.h, 0);
        if (this.R.get(2) == this.P.get(2) || !this.J) {
            return;
        }
        S(this.P, this.N, -this.h, 0);
    }

    private void C(int i) {
        int i2 = (int) (this.U.x - (this.k * this.h));
        boolean z = System.currentTimeMillis() - this.C > 300;
        int i3 = this.p;
        if (i > i3 && z) {
            Q();
            return;
        }
        if (i < (-i3) && z) {
            P();
            return;
        }
        boolean z2 = this.F;
        if (z2 && i2 > this.q) {
            Q();
        } else if (z2 && i2 < (-this.q)) {
            P();
        } else {
            this.E = false;
            m0();
        }
    }

    private void D(Context context) {
        this.P = Calendar.getInstance(this.i0, this.O);
        this.Q = Calendar.getInstance(this.i0, this.O);
        this.R = Calendar.getInstance(this.i0, this.O);
        this.S = Calendar.getInstance(this.i0, this.O);
        this.j0 = Calendar.getInstance(this.i0, this.O);
        this.S.setMinimalDaysInFirstWeek(1);
        this.R.setMinimalDaysInFirstWeek(1);
        this.Q.setMinimalDaysInFirstWeek(1);
        this.P.setMinimalDaysInFirstWeek(1);
        this.j0.setMinimalDaysInFirstWeek(1);
        d0(this.t);
        j0(false);
        this.W.setTextAlign(Paint.Align.CENTER);
        this.W.setStyle(Paint.Style.STROKE);
        this.W.setFlags(1);
        this.W.setTypeface(Typeface.SANS_SERIF);
        this.W.setTextSize(this.j);
        this.W.setColor(this.d0);
        this.W.getTextBounds("31", 0, 2, this.Y);
        this.f4425f = this.Y.height() * 3;
        this.Y.width();
        this.Q.setTime(new Date());
        i0(this.Q);
        this.P.setTime(this.N);
        S(this.R, this.N, -this.h, 0);
        E(context);
        float f2 = this.z;
        this.u = 3.5f * f2;
        this.x = f2 * 2.5f;
        this.y = 2.1474836E9f;
    }

    private void E(Context context) {
        if (context != null) {
            this.z = context.getResources().getDisplayMetrics().density;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.p = (int) (this.z * 400.0f);
            this.o = viewConfiguration.getScaledMaximumFlingVelocity();
            this.v = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        }
    }

    private boolean F() {
        float fAbs = Math.abs(this.U.x);
        int iAbs = Math.abs(this.k * this.h);
        return fAbs < ((float) (iAbs + (-5))) || fAbs > ((float) (iAbs + 5));
    }

    private void G(AttributeSet attributeSet, Context context) {
        if (attributeSet == null || context == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, e.f4431a, 0, 0);
        try {
            this.b0 = typedArrayObtainStyledAttributes.getColor(e.f4433c, this.b0);
            int color = typedArrayObtainStyledAttributes.getColor(e.o, this.d0);
            this.d0 = color;
            this.c0 = typedArrayObtainStyledAttributes.getColor(e.f4435e, color);
            this.h0 = typedArrayObtainStyledAttributes.getColor(e.l, this.h0);
            this.e0 = typedArrayObtainStyledAttributes.getColor(e.f4436f, this.e0);
            this.f0 = typedArrayObtainStyledAttributes.getColor(e.h, this.d0);
            this.g0 = typedArrayObtainStyledAttributes.getColor(e.f4432b, this.g0);
            this.a0 = typedArrayObtainStyledAttributes.getColor(e.k, this.a0);
            this.j = typedArrayObtainStyledAttributes.getDimensionPixelSize(e.p, (int) TypedValue.applyDimension(2, this.j, context.getResources().getDisplayMetrics()));
            this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(e.n, (int) TypedValue.applyDimension(1, this.r, context.getResources().getDisplayMetrics()));
            this.f4420a = typedArrayObtainStyledAttributes.getInt(e.j, 3);
            this.f4421b = typedArrayObtainStyledAttributes.getInt(e.f4434d, 1);
            this.f4422c = typedArrayObtainStyledAttributes.getInt(e.g, 1);
            this.I = typedArrayObtainStyledAttributes.getBoolean(e.i, this.I);
            this.J = typedArrayObtainStyledAttributes.getBoolean(e.m, this.J);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void M() {
        CompactCalendarView.c cVar = this.K;
        if (cVar != null) {
            cVar.b(w());
        }
    }

    private void N(Date date) {
        CompactCalendarView.c cVar = this.K;
        if (cVar != null) {
            cVar.a(date);
        }
    }

    private void O() {
        float f2 = this.h * this.k;
        float f3 = this.U.x;
        int i = (int) (f2 - f3);
        this.V.startScroll((int) f3, 0, i, 0, (int) ((Math.abs(i) / this.k) * 700.0f));
    }

    private void P() {
        this.C = System.currentTimeMillis();
        this.h--;
        O();
        this.E = true;
        M();
    }

    private void Q() {
        this.C = System.currentTimeMillis();
        this.h++;
        O();
        this.E = true;
        M();
    }

    private void S(Calendar calendar, Date date, int i, int i2) {
        f0(calendar, date, i, i2);
        calendar.set(5, 1);
    }

    private void b() {
        if (this.M == a.HORIZONTAL) {
            this.U.x -= this.B;
        }
    }

    private int d() {
        this.L.computeCurrentVelocity(k.DEFAULT_IMAGE_TIMEOUT_MS, this.o);
        return (int) this.L.getXVelocity();
    }

    private void e(Canvas canvas) {
        this.X.setColor(this.g0);
        this.X.setStyle(Paint.Style.FILL);
        canvas.drawCircle(0.0f, 0.0f, this.y, this.X);
        this.W.setStyle(Paint.Style.STROKE);
        this.W.setColor(-1);
        s(canvas);
    }

    private void f(Canvas canvas) {
        this.W.setColor(this.g0);
        this.W.setStyle(Paint.Style.FILL);
        canvas.drawCircle(0.0f, 0.0f, this.y, this.W);
        this.W.setStyle(Paint.Style.STROKE);
        this.W.setColor(-1);
        s(canvas);
    }

    private void f0(Calendar calendar, Date date, int i, int i2) {
        calendar.setTime(date);
        calendar.add(2, i + i2);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    private void g(Canvas canvas) {
        this.W.setColor(this.g0);
        this.W.setStyle(Paint.Style.FILL);
        canvas.drawRect(0.0f, 0.0f, this.k, this.l, this.W);
        this.W.setStyle(Paint.Style.STROKE);
        this.W.setColor(this.d0);
    }

    private void h(Canvas canvas, float f2, float f3, float f4) {
        canvas.drawCircle(f3, f4, f2, this.W);
    }

    private void i(Canvas canvas, float f2, float f3, int i, float f4) {
        this.W.setColor(i);
        if (this.s != 3) {
            h(canvas, f4 * this.w, f2, f3 - (this.f4425f / 6));
            return;
        }
        float f5 = f4 * this.w * 1.4f;
        float f6 = this.A;
        if (f6 <= f5) {
            f5 = f6;
        }
        h(canvas, f5, f2, f3 - (this.f4425f / 6));
    }

    private void i0(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    private void j(Canvas canvas) {
        S(this.R, this.N, -this.h, 0);
        p(canvas, this.R, this.k * (-this.h));
    }

    private void k(int i, Canvas canvas, float f2, float f3, int i2) {
        l(i, canvas, f2, f3, i2, 1.0f);
    }

    private void l(int i, Canvas canvas, float f2, float f3, int i2, float f4) {
        float strokeWidth = this.W.getStrokeWidth();
        if (i == 2) {
            this.W.setStrokeWidth(this.z * 2.0f);
            this.W.setStyle(Paint.Style.STROKE);
        } else {
            this.W.setStyle(Paint.Style.FILL);
        }
        i(canvas, f2, f3, i2, f4);
        this.W.setStrokeWidth(strokeWidth);
        this.W.setStyle(Paint.Style.FILL);
    }

    private void m(Canvas canvas, float f2, float f3, int i) {
        this.W.setColor(i);
        int i2 = this.f4420a;
        if (i2 == 3) {
            this.W.setStyle(Paint.Style.FILL);
            h(canvas, this.x, f2, f3);
        } else if (i2 == 2) {
            this.W.setStyle(Paint.Style.STROKE);
            k(2, canvas, f2, f3, i);
        } else if (i2 == 1) {
            k(1, canvas, f2, f3, i);
        }
    }

    private void m0() {
        float f2 = this.U.x;
        this.V.startScroll((int) f2, 0, (int) (-(f2 - (this.h * this.k))), 0);
    }

    private void o(Canvas canvas, float f2, float f3, List<com.github.sundeepk.compactcalendarview.g.a> list) {
        int i = 0;
        int i2 = -2;
        while (i < 3) {
            com.github.sundeepk.compactcalendarview.g.a aVar = list.get(i);
            float f4 = f2 + (this.u * i2);
            if (i == 2) {
                this.W.setColor(this.a0);
                this.W.setStrokeWidth(this.v);
                float f5 = this.x;
                canvas.drawLine(f4 - f5, f3, f4 + f5, f3, this.W);
                float f6 = this.x;
                canvas.drawLine(f4, f3 - f6, f4, f3 + f6, this.W);
                this.W.setStrokeWidth(0.0f);
            } else {
                m(canvas, f4, f3, aVar.a());
            }
            i++;
            i2 += 2;
        }
    }

    private void q(Canvas canvas) {
        S(this.R, this.N, -this.h, 1);
        p(canvas, this.R, this.k * ((-this.h) + 1));
    }

    private void r(Canvas canvas) {
        S(this.R, this.N, -this.h, -1);
        p(canvas, this.R, this.k * ((-this.h) - 1));
    }

    private void s(Canvas canvas) {
        r(canvas);
        j(canvas);
        q(canvas);
    }

    private void t(Canvas canvas, float f2, float f3, List<com.github.sundeepk.compactcalendarview.g.a> list) {
        m(canvas, f2, f3, list.get(0).a());
    }

    private void u(Canvas canvas, float f2, float f3, List<com.github.sundeepk.compactcalendarview.g.a> list) {
        m(canvas, (this.u * (-1.0f)) + f2, f3, list.get(0).a());
        m(canvas, f2 + (this.u * 1.0f), f3, list.get(1).a());
    }

    private float y() {
        float fHeight = this.Y.height();
        float f2 = this.i;
        float fHeight2 = (this.Y.height() + f2) / 2.0f;
        float f3 = f2 * f2;
        double dSqrt = Math.sqrt(f3 + f3) * 0.5d;
        float f4 = fHeight * fHeight;
        double dSqrt2 = Math.sqrt(f4 + f4) * 0.5d;
        double d2 = (fHeight2 - fHeight) / (f2 - fHeight);
        Double.isNaN(d2);
        return (float) (dSqrt2 + ((dSqrt - dSqrt2) * d2));
    }

    int A() {
        Calendar calendar = Calendar.getInstance(this.i0, this.O);
        calendar.setTime(this.N);
        return calendar.get(4);
    }

    void H(Canvas canvas) {
        this.f4423d = this.g / 2;
        this.f4424e = this.i / 2;
        b();
        int i = this.s;
        if (i == 1) {
            e(canvas);
        } else if (i == 3) {
            f(canvas);
        } else {
            g(canvas);
            s(canvas);
        }
    }

    void I(int i, int i2, int i3, int i4) {
        this.g = i / 7;
        int i5 = this.r;
        this.i = i5 > 0 ? i5 / 7 : i2 / 7;
        this.k = i;
        double d2 = i;
        Double.isNaN(d2);
        this.q = (int) (d2 * 0.5d);
        this.l = i2;
        this.m = i3;
        this.n = i4;
        float fY = y();
        this.w = fY;
        if (this.H && this.f4420a == 3) {
            fY *= 0.85f;
        }
        this.w = fY;
    }

    boolean J(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (this.E) {
            return true;
        }
        if (this.M == a.NONE) {
            if (Math.abs(f2) > Math.abs(f3)) {
                this.M = a.HORIZONTAL;
            } else {
                this.M = a.VERTICAL;
            }
        }
        this.F = true;
        this.B = f2;
        return true;
    }

    void K(MotionEvent motionEvent) {
        if (F()) {
            return;
        }
        int iRound = Math.round((((this.n + motionEvent.getX()) - this.f4423d) - this.m) / this.g);
        int iRound2 = Math.round((motionEvent.getY() - this.f4424e) / this.i);
        S(this.R, this.N, -this.h, 0);
        int iV = (((iRound2 - 1) * 7) + iRound) - v(this.R);
        if (iV >= this.R.getActualMaximum(5) || iV < 0) {
            return;
        }
        this.R.add(5, iV);
        this.P.setTimeInMillis(this.R.getTimeInMillis());
        N(this.P.getTime());
    }

    boolean L(MotionEvent motionEvent) {
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        this.L.addMovement(motionEvent);
        if (motionEvent.getAction() == 0) {
            if (!this.V.isFinished()) {
                this.V.abortAnimation();
            }
            this.E = false;
        } else if (motionEvent.getAction() == 2) {
            this.L.addMovement(motionEvent);
            this.L.computeCurrentVelocity(500);
        } else if (motionEvent.getAction() == 1) {
            B();
            this.L.recycle();
            this.L.clear();
            this.L = null;
            this.F = false;
        }
        return false;
    }

    void R(int i) {
        this.g0 = i;
    }

    void T(Date date) {
        this.B = 0.0f;
        this.h = 0;
        this.U.x = 0.0f;
        this.V.startScroll(0, 0, 0, 0);
        Date date2 = new Date(date.getTime());
        this.N = date2;
        this.P.setTime(date2);
        this.Q = Calendar.getInstance(this.i0, this.O);
        i0(this.P);
    }

    void U(int i) {
        this.b0 = i;
    }

    void V(int i) {
        this.f4421b = i;
    }

    void W(int i) {
        this.c0 = i;
    }

    void X(int i) {
        this.e0 = i;
    }

    void Y(int i) {
        this.f4422c = i;
    }

    void Z(int i) {
        this.f0 = i;
    }

    void a(com.github.sundeepk.compactcalendarview.g.a aVar) {
        this.T.a(aVar);
    }

    void a0(String[] strArr) {
        if (strArr == null || strArr.length != 7) {
            throw new IllegalArgumentException("Column names cannot be null and must contain a value for each day of the week");
        }
        this.Z = strArr;
    }

    void b0(boolean z) {
        this.I = z;
    }

    boolean c() {
        if (!this.V.computeScrollOffset()) {
            return false;
        }
        this.U.x = this.V.getCurrX();
        return true;
    }

    void c0(int i) {
        this.f4420a = i;
    }

    void d0(int i) {
        if (i < 1 || i > 7) {
            throw new IllegalArgumentException("Day must be an int between 1 and 7 or DAY_OF_WEEK from Java Calendar class. For more information please see Calendar.DAY_OF_WEEK.");
        }
        this.t = i;
        j0(this.D);
        this.S.setFirstDayOfWeek(i);
        this.R.setFirstDayOfWeek(i);
        this.Q.setFirstDayOfWeek(i);
        this.P.setFirstDayOfWeek(i);
        this.j0.setFirstDayOfWeek(i);
    }

    void e0(CompactCalendarView.c cVar) {
        this.K = cVar;
    }

    void g0(boolean z) {
        this.G = z;
    }

    void h0(int i) {
        this.r = i;
    }

    void j0(boolean z) {
        this.D = z;
        this.Z = f.a(this.O, this.t, z);
    }

    void k0() {
        int i = this.h - 1;
        this.h = i;
        this.U.x = i * this.k;
        if (this.J) {
            S(this.R, this.P.getTime(), 0, 1);
            T(this.R.getTime());
        }
        M();
    }

    void l0() {
        int i = this.h + 1;
        this.h = i;
        this.U.x = i * this.k;
        if (this.J) {
            S(this.R, this.P.getTime(), 0, -1);
            T(this.R.getTime());
        }
        M();
    }

    /* JADX WARN: Code duplicated, block: B:77:0x013b  */
    void n(Canvas canvas, Calendar calendar, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5 = calendar.get(2);
        int i6 = 1;
        List<c> listC = this.T.c(i5, calendar.get(1));
        boolean z2 = i5 == this.Q.get(2);
        boolean z3 = i5 == this.P.get(2);
        int i7 = this.Q.get(5);
        int i8 = this.Q.get(1);
        int i9 = this.P.get(5);
        float f2 = this.w / 2.0f;
        if (listC != null) {
            int i10 = 0;
            while (i10 < listC.size()) {
                c cVar = listC.get(i10);
                int i11 = i7;
                this.S.setTimeInMillis(cVar.b());
                int iV = v(this.S);
                int i12 = this.S.get(4);
                float f3 = (((((this.g * iV) + this.f4423d) + this.n) + this.U.x) + i) - this.m;
                float f4 = (i12 * this.i) + this.f4424e;
                int i13 = this.s;
                List<c> list = listC;
                if ((i13 == i6 || i13 == 3) && f3 >= this.y) {
                    z = z3;
                    i2 = i11;
                } else {
                    float f5 = this.y;
                    if (f4 < f5 && ((i13 != 2 || f4 < f5) && !(i13 == 1 && ((i4 = this.f4420a) == 1 || i4 == 2)))) {
                        List<com.github.sundeepk.compactcalendarview.g.a> listA = cVar.a();
                        int i14 = this.S.get(5);
                        boolean z4 = z2 && i11 == i14 && this.S.get(1) == i8;
                        boolean z5 = z3 && i9 == i14;
                        boolean z6 = this.H;
                        if (z6 || !(z6 || z4 || z5)) {
                            i2 = i11;
                            z = z3;
                            i3 = 1;
                        } else {
                            i2 = i11;
                            z = z3;
                            i3 = 1;
                            if (this.s == 1) {
                            }
                        }
                        int i15 = this.f4420a;
                        if (i15 != i3 && i15 != 2) {
                            float f6 = f4 + f2;
                            if (z6 && (z4 || z5)) {
                                f6 += f2;
                            }
                            if (listA.size() >= 3) {
                                o(canvas, f3, f6, listA);
                            } else if (listA.size() == 2) {
                                u(canvas, f3, f6, listA);
                            } else if (listA.size() == 1) {
                                t(canvas, f3, f6, listA);
                            }
                        } else if (!listA.isEmpty()) {
                            m(canvas, f3, f4, listA.get(0).a());
                        }
                    } else {
                        z = z3;
                        i2 = i11;
                    }
                }
                i10++;
                listC = list;
                i7 = i2;
                z3 = z;
                i6 = 1;
            }
        }
    }

    void p(Canvas canvas, Calendar calendar, int i) {
        int i2;
        int i3;
        float f2;
        int i4;
        int i5;
        n(canvas, calendar, i);
        int iV = v(calendar);
        boolean z = calendar.get(2) == this.Q.get(2);
        boolean z2 = calendar.get(1) == this.Q.get(1);
        boolean z3 = calendar.get(2) == this.P.get(2) && calendar.get(1) == this.P.get(1);
        int i6 = this.Q.get(5);
        boolean z4 = this.s == 1;
        int actualMaximum = calendar.getActualMaximum(5);
        this.j0.setTimeInMillis(calendar.getTimeInMillis());
        this.j0.add(2, -1);
        int actualMaximum2 = this.j0.getActualMaximum(5);
        int i7 = 0;
        int i8 = 0;
        while (i7 <= 6) {
            if (i8 == 7) {
                if (i7 <= 6) {
                    i7++;
                }
                i2 = i7;
                i3 = 0;
            } else {
                i2 = i7;
                i3 = i8;
            }
            if (i2 == this.Z.length) {
                return;
            }
            float f3 = (((((this.g * i2) + this.f4423d) + this.n) + this.U.x) + i) - this.m;
            float f4 = (this.i * i3) + this.f4424e;
            float f5 = this.y;
            if ((f3 >= f5 && (z4 || this.s == 3)) || f4 >= f5) {
                i4 = i2;
                i5 = actualMaximum;
            } else if (i3 == 0) {
                if (this.G) {
                    this.W.setColor(this.d0);
                    this.W.setTypeface(Typeface.DEFAULT_BOLD);
                    this.W.setStyle(Paint.Style.FILL);
                    this.W.setColor(this.d0);
                    canvas.drawText(this.Z[i2], f3, this.f4424e, this.W);
                    this.W.setTypeface(Typeface.DEFAULT);
                }
                i4 = i2;
                i5 = actualMaximum;
            } else {
                int i9 = ((((i3 - 1) * 7) + i2) + 1) - iV;
                int i10 = this.d0;
                if (this.P.get(5) == i9 && z3 && !z4) {
                    f2 = f3;
                    i4 = i2;
                    i5 = actualMaximum;
                    k(this.f4422c, canvas, f2, f4, this.e0);
                    i10 = this.f0;
                } else {
                    f2 = f3;
                    i4 = i2;
                    i5 = actualMaximum;
                    if (z2 && z && i6 == i9 && !z4) {
                        k(this.f4421b, canvas, f2, f4, this.b0);
                        i10 = this.c0;
                    }
                }
                if (i9 > 0) {
                    float f6 = f2;
                    if (i9 <= i5) {
                        this.W.setStyle(Paint.Style.FILL);
                        this.W.setColor(i10);
                        canvas.drawText(String.valueOf(i9), f6, f4, this.W);
                    } else if (this.I) {
                        this.W.setStyle(Paint.Style.FILL);
                        this.W.setColor(this.h0);
                        canvas.drawText(String.valueOf(i9 - i5), f6, f4, this.W);
                    }
                } else if (this.I) {
                    this.W.setStyle(Paint.Style.FILL);
                    this.W.setColor(this.h0);
                    canvas.drawText(String.valueOf(actualMaximum2 + i9), f2, f4, this.W);
                }
            }
            i8 = i3 + 1;
            actualMaximum = i5;
            i7 = i4;
        }
    }

    int v(Calendar calendar) {
        int i = calendar.get(7) - this.t;
        return i < 0 ? i + 7 : i;
    }

    Date w() {
        Calendar calendar = Calendar.getInstance(this.i0, this.O);
        calendar.setTime(this.N);
        calendar.add(2, -this.h);
        calendar.set(5, 1);
        i0(calendar);
        return calendar.getTime();
    }

    int x() {
        return this.i;
    }

    int z() {
        return this.r;
    }
}
