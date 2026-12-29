package b.b.a;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.TypeCastException;

/* JADX INFO: compiled from: BubbleShowCase.kt */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    private b.b.a.b.a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2140f;
    private final WeakReference<Activity> g;
    private final Drawable h;
    private final String i;
    private final String j;
    private final Drawable k;
    private final Integer l;
    private final Integer m;
    private final Integer n;
    private final Integer o;
    private final String p;
    private final boolean q;
    private final boolean r;
    private final b s;
    private final List<a> t;
    private final WeakReference<View> u;
    private final g v;
    private final o w;
    private final boolean x;
    private final boolean y;
    private RelativeLayout z;

    /* JADX INFO: compiled from: BubbleShowCase.kt */
    public enum a {
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    /* JADX INFO: compiled from: BubbleShowCase.kt */
    public enum b {
        VIEW_LAYOUT,
        /* JADX INFO: Fake field, exist only in values array */
        VIEW_SURFACE
    }

    /* JADX INFO: compiled from: BubbleShowCase.kt */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!d.this.q) {
                d.this.q();
            }
            g gVar = d.this.v;
            if (gVar != null) {
                gVar.c(d.this);
            }
        }
    }

    /* JADX INFO: renamed from: b.b.a.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BubbleShowCase.kt */
    public static final class C0078d implements i {
        C0078d() {
        }

        @Override // b.b.a.i
        public void a() {
            g gVar = d.this.v;
            if (gVar != null) {
                gVar.a(d.this);
            }
        }

        @Override // b.b.a.i
        public void b() {
            d.this.q();
            g gVar = d.this.v;
            if (gVar != null) {
                gVar.b(d.this);
            }
        }
    }

    /* JADX INFO: compiled from: BubbleShowCase.kt */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            g gVar = d.this.v;
            if (gVar != null) {
                gVar.d(d.this);
            }
        }
    }

    /* JADX INFO: compiled from: BubbleShowCase.kt */
    static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            List list;
            a aVar;
            Object obj = d.this.u.get();
            if (obj == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            View view = (View) obj;
            if (d.this.t.isEmpty()) {
                n nVar = n.f2167a;
                Object obj2 = d.this.g.get();
                if (obj2 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(obj2, "mActivity.get()!!");
                kotlin.n.c.f.b(view, "target");
                if (nVar.h((Activity) obj2, view)) {
                    list = d.this.t;
                    aVar = a.TOP;
                } else {
                    list = d.this.t;
                    aVar = a.BOTTOM;
                }
                list.add(aVar);
                d dVar = d.this;
                dVar.A = dVar.t();
            }
            if (!d.this.F(view)) {
                d.this.q();
                return;
            }
            d dVar2 = d.this;
            dVar2.o(view, dVar2.z);
            d dVar3 = d.this;
            b.b.a.b.a aVar2 = dVar3.A;
            if (aVar2 != null) {
                dVar3.m(view, aVar2, d.this.z);
            } else {
                kotlin.n.c.f.f();
                throw null;
            }
        }
    }

    public d(b.b.a.f fVar) {
        kotlin.n.c.f.c(fVar, "builder");
        this.f2135a = "BubbleShowCasePrefs";
        this.f2136b = 731;
        this.f2137c = 200;
        this.f2138d = 700;
        this.f2139e = 700;
        this.f2140f = 420;
        WeakReference<Activity> weakReferenceE = fVar.e();
        if (weakReferenceE == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        this.g = weakReferenceE;
        this.h = fVar.m();
        this.i = fVar.v();
        this.j = fVar.r();
        this.k = fVar.i();
        this.l = fVar.g();
        this.m = fVar.u();
        this.n = fVar.w();
        this.o = fVar.s();
        this.p = fVar.q();
        this.q = fVar.k();
        this.r = fVar.j();
        this.s = fVar.l();
        this.t = fVar.f();
        this.u = fVar.t();
        this.v = fVar.h();
        this.w = fVar.p();
        Boolean boolN = fVar.n();
        if (boolN == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        this.x = boolN.booleanValue();
        Boolean boolO = fVar.o();
        if (boolO != null) {
            this.y = boolO.booleanValue();
        } else {
            kotlin.n.c.f.f();
            throw null;
        }
    }

    private final ViewGroup A(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
        kotlin.n.c.f.b(viewGroup, "androidContent");
        ViewParent parent = viewGroup.getParent();
        kotlin.n.c.f.b(parent, "androidContent.parent");
        ViewParent parent2 = parent.getParent();
        if (parent2 != null) {
            return (ViewGroup) parent2;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    private final int B(View view) {
        return n.f2167a.b(view) - w();
    }

    private final int C(View view) {
        return n.f2167a.c(view) - x();
    }

    private final boolean D(String str) {
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        SharedPreferences sharedPreferences = activity.getSharedPreferences(this.f2135a, 0);
        kotlin.n.c.f.b(sharedPreferences, "mPrefs");
        return z(sharedPreferences, str) != null;
    }

    private final boolean E() {
        Activity activity = this.g.get();
        if (activity != null) {
            kotlin.n.c.f.b(activity, "mActivity.get()!!");
            return activity.getResources().getBoolean(j.f2158a);
        }
        kotlin.n.c.f.f();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean F(View view) {
        if (view == null || B(view) < 0 || C(view) < 0) {
            return false;
        }
        return (B(view) == 0 && C(view) == 0) ? false : true;
    }

    private final void G() {
        o oVar = this.w;
        if (oVar != null) {
            oVar.onDismiss();
        }
    }

    private final void H(String str) {
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        SharedPreferences sharedPreferences = activity.getSharedPreferences(this.f2135a, 0);
        kotlin.n.c.f.b(sharedPreferences, "mPrefs");
        J(sharedPreferences, str, str);
    }

    private final void I(RelativeLayout relativeLayout) {
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new e());
        }
    }

    private final void J(SharedPreferences sharedPreferences, String str, String str2) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    private final Bitmap L(View view, b bVar) {
        return (bVar == null || bVar == b.VIEW_LAYOUT) ? M(view) : N(view);
    }

    private final Bitmap M(View view) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        kotlin.n.c.f.b(activity, "mActivity.get()!!");
        View childAt = A(activity).getChildAt(0);
        childAt.buildDrawingCache();
        kotlin.n.c.f.b(childAt, "currentScreenView");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(childAt.getDrawingCache(), B(view), C(view), view.getWidth(), view.getHeight());
        kotlin.n.c.f.b(bitmapCreateBitmap, "Bitmap.createBitmap(curr…width, targetView.height)");
        childAt.setDrawingCacheEnabled(false);
        childAt.destroyDrawingCache();
        return bitmapCreateBitmap;
    }

    private final Bitmap N(View view) {
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        view.setDrawingCacheEnabled(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache());
        kotlin.n.c.f.b(bitmapCreateBitmap, "Bitmap.createBitmap(targetView.drawingCache)");
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(View view, b.b.a.b.a aVar, RelativeLayout relativeLayout) {
        int iU;
        int iU2;
        int iY;
        int iU3;
        int iY2;
        int iU4;
        if (view == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        int i = b.b.a.e.f2147a[aVar.g().get(0).ordinal()];
        if (i == 1) {
            layoutParams.addRule(9);
            n nVar = n.f2167a;
            Activity activity = this.g.get();
            if (activity == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            kotlin.n.c.f.b(activity, "mActivity.get()!!");
            if (nVar.h(activity, view)) {
                int iB = B(view) + view.getWidth();
                int iC = C(view);
                if (E()) {
                    Activity activity2 = this.g.get();
                    if (activity2 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity2, "mActivity.get()!!");
                    int iY3 = y(activity2) - (B(view) + view.getWidth());
                    Activity activity3 = this.g.get();
                    if (activity3 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity3, "mActivity.get()!!");
                    iU2 = iY3 - u(y(activity3) - (B(view) + view.getWidth()));
                } else {
                    iU2 = 0;
                }
                layoutParams.setMargins(iB, iC, iU2, 0);
                layoutParams.addRule(10);
            } else {
                int iB2 = B(view) + view.getWidth();
                if (E()) {
                    Activity activity4 = this.g.get();
                    if (activity4 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity4, "mActivity.get()!!");
                    int iY4 = y(activity4) - (B(view) + view.getWidth());
                    Activity activity5 = this.g.get();
                    if (activity5 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity5, "mActivity.get()!!");
                    iU = iY4 - u(y(activity5) - (B(view) + view.getWidth()));
                } else {
                    iU = 0;
                }
                Activity activity6 = this.g.get();
                if (activity6 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity6, "mActivity.get()!!");
                layoutParams.setMargins(iB2, 0, iU, (v(activity6) - C(view)) - view.getHeight());
                layoutParams.addRule(12);
            }
        } else if (i == 2) {
            layoutParams.addRule(11);
            n nVar2 = n.f2167a;
            Activity activity7 = this.g.get();
            if (activity7 == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            kotlin.n.c.f.b(activity7, "mActivity.get()!!");
            if (nVar2.h(activity7, view)) {
                int iB3 = E() ? B(view) - u(B(view)) : 0;
                int iC2 = C(view);
                Activity activity8 = this.g.get();
                if (activity8 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity8, "mActivity.get()!!");
                layoutParams.setMargins(iB3, iC2, y(activity8) - B(view), 0);
                layoutParams.addRule(10);
            } else {
                int iB4 = E() ? B(view) - u(B(view)) : 0;
                Activity activity9 = this.g.get();
                if (activity9 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity9, "mActivity.get()!!");
                int iY5 = y(activity9) - B(view);
                Activity activity10 = this.g.get();
                if (activity10 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity10, "mActivity.get()!!");
                layoutParams.setMargins(iB4, 0, iY5, (v(activity10) - C(view)) - view.getHeight());
                layoutParams.addRule(12);
            }
        } else if (i == 3) {
            layoutParams.addRule(10);
            n nVar3 = n.f2167a;
            Activity activity11 = this.g.get();
            if (activity11 == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            kotlin.n.c.f.b(activity11, "mActivity.get()!!");
            if (nVar3.g(activity11, view)) {
                int iB5 = E() ? B(view) : 0;
                int iC3 = C(view) + view.getHeight();
                if (E()) {
                    Activity activity12 = this.g.get();
                    if (activity12 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity12, "mActivity.get()!!");
                    int iY6 = y(activity12) - B(view);
                    Activity activity13 = this.g.get();
                    if (activity13 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity13, "mActivity.get()!!");
                    iU3 = iY6 - u(y(activity13) - B(view));
                } else {
                    iU3 = 0;
                }
                layoutParams.setMargins(iB5, iC3, iU3, 0);
            } else {
                int iB6 = E() ? (B(view) + view.getWidth()) - u(B(view)) : 0;
                int iC4 = C(view) + view.getHeight();
                if (E()) {
                    Activity activity14 = this.g.get();
                    if (activity14 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity14, "mActivity.get()!!");
                    iY = (y(activity14) - B(view)) - view.getWidth();
                } else {
                    iY = 0;
                }
                layoutParams.setMargins(iB6, iC4, iY, 0);
            }
        } else if (i == 4) {
            layoutParams.addRule(12);
            n nVar4 = n.f2167a;
            Activity activity15 = this.g.get();
            if (activity15 == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            kotlin.n.c.f.b(activity15, "mActivity.get()!!");
            if (nVar4.g(activity15, view)) {
                int iB7 = E() ? B(view) : 0;
                if (E()) {
                    Activity activity16 = this.g.get();
                    if (activity16 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity16, "mActivity.get()!!");
                    int iY7 = y(activity16) - B(view);
                    Activity activity17 = this.g.get();
                    if (activity17 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity17, "mActivity.get()!!");
                    iU4 = iY7 - u(y(activity17) - B(view));
                } else {
                    iU4 = 0;
                }
                Activity activity18 = this.g.get();
                if (activity18 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity18, "mActivity.get()!!");
                layoutParams.setMargins(iB7, 0, iU4, v(activity18) - C(view));
            } else {
                int iB8 = E() ? (B(view) + view.getWidth()) - u(B(view)) : 0;
                if (E()) {
                    Activity activity19 = this.g.get();
                    if (activity19 == null) {
                        kotlin.n.c.f.f();
                        throw null;
                    }
                    kotlin.n.c.f.b(activity19, "mActivity.get()!!");
                    iY2 = (y(activity19) - B(view)) - view.getWidth();
                } else {
                    iY2 = 0;
                }
                Activity activity20 = this.g.get();
                if (activity20 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity20, "mActivity.get()!!");
                layoutParams.setMargins(iB8, 0, iY2, v(activity20) - C(view));
            }
        }
        aVar.w(new RectF(B(view), C(view), B(view) + view.getWidth(), C(view) + view.getHeight()));
        View viewC = aVar.c();
        viewC.setId(p());
        b.b.a.a aVar2 = b.b.a.a.f2125a;
        Animation animationB = aVar2.b(0, this.f2137c);
        if (relativeLayout != null) {
            aVar2.c(viewC, animationB);
            relativeLayout.addView(viewC, layoutParams);
        }
    }

    private final void n(b.b.a.b.a aVar, RelativeLayout relativeLayout) {
        int iY;
        int iY2;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        View viewC = aVar.c();
        viewC.setId(p());
        if (E()) {
            if (E()) {
                Activity activity = this.g.get();
                if (activity == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity, "mActivity.get()!!");
                iY = (y(activity) / 2) - (n.f2167a.a(this.f2140f) / 2);
            } else {
                iY = 0;
            }
            if (E()) {
                Activity activity2 = this.g.get();
                if (activity2 == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                kotlin.n.c.f.b(activity2, "mActivity.get()!!");
                iY2 = (y(activity2) / 2) - (n.f2167a.a(this.f2140f) / 2);
            } else {
                iY2 = 0;
            }
            layoutParams.setMargins(iY, 0, iY2, 0);
        }
        b.b.a.a aVar2 = b.b.a.a.f2125a;
        Animation animationB = aVar2.b(0, this.f2137c);
        if (relativeLayout != null) {
            aVar2.c(viewC, animationB);
            relativeLayout.addView(viewC, layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(View view, RelativeLayout relativeLayout) {
        if (view == null) {
            return;
        }
        Bitmap bitmapL = L(view, this.s);
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        ImageView imageView = new ImageView(activity);
        imageView.setImageBitmap(bitmapL);
        imageView.setOnClickListener(new c());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iB = B(view);
        int iC = C(view);
        Activity activity2 = this.g.get();
        if (activity2 == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        kotlin.n.c.f.b(activity2, "mActivity.get()!!");
        layoutParams.setMargins(iB, iC, y(activity2) - (B(view) + view.getWidth()), 0);
        if (relativeLayout != null) {
            b.b.a.a.f2125a.d(imageView, 0, this.f2139e);
            relativeLayout.addView(imageView, layoutParams);
        }
    }

    private final int p() {
        return Build.VERSION.SDK_INT >= 17 ? View.generateViewId() : ((int) System.currentTimeMillis()) / com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
    }

    private final RelativeLayout s() {
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        if (activity.findViewById(this.f2136b) != null) {
            Activity activity2 = this.g.get();
            if (activity2 == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            View viewFindViewById = activity2.findViewById(this.f2136b);
            kotlin.n.c.f.b(viewFindViewById, "mActivity.get()!!.findVi…yId(FOREGROUND_LAYOUT_ID)");
            return (RelativeLayout) viewFindViewById;
        }
        Activity activity3 = this.g.get();
        if (activity3 == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        RelativeLayout relativeLayout = new RelativeLayout(activity3);
        relativeLayout.setId(this.f2136b);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        Activity activity4 = this.g.get();
        if (activity4 == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        relativeLayout.setBackgroundColor(androidx.core.content.a.d(activity4, k.f2160b));
        relativeLayout.setClickable(true);
        return relativeLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b.b.a.b.a t() {
        b.b.a.b.a aVar = new b.b.a.b.a();
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        kotlin.n.c.f.b(activity, "mActivity.get()!!");
        aVar.f(activity);
        aVar.a(this.t);
        aVar.b(this.l);
        aVar.x(this.m);
        aVar.z(this.n);
        aVar.v(this.o);
        aVar.y(this.i);
        aVar.u(this.j);
        aVar.s(this.h);
        aVar.d(this.k);
        aVar.e(this.r);
        aVar.t(new C0078d());
        return aVar;
    }

    private final int u(int i) {
        n nVar = n.f2167a;
        return i > nVar.a(this.f2140f) ? nVar.a(this.f2140f) : i;
    }

    private final int v(Context context) {
        return n.f2167a.d(context) - x();
    }

    private final int w() {
        RelativeLayout relativeLayout = this.z;
        if (relativeLayout == null) {
            return 0;
        }
        n nVar = n.f2167a;
        if (relativeLayout != null) {
            return nVar.b(relativeLayout);
        }
        kotlin.n.c.f.f();
        throw null;
    }

    private final int x() {
        RelativeLayout relativeLayout = this.z;
        if (relativeLayout == null) {
            return 0;
        }
        n nVar = n.f2167a;
        if (relativeLayout != null) {
            return nVar.c(relativeLayout);
        }
        kotlin.n.c.f.f();
        throw null;
    }

    private final int y(Context context) {
        return n.f2167a.e(context) - w();
    }

    private final String z(SharedPreferences sharedPreferences, String str) {
        return sharedPreferences.getString(str, null);
    }

    public final void K() {
        String str = this.p;
        if (str != null) {
            if (D(str)) {
                G();
                return;
            }
            H(this.p);
        }
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        kotlin.n.c.f.b(activity, "mActivity.get()!!");
        ViewGroup viewGroupA = A(activity);
        RelativeLayout relativeLayoutS = s();
        this.z = relativeLayoutS;
        I(relativeLayoutS);
        this.A = t();
        if (this.u == null || this.t.size() > 1) {
            b.b.a.b.a aVar = this.A;
            if (aVar == null) {
                kotlin.n.c.f.f();
                throw null;
            }
            n(aVar, this.z);
        } else {
            new Handler().postDelayed(new f(), this.f2138d);
        }
        if (this.x) {
            b.b.a.a aVar2 = b.b.a.a.f2125a;
            Animation animationA = aVar2.a(0, this.f2138d);
            RelativeLayout relativeLayout = this.z;
            if (relativeLayout != null) {
                if (relativeLayout == null) {
                    kotlin.n.c.f.f();
                    throw null;
                }
                aVar2.c(relativeLayout, animationA);
                viewGroupA.addView(relativeLayout);
            }
        }
    }

    public final void q() {
        RelativeLayout relativeLayout = this.z;
        if (relativeLayout != null && this.y) {
            r();
        } else if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        G();
    }

    public final void r() {
        Activity activity = this.g.get();
        if (activity == null) {
            kotlin.n.c.f.f();
            throw null;
        }
        kotlin.n.c.f.b(activity, "mActivity.get()!!");
        A(activity).removeView(this.z);
        this.z = null;
    }
}
