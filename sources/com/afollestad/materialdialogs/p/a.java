package com.afollestad.materialdialogs.p;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.IBinder;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.e;

/* JADX INFO: compiled from: DialogUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: com.afollestad.materialdialogs.p.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DialogUtils.java */
    static class RunnableC0109a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ MaterialDialog f3006f;
        final /* synthetic */ MaterialDialog.d g;

        RunnableC0109a(MaterialDialog materialDialog, MaterialDialog.d dVar) {
            this.f3006f = materialDialog;
            this.g = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3006f.h().requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) this.g.g().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f3006f.h(), 1);
            }
        }
    }

    /* JADX INFO: compiled from: DialogUtils.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3007a;

        static {
            int[] iArr = new int[e.values().length];
            f3007a = iArr;
            try {
                iArr[e.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3007a[e.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static int a(int i, float f2) {
        return Color.argb(Math.round(Color.alpha(i) * f2), Color.red(i), Color.green(i), Color.blue(i));
    }

    public static ColorStateList b(Context context, int i) {
        int iL = l(context, R.attr.textColorPrimary);
        if (i == 0) {
            i = iL;
        }
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{a(i, 0.4f), i});
    }

    public static int c(Context context, int i) {
        return androidx.core.content.a.d(context, i);
    }

    public static int d(Context context) {
        return a(g(l(context, R.attr.textColorPrimary)) ? -16777216 : -1, 0.3f);
    }

    private static int e(e eVar) {
        int i = b.f3007a[eVar.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public static void f(DialogInterface dialogInterface, MaterialDialog.d dVar) {
        InputMethodManager inputMethodManager;
        MaterialDialog materialDialog = (MaterialDialog) dialogInterface;
        if (materialDialog.h() == null || (inputMethodManager = (InputMethodManager) dVar.g().getSystemService("input_method")) == null) {
            return;
        }
        View currentFocus = materialDialog.getCurrentFocus();
        IBinder windowToken = currentFocus != null ? currentFocus.getWindowToken() : materialDialog.l().getWindowToken();
        if (windowToken != null) {
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    public static boolean g(int i) {
        double dRed = Color.red(i);
        Double.isNaN(dRed);
        double dGreen = Color.green(i);
        Double.isNaN(dGreen);
        double d2 = (dRed * 0.299d) + (dGreen * 0.587d);
        double dBlue = Color.blue(i);
        Double.isNaN(dBlue);
        return 1.0d - ((d2 + (dBlue * 0.114d)) / 255.0d) >= 0.5d;
    }

    public static <T> boolean h(T t, T[] tArr) {
        if (tArr != null && tArr.length != 0) {
            for (T t2 : tArr) {
                if (t2.equals(t)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ColorStateList i(Context context, int i, ColorStateList colorStateList) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        try {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(0);
            if (typedValuePeekValue == null) {
                typedArrayObtainStyledAttributes.recycle();
                return colorStateList;
            }
            int i2 = typedValuePeekValue.type;
            if (i2 >= 28 && i2 <= 31) {
                ColorStateList colorStateListB = b(context, typedValuePeekValue.data);
                typedArrayObtainStyledAttributes.recycle();
                return colorStateListB;
            }
            ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(0);
            if (colorStateList2 != null) {
                typedArrayObtainStyledAttributes.recycle();
                return colorStateList2;
            }
            typedArrayObtainStyledAttributes.recycle();
            return colorStateList;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean j(Context context, int i) {
        return k(context, i, false);
    }

    public static boolean k(Context context, int i, boolean z) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        try {
            return typedArrayObtainStyledAttributes.getBoolean(0, z);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int l(Context context, int i) {
        return m(context, i, 0);
    }

    public static int m(Context context, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, i2);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int n(Context context, int i) {
        return o(context, i, -1);
    }

    private static int o(Context context, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        try {
            return typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i2);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static Drawable p(Context context, int i) {
        return q(context, i, null);
    }

    private static Drawable q(Context context, int i, Drawable drawable) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        try {
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(0);
            if (drawable2 != null || drawable == null) {
                drawable = drawable2;
            }
            return drawable;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static e r(Context context, int i, e eVar) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        try {
            int i2 = typedArrayObtainStyledAttributes.getInt(0, e(eVar));
            if (i2 != 1) {
                return i2 != 2 ? e.START : e.END;
            }
            return e.CENTER;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static String s(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return (String) typedValue.string;
    }

    public static void t(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT < 16) {
            view.setBackgroundDrawable(drawable);
        } else {
            view.setBackground(drawable);
        }
    }

    public static void u(DialogInterface dialogInterface, MaterialDialog.d dVar) {
        MaterialDialog materialDialog = (MaterialDialog) dialogInterface;
        if (materialDialog.h() == null) {
            return;
        }
        materialDialog.h().post(new RunnableC0109a(materialDialog, dVar));
    }
}
