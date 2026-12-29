package com.bumptech.glide.load.n.c;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import java.io.File;

/* JADX INFO: compiled from: HardwareConfigState.java */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final File f3491c = new File("/proc/self/fd");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile p f3492d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile int f3493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f3494b = true;

    private p() {
    }

    static p a() {
        if (f3492d == null) {
            synchronized (p.class) {
                if (f3492d == null) {
                    f3492d = new p();
                }
            }
        }
        return f3492d;
    }

    private synchronized boolean b() {
        boolean z = true;
        int i = this.f3493a + 1;
        this.f3493a = i;
        if (i >= 50) {
            this.f3493a = 0;
            int length = f3491c.list().length;
            if (length >= 700) {
                z = false;
            }
            this.f3494b = z;
            if (!this.f3494b && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit 700");
            }
        }
        return this.f3494b;
    }

    @TargetApi(26)
    boolean c(int i, int i2, BitmapFactory.Options options, com.bumptech.glide.load.b bVar, boolean z, boolean z2) {
        if (!z || Build.VERSION.SDK_INT < 26 || z2) {
            return false;
        }
        boolean z3 = i >= 128 && i2 >= 128 && b();
        if (z3) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return z3;
    }
}
