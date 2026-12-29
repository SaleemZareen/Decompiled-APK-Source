package com.bumptech.glide.load.engine.a0;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: compiled from: MemorySizeCalculator.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f3202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f3204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3205d;

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    public static final class a {
        static final int i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Context f3206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ActivityManager f3207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c f3208c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f3210e;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f3209d = 2.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f3211f = 0.4f;
        float g = 0.33f;
        int h = 4194304;

        static {
            i = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f3210e = i;
            this.f3206a = context;
            this.f3207b = (ActivityManager) context.getSystemService("activity");
            this.f3208c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !i.e(this.f3207b)) {
                return;
            }
            this.f3210e = 0.0f;
        }

        public i a() {
            return new i(this);
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f3212a;

        b(DisplayMetrics displayMetrics) {
            this.f3212a = displayMetrics;
        }

        @Override // com.bumptech.glide.load.engine.a0.i.c
        public int a() {
            return this.f3212a.heightPixels;
        }

        @Override // com.bumptech.glide.load.engine.a0.i.c
        public int b() {
            return this.f3212a.widthPixels;
        }
    }

    /* JADX INFO: compiled from: MemorySizeCalculator.java */
    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        this.f3204c = aVar.f3206a;
        int i = e(aVar.f3207b) ? aVar.h / 2 : aVar.h;
        this.f3205d = i;
        int iC = c(aVar.f3207b, aVar.f3211f, aVar.g);
        float fB = aVar.f3208c.b() * aVar.f3208c.a() * 4;
        int iRound = Math.round(aVar.f3210e * fB);
        int iRound2 = Math.round(fB * aVar.f3209d);
        int i2 = iC - i;
        int i3 = iRound2 + iRound;
        if (i3 <= i2) {
            this.f3203b = iRound2;
            this.f3202a = iRound;
        } else {
            float f2 = i2;
            float f3 = aVar.f3210e;
            float f4 = aVar.f3209d;
            float f5 = f2 / (f3 + f4);
            this.f3203b = Math.round(f4 * f5);
            this.f3202a = Math.round(f5 * aVar.f3210e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(f(this.f3203b));
            sb.append(", pool size: ");
            sb.append(f(this.f3202a));
            sb.append(", byte array size: ");
            sb.append(f(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > iC);
            sb.append(", max size: ");
            sb.append(f(iC));
            sb.append(", memoryClass: ");
            sb.append(aVar.f3207b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(e(aVar.f3207b));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f2, float f3) {
        float memoryClass = activityManager.getMemoryClass() * 1024 * 1024;
        if (e(activityManager)) {
            f2 = f3;
        }
        return Math.round(memoryClass * f2);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return true;
    }

    private String f(int i) {
        return Formatter.formatFileSize(this.f3204c, i);
    }

    public int a() {
        return this.f3205d;
    }

    public int b() {
        return this.f3202a;
    }

    public int d() {
        return this.f3203b;
    }
}
