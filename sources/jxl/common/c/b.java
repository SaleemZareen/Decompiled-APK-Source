package jxl.common.c;

/* JADX INFO: compiled from: SimpleLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends jxl.common.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11925b = false;

    @Override // jxl.common.b
    protected jxl.common.b b(Class cls) {
        return this;
    }

    @Override // jxl.common.b
    public void d(boolean z) {
        this.f11925b = z;
    }

    @Override // jxl.common.b
    public void e(Object obj) {
        if (this.f11925b) {
            return;
        }
        System.err.print("Warning:  ");
        System.err.println(obj);
    }

    @Override // jxl.common.b
    public void f(Object obj, Throwable th) {
        if (this.f11925b) {
            return;
        }
        System.err.print("Warning:  ");
        System.err.println(obj);
        th.printStackTrace();
    }
}
