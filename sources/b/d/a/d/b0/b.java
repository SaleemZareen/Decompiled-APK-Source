package b.d.a.d.b0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: AdjustedCornerSize.java */
/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f2513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f2514b;

    public b(float f2, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f2513a;
            f2 += ((b) cVar).f2514b;
        }
        this.f2513a = cVar;
        this.f2514b = f2;
    }

    @Override // b.d.a.d.b0.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f2513a.a(rectF) + this.f2514b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2513a.equals(bVar.f2513a) && this.f2514b == bVar.f2514b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2513a, Float.valueOf(this.f2514b)});
    }
}
