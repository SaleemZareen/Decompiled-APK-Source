package com.google.android.gms.internal.measurement;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class x1 extends f6<x1, w1> implements i7 {
    private static final x1 zzZ;
    public static final /* synthetic */ int zza = 0;
    private long zzB;
    private int zzC;
    private boolean zzF;
    private int zzI;
    private int zzJ;
    private int zzK;
    private long zzM;
    private long zzN;
    private int zzQ;
    private b2 zzS;
    private long zzU;
    private long zzV;
    private int zzY;
    private int zze;
    private int zzf;
    private int zzg;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzs;
    private long zzw;
    private long zzx;
    private boolean zzz;
    private l6<p1> zzh = f6.o();
    private l6<h2> zzi = f6.o();
    private String zzo = BuildConfig.FLAVOR;
    private String zzp = BuildConfig.FLAVOR;
    private String zzq = BuildConfig.FLAVOR;
    private String zzr = BuildConfig.FLAVOR;
    private String zzt = BuildConfig.FLAVOR;
    private String zzu = BuildConfig.FLAVOR;
    private String zzv = BuildConfig.FLAVOR;
    private String zzy = BuildConfig.FLAVOR;
    private String zzA = BuildConfig.FLAVOR;
    private String zzD = BuildConfig.FLAVOR;
    private String zzE = BuildConfig.FLAVOR;
    private l6<k1> zzG = f6.o();
    private String zzH = BuildConfig.FLAVOR;
    private String zzL = BuildConfig.FLAVOR;
    private String zzO = BuildConfig.FLAVOR;
    private String zzP = BuildConfig.FLAVOR;
    private String zzR = BuildConfig.FLAVOR;
    private j6 zzT = f6.l();
    private String zzW = BuildConfig.FLAVOR;
    private String zzX = BuildConfig.FLAVOR;

    static {
        x1 x1Var = new x1();
        zzZ = x1Var;
        f6.t(x1.class, x1Var);
    }

    private x1() {
    }

    public static w1 G0() {
        return zzZ.q();
    }

    static /* synthetic */ void I0(x1 x1Var, int i) {
        x1Var.zze |= 1;
        x1Var.zzg = 1;
    }

    static /* synthetic */ void J0(x1 x1Var, int i, p1 p1Var) {
        p1Var.getClass();
        x1Var.X0();
        x1Var.zzh.set(i, p1Var);
    }

    static /* synthetic */ void K0(x1 x1Var, p1 p1Var) {
        p1Var.getClass();
        x1Var.X0();
        x1Var.zzh.add(p1Var);
    }

    static /* synthetic */ void L0(x1 x1Var, Iterable iterable) {
        x1Var.X0();
        q4.j(iterable, x1Var.zzh);
    }

    static /* synthetic */ void N0(x1 x1Var, int i) {
        x1Var.X0();
        x1Var.zzh.remove(i);
    }

    static /* synthetic */ void O0(x1 x1Var, int i, h2 h2Var) {
        h2Var.getClass();
        x1Var.Y0();
        x1Var.zzi.set(i, h2Var);
    }

    static /* synthetic */ void P0(x1 x1Var, h2 h2Var) {
        h2Var.getClass();
        x1Var.Y0();
        x1Var.zzi.add(h2Var);
    }

    static /* synthetic */ void Q0(x1 x1Var, int i) {
        x1Var.Y0();
        x1Var.zzi.remove(i);
    }

    static /* synthetic */ void R0(x1 x1Var, long j) {
        x1Var.zze |= 2;
        x1Var.zzj = j;
    }

    static /* synthetic */ void S0(x1 x1Var, long j) {
        x1Var.zze |= 4;
        x1Var.zzk = j;
    }

    static /* synthetic */ void T0(x1 x1Var, long j) {
        x1Var.zze |= 8;
        x1Var.zzl = j;
    }

    static /* synthetic */ void U0(x1 x1Var, long j) {
        x1Var.zze |= 16;
        x1Var.zzm = j;
    }

    static /* synthetic */ void V0(x1 x1Var) {
        x1Var.zze &= -17;
        x1Var.zzm = 0L;
    }

    static /* synthetic */ void X(x1 x1Var, long j) {
        x1Var.zze |= 32;
        x1Var.zzn = j;
    }

    private final void X0() {
        l6<p1> l6Var = this.zzh;
        if (l6Var.zza()) {
            return;
        }
        this.zzh = f6.p(l6Var);
    }

    static /* synthetic */ void Y(x1 x1Var) {
        x1Var.zze &= -33;
        x1Var.zzn = 0L;
    }

    private final void Y0() {
        l6<h2> l6Var = this.zzi;
        if (l6Var.zza()) {
            return;
        }
        this.zzi = f6.p(l6Var);
    }

    static /* synthetic */ void Z(x1 x1Var, String str) {
        x1Var.zze |= 64;
        x1Var.zzo = "android";
    }

    static /* synthetic */ void Z0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 16777216;
        x1Var.zzH = str;
    }

    static /* synthetic */ void a0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 128;
        x1Var.zzp = str;
    }

    static /* synthetic */ void a1(x1 x1Var, int i) {
        x1Var.zze |= 33554432;
        x1Var.zzI = i;
    }

    static /* synthetic */ void b0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 256;
        x1Var.zzq = str;
    }

    static /* synthetic */ void b1(x1 x1Var) {
        x1Var.zze &= -268435457;
        x1Var.zzL = zzZ.zzL;
    }

    static /* synthetic */ void c0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 512;
        x1Var.zzr = str;
    }

    static /* synthetic */ void c1(x1 x1Var, long j) {
        x1Var.zze |= 536870912;
        x1Var.zzM = j;
    }

    static /* synthetic */ void d0(x1 x1Var, int i) {
        x1Var.zze |= 1024;
        x1Var.zzs = i;
    }

    static /* synthetic */ void d1(x1 x1Var, long j) {
        x1Var.zze |= 1073741824;
        x1Var.zzN = j;
    }

    static /* synthetic */ void e0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= RecyclerView.l.FLAG_MOVED;
        x1Var.zzt = str;
    }

    static /* synthetic */ void f0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT;
        x1Var.zzu = str;
    }

    static /* synthetic */ void f1(x1 x1Var) {
        x1Var.zze &= Integer.MAX_VALUE;
        x1Var.zzO = zzZ.zzO;
    }

    static /* synthetic */ void g0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 8192;
        x1Var.zzv = str;
    }

    static /* synthetic */ void g1(x1 x1Var, int i) {
        x1Var.zzf |= 2;
        x1Var.zzQ = i;
    }

    static /* synthetic */ void h0(x1 x1Var, long j) {
        x1Var.zze |= 16384;
        x1Var.zzw = j;
    }

    static /* synthetic */ void h1(x1 x1Var, String str) {
        str.getClass();
        x1Var.zzf |= 4;
        x1Var.zzR = str;
    }

    static /* synthetic */ void i0(x1 x1Var, long j) {
        x1Var.zze |= 32768;
        x1Var.zzx = 39000L;
    }

    static /* synthetic */ void i1(x1 x1Var, Iterable iterable) {
        j6 j6Var = x1Var.zzT;
        if (!j6Var.zza()) {
            int size = j6Var.size();
            x1Var.zzT = j6Var.m(size == 0 ? 10 : size + size);
        }
        q4.j(iterable, x1Var.zzT);
    }

    static /* synthetic */ void j0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 65536;
        x1Var.zzy = str;
    }

    static /* synthetic */ void j1(x1 x1Var, long j) {
        x1Var.zzf |= 16;
        x1Var.zzU = j;
    }

    static /* synthetic */ void k0(x1 x1Var) {
        x1Var.zze &= -65537;
        x1Var.zzy = zzZ.zzy;
    }

    static /* synthetic */ void k1(x1 x1Var, long j) {
        x1Var.zzf |= 32;
        x1Var.zzV = j;
    }

    static /* synthetic */ void l0(x1 x1Var, boolean z) {
        x1Var.zze |= 131072;
        x1Var.zzz = z;
    }

    static /* synthetic */ void l1(x1 x1Var, String str) {
        str.getClass();
        x1Var.zzf |= 64;
        x1Var.zzW = str;
    }

    static /* synthetic */ void m0(x1 x1Var) {
        x1Var.zze &= -131073;
        x1Var.zzz = false;
    }

    static /* synthetic */ void m1(x1 x1Var, String str) {
        str.getClass();
        x1Var.zzf |= 128;
        x1Var.zzX = str;
    }

    static /* synthetic */ void n0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 262144;
        x1Var.zzA = str;
    }

    static /* synthetic */ void o0(x1 x1Var) {
        x1Var.zze &= -262145;
        x1Var.zzA = zzZ.zzA;
    }

    static /* synthetic */ void p0(x1 x1Var, long j) {
        x1Var.zze |= 524288;
        x1Var.zzB = j;
    }

    static /* synthetic */ void q0(x1 x1Var, int i) {
        x1Var.zze |= 1048576;
        x1Var.zzC = i;
    }

    static /* synthetic */ void r0(x1 x1Var, String str) {
        x1Var.zze |= 2097152;
        x1Var.zzD = str;
    }

    static /* synthetic */ void s0(x1 x1Var) {
        x1Var.zze &= -2097153;
        x1Var.zzD = zzZ.zzD;
    }

    static /* synthetic */ void t0(x1 x1Var, String str) {
        str.getClass();
        x1Var.zze |= 4194304;
        x1Var.zzE = str;
    }

    static /* synthetic */ void u0(x1 x1Var, boolean z) {
        x1Var.zze |= 8388608;
        x1Var.zzF = z;
    }

    static /* synthetic */ void v0(x1 x1Var, Iterable iterable) {
        l6<k1> l6Var = x1Var.zzG;
        if (!l6Var.zza()) {
            x1Var.zzG = f6.p(l6Var);
        }
        q4.j(iterable, x1Var.zzG);
    }

    public final boolean A() {
        return (this.zze & 32768) != 0;
    }

    public final String A0() {
        return this.zzR;
    }

    public final long A1() {
        return this.zzl;
    }

    public final long B() {
        return this.zzx;
    }

    public final boolean B0() {
        return (this.zzf & 16) != 0;
    }

    public final boolean B1() {
        return (this.zze & 16) != 0;
    }

    public final String C() {
        return this.zzy;
    }

    public final long C0() {
        return this.zzU;
    }

    public final long C1() {
        return this.zzm;
    }

    public final boolean D() {
        return (this.zze & 131072) != 0;
    }

    public final String D0() {
        return this.zzW;
    }

    public final boolean D1() {
        return (this.zze & 32) != 0;
    }

    public final boolean E() {
        return this.zzz;
    }

    public final boolean E0() {
        return (this.zzf & 128) != 0;
    }

    public final long E1() {
        return this.zzn;
    }

    public final String F() {
        return this.zzA;
    }

    public final String F0() {
        return this.zzX;
    }

    public final String F1() {
        return this.zzo;
    }

    public final boolean G() {
        return (this.zze & 524288) != 0;
    }

    public final String G1() {
        return this.zzp;
    }

    public final long H() {
        return this.zzB;
    }

    public final String H1() {
        return this.zzq;
    }

    public final boolean I() {
        return (this.zze & 1048576) != 0;
    }

    public final String I1() {
        return this.zzr;
    }

    public final int J() {
        return this.zzC;
    }

    public final boolean J1() {
        return (this.zze & 1024) != 0;
    }

    public final String K() {
        return this.zzD;
    }

    public final String L() {
        return this.zzE;
    }

    public final int L1() {
        return this.zzs;
    }

    public final boolean M() {
        return (this.zze & 8388608) != 0;
    }

    public final String M1() {
        return this.zzt;
    }

    public final boolean N() {
        return this.zzF;
    }

    public final List<k1> O() {
        return this.zzG;
    }

    public final String P() {
        return this.zzH;
    }

    public final boolean Q() {
        return (this.zze & 33554432) != 0;
    }

    public final int R() {
        return this.zzI;
    }

    public final boolean S() {
        return (this.zze & 536870912) != 0;
    }

    public final long T() {
        return this.zzM;
    }

    public final boolean U() {
        return (this.zze & 1073741824) != 0;
    }

    public final long V() {
        return this.zzN;
    }

    public final boolean W() {
        return (this.zze & 1) != 0;
    }

    public final int W0() {
        return this.zzg;
    }

    public final List<p1> n1() {
        return this.zzh;
    }

    public final int p1() {
        return this.zzh.size();
    }

    public final p1 q1(int i) {
        return this.zzh.get(i);
    }

    public final List<h2> r1() {
        return this.zzi;
    }

    public final int s1() {
        return this.zzi.size();
    }

    public final h2 t1(int i) {
        return this.zzi.get(i);
    }

    public final boolean u1() {
        return (this.zze & 2) != 0;
    }

    @Override // com.google.android.gms.internal.measurement.f6
    protected final Object v(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f6.u(zzZ, "\u0001-\u0000\u0002\u00015-\u0000\u0004\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(", new Object[]{"zze", "zzf", "zzg", "zzh", p1.class, "zzi", h2.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzm", "zzF", "zzG", k1.class, "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", i1.g()});
        }
        if (i2 == 3) {
            return new x1();
        }
        g1 g1Var = null;
        if (i2 == 4) {
            return new w1(g1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzZ;
    }

    public final long v1() {
        return this.zzj;
    }

    public final String w() {
        return this.zzu;
    }

    public final String x() {
        return this.zzv;
    }

    public final String x0() {
        return this.zzO;
    }

    public final boolean x1() {
        return (this.zze & 4) != 0;
    }

    public final boolean y() {
        return (this.zze & 16384) != 0;
    }

    public final boolean y0() {
        return (this.zzf & 2) != 0;
    }

    public final long y1() {
        return this.zzk;
    }

    public final long z() {
        return this.zzw;
    }

    public final int z0() {
        return this.zzQ;
    }

    public final boolean z1() {
        return (this.zze & 8) != 0;
    }
}
