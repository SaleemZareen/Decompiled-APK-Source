package b.b.a;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: BubbleMessageView.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b extends ConstraintLayout {
    private ImageView A;
    private TextView B;
    private TextView C;
    private ImageView D;
    private RectF E;
    private int F;
    private ArrayList<d.a> G;
    private Paint H;
    private final int y;
    private View z;

    /* JADX INFO: compiled from: BubbleMessageView.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<Context> f2126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private RectF f2127b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Drawable f2128c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f2129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f2130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f2131f;
        private Drawable g;
        private Integer h;
        private Integer i;
        private Integer j;
        private Integer k;
        private ArrayList<d.a> l = new ArrayList<>();
        private i m;

        public final a a(List<? extends d.a> list) {
            kotlin.n.c.f.c(list, "arrowPosition");
            this.l.clear();
            this.l.addAll(list);
            return this;
        }

        public final a b(Integer num) {
            this.h = num;
            return this;
        }

        public final b c() {
            WeakReference<Context> weakReference = this.f2126a;
            if (weakReference == null) {
                kotlin.n.c.f.i("mContext");
                throw null;
            }
            Context context = weakReference.get();
            if (context != null) {
                kotlin.n.c.f.b(context, "mContext.get()!!");
                return new b(context, this);
            }
            kotlin.n.c.f.f();
            throw null;
        }

        public final a d(Drawable drawable) {
            this.g = drawable;
            return this;
        }

        public final a e(boolean z) {
            this.f2129d = Boolean.valueOf(z);
            return this;
        }

        public final a f(Context context) {
            kotlin.n.c.f.c(context, "context");
            this.f2126a = new WeakReference<>(context);
            return this;
        }

        public final ArrayList<d.a> g() {
            return this.l;
        }

        public final Integer h() {
            return this.h;
        }

        public final Drawable i() {
            return this.g;
        }

        public final Boolean j() {
            return this.f2129d;
        }

        public final Drawable k() {
            return this.f2128c;
        }

        public final i l() {
            return this.m;
        }

        public final String m() {
            return this.f2131f;
        }

        public final Integer n() {
            return this.k;
        }

        public final RectF o() {
            return this.f2127b;
        }

        public final Integer p() {
            return this.i;
        }

        public final String q() {
            return this.f2130e;
        }

        public final Integer r() {
            return this.j;
        }

        public final a s(Drawable drawable) {
            this.f2128c = drawable;
            return this;
        }

        public final a t(i iVar) {
            this.m = iVar;
            return this;
        }

        public final a u(String str) {
            this.f2131f = str;
            return this;
        }

        public final a v(Integer num) {
            this.k = num;
            return this;
        }

        public final a w(RectF rectF) {
            kotlin.n.c.f.c(rectF, "targetViewLocationOnScreen");
            this.f2127b = rectF;
            return this;
        }

        public final a x(Integer num) {
            this.i = num;
            return this;
        }

        public final a y(String str) {
            this.f2130e = str;
            return this;
        }

        public final a z(Integer num) {
            this.j = num;
            return this;
        }
    }

    /* JADX INFO: renamed from: b.b.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BubbleMessageView.kt */
    static final class ViewOnClickListenerC0077b implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a f2132f;

        ViewOnClickListenerC0077b(a aVar) {
            this.f2132f = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i iVarL = this.f2132f.l();
            if (iVarL != null) {
                iVarL.b();
            }
        }
    }

    /* JADX INFO: compiled from: BubbleMessageView.kt */
    static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ a f2133f;

        c(a aVar) {
            this.f2133f = aVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i iVarL = this.f2133f.l();
            if (iVarL != null) {
                iVarL.a();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, a aVar) {
        super(context);
        kotlin.n.c.f.c(context, "context");
        kotlin.n.c.f.c(aVar, "builder");
        this.y = 20;
        this.F = androidx.core.content.a.d(getContext(), k.f2159a);
        this.G = new ArrayList<>();
        B();
        setAttributes(aVar);
        setBubbleListener(aVar);
    }

    private final void A() {
        this.z = ViewGroup.inflate(getContext(), m.f2166a, this);
    }

    private final void B() {
        setWillNotDraw(false);
        A();
        u();
    }

    private final boolean C(RectF rectF) {
        if (rectF == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        float fCenterY = rectF.centerY();
        n nVar = n.f2167a;
        int iC = (nVar.c(this) + getHeight()) - getSecurityArrowMargin();
        Context context = getContext();
        kotlin.n.c.f.b(context, "context");
        return fCenterY > ((float) (iC - nVar.f(context)));
    }

    private final boolean D(RectF rectF) {
        if (rectF != null) {
            return rectF.centerX() < ((float) (n.f2167a.b(this) + getSecurityArrowMargin()));
        }
        kotlin.n.c.f.f();
        throw null;
    }

    private final boolean E(RectF rectF) {
        if (rectF != null) {
            return rectF.centerX() > ((float) ((n.f2167a.b(this) + getWidth()) - getSecurityArrowMargin()));
        }
        kotlin.n.c.f.f();
        throw null;
    }

    private final boolean F(RectF rectF) {
        if (rectF == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        float fCenterY = rectF.centerY();
        n nVar = n.f2167a;
        int iC = nVar.c(this) + getSecurityArrowMargin();
        Context context = getContext();
        kotlin.n.c.f.b(context, "context");
        return fCenterY < ((float) (iC - nVar.f(context)));
    }

    private final void G() {
        Paint paint = new Paint(1);
        this.H = paint;
        if (paint == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        paint.setColor(this.F);
        Paint paint2 = this.H;
        if (paint2 == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        paint2.setStyle(Paint.Style.FILL);
        Paint paint3 = this.H;
        if (paint3 != null) {
            paint3.setStrokeWidth(4.0f);
        } else {
            kotlin.n.c.f.f();
            throw null;
        }
    }

    private final int getMargin() {
        return n.f2167a.a(20);
    }

    private final int getSecurityArrowMargin() {
        return getMargin() + n.f2167a.a((this.y * 2) / 3);
    }

    private final int getViewWidth() {
        return getWidth();
    }

    private final void setAttributes(a aVar) {
        ImageView imageView;
        if (aVar.k() != null) {
            ImageView imageView2 = this.A;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            ImageView imageView3 = this.A;
            if (imageView3 != null) {
                Drawable drawableK = aVar.k();
                if (drawableK == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                imageView3.setImageDrawable(drawableK);
            }
        }
        if (aVar.i() != null) {
            ImageView imageView4 = this.D;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            ImageView imageView5 = this.D;
            if (imageView5 != null) {
                Drawable drawableI = aVar.i();
                if (drawableI == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                imageView5.setImageDrawable(drawableI);
            }
        }
        if (aVar.j() != null) {
            Boolean boolJ = aVar.j();
            if (boolJ == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            if (boolJ.booleanValue() && (imageView = this.D) != null) {
                imageView.setVisibility(4);
            }
        }
        if (aVar.q() != null) {
            TextView textView = this.B;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.B;
            if (textView2 != null) {
                textView2.setText(aVar.q());
            }
        }
        if (aVar.m() != null) {
            TextView textView3 = this.C;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.C;
            if (textView4 != null) {
                textView4.setText(aVar.m());
            }
        }
        Integer numP = aVar.p();
        if (numP != null) {
            numP.intValue();
            TextView textView5 = this.B;
            if (textView5 != null) {
                Integer numP2 = aVar.p();
                if (numP2 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                textView5.setTextColor(numP2.intValue());
            }
            TextView textView6 = this.C;
            if (textView6 != null) {
                Integer numP3 = aVar.p();
                if (numP3 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                textView6.setTextColor(numP3.intValue());
            }
        }
        Integer numR = aVar.r();
        if (numR != null) {
            numR.intValue();
            TextView textView7 = this.B;
            if (textView7 != null) {
                Integer numR2 = aVar.r();
                if (numR2 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                textView7.setTextSize(2, numR2.intValue());
            }
        }
        Integer numN = aVar.n();
        if (numN != null) {
            numN.intValue();
            TextView textView8 = this.C;
            if (textView8 != null) {
                Integer numN2 = aVar.n();
                if (numN2 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                textView8.setTextSize(2, numN2.intValue());
            }
        }
        Integer numH = aVar.h();
        if (numH != null) {
            numH.intValue();
            Integer numH2 = aVar.h();
            if (numH2 == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            this.F = numH2.intValue();
        }
        this.G = aVar.g();
        this.E = aVar.o();
    }

    private final void setBubbleListener(a aVar) {
        ImageView imageView = this.D;
        if (imageView != null) {
            imageView.setOnClickListener(new ViewOnClickListenerC0077b(aVar));
        }
        View view = this.z;
        if (view != null) {
            view.setOnClickListener(new c(aVar));
        }
    }

    private final void u() {
        this.A = (ImageView) findViewById(l.f2161a);
        this.D = (ImageView) findViewById(l.f2162b);
        this.B = (TextView) findViewById(l.f2165e);
        this.C = (TextView) findViewById(l.f2164d);
    }

    private final void v(Canvas canvas, d.a aVar, RectF rectF) {
        int margin;
        int iZ;
        int i = b.b.a.c.f2134a[aVar.ordinal()];
        if (i == 1) {
            margin = getMargin();
            iZ = rectF != null ? z(rectF) : getHeight() / 2;
        } else if (i == 2) {
            margin = getViewWidth() - getMargin();
            iZ = rectF != null ? z(rectF) : getHeight() / 2;
        } else if (i == 3) {
            margin = rectF != null ? y(rectF) : getWidth() / 2;
            iZ = getMargin();
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            margin = rectF != null ? y(rectF) : getWidth() / 2;
            iZ = getHeight() - getMargin();
        }
        x(canvas, this.H, margin, iZ, n.f2167a.a(this.y));
    }

    private final void w(Canvas canvas) {
        RectF rectF = new RectF(getMargin(), getMargin(), getViewWidth() - getMargin(), getHeight() - getMargin());
        Paint paint = this.H;
        if (paint != null) {
            canvas.drawRoundRect(rectF, 10.0f, 10.0f, paint);
        } else {
            kotlin.n.c.f.f();
            throw null;
        }
    }

    private final void x(Canvas canvas, Paint paint, int i, int i2, int i3) {
        int i4 = i3 / 2;
        Path path = new Path();
        float f2 = i;
        float f3 = i2 + i4;
        path.moveTo(f2, f3);
        float f4 = i2;
        path.lineTo(i - i4, f4);
        path.lineTo(f2, i2 - i4);
        path.lineTo(i + i4, f4);
        path.lineTo(f2, f3);
        path.close();
        if (paint != null) {
            canvas.drawPath(path, paint);
        } else {
            kotlin.n.c.f.f();
            throw null;
        }
    }

    private final int y(RectF rectF) {
        if (E(rectF)) {
            return getWidth() - getSecurityArrowMargin();
        }
        if (D(rectF)) {
            return getSecurityArrowMargin();
        }
        if (rectF != null) {
            return Math.round(rectF.centerX() - n.f2167a.b(this));
        }
        kotlin.n.c.f.f();
        throw null;
    }

    private final int z(RectF rectF) {
        if (C(rectF)) {
            return getHeight() - getSecurityArrowMargin();
        }
        if (F(rectF)) {
            return getSecurityArrowMargin();
        }
        if (rectF == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        float fCenterY = rectF.centerY();
        n nVar = n.f2167a;
        Context context = getContext();
        kotlin.n.c.f.b(context, "context");
        return Math.round((fCenterY + nVar.f(context)) - nVar.c(this));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.n.c.f.c(canvas, "canvas");
        super.onDraw(canvas);
        G();
        w(canvas);
        for (d.a aVar : this.G) {
            kotlin.n.c.f.b(aVar, "arrowPosition");
            v(canvas, aVar, this.E);
        }
    }
}
