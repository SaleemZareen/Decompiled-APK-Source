package b.d.a.d.a0;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: ShadowRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final int[] i = new int[3];
    private static final float[] j = {0.0f, 0.5f, 1.0f};
    private static final int[] k = new int[4];
    private static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f2500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f2501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f2502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2505f;
    private final Path g;
    private Paint h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i2, float f2, float f3) {
        boolean z = f3 < 0.0f;
        Path path = this.g;
        if (z) {
            int[] iArr = k;
            iArr[0] = 0;
            iArr[1] = this.f2505f;
            iArr[2] = this.f2504e;
            iArr[3] = this.f2503d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f2, f3);
            path.close();
            float f4 = -i2;
            rectF.inset(f4, f4);
            int[] iArr2 = k;
            iArr2[0] = 0;
            iArr2[1] = this.f2503d;
            iArr2[2] = this.f2504e;
            iArr2[3] = this.f2505f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f5 = 1.0f - (i2 / fWidth);
        float[] fArr = l;
        fArr[1] = f5;
        fArr[2] = ((1.0f - f5) / 2.0f) + f5;
        this.f2501b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.h);
        }
        canvas.drawArc(rectF, f2, f3, true, this.f2501b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i2) {
        rectF.bottom += i2;
        rectF.offset(0.0f, -i2);
        int[] iArr = i;
        iArr[0] = this.f2505f;
        iArr[1] = this.f2504e;
        iArr[2] = this.f2503d;
        Paint paint = this.f2502c;
        float f2 = rectF.left;
        paint.setShader(new LinearGradient(f2, rectF.top, f2, rectF.bottom, iArr, j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f2502c);
        canvas.restore();
    }

    public Paint c() {
        return this.f2500a;
    }

    public void d(int i2) {
        this.f2503d = a.h.e.a.i(i2, 68);
        this.f2504e = a.h.e.a.i(i2, 20);
        this.f2505f = a.h.e.a.i(i2, 0);
        this.f2500a.setColor(this.f2503d);
    }

    public a(int i2) {
        this.g = new Path();
        this.h = new Paint();
        this.f2500a = new Paint();
        d(i2);
        this.h.setColor(0);
        Paint paint = new Paint(4);
        this.f2501b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f2502c = new Paint(paint);
    }
}
