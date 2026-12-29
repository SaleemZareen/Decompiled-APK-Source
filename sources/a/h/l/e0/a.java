package a.h.l.e0;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* JADX INFO: compiled from: PathInterpolatorApi14.java */
/* JADX INFO: loaded from: classes.dex */
class a implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f474b;

    a(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = ((int) (length / 0.002f)) + 1;
        this.f473a = new float[i];
        this.f474b = new float[i];
        float[] fArr = new float[2];
        for (int i2 = 0; i2 < i; i2++) {
            pathMeasure.getPosTan((i2 * length) / (i - 1), fArr, null);
            this.f473a[i2] = fArr[0];
            this.f474b[i2] = fArr[1];
        }
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f2) {
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        int i = 0;
        int length = this.f473a.length - 1;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f2 < this.f473a[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f473a;
        float f3 = fArr[length] - fArr[i];
        if (f3 == 0.0f) {
            return this.f474b[i];
        }
        float f4 = (f2 - fArr[i]) / f3;
        float[] fArr2 = this.f474b;
        float f5 = fArr2[i];
        return f5 + (f4 * (fArr2[length] - f5));
    }
}
