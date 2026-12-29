package b.d.a.d.m;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: MatrixEvaluator.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements TypeEvaluator<Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f2633a = new float[9];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float[] f2634b = new float[9];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f2635c = new Matrix();

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix evaluate(float f2, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.f2633a);
        matrix2.getValues(this.f2634b);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.f2634b;
            float f3 = fArr[i];
            float[] fArr2 = this.f2633a;
            fArr[i] = fArr2[i] + ((f3 - fArr2[i]) * f2);
        }
        this.f2635c.setValues(this.f2634b);
        return this.f2635c;
    }
}
