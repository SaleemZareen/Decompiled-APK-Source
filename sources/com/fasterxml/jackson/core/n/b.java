package com.fasterxml.jackson.core.n;

import com.fasterxml.jackson.core.o.f;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f4306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<C0165b> f4307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f4311f;
    private a[] g;
    private int h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private BitSet m;

    /* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f4313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4314c;

        public a(String str, a aVar) {
            this.f4312a = str;
            this.f4313b = aVar;
            this.f4314c = aVar != null ? 1 + aVar.f4314c : 1;
        }

        public String a(char[] cArr, int i, int i2) {
            if (this.f4312a.length() != i2) {
                return null;
            }
            int i3 = 0;
            while (this.f4312a.charAt(i3) == cArr[i + i3]) {
                i3++;
                if (i3 >= i2) {
                    return this.f4312a;
                }
            }
            return null;
        }
    }

    private b(int i) {
        this.f4306a = null;
        this.f4308c = i;
        this.f4310e = true;
        this.f4309d = -1;
        this.l = false;
        this.k = 0;
        this.f4307b = new AtomicReference<>(C0165b.a(64));
    }

    private String a(char[] cArr, int i, int i2, int i3, int i4) {
        if (this.l) {
            l();
            this.l = false;
        } else if (this.h >= this.i) {
            t();
            i4 = d(k(cArr, i, i2));
        }
        String str = new String(cArr, i, i2);
        if (com.fasterxml.jackson.core.b.a.INTERN_FIELD_NAMES.h(this.f4309d)) {
            str = f.g.a(str);
        }
        this.h++;
        String[] strArr = this.f4311f;
        if (strArr[i4] == null) {
            strArr[i4] = str;
        } else {
            int i5 = i4 >> 1;
            a aVar = new a(str, this.g[i5]);
            int i6 = aVar.f4314c;
            if (i6 > 100) {
                c(i5, aVar);
            } else {
                this.g[i5] = aVar;
                this.k = Math.max(i6, this.k);
            }
        }
        return str;
    }

    private String b(char[] cArr, int i, int i2, a aVar) {
        while (aVar != null) {
            String strA = aVar.a(cArr, i, i2);
            if (strA != null) {
                return strA;
            }
            aVar = aVar.f4313b;
        }
        return null;
    }

    private void c(int i, a aVar) {
        BitSet bitSet = this.m;
        if (bitSet == null) {
            BitSet bitSet2 = new BitSet();
            this.m = bitSet2;
            bitSet2.set(i);
        } else if (!bitSet.get(i)) {
            this.m.set(i);
        } else {
            if (com.fasterxml.jackson.core.b.a.FAIL_ON_SYMBOL_HASH_OVERFLOW.h(this.f4309d)) {
                v(100);
                throw null;
            }
            this.f4310e = false;
        }
        this.f4311f[i + i] = aVar.f4312a;
        this.g[i] = null;
        this.h -= aVar.f4314c;
        this.k = -1;
    }

    private static int e(int i) {
        return i - (i >> 2);
    }

    private void l() {
        String[] strArr = this.f4311f;
        this.f4311f = (String[]) Arrays.copyOf(strArr, strArr.length);
        a[] aVarArr = this.g;
        this.g = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
    }

    public static b m() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return n((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    protected static b n(int i) {
        return new b(i);
    }

    private void s(C0165b c0165b) {
        int i = c0165b.f4315a;
        C0165b c0165b2 = this.f4307b.get();
        if (i == c0165b2.f4315a) {
            return;
        }
        if (i > 12000) {
            c0165b = C0165b.a(64);
        }
        this.f4307b.compareAndSet(c0165b2, c0165b);
    }

    private void t() {
        String[] strArr = this.f4311f;
        int length = strArr.length;
        int i = length + length;
        if (i > 65536) {
            this.h = 0;
            this.f4310e = false;
            this.f4311f = new String[64];
            this.g = new a[32];
            this.j = 63;
            this.l = false;
            return;
        }
        a[] aVarArr = this.g;
        this.f4311f = new String[i];
        this.g = new a[i >> 1];
        this.j = i - 1;
        this.i = e(i);
        int i2 = 0;
        int iMax = 0;
        for (String str : strArr) {
            if (str != null) {
                i2++;
                int iD = d(j(str));
                String[] strArr2 = this.f4311f;
                if (strArr2[iD] == null) {
                    strArr2[iD] = str;
                } else {
                    int i3 = iD >> 1;
                    a aVar = new a(str, this.g[i3]);
                    this.g[i3] = aVar;
                    iMax = Math.max(iMax, aVar.f4314c);
                }
            }
        }
        int i4 = length >> 1;
        for (int i5 = 0; i5 < i4; i5++) {
            for (a aVar2 = aVarArr[i5]; aVar2 != null; aVar2 = aVar2.f4313b) {
                i2++;
                String str2 = aVar2.f4312a;
                int iD2 = d(j(str2));
                String[] strArr3 = this.f4311f;
                if (strArr3[iD2] == null) {
                    strArr3[iD2] = str2;
                } else {
                    int i6 = iD2 >> 1;
                    a aVar3 = new a(str2, this.g[i6]);
                    this.g[i6] = aVar3;
                    iMax = Math.max(iMax, aVar3.f4314c);
                }
            }
        }
        this.k = iMax;
        this.m = null;
        if (i2 != this.h) {
            throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(this.h), Integer.valueOf(i2)));
        }
    }

    public int d(int i) {
        int i2 = i + (i >>> 15);
        int i3 = i2 ^ (i2 << 7);
        return (i3 + (i3 >>> 3)) & this.j;
    }

    public int j(String str) {
        int length = str.length();
        int iCharAt = this.f4308c;
        for (int i = 0; i < length; i++) {
            iCharAt = (iCharAt * 33) + str.charAt(i);
        }
        if (iCharAt == 0) {
            return 1;
        }
        return iCharAt;
    }

    public int k(char[] cArr, int i, int i2) {
        int i3 = this.f4308c;
        int i4 = i2 + i;
        while (i < i4) {
            i3 = (i3 * 33) + cArr[i];
            i++;
        }
        if (i3 == 0) {
            return 1;
        }
        return i3;
    }

    public String o(char[] cArr, int i, int i2, int i3) {
        if (i2 < 1) {
            return BuildConfig.FLAVOR;
        }
        if (!this.f4310e) {
            return new String(cArr, i, i2);
        }
        int iD = d(i3);
        String str = this.f4311f[iD];
        if (str != null) {
            if (str.length() == i2) {
                int i4 = 0;
                while (str.charAt(i4) == cArr[i + i4]) {
                    i4++;
                    if (i4 == i2) {
                        return str;
                    }
                }
            }
            a aVar = this.g[iD >> 1];
            if (aVar != null) {
                String strA = aVar.a(cArr, i, i2);
                if (strA != null) {
                    return strA;
                }
                String strB = b(cArr, i, i2, aVar.f4313b);
                if (strB != null) {
                    return strB;
                }
            }
        }
        return a(cArr, i, i2, i3, iD);
    }

    public int p() {
        return this.f4308c;
    }

    public b q(int i) {
        return new b(this, i, this.f4308c, this.f4307b.get());
    }

    public boolean r() {
        return !this.l;
    }

    public void u() {
        b bVar;
        if (r() && (bVar = this.f4306a) != null && this.f4310e) {
            bVar.s(new C0165b(this));
            this.l = true;
        }
    }

    protected void v(int i) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.h + ") now exceeds maximum, " + i + " -- suspect a DoS attack based on hash collisions");
    }

    /* JADX INFO: renamed from: com.fasterxml.jackson.core.n.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharsToNameCanonicalizer.java */
    private static final class C0165b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f4316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String[] f4317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a[] f4318d;

        public C0165b(int i, int i2, String[] strArr, a[] aVarArr) {
            this.f4315a = i;
            this.f4316b = i2;
            this.f4317c = strArr;
            this.f4318d = aVarArr;
        }

        public static C0165b a(int i) {
            return new C0165b(0, 0, new String[i], new a[i >> 1]);
        }

        public C0165b(b bVar) {
            this.f4315a = bVar.h;
            this.f4316b = bVar.k;
            this.f4317c = bVar.f4311f;
            this.f4318d = bVar.g;
        }
    }

    private b(b bVar, int i, int i2, C0165b c0165b) {
        this.f4306a = bVar;
        this.f4308c = i2;
        this.f4307b = null;
        this.f4309d = i;
        this.f4310e = com.fasterxml.jackson.core.b.a.CANONICALIZE_FIELD_NAMES.h(i);
        String[] strArr = c0165b.f4317c;
        this.f4311f = strArr;
        this.g = c0165b.f4318d;
        this.h = c0165b.f4315a;
        this.k = c0165b.f4316b;
        int length = strArr.length;
        this.i = e(length);
        this.j = length - 1;
        this.l = true;
    }
}
