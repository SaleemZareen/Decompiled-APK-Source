package a.t;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: compiled from: PathProperty.java */
/* JADX INFO: loaded from: classes.dex */
class h<T> extends Property<T, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Property<T, PointF> f678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PathMeasure f679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PointF f682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f683f;

    h(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f681d = new float[2];
        this.f682e = new PointF();
        this.f678a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f679b = pathMeasure;
        this.f680c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(T t) {
        return Float.valueOf(this.f683f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(T t, Float f2) {
        this.f683f = f2.floatValue();
        this.f679b.getPosTan(this.f680c * f2.floatValue(), this.f681d, null);
        PointF pointF = this.f682e;
        float[] fArr = this.f681d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f678a.set(t, pointF);
    }
}
