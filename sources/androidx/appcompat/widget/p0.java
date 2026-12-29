package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Build;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: TintContextWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class p0 extends ContextWrapper {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f1171c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ArrayList<WeakReference<p0>> f1172d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f1173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources.Theme f1174b;

    private p0(Context context) {
        super(context);
        if (!x0.b()) {
            this.f1173a = new r0(this, context.getResources());
            this.f1174b = null;
            return;
        }
        x0 x0Var = new x0(this, context.getResources());
        this.f1173a = x0Var;
        Resources.Theme themeNewTheme = x0Var.newTheme();
        this.f1174b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        if ((context instanceof p0) || (context.getResources() instanceof r0) || (context.getResources() instanceof x0)) {
            return false;
        }
        return Build.VERSION.SDK_INT < 21 || x0.b();
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f1171c) {
            ArrayList<WeakReference<p0>> arrayList = f1172d;
            if (arrayList == null) {
                f1172d = new ArrayList<>();
            } else {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference<p0> weakReference = f1172d.get(size);
                    if (weakReference == null || weakReference.get() == null) {
                        f1172d.remove(size);
                    }
                }
                int size2 = f1172d.size() - 1;
                while (true) {
                    if (size2 < 0) {
                        break;
                    }
                    WeakReference<p0> weakReference2 = f1172d.get(size2);
                    p0 p0Var = weakReference2 != null ? weakReference2.get() : null;
                    if (p0Var != null && p0Var.getBaseContext() == context) {
                        return p0Var;
                    }
                    size2--;
                }
            }
            p0 p0Var2 = new p0(context);
            f1172d.add(new WeakReference<>(p0Var2));
            return p0Var2;
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f1173a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f1173a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f1174b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.f1174b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
