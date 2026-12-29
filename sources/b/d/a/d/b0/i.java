package b.d.a.d.b0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: RelativeCornerSize.java */
/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f2525a;

    public i(float f2) {
        this.f2525a = f2;
    }

    @Override // b.d.a.d.b0.c
    public float a(RectF rectF) {
        return this.f2525a * rectF.height();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f2525a == ((i) obj).f2525a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2525a)});
    }
}
