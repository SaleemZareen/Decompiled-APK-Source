package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: classes.dex */
class a implements o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a.h.k.e<b> f1905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f1906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f1907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0069a f1908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f1909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f1910f;
    final o g;
    private int h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    interface InterfaceC0069a {
        void a(int i, int i2);

        void b(b bVar);

        RecyclerView.c0 c(int i);

        void d(int i, int i2);

        void e(int i, int i2);

        void f(int i, int i2);

        void g(b bVar);

        void h(int i, int i2, Object obj);
    }

    /* JADX INFO: compiled from: AdapterHelper.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1914d;

        b(int i, int i2, int i3, Object obj) {
            this.f1911a = i;
            this.f1912b = i2;
            this.f1914d = i3;
            this.f1913c = obj;
        }

        String a() {
            int i = this.f1911a;
            if (i == 1) {
                return "add";
            }
            if (i == 2) {
                return "rm";
            }
            if (i != 4) {
                return i != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i = this.f1911a;
            if (i != bVar.f1911a) {
                return false;
            }
            if (i == 8 && Math.abs(this.f1914d - this.f1912b) == 1 && this.f1914d == bVar.f1912b && this.f1912b == bVar.f1914d) {
                return true;
            }
            if (this.f1914d != bVar.f1914d || this.f1912b != bVar.f1912b) {
                return false;
            }
            Object obj2 = this.f1913c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f1913c)) {
                    return false;
                }
            } else if (bVar.f1913c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f1911a * 31) + this.f1912b) * 31) + this.f1914d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f1912b + "c:" + this.f1914d + ",p:" + this.f1913c + "]";
        }
    }

    a(InterfaceC0069a interfaceC0069a) {
        this(interfaceC0069a, false);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z;
        byte b2;
        int i = bVar.f1912b;
        int i2 = bVar.f1914d + i;
        byte b3 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f1908d.c(i3) != null || h(i3)) {
                if (b3 == 0) {
                    k(b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 1;
            } else {
                if (b3 == 1) {
                    v(b(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b2 = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b3 = b2;
        }
        if (i4 != bVar.f1914d) {
            a(bVar);
            bVar = b(2, i, i4, null);
        }
        if (b3 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i = bVar.f1912b;
        int i2 = bVar.f1914d + i;
        int i3 = i;
        byte b2 = -1;
        int i4 = 0;
        while (i < i2) {
            if (this.f1908d.c(i) != null || h(i)) {
                if (b2 == 0) {
                    k(b(4, i3, i4, bVar.f1913c));
                    i3 = i;
                    i4 = 0;
                }
                b2 = 1;
            } else {
                if (b2 == 1) {
                    v(b(4, i3, i4, bVar.f1913c));
                    i3 = i;
                    i4 = 0;
                }
                b2 = 0;
            }
            i4++;
            i++;
        }
        if (i4 != bVar.f1914d) {
            Object obj = bVar.f1913c;
            a(bVar);
            bVar = b(4, i3, i4, obj);
        }
        if (b2 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i) {
        int size = this.f1907c.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1907c.get(i2);
            int i3 = bVar.f1911a;
            if (i3 == 8) {
                if (n(bVar.f1914d, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = bVar.f1912b;
                int i5 = bVar.f1914d + i4;
                while (i4 < i5) {
                    if (n(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i;
        int i2 = bVar.f1911a;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iZ = z(bVar.f1912b, i2);
        int i3 = bVar.f1912b;
        int i4 = bVar.f1911a;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < bVar.f1914d; i6++) {
            int iZ2 = z(bVar.f1912b + (i * i6), bVar.f1911a);
            int i7 = bVar.f1911a;
            if (i7 == 2 ? iZ2 == iZ : i7 == 4 && iZ2 == iZ + 1) {
                i5++;
            } else {
                b bVarB = b(i7, iZ, i5, bVar.f1913c);
                l(bVarB, i3);
                a(bVarB);
                if (bVar.f1911a == 4) {
                    i3 += i5;
                }
                iZ = iZ2;
                i5 = 1;
            }
        }
        Object obj = bVar.f1913c;
        a(bVar);
        if (i5 > 0) {
            b bVarB2 = b(bVar.f1911a, iZ, i5, obj);
            l(bVarB2, i3);
            a(bVarB2);
        }
    }

    private void v(b bVar) {
        this.f1907c.add(bVar);
        int i = bVar.f1911a;
        if (i == 1) {
            this.f1908d.e(bVar.f1912b, bVar.f1914d);
            return;
        }
        if (i == 2) {
            this.f1908d.d(bVar.f1912b, bVar.f1914d);
            return;
        }
        if (i == 4) {
            this.f1908d.h(bVar.f1912b, bVar.f1914d, bVar.f1913c);
        } else {
            if (i == 8) {
                this.f1908d.a(bVar.f1912b, bVar.f1914d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f1907c.size() - 1; size >= 0; size--) {
            b bVar = this.f1907c.get(size);
            int i5 = bVar.f1911a;
            if (i5 == 8) {
                int i6 = bVar.f1912b;
                int i7 = bVar.f1914d;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            bVar.f1912b = i6 + 1;
                            bVar.f1914d = i7 + 1;
                        } else if (i2 == 2) {
                            bVar.f1912b = i6 - 1;
                            bVar.f1914d = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        bVar.f1914d = i7 + 1;
                    } else if (i2 == 2) {
                        bVar.f1914d = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        bVar.f1912b = i6 + 1;
                    } else if (i2 == 2) {
                        bVar.f1912b = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = bVar.f1912b;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= bVar.f1914d;
                    } else if (i5 == 2) {
                        i += bVar.f1914d;
                    }
                } else if (i2 == 1) {
                    bVar.f1912b = i8 + 1;
                } else if (i2 == 2) {
                    bVar.f1912b = i8 - 1;
                }
            }
        }
        for (int size2 = this.f1907c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f1907c.get(size2);
            if (bVar2.f1911a == 8) {
                int i9 = bVar2.f1914d;
                if (i9 == bVar2.f1912b || i9 < 0) {
                    this.f1907c.remove(size2);
                    a(bVar2);
                }
            } else if (bVar2.f1914d <= 0) {
                this.f1907c.remove(size2);
                a(bVar2);
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.o.a
    public void a(b bVar) {
        if (this.f1910f) {
            return;
        }
        bVar.f1913c = null;
        this.f1905a.a(bVar);
    }

    @Override // androidx.recyclerview.widget.o.a
    public b b(int i, int i2, int i3, Object obj) {
        b bVarB = this.f1905a.b();
        if (bVarB == null) {
            return new b(i, i2, i3, obj);
        }
        bVarB.f1911a = i;
        bVarB.f1912b = i2;
        bVarB.f1914d = i3;
        bVarB.f1913c = obj;
        return bVarB;
    }

    public int e(int i) {
        int size = this.f1906b.size();
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.f1906b.get(i2);
            int i3 = bVar.f1911a;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = bVar.f1912b;
                    if (i4 <= i) {
                        int i5 = bVar.f1914d;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = bVar.f1912b;
                    if (i6 == i) {
                        i = bVar.f1914d;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (bVar.f1914d <= i) {
                            i++;
                        }
                    }
                }
            } else if (bVar.f1912b <= i) {
                i += bVar.f1914d;
            }
        }
        return i;
    }

    void i() {
        int size = this.f1907c.size();
        for (int i = 0; i < size; i++) {
            this.f1908d.b(this.f1907c.get(i));
        }
        x(this.f1907c);
        this.h = 0;
    }

    void j() {
        i();
        int size = this.f1906b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1906b.get(i);
            int i2 = bVar.f1911a;
            if (i2 == 1) {
                this.f1908d.b(bVar);
                this.f1908d.e(bVar.f1912b, bVar.f1914d);
            } else if (i2 == 2) {
                this.f1908d.b(bVar);
                this.f1908d.f(bVar.f1912b, bVar.f1914d);
            } else if (i2 == 4) {
                this.f1908d.b(bVar);
                this.f1908d.h(bVar.f1912b, bVar.f1914d, bVar.f1913c);
            } else if (i2 == 8) {
                this.f1908d.b(bVar);
                this.f1908d.a(bVar.f1912b, bVar.f1914d);
            }
            Runnable runnable = this.f1909e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f1906b);
        this.h = 0;
    }

    void l(b bVar, int i) {
        this.f1908d.g(bVar);
        int i2 = bVar.f1911a;
        if (i2 == 2) {
            this.f1908d.f(i, bVar.f1914d);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f1908d.h(i, bVar.f1914d, bVar.f1913c);
        }
    }

    int m(int i) {
        return n(i, 0);
    }

    int n(int i, int i2) {
        int size = this.f1907c.size();
        while (i2 < size) {
            b bVar = this.f1907c.get(i2);
            int i3 = bVar.f1911a;
            if (i3 == 8) {
                int i4 = bVar.f1912b;
                if (i4 == i) {
                    i = bVar.f1914d;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (bVar.f1914d <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = bVar.f1912b;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = bVar.f1914d;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += bVar.f1914d;
                }
            }
            i2++;
        }
        return i;
    }

    boolean o(int i) {
        return (i & this.h) != 0;
    }

    boolean p() {
        return this.f1906b.size() > 0;
    }

    boolean q() {
        return (this.f1907c.isEmpty() || this.f1906b.isEmpty()) ? false : true;
    }

    boolean r(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f1906b.add(b(4, i, i2, obj));
        this.h |= 4;
        return this.f1906b.size() == 1;
    }

    boolean s(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f1906b.add(b(1, i, i2, null));
        this.h |= 1;
        return this.f1906b.size() == 1;
    }

    boolean t(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f1906b.add(b(8, i, i2, null));
        this.h |= 8;
        return this.f1906b.size() == 1;
    }

    boolean u(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f1906b.add(b(2, i, i2, null));
        this.h |= 2;
        return this.f1906b.size() == 1;
    }

    void w() {
        this.g.b(this.f1906b);
        int size = this.f1906b.size();
        for (int i = 0; i < size; i++) {
            b bVar = this.f1906b.get(i);
            int i2 = bVar.f1911a;
            if (i2 == 1) {
                c(bVar);
            } else if (i2 == 2) {
                f(bVar);
            } else if (i2 == 4) {
                g(bVar);
            } else if (i2 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f1909e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f1906b.clear();
    }

    void x(List<b> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            a(list.get(i));
        }
        list.clear();
    }

    void y() {
        x(this.f1906b);
        x(this.f1907c);
        this.h = 0;
    }

    a(InterfaceC0069a interfaceC0069a, boolean z) {
        this.f1905a = new a.h.k.f(30);
        this.f1906b = new ArrayList<>();
        this.f1907c = new ArrayList<>();
        this.h = 0;
        this.f1908d = interfaceC0069a;
        this.f1910f = z;
        this.g = new o(this);
    }
}
