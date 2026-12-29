package a.f.b.k;

import a.f.b.k.m.o;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintAnchor.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f241f;
    a.f.b.i i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashSet<d> f236a = null;
    public int g = 0;
    int h = -1;

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f242a;

        static {
            int[] iArr = new int[b.values().length];
            f242a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f242a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f242a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f242a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f242a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f242a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f242a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f242a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f242a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintAnchor.java */
    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public d(e eVar, b bVar) {
        this.f239d = eVar;
        this.f240e = bVar;
    }

    public boolean a(d dVar, int i, int i2, boolean z) {
        if (dVar == null) {
            p();
            return true;
        }
        if (!z && !o(dVar)) {
            return false;
        }
        this.f241f = dVar;
        if (dVar.f236a == null) {
            dVar.f236a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f241f.f236a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i > 0) {
            this.g = i;
        } else {
            this.g = 0;
        }
        this.h = i2;
        return true;
    }

    public void b(int i, ArrayList<o> arrayList, o oVar) {
        HashSet<d> hashSet = this.f236a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                a.f.b.k.m.i.a(it.next().f239d, i, arrayList, oVar);
            }
        }
    }

    public HashSet<d> c() {
        return this.f236a;
    }

    public int d() {
        if (this.f238c) {
            return this.f237b;
        }
        return 0;
    }

    public int e() {
        d dVar;
        if (this.f239d.Q() == 8) {
            return 0;
        }
        return (this.h <= -1 || (dVar = this.f241f) == null || dVar.f239d.Q() != 8) ? this.g : this.h;
    }

    public final d f() {
        switch (a.f242a[this.f240e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f239d.H;
            case 3:
                return this.f239d.F;
            case 4:
                return this.f239d.I;
            case 5:
                return this.f239d.G;
            default:
                throw new AssertionError(this.f240e.name());
        }
    }

    public e g() {
        return this.f239d;
    }

    public a.f.b.i h() {
        return this.i;
    }

    public d i() {
        return this.f241f;
    }

    public b j() {
        return this.f240e;
    }

    public boolean k() {
        HashSet<d> hashSet = this.f236a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().f().n()) {
                return true;
            }
        }
        return false;
    }

    public boolean l() {
        HashSet<d> hashSet = this.f236a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean m() {
        return this.f238c;
    }

    public boolean n() {
        return this.f241f != null;
    }

    public boolean o(d dVar) {
        if (dVar == null) {
            return false;
        }
        b bVarJ = dVar.j();
        b bVar = this.f240e;
        if (bVarJ == bVar) {
            return bVar != b.BASELINE || (dVar.g().U() && g().U());
        }
        switch (a.f242a[bVar.ordinal()]) {
            case 1:
                return (bVarJ == b.BASELINE || bVarJ == b.CENTER_X || bVarJ == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = bVarJ == b.LEFT || bVarJ == b.RIGHT;
                if (dVar.g() instanceof g) {
                    return z || bVarJ == b.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = bVarJ == b.TOP || bVarJ == b.BOTTOM;
                if (dVar.g() instanceof g) {
                    return z2 || bVarJ == b.CENTER_Y;
                }
                return z2;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f240e.name());
        }
    }

    public void p() {
        HashSet<d> hashSet;
        d dVar = this.f241f;
        if (dVar != null && (hashSet = dVar.f236a) != null) {
            hashSet.remove(this);
            if (this.f241f.f236a.size() == 0) {
                this.f241f.f236a = null;
            }
        }
        this.f236a = null;
        this.f241f = null;
        this.g = 0;
        this.h = -1;
        this.f238c = false;
        this.f237b = 0;
    }

    public void q() {
        this.f238c = false;
        this.f237b = 0;
    }

    public void r(a.f.b.c cVar) {
        a.f.b.i iVar = this.i;
        if (iVar == null) {
            this.i = new a.f.b.i(a.f.b.i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public void s(int i) {
        this.f237b = i;
        this.f238c = true;
    }

    public String toString() {
        return this.f239d.r() + ":" + this.f240e.toString();
    }
}
