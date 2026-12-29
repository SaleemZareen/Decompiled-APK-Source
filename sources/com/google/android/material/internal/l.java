package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
/* JADX INFO: loaded from: classes.dex */
final class l {
    private static boolean k;
    private static Constructor<StaticLayout> l;
    private static Object m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CharSequence f7503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f7504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7505c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7507e;
    private boolean i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7506d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Layout.Alignment f7508f = Layout.Alignment.ALIGN_NORMAL;
    private int g = Integer.MAX_VALUE;
    private boolean h = true;
    private TextUtils.TruncateAt j = null;

    /* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
    static class a extends Exception {
        a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    private l(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f7503a = charSequence;
        this.f7504b = textPaint;
        this.f7505c = i;
        this.f7507e = charSequence.length();
    }

    private void b() throws a {
        Class<?> cls;
        if (k) {
            return;
        }
        try {
            boolean z = this.i && Build.VERSION.SDK_INT >= 23;
            if (Build.VERSION.SDK_INT >= 18) {
                cls = TextDirectionHeuristic.class;
                m = z ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            } else {
                ClassLoader classLoader = l.class.getClassLoader();
                String str = this.i ? "RTL" : "LTR";
                Class<?> clsLoadClass = classLoader.loadClass("android.text.TextDirectionHeuristic");
                Class<?> clsLoadClass2 = classLoader.loadClass("android.text.TextDirectionHeuristics");
                m = clsLoadClass2.getField(str).get(clsLoadClass2);
                cls = clsLoadClass;
            }
            Class cls2 = Integer.TYPE;
            Class cls3 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls2, cls2, TextPaint.class, cls2, Layout.Alignment.class, cls, cls3, cls3, Boolean.TYPE, TextUtils.TruncateAt.class, cls2, cls2);
            l = declaredConstructor;
            declaredConstructor.setAccessible(true);
            k = true;
        } catch (Exception e2) {
            throw new a(e2);
        }
    }

    public static l c(CharSequence charSequence, TextPaint textPaint, int i) {
        return new l(charSequence, textPaint, i);
    }

    public StaticLayout a() throws a {
        if (this.f7503a == null) {
            this.f7503a = BuildConfig.FLAVOR;
        }
        int iMax = Math.max(0, this.f7505c);
        CharSequence charSequenceEllipsize = this.f7503a;
        if (this.g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f7504b, iMax, this.j);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f7507e);
        this.f7507e = iMin;
        if (Build.VERSION.SDK_INT < 23) {
            b();
            try {
                Constructor<StaticLayout> constructor = l;
                a.h.k.h.c(constructor);
                Object obj = m;
                a.h.k.h.c(obj);
                return constructor.newInstance(charSequenceEllipsize, Integer.valueOf(this.f7506d), Integer.valueOf(this.f7507e), this.f7504b, Integer.valueOf(iMax), this.f7508f, obj, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.h), null, Integer.valueOf(iMax), Integer.valueOf(this.g));
            } catch (Exception e2) {
                throw new a(e2);
            }
        }
        if (this.i) {
            this.f7508f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f7506d, iMin, this.f7504b, iMax);
        builderObtain.setAlignment(this.f7508f);
        builderObtain.setIncludePad(this.h);
        builderObtain.setTextDirection(this.i ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.j;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.g);
        return builderObtain.build();
    }

    public l d(Layout.Alignment alignment) {
        this.f7508f = alignment;
        return this;
    }

    public l e(TextUtils.TruncateAt truncateAt) {
        this.j = truncateAt;
        return this;
    }

    public l f(boolean z) {
        this.h = z;
        return this;
    }

    public l g(boolean z) {
        this.i = z;
        return this;
    }

    public l h(int i) {
        this.g = i;
        return this;
    }
}
