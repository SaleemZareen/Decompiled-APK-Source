package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: EdgeEffectCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EdgeEffect f1553a;

    @Deprecated
    public d(Context context) {
        this.f1553a = new EdgeEffect(context);
    }

    public static void d(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 21) {
            edgeEffect.onPull(f2, f3);
        } else {
            edgeEffect.onPull(f2);
        }
    }

    @Deprecated
    public boolean a(Canvas canvas) {
        return this.f1553a.draw(canvas);
    }

    @Deprecated
    public void b() {
        this.f1553a.finish();
    }

    @Deprecated
    public boolean c() {
        return this.f1553a.isFinished();
    }

    @Deprecated
    public void e(int i, int i2) {
        this.f1553a.setSize(i, i2);
    }
}
