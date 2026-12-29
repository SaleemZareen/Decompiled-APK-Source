package jxl.biff.drawing;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: Drawing.java */
/* JADX INFO: loaded from: classes2.dex */
public class n implements q {
    private static jxl.common.b u = jxl.common.b.a(n.class);
    public static a v = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f11722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y f11723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a0 f11724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f11726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f11727f;
    private int g;
    private int h;
    private double i;
    private double j;
    private double k;
    private double l;
    private int m;
    private c0 n;
    private p o;
    private o p;
    private d0 q;
    private int r;
    private int s;
    private a t;

    /* JADX INFO: compiled from: Drawing.java */
    protected static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static a[] f11728b = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f11729a;

        a(int i) {
            this.f11729a = i;
            a[] aVarArr = f11728b;
            a[] aVarArr2 = new a[aVarArr.length + 1];
            f11728b = aVarArr2;
            System.arraycopy(aVarArr, 0, aVarArr2, 0, aVarArr.length);
            f11728b[aVarArr.length] = this;
        }

        int a() {
            return this.f11729a;
        }
    }

    static {
        new a(2);
        new a(3);
    }

    private s n() {
        if (this.f11725d) {
            return this.f11722a;
        }
        q();
        throw null;
    }

    private void q() {
        this.p.a(this.s);
        throw null;
    }

    @Override // jxl.biff.drawing.q
    public y a() {
        return this.f11723b;
    }

    @Override // jxl.biff.drawing.q
    public void b(jxl.write.biff.d0 d0Var) throws IOException {
        if (this.n == c0.f11674a) {
            d0Var.e(this.f11724c);
        } else {
            d0Var.e(new a0(this.g, a0.g));
        }
    }

    @Override // jxl.biff.drawing.q
    public s c() {
        if (!this.f11725d) {
            q();
            throw null;
        }
        if (this.n == c0.f11674a) {
            return n();
        }
        g0 g0Var = new g0();
        g0Var.m(new f0(this.q, this.r, 2560));
        b0 b0Var = new b0();
        b0Var.m(260, true, false, this.h);
        if (this.q == d0.f11679d) {
            File file = this.f11726e;
            String path = file != null ? file.getPath() : BuildConfig.FLAVOR;
            b0Var.n(261, true, true, path.length() * 2, path);
            b0Var.m(447, false, false, 65536);
            b0Var.m(959, false, false, 524288);
            g0Var.m(b0Var);
        }
        double d2 = this.i;
        double d3 = this.j;
        g0Var.m(new e(d2, d3, d2 + this.k, d3 + this.l, this.t.a()));
        g0Var.m(new f());
        return g0Var;
    }

    @Override // jxl.biff.drawing.q
    public void d(p pVar) {
        this.o = pVar;
    }

    @Override // jxl.biff.drawing.q
    public void e(jxl.write.biff.d0 d0Var) throws IOException {
    }

    @Override // jxl.biff.drawing.q
    public final void f(int i, int i2, int i3) {
        this.g = i;
        this.h = i2;
        this.r = i3;
        if (this.n == c0.f11674a) {
            this.n = c0.f11676c;
        }
    }

    @Override // jxl.biff.drawing.q
    public boolean g() {
        return false;
    }

    @Override // jxl.biff.drawing.q
    public c0 h() {
        return this.n;
    }

    @Override // jxl.biff.drawing.q
    public String i() {
        File file = this.f11726e;
        if (file != null) {
            return file.getPath();
        }
        int i = this.h;
        return i != 0 ? Integer.toString(i) : "__new__image__";
    }

    @Override // jxl.biff.drawing.q
    public boolean isFirst() {
        return this.f11723b.A();
    }

    public final int j() {
        if (this.f11725d) {
            return this.h;
        }
        q();
        throw null;
    }

    public byte[] k() throws IOException {
        c0 c0Var = this.n;
        if (c0Var == c0.f11674a || c0Var == c0.f11676c) {
            return l();
        }
        jxl.common.a.a(c0Var == c0.f11675b);
        File file = this.f11726e;
        if (file == null) {
            jxl.common.a.a(this.f11727f != null);
            return this.f11727f;
        }
        int length = (int) file.length();
        byte[] bArr = new byte[length];
        FileInputStream fileInputStream = new FileInputStream(this.f11726e);
        fileInputStream.read(bArr, 0, length);
        fileInputStream.close();
        return bArr;
    }

    public byte[] l() {
        c0 c0Var = this.n;
        jxl.common.a.a(c0Var == c0.f11674a || c0Var == c0.f11676c);
        if (this.f11725d) {
            return this.o.c(this.h);
        }
        q();
        throw null;
    }

    public final int m() {
        if (this.f11725d) {
            return this.g;
        }
        q();
        throw null;
    }

    public int o() {
        return this.m;
    }

    public int p() {
        if (this.f11725d) {
            return this.r;
        }
        q();
        throw null;
    }

    public void r(int i) {
        this.m = i;
    }
}
