package b.e.a;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.TypeCastException;
import kotlin.n.c.g;
import kotlin.n.c.i;
import kotlin.n.c.k;

/* JADX INFO: compiled from: SpotlightView.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends FrameLayout {
    static final /* synthetic */ kotlin.o.e[] m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final kotlin.c f2823f;
    private final kotlin.c g;
    private final kotlin.c h;
    private final ValueAnimator.AnimatorUpdateListener i;
    private ValueAnimator j;
    private ValueAnimator k;
    private f l;

    /* JADX INFO: compiled from: SpotlightView.kt */
    static final class a extends g implements kotlin.n.b.a<Paint> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Context f2824f;
        final /* synthetic */ int g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, int i) {
            super(0);
            this.f2824f = context;
            this.g = i;
        }

        @Override // kotlin.n.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Paint a() {
            Paint paint = new Paint();
            paint.setColor(androidx.core.content.a.d(this.f2824f, this.g));
            return paint;
        }
    }

    /* JADX INFO: compiled from: SpotlightView.kt */
    static final class b extends g implements kotlin.n.b.a<Paint> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f2825f = new b();

        b() {
            super(0);
        }

        @Override // kotlin.n.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Paint a() {
            return new Paint();
        }
    }

    /* JADX INFO: compiled from: SpotlightView.kt */
    static final class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            e.this.invalidate();
        }
    }

    /* JADX INFO: compiled from: SpotlightView.kt */
    static final class d extends g implements kotlin.n.b.a<Paint> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final d f2827f = new d();

        d() {
            super(0);
        }

        @Override // kotlin.n.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Paint a() {
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            return paint;
        }
    }

    static {
        i iVar = new i(k.a(e.class), "backgroundPaint", "getBackgroundPaint()Landroid/graphics/Paint;");
        k.b(iVar);
        i iVar2 = new i(k.a(e.class), "shapePaint", "getShapePaint()Landroid/graphics/Paint;");
        k.b(iVar2);
        i iVar3 = new i(k.a(e.class), "effectPaint", "getEffectPaint()Landroid/graphics/Paint;");
        k.b(iVar3);
        m = new kotlin.o.e[]{iVar, iVar2, iVar3};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        kotlin.n.c.f.c(context, "context");
        this.f2823f = kotlin.e.a(new a(context, i2));
        this.g = kotlin.e.a(d.f2827f);
        this.h = kotlin.e.a(b.f2825f);
        this.i = new c();
        setWillNotDraw(false);
        setLayerType(2, null);
    }

    private final Paint getBackgroundPaint() {
        kotlin.c cVar = this.f2823f;
        kotlin.o.e eVar = m[0];
        return (Paint) cVar.getValue();
    }

    private final Paint getEffectPaint() {
        kotlin.c cVar = this.h;
        kotlin.o.e eVar = m[2];
        return (Paint) cVar.getValue();
    }

    private final Paint getShapePaint() {
        kotlin.c cVar = this.g;
        kotlin.o.e eVar = m[1];
        return (Paint) cVar.getValue();
    }

    public final void a(long j, TimeInterpolator timeInterpolator, Animator.AnimatorListener animatorListener) {
        kotlin.n.c.f.c(timeInterpolator, "interpolator");
        kotlin.n.c.f.c(animatorListener, "listener");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        objectAnimatorOfFloat.addListener(animatorListener);
        objectAnimatorOfFloat.start();
    }

    public final void b(Animator.AnimatorListener animatorListener) {
        ValueAnimator valueAnimator;
        kotlin.n.c.f.c(animatorListener, "listener");
        f fVar = this.l;
        if (fVar == null || (valueAnimator = this.j) == null) {
            return;
        }
        float[] fArr = new float[2];
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
        }
        fArr[0] = ((Float) animatedValue).floatValue();
        fArr[1] = 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setDuration(fVar.e().b());
        valueAnimatorOfFloat.setInterpolator(fVar.e().a());
        valueAnimatorOfFloat.addUpdateListener(this.i);
        valueAnimatorOfFloat.addListener(animatorListener);
        this.j = valueAnimatorOfFloat;
        ValueAnimator valueAnimator2 = this.k;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.k = null;
        ValueAnimator valueAnimator3 = this.j;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    public final void c(long j, TimeInterpolator timeInterpolator, Animator.AnimatorListener animatorListener) {
        kotlin.n.c.f.c(timeInterpolator, "interpolator");
        kotlin.n.c.f.c(animatorListener, "listener");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(timeInterpolator);
        objectAnimatorOfFloat.addListener(animatorListener);
        objectAnimatorOfFloat.start();
    }

    public final void d(f fVar, Animator.AnimatorListener animatorListener) {
        kotlin.n.c.f.c(fVar, "target");
        kotlin.n.c.f.c(animatorListener, "listener");
        removeAllViews();
        addView(fVar.d(), -1, -1);
        this.l = fVar;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(fVar.e().b());
        valueAnimatorOfFloat.setInterpolator(fVar.e().a());
        valueAnimatorOfFloat.addUpdateListener(this.i);
        valueAnimatorOfFloat.addListener(animatorListener);
        this.j = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(fVar.b().b());
        valueAnimatorOfFloat2.setInterpolator(fVar.b().a());
        valueAnimatorOfFloat2.setRepeatMode(fVar.b().d());
        valueAnimatorOfFloat2.setRepeatCount(-1);
        valueAnimatorOfFloat2.addUpdateListener(this.i);
        valueAnimatorOfFloat2.addListener(animatorListener);
        this.k = valueAnimatorOfFloat2;
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        ValueAnimator valueAnimator2 = this.k;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.n.c.f.c(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), getBackgroundPaint());
        f fVar = this.l;
        ValueAnimator valueAnimator = this.j;
        ValueAnimator valueAnimator2 = this.k;
        if (fVar != null && valueAnimator2 != null) {
            b.e.a.g.a aVarB = fVar.b();
            PointF pointFA = fVar.a();
            Object animatedValue = valueAnimator2.getAnimatedValue();
            if (animatedValue == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
            }
            aVarB.c(canvas, pointFA, ((Float) animatedValue).floatValue(), getEffectPaint());
        }
        if (fVar == null || valueAnimator == null) {
            return;
        }
        b.e.a.h.c cVarE = fVar.e();
        PointF pointFA2 = fVar.a();
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        if (animatedValue2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
        }
        cVarE.c(canvas, pointFA2, ((Float) animatedValue2).floatValue(), getShapePaint());
    }
}
