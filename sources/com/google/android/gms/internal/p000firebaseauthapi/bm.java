package com.google.android.gms.internal.p000firebaseauthapi;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bm implements Iterable<Byte>, Serializable {
    public static final bm g = new zl(hn.f5900b);
    private static final vl h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5770f = 0;

    static {
        rl rlVar = null;
        h = ll.a() ? new am(rlVar) : new tl(rlVar);
    }

    bm() {
    }

    static xl B(int i) {
        return new xl(i, null);
    }

    static int D(int i, int i2, int i3) {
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

    public static bm r(byte[] bArr, int i, int i2) {
        D(i, i + i2, bArr.length);
        return new zl(h.a(bArr, i, i2));
    }

    public static bm t(byte[] bArr) {
        return r(bArr, 0, bArr.length);
    }

    static bm w(byte[] bArr) {
        return new zl(bArr);
    }

    public static bm x(String str) {
        return new zl(str.getBytes(hn.f5899a));
    }

    public final String A(Charset charset) {
        return d() == 0 ? BuildConfig.FLAVOR : l(charset);
    }

    protected final int C() {
        return this.f5770f;
    }

    public abstract byte b(int i);

    abstract byte c(int i);

    public abstract int d();

    protected abstract void e(byte[] bArr, int i, int i2, int i3);

    public abstract boolean equals(Object obj);

    public abstract bm f(int i, int i2);

    public final int hashCode() {
        int iO = this.f5770f;
        if (iO == 0) {
            int iD = d();
            iO = o(iD, 0, iD);
            if (iO == 0) {
                iO = 1;
            }
            this.f5770f = iO;
        }
        return iO;
    }

    @Override // java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
        return new rl(this);
    }

    abstract void j(ql qlVar) throws IOException;

    protected abstract String l(Charset charset);

    public abstract boolean n();

    protected abstract int o(int i, int i2, int i3);

    public abstract em q();

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(d());
        objArr[2] = d() <= 50 ? s0.a(this) : String.valueOf(s0.a(f(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public final byte[] z() {
        int iD = d();
        if (iD == 0) {
            return hn.f5900b;
        }
        byte[] bArr = new byte[iD];
        e(bArr, 0, 0, iD);
        return bArr;
    }
}
