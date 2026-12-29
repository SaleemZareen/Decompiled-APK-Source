package com.fasterxml.jackson.core.l;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.m.d;
import com.fasterxml.jackson.core.o.i;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: compiled from: ParserBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends c {
    protected d A;
    protected g B;
    protected final i C;
    protected char[] D;
    protected int E;
    protected int F;
    protected long G;
    protected double H;
    protected BigInteger I;
    protected BigDecimal J;
    protected boolean K;
    protected int L;
    protected final com.fasterxml.jackson.core.io.c r;
    protected boolean s;
    protected int t;
    protected int u;
    protected long v;
    protected int w;
    protected int x;
    protected int y;
    protected int z;

    protected b(com.fasterxml.jackson.core.io.c cVar, int i) {
        super(i);
        this.w = 1;
        this.y = 1;
        this.E = 0;
        this.r = cVar;
        this.C = cVar.i();
        this.A = d.l(e.a.STRICT_DUPLICATE_DETECTION.h(i) ? com.fasterxml.jackson.core.m.b.f(this) : null);
    }

    protected static int[] F0(int[] iArr, int i) {
        return iArr == null ? new int[i] : Arrays.copyOf(iArr, iArr.length + i);
    }

    private void l0(int i) throws IOException {
        try {
            if (i == 16) {
                this.J = this.C.f();
                this.E = 16;
            } else {
                this.H = this.C.g();
                this.E = 8;
            }
        } catch (NumberFormatException e2) {
            W("Malformed numeric value '" + this.C.j() + "'", e2);
            throw null;
        }
    }

    private void m0(int i) throws IOException {
        String strJ = this.C.j();
        try {
            int i2 = this.L;
            char[] cArrQ = this.C.q();
            int iR = this.C.r();
            boolean z = this.K;
            if (z) {
                iR++;
            }
            if (com.fasterxml.jackson.core.io.g.b(cArrQ, iR, i2, z)) {
                this.G = Long.parseLong(strJ);
                this.E = 2;
            } else {
                this.I = new BigInteger(strJ);
                this.E = 4;
            }
        } catch (NumberFormatException e2) {
            W("Malformed numeric value '" + strJ + "'", e2);
            throw null;
        }
    }

    protected void A0() throws IOException {
        int i = this.E;
        if ((i & 2) != 0) {
            long j = this.G;
            int i2 = (int) j;
            if (i2 != j) {
                F("Numeric value (" + p() + ") out of range of int");
                throw null;
            }
            this.F = i2;
        } else if ((i & 4) != 0) {
            if (c.j.compareTo(this.I) > 0 || c.k.compareTo(this.I) < 0) {
                b0();
                throw null;
            }
            this.F = this.I.intValue();
        } else if ((i & 8) != 0) {
            double d2 = this.H;
            if (d2 < -2.147483648E9d || d2 > 2.147483647E9d) {
                b0();
                throw null;
            }
            this.F = (int) d2;
        } else {
            if ((i & 16) == 0) {
                S();
                throw null;
            }
            if (c.p.compareTo(this.J) > 0 || c.q.compareTo(this.J) < 0) {
                b0();
                throw null;
            }
            this.F = this.J.intValue();
        }
        this.E |= 1;
    }

    protected void C0() throws IOException {
        int i = this.E;
        if ((i & 1) != 0) {
            this.G = this.F;
        } else if ((i & 4) != 0) {
            if (c.l.compareTo(this.I) > 0 || c.m.compareTo(this.I) < 0) {
                c0();
                throw null;
            }
            this.G = this.I.longValue();
        } else if ((i & 8) != 0) {
            double d2 = this.H;
            if (d2 < -9.223372036854776E18d || d2 > 9.223372036854776E18d) {
                c0();
                throw null;
            }
            this.G = (long) d2;
        } else {
            if ((i & 16) == 0) {
                S();
                throw null;
            }
            if (c.n.compareTo(this.J) > 0 || c.o.compareTo(this.J) < 0) {
                c0();
                throw null;
            }
            this.G = this.J.longValue();
        }
        this.E |= 2;
    }

    @Override // com.fasterxml.jackson.core.l.c
    protected void D() throws JsonParseException {
        if (this.A.f()) {
            return;
        }
        N(String.format(": expected close marker for %s (start marker at %s)", this.A.d() ? "Array" : "Object", this.A.o(i0())), null);
        throw null;
    }

    public d D0() {
        return this.A;
    }

    protected final g G0(boolean z, int i, int i2, int i3) {
        return (i2 >= 1 || i3 >= 1) ? K0(z, i, i2, i3) : L0(z, i);
    }

    protected final g I0(String str, double d2) {
        this.C.w(str);
        this.H = d2;
        this.E = 8;
        return g.VALUE_NUMBER_FLOAT;
    }

    protected final g K0(boolean z, int i, int i2, int i3) {
        this.K = z;
        this.L = i;
        this.E = 0;
        return g.VALUE_NUMBER_FLOAT;
    }

    protected final g L0(boolean z, int i) {
        this.K = z;
        this.L = i;
        this.E = 0;
        return g.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.core.e
    public BigInteger b() throws IOException {
        int i = this.E;
        if ((i & 4) == 0) {
            if (i == 0) {
                k0(4);
            }
            if ((this.E & 4) == 0) {
                v0();
            }
        }
        return this.I;
    }

    @Override // com.fasterxml.jackson.core.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.s) {
            return;
        }
        this.t = Math.max(this.t, this.u);
        this.s = true;
        try {
            g0();
        } finally {
            n0();
        }
    }

    @Override // com.fasterxml.jackson.core.e
    public String g() throws IOException {
        d dVarN;
        g gVar = this.h;
        return ((gVar == g.START_OBJECT || gVar == g.START_ARRAY) && (dVarN = this.A.n()) != null) ? dVarN.b() : this.A.b();
    }

    protected abstract void g0() throws IOException;

    protected final int h0() throws JsonParseException {
        D();
        return -1;
    }

    @Override // com.fasterxml.jackson.core.e
    public BigDecimal i() throws IOException {
        int i = this.E;
        if ((i & 16) == 0) {
            if (i == 0) {
                k0(16);
            }
            if ((this.E & 16) == 0) {
                r0();
            }
        }
        return this.J;
    }

    protected Object i0() {
        if (e.a.INCLUDE_SOURCE_IN_LOCATION.h(this.f4244f)) {
            return this.r.k();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.core.e
    public double j() throws IOException {
        int i = this.E;
        if ((i & 8) == 0) {
            if (i == 0) {
                k0(8);
            }
            if ((this.E & 8) == 0) {
                z0();
            }
        }
        return this.H;
    }

    protected int j0() throws IOException {
        if (this.h != g.VALUE_NUMBER_INT || this.L > 9) {
            k0(1);
            if ((this.E & 1) == 0) {
                A0();
            }
            return this.F;
        }
        int iH = this.C.h(this.K);
        this.F = iH;
        this.E = 1;
        return iH;
    }

    @Override // com.fasterxml.jackson.core.e
    public float k() throws IOException {
        return (float) j();
    }

    protected void k0(int i) throws IOException {
        g gVar = this.h;
        if (gVar != g.VALUE_NUMBER_INT) {
            if (gVar == g.VALUE_NUMBER_FLOAT) {
                l0(i);
                return;
            } else {
                I("Current token (%s) not numeric, can not use numeric value accessors", gVar);
                throw null;
            }
        }
        int i2 = this.L;
        if (i2 <= 9) {
            this.F = this.C.h(this.K);
            this.E = 1;
            return;
        }
        if (i2 > 18) {
            m0(i);
            return;
        }
        long jI = this.C.i(this.K);
        if (i2 == 10) {
            if (this.K) {
                if (jI >= -2147483648L) {
                    this.F = (int) jI;
                    this.E = 1;
                    return;
                }
            } else if (jI <= 2147483647L) {
                this.F = (int) jI;
                this.E = 1;
                return;
            }
        }
        this.G = jI;
        this.E = 2;
    }

    @Override // com.fasterxml.jackson.core.e
    public int m() throws IOException {
        int i = this.E;
        if ((i & 1) == 0) {
            if (i == 0) {
                return j0();
            }
            if ((i & 1) == 0) {
                A0();
            }
        }
        return this.F;
    }

    @Override // com.fasterxml.jackson.core.e
    public long n() throws IOException {
        int i = this.E;
        if ((i & 2) == 0) {
            if (i == 0) {
                k0(2);
            }
            if ((this.E & 2) == 0) {
                C0();
            }
        }
        return this.G;
    }

    protected void n0() throws IOException {
        this.C.s();
        char[] cArr = this.D;
        if (cArr != null) {
            this.D = null;
            this.r.n(cArr);
        }
    }

    protected void p0(int i, char c2) throws JsonParseException {
        d dVarD0 = D0();
        F(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i), Character.valueOf(c2), dVarD0.g(), dVarD0.o(i0())));
        throw null;
    }

    protected void r0() throws IOException {
        int i = this.E;
        if ((i & 8) != 0) {
            this.J = com.fasterxml.jackson.core.io.g.c(p());
        } else if ((i & 4) != 0) {
            this.J = new BigDecimal(this.I);
        } else if ((i & 2) != 0) {
            this.J = BigDecimal.valueOf(this.G);
        } else {
            if ((i & 1) == 0) {
                S();
                throw null;
            }
            this.J = BigDecimal.valueOf(this.F);
        }
        this.E |= 16;
    }

    protected void v0() throws IOException {
        int i = this.E;
        if ((i & 16) != 0) {
            this.I = this.J.toBigInteger();
        } else if ((i & 2) != 0) {
            this.I = BigInteger.valueOf(this.G);
        } else if ((i & 1) != 0) {
            this.I = BigInteger.valueOf(this.F);
        } else {
            if ((i & 8) == 0) {
                S();
                throw null;
            }
            this.I = BigDecimal.valueOf(this.H).toBigInteger();
        }
        this.E |= 4;
    }

    protected void z0() throws IOException {
        int i = this.E;
        if ((i & 16) != 0) {
            this.H = this.J.doubleValue();
        } else if ((i & 4) != 0) {
            this.H = this.I.doubleValue();
        } else if ((i & 2) != 0) {
            this.H = this.G;
        } else {
            if ((i & 1) == 0) {
                S();
                throw null;
            }
            this.H = this.F;
        }
        this.E |= 8;
    }
}
