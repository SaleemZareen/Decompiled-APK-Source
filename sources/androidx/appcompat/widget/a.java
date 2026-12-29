package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: AbsActionBarView.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final C0048a f1078f;
    protected final Context g;
    protected ActionMenuView h;
    protected ActionMenuPresenter i;
    protected int j;
    protected a.h.l.y k;
    private boolean l;
    private boolean m;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    protected class C0048a implements a.h.l.z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1079a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1080b;

        protected C0048a() {
        }

        @Override // a.h.l.z
        public void a(View view) {
            this.f1079a = true;
        }

        @Override // a.h.l.z
        public void b(View view) {
            if (this.f1079a) {
                return;
            }
            a aVar = a.this;
            aVar.k = null;
            a.super.setVisibility(this.f1080b);
        }

        @Override // a.h.l.z
        public void c(View view) {
            a.super.setVisibility(0);
            this.f1079a = false;
        }

        public C0048a d(a.h.l.y yVar, int i) {
            a.this.k = yVar;
            this.f1080b = i;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected static int d(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    protected int c(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    protected int e(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public a.h.l.y f(int i, long j) {
        a.h.l.y yVar = this.k;
        if (yVar != null) {
            yVar.b();
        }
        if (i != 0) {
            a.h.l.y yVarD = a.h.l.u.d(this);
            yVarD.a(0.0f);
            yVarD.d(j);
            C0048a c0048a = this.f1078f;
            c0048a.d(yVarD, i);
            yVarD.f(c0048a);
            return yVarD;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        a.h.l.y yVarD2 = a.h.l.u.d(this);
        yVarD2.a(1.0f);
        yVarD2.d(j);
        C0048a c0048a2 = this.f1078f;
        c0048a2.d(yVarD2, i);
        yVarD2.f(c0048a2);
        return yVarD2;
    }

    public int getAnimatedVisibility() {
        return this.k != null ? this.f1078f.f1080b : getVisibility();
    }

    public int getContentHeight() {
        return this.j;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, a.a.j.f49a, a.a.a.f2c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(a.a.j.j, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.i;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.I(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.m = false;
        }
        if (!this.m) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.m = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.m = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.l = false;
        }
        if (!this.l) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.l = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.l = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i);

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            a.h.l.y yVar = this.k;
            if (yVar != null) {
                yVar.b();
            }
            super.setVisibility(i);
        }
    }

    a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1078f = new C0048a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(a.a.a.f0a, typedValue, true) || typedValue.resourceId == 0) {
            this.g = context;
        } else {
            this.g = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }
}
