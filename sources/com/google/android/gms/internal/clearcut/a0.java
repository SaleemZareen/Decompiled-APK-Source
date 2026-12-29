package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 implements Serializable, Iterable<Byte> {
    public static final a0 g = new h0(g1.f5427b);
    private static final e0 h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5377f = 0;

    static {
        b0 b0Var = null;
        h = u.b() ? new i0(b0Var) : new c0(b0Var);
    }

    a0() {
    }

    static int l(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static a0 n(byte[] bArr, int i, int i2) {
        return new h0(h.a(bArr, i, i2));
    }

    public static a0 o(String str) {
        return new h0(str.getBytes(g1.f5426a));
    }

    static f0 r(int i) {
        return new f0(i, null);
    }

    protected abstract int b(int i, int i2, int i3);

    public abstract a0 c(int i, int i2);

    protected abstract String d(Charset charset);

    abstract void e(z zVar) throws IOException;

    public abstract boolean equals(Object obj);

    public abstract boolean f();

    public final int hashCode() {
        int iB = this.f5377f;
        if (iB == 0) {
            int size = size();
            iB = b(size, 0, size);
            if (iB == 0) {
                iB = 1;
            }
            this.f5377f = iB;
        }
        return iB;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new b0(this);
    }

    protected final int j() {
        return this.f5377f;
    }

    public abstract byte q(int i);

    public abstract int size();

    public final String t() {
        return size() == 0 ? BuildConfig.FLAVOR : d(g1.f5426a);
    }

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }
}
