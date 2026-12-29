package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import androidx.lifecycle.k;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Field f830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Field f831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Field f832e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f833a;

    ImmLeaksCleaner(Activity activity) {
        this.f833a = activity;
    }

    private static void h() {
        try {
            f829b = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f831d = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f832e = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f830c = declaredField3;
            declaredField3.setAccessible(true);
            f829b = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.i
    public void d(k kVar, g.a aVar) {
        if (aVar != g.a.ON_DESTROY) {
            return;
        }
        if (f829b == 0) {
            h();
        }
        if (f829b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f833a.getSystemService("input_method");
            try {
                Object obj = f830c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f831d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f832e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused) {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (ClassCastException unused2) {
                    } catch (IllegalAccessException unused3) {
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
