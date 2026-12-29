package jxl.write.biff;

import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: BlankRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends j {
    static {
        jxl.common.b.a(c.class);
    }

    protected c(int i, int i2) {
        super(jxl.biff.i0.i, i, i2);
    }

    @Override // jxl.a
    public jxl.d c() {
        return jxl.d.f11926b;
    }

    @Override // jxl.a
    public String j() {
        return BuildConfig.FLAVOR;
    }

    protected c(int i, int i2, jxl.k.d dVar) {
        super(jxl.biff.i0.i, i, i2, dVar);
    }
}
