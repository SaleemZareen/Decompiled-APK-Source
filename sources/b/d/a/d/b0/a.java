package b.d.a.d.b0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: AbsoluteCornerSize.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f2512a;

    public a(float f2) {
        this.f2512a = f2;
    }

    @Override // b.d.a.d.b0.c
    public float a(RectF rectF) {
        return this.f2512a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f2512a == ((a) obj).f2512a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2512a)});
    }
}
