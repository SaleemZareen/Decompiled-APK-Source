package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: compiled from: TooltipPopup.java */
/* JADX INFO: loaded from: classes.dex */
class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f1221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f1222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f1223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f1224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f1225f;
    private final int[] g;

    w0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1223d = layoutParams;
        this.f1224e = new Rect();
        this.f1225f = new int[2];
        this.g = new int[2];
        this.f1220a = context;
        View viewInflate = LayoutInflater.from(context).inflate(a.a.g.s, (ViewGroup) null);
        this.f1221b = viewInflate;
        this.f1222c = (TextView) viewInflate.findViewById(a.a.f.s);
        layoutParams.setTitle(w0.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = a.a.i.f43a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i, int i2, boolean z, WindowManager.LayoutParams layoutParams) {
        int height;
        int i3;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1220a.getResources().getDimensionPixelOffset(a.a.d.j);
        if (view.getWidth() < dimensionPixelOffset) {
            i = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1220a.getResources().getDimensionPixelOffset(a.a.d.i);
            height = i2 + dimensionPixelOffset2;
            i3 = i2 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i3 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1220a.getResources().getDimensionPixelOffset(z ? a.a.d.l : a.a.d.k);
        View viewB = b(view);
        if (viewB == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewB.getWindowVisibleDisplayFrame(this.f1224e);
        Rect rect = this.f1224e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f1220a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1224e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewB.getLocationOnScreen(this.g);
        view.getLocationOnScreen(this.f1225f);
        int[] iArr = this.f1225f;
        int i4 = iArr[0];
        int[] iArr2 = this.g;
        iArr[0] = i4 - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (iArr[0] + i) - (viewB.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1221b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f1221b.getMeasuredHeight();
        int[] iArr3 = this.f1225f;
        int i5 = ((iArr3[1] + i3) - dimensionPixelOffset3) - measuredHeight;
        int i6 = iArr3[1] + height + dimensionPixelOffset3;
        if (z) {
            if (i5 >= 0) {
                layoutParams.y = i5;
                return;
            } else {
                layoutParams.y = i6;
                return;
            }
        }
        if (measuredHeight + i6 <= this.f1224e.height()) {
            layoutParams.y = i6;
        } else {
            layoutParams.y = i5;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    void c() {
        if (d()) {
            ((WindowManager) this.f1220a.getSystemService("window")).removeView(this.f1221b);
        }
    }

    boolean d() {
        return this.f1221b.getParent() != null;
    }

    void e(View view, int i, int i2, boolean z, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f1222c.setText(charSequence);
        a(view, i, i2, z, this.f1223d);
        ((WindowManager) this.f1220a.getSystemService("window")).addView(this.f1221b, this.f1223d);
    }
}
