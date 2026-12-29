package b.c.a.a.e;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PieRadarHighlighter.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<T extends com.github.mikephil.charting.charts.c> implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected T f2211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<c> f2212b = new ArrayList();

    public g(T t) {
        this.f2211a = t;
    }

    @Override // b.c.a.a.e.e
    public c a(float f2, float f3) {
        if (this.f2211a.x(f2, f3) > this.f2211a.getRadius()) {
            return null;
        }
        float fY = this.f2211a.y(f2, f3);
        T t = this.f2211a;
        if (t instanceof PieChart) {
            fY /= t.getAnimator().b();
        }
        int iZ = this.f2211a.z(fY);
        if (iZ < 0 || iZ >= this.f2211a.getData().l().e0()) {
            return null;
        }
        return b(iZ, f2, f3);
    }

    protected abstract c b(int i, float f2, float f3);
}
