package com.fasterxml.jackson.core.o;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: TextBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    static final char[] l = new char[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char[] f4333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f4334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<char[]> f4336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4337f;
    private int g;
    private char[] h;
    private int i;
    private String j;
    private char[] k;

    public i(a aVar) {
        this.f4332a = aVar;
    }

    private void B(int i) {
        int i2 = this.f4335d;
        this.f4335d = 0;
        char[] cArr = this.f4333b;
        this.f4333b = null;
        int i3 = this.f4334c;
        this.f4334c = -1;
        int i4 = i + i2;
        char[] cArr2 = this.h;
        if (cArr2 == null || i4 > cArr2.length) {
            this.h = b(i4);
        }
        if (i2 > 0) {
            System.arraycopy(cArr, i3, this.h, 0, i2);
        }
        this.g = 0;
        this.i = i2;
    }

    private char[] b(int i) {
        a aVar = this.f4332a;
        return aVar != null ? aVar.d(2, i) : new char[Math.max(i, com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS)];
    }

    private char[] c(int i) {
        return new char[i];
    }

    private void d() {
        this.f4337f = false;
        this.f4336e.clear();
        this.g = 0;
        this.i = 0;
    }

    private void l(int i) {
        if (this.f4336e == null) {
            this.f4336e = new ArrayList<>();
        }
        char[] cArr = this.h;
        this.f4337f = true;
        this.f4336e.add(cArr);
        this.g += cArr.length;
        this.i = 0;
        int length = cArr.length;
        int i2 = length + (length >> 1);
        if (i2 < 1000) {
            i2 = com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        } else if (i2 > 262144) {
            i2 = 262144;
        }
        this.h = c(i2);
    }

    private char[] x() {
        int i;
        String str = this.j;
        if (str != null) {
            return str.toCharArray();
        }
        int i2 = this.f4334c;
        if (i2 >= 0) {
            int i3 = this.f4335d;
            if (i3 < 1) {
                return l;
            }
            return i2 == 0 ? Arrays.copyOf(this.f4333b, i3) : Arrays.copyOfRange(this.f4333b, i2, i3 + i2);
        }
        int iA = A();
        if (iA < 1) {
            return l;
        }
        char[] cArrC = c(iA);
        ArrayList<char[]> arrayList = this.f4336e;
        if (arrayList != null) {
            int size = arrayList.size();
            i = 0;
            for (int i4 = 0; i4 < size; i4++) {
                char[] cArr = this.f4336e.get(i4);
                int length = cArr.length;
                System.arraycopy(cArr, 0, cArrC, i, length);
                i += length;
            }
        } else {
            i = 0;
        }
        System.arraycopy(this.h, 0, cArrC, i, this.i);
        return cArrC;
    }

    public int A() {
        if (this.f4334c >= 0) {
            return this.f4335d;
        }
        char[] cArr = this.k;
        if (cArr != null) {
            return cArr.length;
        }
        String str = this.j;
        return str != null ? str.length() : this.g + this.i;
    }

    public void a(char[] cArr, int i, int i2) {
        if (this.f4334c >= 0) {
            B(i2);
        }
        this.j = null;
        this.k = null;
        char[] cArr2 = this.h;
        int length = cArr2.length;
        int i3 = this.i;
        int i4 = length - i3;
        if (i4 >= i2) {
            System.arraycopy(cArr, i, cArr2, i3, i2);
            this.i += i2;
            return;
        }
        if (i4 > 0) {
            System.arraycopy(cArr, i, cArr2, i3, i4);
            i += i4;
            i2 -= i4;
        }
        do {
            l(i2);
            int iMin = Math.min(this.h.length, i2);
            System.arraycopy(cArr, i, this.h, 0, iMin);
            this.i += iMin;
            i += iMin;
            i2 -= iMin;
        } while (i2 > 0);
    }

    public char[] e() {
        char[] cArr = this.k;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrX = x();
        this.k = cArrX;
        return cArrX;
    }

    public BigDecimal f() throws NumberFormatException {
        char[] cArr;
        char[] cArr2;
        char[] cArr3 = this.k;
        if (cArr3 != null) {
            return com.fasterxml.jackson.core.io.g.d(cArr3);
        }
        int i = this.f4334c;
        if (i < 0 || (cArr2 = this.f4333b) == null) {
            return (this.g != 0 || (cArr = this.h) == null) ? com.fasterxml.jackson.core.io.g.d(e()) : com.fasterxml.jackson.core.io.g.e(cArr, 0, this.i);
        }
        return com.fasterxml.jackson.core.io.g.e(cArr2, i, this.f4335d);
    }

    public double g() throws NumberFormatException {
        return com.fasterxml.jackson.core.io.g.f(j());
    }

    public int h(boolean z) {
        char[] cArr;
        int i = this.f4334c;
        if (i < 0 || (cArr = this.f4333b) == null) {
            return z ? -com.fasterxml.jackson.core.io.g.g(this.h, 1, this.i - 1) : com.fasterxml.jackson.core.io.g.g(this.h, 0, this.i);
        }
        return z ? -com.fasterxml.jackson.core.io.g.g(cArr, i + 1, this.f4335d - 1) : com.fasterxml.jackson.core.io.g.g(cArr, i, this.f4335d);
    }

    public long i(boolean z) {
        char[] cArr;
        int i = this.f4334c;
        if (i < 0 || (cArr = this.f4333b) == null) {
            return z ? -com.fasterxml.jackson.core.io.g.h(this.h, 1, this.i - 1) : com.fasterxml.jackson.core.io.g.h(this.h, 0, this.i);
        }
        return z ? -com.fasterxml.jackson.core.io.g.h(cArr, i + 1, this.f4335d - 1) : com.fasterxml.jackson.core.io.g.h(cArr, i, this.f4335d);
    }

    public String j() {
        if (this.j == null) {
            if (this.k != null) {
                this.j = new String(this.k);
            } else {
                int i = this.f4334c;
                String str = BuildConfig.FLAVOR;
                if (i < 0) {
                    int i2 = this.g;
                    int i3 = this.i;
                    if (i2 == 0) {
                        if (i3 != 0) {
                            str = new String(this.h, 0, i3);
                        }
                        this.j = str;
                    } else {
                        StringBuilder sb = new StringBuilder(i2 + i3);
                        ArrayList<char[]> arrayList = this.f4336e;
                        if (arrayList != null) {
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                char[] cArr = this.f4336e.get(i4);
                                sb.append(cArr, 0, cArr.length);
                            }
                        }
                        sb.append(this.h, 0, this.i);
                        this.j = sb.toString();
                    }
                } else {
                    if (this.f4335d < 1) {
                        this.j = BuildConfig.FLAVOR;
                        return BuildConfig.FLAVOR;
                    }
                    this.j = new String(this.f4333b, this.f4334c, this.f4335d);
                }
            }
        }
        return this.j;
    }

    public char[] k() {
        this.f4334c = -1;
        this.i = 0;
        this.f4335d = 0;
        this.f4333b = null;
        this.j = null;
        this.k = null;
        if (this.f4337f) {
            d();
        }
        char[] cArr = this.h;
        if (cArr != null) {
            return cArr;
        }
        char[] cArrB = b(0);
        this.h = cArrB;
        return cArrB;
    }

    public char[] m() {
        char[] cArr = this.h;
        int length = cArr.length;
        int i = (length >> 1) + length;
        if (i > 262144) {
            i = (length >> 2) + length;
        }
        char[] cArrCopyOf = Arrays.copyOf(cArr, i);
        this.h = cArrCopyOf;
        return cArrCopyOf;
    }

    public char[] n() {
        if (this.f4336e == null) {
            this.f4336e = new ArrayList<>();
        }
        this.f4337f = true;
        this.f4336e.add(this.h);
        int length = this.h.length;
        this.g += length;
        this.i = 0;
        int i = length + (length >> 1);
        if (i < 1000) {
            i = com.android.volley.o.k.DEFAULT_IMAGE_TIMEOUT_MS;
        } else if (i > 262144) {
            i = 262144;
        }
        char[] cArrC = c(i);
        this.h = cArrC;
        return cArrC;
    }

    public char[] o() {
        if (this.f4334c >= 0) {
            B(1);
        } else {
            char[] cArr = this.h;
            if (cArr == null) {
                this.h = b(0);
            } else if (this.i >= cArr.length) {
                l(1);
            }
        }
        return this.h;
    }

    public int p() {
        return this.i;
    }

    public char[] q() {
        if (this.f4334c >= 0) {
            return this.f4333b;
        }
        char[] cArr = this.k;
        if (cArr != null) {
            return cArr;
        }
        String str = this.j;
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.k = charArray;
            return charArray;
        }
        if (this.f4337f) {
            return e();
        }
        char[] cArr2 = this.h;
        return cArr2 == null ? l : cArr2;
    }

    public int r() {
        int i = this.f4334c;
        if (i >= 0) {
            return i;
        }
        return 0;
    }

    public void s() {
        if (this.f4332a == null) {
            u();
        } else if (this.h != null) {
            u();
            char[] cArr = this.h;
            this.h = null;
            this.f4332a.j(2, cArr);
        }
    }

    public void t(char[] cArr, int i, int i2) {
        this.f4333b = null;
        this.f4334c = -1;
        this.f4335d = 0;
        this.j = null;
        this.k = null;
        if (this.f4337f) {
            d();
        } else if (this.h == null) {
            this.h = b(i2);
        }
        this.g = 0;
        this.i = 0;
        a(cArr, i, i2);
    }

    public String toString() {
        return j();
    }

    public void u() {
        this.f4334c = -1;
        this.i = 0;
        this.f4335d = 0;
        this.f4333b = null;
        this.j = null;
        this.k = null;
        if (this.f4337f) {
            d();
        }
    }

    public void v(char[] cArr, int i, int i2) {
        this.j = null;
        this.k = null;
        this.f4333b = cArr;
        this.f4334c = i;
        this.f4335d = i2;
        if (this.f4337f) {
            d();
        }
    }

    public void w(String str) {
        this.f4333b = null;
        this.f4334c = -1;
        this.f4335d = 0;
        this.j = str;
        this.k = null;
        if (this.f4337f) {
            d();
        }
        this.i = 0;
    }

    public String y(int i) {
        this.i = i;
        if (this.g > 0) {
            return j();
        }
        String str = i == 0 ? BuildConfig.FLAVOR : new String(this.h, 0, i);
        this.j = str;
        return str;
    }

    public void z(int i) {
        this.i = i;
    }
}
