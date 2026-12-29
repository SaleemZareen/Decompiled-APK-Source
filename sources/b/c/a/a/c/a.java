package b.c.a.a.c;

import android.graphics.DashPathEffect;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AxisBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends b {
    protected b.c.a.a.d.c g;
    public int n;
    public int o;
    protected List<g> z;
    private int h = -7829368;
    private float i = 1.0f;
    private int j = -7829368;
    private float k = 1.0f;
    public float[] l = new float[0];
    public float[] m = new float[0];
    private int p = 6;
    protected float q = 1.0f;
    protected boolean r = false;
    protected boolean s = false;
    protected boolean t = true;
    protected boolean u = true;
    protected boolean v = true;
    protected boolean w = false;
    private DashPathEffect x = null;
    private DashPathEffect y = null;
    protected boolean A = false;
    protected float B = 0.0f;
    protected float C = 0.0f;
    protected boolean D = false;
    protected boolean E = false;
    public float F = 0.0f;
    public float G = 0.0f;
    public float H = 0.0f;

    public a() {
        this.f2180e = b.c.a.a.i.i.e(10.0f);
        this.f2177b = b.c.a.a.i.i.e(5.0f);
        this.f2178c = b.c.a.a.i.i.e(5.0f);
        this.z = new ArrayList();
    }

    public boolean A() {
        return this.s;
    }

    public boolean B() {
        return this.r;
    }

    public void C(float f2) {
        this.D = true;
        this.G = f2;
        this.H = Math.abs(this.F - f2);
    }

    public void D(boolean z) {
        this.t = z;
    }

    public void E(boolean z) {
        this.v = z;
    }

    public void F(float f2) {
        this.q = f2;
        this.r = true;
    }

    public void G(int i) {
        if (i > 25) {
            i = 25;
        }
        if (i < 2) {
            i = 2;
        }
        this.p = i;
        this.s = false;
    }

    public void H(int i, boolean z) {
        G(i);
        this.s = z;
    }

    public void I(float f2) {
        this.C = f2;
    }

    public void J(float f2) {
        this.B = f2;
    }

    public void K(b.c.a.a.d.c cVar) {
        if (cVar == null) {
            this.g = new b.c.a.a.d.a(this.o);
        } else {
            this.g = cVar;
        }
    }

    public void i(float f2, float f3) {
        float f4 = this.D ? this.G : f2 - this.B;
        float f5 = this.E ? this.F : f3 + this.C;
        if (Math.abs(f5 - f4) == 0.0f) {
            f5 += 1.0f;
            f4 -= 1.0f;
        }
        this.G = f4;
        this.F = f5;
        this.H = Math.abs(f5 - f4);
    }

    public int j() {
        return this.j;
    }

    public DashPathEffect k() {
        return this.x;
    }

    public float l() {
        return this.k;
    }

    public String m(int i) {
        return (i < 0 || i >= this.l.length) ? BuildConfig.FLAVOR : u().a(this.l[i], this);
    }

    public float n() {
        return this.q;
    }

    public int o() {
        return this.h;
    }

    public DashPathEffect p() {
        return this.y;
    }

    public float q() {
        return this.i;
    }

    public int r() {
        return this.p;
    }

    public List<g> s() {
        return this.z;
    }

    public String t() {
        String str = BuildConfig.FLAVOR;
        for (int i = 0; i < this.l.length; i++) {
            String strM = m(i);
            if (strM != null && str.length() < strM.length()) {
                str = strM;
            }
        }
        return str;
    }

    public b.c.a.a.d.c u() {
        b.c.a.a.d.c cVar = this.g;
        if (cVar == null || ((cVar instanceof b.c.a.a.d.a) && ((b.c.a.a.d.a) cVar).b() != this.o)) {
            this.g = new b.c.a.a.d.a(this.o);
        }
        return this.g;
    }

    public boolean v() {
        return this.w && this.n > 0;
    }

    public boolean w() {
        return this.u;
    }

    public boolean x() {
        return this.t;
    }

    public boolean y() {
        return this.v;
    }

    public boolean z() {
        return this.A;
    }
}
