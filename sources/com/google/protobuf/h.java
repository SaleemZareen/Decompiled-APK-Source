package com.google.protobuf;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Iterable<Byte>, Serializable {
    public static final h g = new i(z.f9879b);
    private static final e h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9768f = 0;

    /* JADX INFO: compiled from: ByteString.java */
    class a extends b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f9769f = 0;
        private final int g;

        a() {
            this.g = h.this.size();
        }

        @Override // com.google.protobuf.h.f
        public byte a() {
            int i = this.f9769f;
            if (i >= this.g) {
                throw new NoSuchElementException();
            }
            this.f9769f = i + 1;
            return h.this.l(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9769f < this.g;
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    static abstract class b implements f {
        b() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class c implements e {
        private c() {
        }

        @Override // com.google.protobuf.h.e
        public byte[] a(byte[] bArr, int i, int i2) {
            return Arrays.copyOfRange(bArr, i, i2 + i);
        }

        /* synthetic */ c(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class d extends i {
        private static final long serialVersionUID = 1;
        private final int j;
        private final int k;

        d(byte[] bArr, int i, int i2) {
            super(bArr);
            h.d(i, i + i2, bArr.length);
            this.j = i;
            this.k = i2;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // com.google.protobuf.h.i
        protected int J() {
            return this.j;
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        public byte b(int i) {
            h.c(i, size());
            return this.i[this.j + i];
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        protected void j(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.i, J() + i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        byte l(int i) {
            return this.i[this.j + i];
        }

        @Override // com.google.protobuf.h.i, com.google.protobuf.h
        public int size() {
            return this.k;
        }

        Object writeReplace() {
            return h.E(z());
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private interface e {
        byte[] a(byte[] bArr, int i, int i2);
    }

    /* JADX INFO: compiled from: ByteString.java */
    public interface f extends Iterator<Byte> {
        byte a();
    }

    /* JADX INFO: compiled from: ByteString.java */
    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CodedOutputStream f9770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f9771b;

        /* synthetic */ g(int i, a aVar) {
            this(i);
        }

        public h a() {
            this.f9770a.c();
            return new i(this.f9771b);
        }

        public CodedOutputStream b() {
            return this.f9770a;
        }

        private g(int i) {
            byte[] bArr = new byte[i];
            this.f9771b = bArr;
            this.f9770a = CodedOutputStream.d0(bArr);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteString.java */
    static abstract class AbstractC0294h extends h {
        AbstractC0294h() {
        }

        @Override // com.google.protobuf.h, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static class i extends AbstractC0294h {
        private static final long serialVersionUID = 1;
        protected final byte[] i;

        i(byte[] bArr) {
            Objects.requireNonNull(bArr);
            this.i = bArr;
        }

        @Override // com.google.protobuf.h
        protected final String B(Charset charset) {
            return new String(this.i, J(), size(), charset);
        }

        @Override // com.google.protobuf.h
        final void H(com.google.protobuf.g gVar) throws IOException {
            gVar.a(this.i, J(), size());
        }

        final boolean I(h hVar, int i, int i2) {
            if (i2 > hVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i2 + size());
            }
            int i3 = i + i2;
            if (i3 > hVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i + ", " + i2 + ", " + hVar.size());
            }
            if (!(hVar instanceof i)) {
                return hVar.x(i, i3).equals(x(0, i2));
            }
            i iVar = (i) hVar;
            byte[] bArr = this.i;
            byte[] bArr2 = iVar.i;
            int iJ = J() + i2;
            int iJ2 = J();
            int iJ3 = iVar.J() + i;
            while (iJ2 < iJ) {
                if (bArr[iJ2] != bArr2[iJ3]) {
                    return false;
                }
                iJ2++;
                iJ3++;
            }
            return true;
        }

        protected int J() {
            return 0;
        }

        @Override // com.google.protobuf.h
        public byte b(int i) {
            return this.i[i];
        }

        @Override // com.google.protobuf.h
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h) || size() != ((h) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iW = w();
            int iW2 = iVar.w();
            if (iW == 0 || iW2 == 0 || iW == iW2) {
                return I(iVar, 0, size());
            }
            return false;
        }

        @Override // com.google.protobuf.h
        protected void j(byte[] bArr, int i, int i2, int i3) {
            System.arraycopy(this.i, i, bArr, i2, i3);
        }

        @Override // com.google.protobuf.h
        byte l(int i) {
            return this.i[i];
        }

        @Override // com.google.protobuf.h
        public final boolean n() {
            int iJ = J();
            return q1.n(this.i, iJ, size() + iJ);
        }

        @Override // com.google.protobuf.h
        public final com.google.protobuf.i r() {
            return com.google.protobuf.i.h(this.i, J(), size(), true);
        }

        @Override // com.google.protobuf.h
        public int size() {
            return this.i.length;
        }

        @Override // com.google.protobuf.h
        protected final int t(int i, int i2, int i3) {
            return z.i(i, this.i, J() + i2, i3);
        }

        @Override // com.google.protobuf.h
        public final h x(int i, int i2) {
            int iD = h.d(i, i2, size());
            return iD == 0 ? h.g : new d(this.i, J() + i, iD);
        }
    }

    /* JADX INFO: compiled from: ByteString.java */
    private static final class j implements e {
        private j() {
        }

        @Override // com.google.protobuf.h.e
        public byte[] a(byte[] bArr, int i, int i2) {
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        h = com.google.protobuf.d.c() ? new j(aVar) : new c(aVar);
    }

    h() {
    }

    private String D() {
        if (size() <= 50) {
            return k1.a(this);
        }
        return k1.a(x(0, 47)) + "...";
    }

    static h E(byte[] bArr) {
        return new i(bArr);
    }

    static h G(byte[] bArr, int i2, int i3) {
        return new d(bArr, i2, i3);
    }

    static void c(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i2);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i2 + ", " + i3);
        }
    }

    static int d(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i2 + " < 0");
        }
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i2 + ", " + i3);
        }
        throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + i4);
    }

    public static h e(byte[] bArr, int i2, int i3) {
        d(i2, i2 + i3, bArr.length);
        return new i(h.a(bArr, i2, i3));
    }

    public static h f(String str) {
        return new i(str.getBytes(z.f9878a));
    }

    static g q(int i2) {
        return new g(i2, null);
    }

    public final String A(Charset charset) {
        return size() == 0 ? BuildConfig.FLAVOR : B(charset);
    }

    protected abstract String B(Charset charset);

    public final String C() {
        return A(z.f9878a);
    }

    abstract void H(com.google.protobuf.g gVar) throws IOException;

    public abstract byte b(int i2);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iT = this.f9768f;
        if (iT == 0) {
            int size = size();
            iT = t(size, 0, size);
            if (iT == 0) {
                iT = 1;
            }
            this.f9768f = iT;
        }
        return iT;
    }

    protected abstract void j(byte[] bArr, int i2, int i3, int i4);

    abstract byte l(int i2);

    public abstract boolean n();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public f iterator() {
        return new a();
    }

    public abstract com.google.protobuf.i r();

    public abstract int size();

    protected abstract int t(int i2, int i3, int i4);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), D());
    }

    protected final int w() {
        return this.f9768f;
    }

    public abstract h x(int i2, int i3);

    public final byte[] z() {
        int size = size();
        if (size == 0) {
            return z.f9879b;
        }
        byte[] bArr = new byte[size];
        j(bArr, 0, 0, size);
        return bArr;
    }
}
