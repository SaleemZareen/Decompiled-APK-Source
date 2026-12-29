package org.apache.http.j0;

import java.io.Serializable;
import java.nio.CharBuffer;

/* JADX INFO: compiled from: CharArrayBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements CharSequence, Serializable {
    private static final long serialVersionUID = -6208952725094867135L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private char[] f12796f;
    private int g;

    public d(int i) {
        a.g(i, "Buffer capacity");
        this.f12796f = new char[i];
    }

    private void j(int i) {
        char[] cArr = new char[Math.max(this.f12796f.length << 1, i)];
        System.arraycopy(this.f12796f, 0, cArr, 0, this.g);
        this.f12796f = cArr;
    }

    public void a(char c2) {
        int i = this.g + 1;
        if (i > this.f12796f.length) {
            j(i);
        }
        this.f12796f[this.g] = c2;
        this.g = i;
    }

    public void b(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i = this.g + length;
        if (i > this.f12796f.length) {
            j(i);
        }
        str.getChars(0, length, this.f12796f, this.g);
        this.g = i;
    }

    public void c(c cVar, int i, int i2) {
        if (cVar == null) {
            return;
        }
        e(cVar.e(), i, i2);
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f12796f[i];
    }

    public void d(d dVar, int i, int i2) {
        if (dVar == null) {
            return;
        }
        f(dVar.f12796f, i, i2);
    }

    public void e(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr == null) {
            return;
        }
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
            throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + bArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.g;
        int i5 = i2 + i4;
        if (i5 > this.f12796f.length) {
            j(i5);
        }
        while (i4 < i5) {
            this.f12796f[i4] = (char) (bArr[i] & 255);
            i++;
            i4++;
        }
        this.g = i5;
    }

    public void f(char[] cArr, int i, int i2) {
        int i3;
        if (cArr == null) {
            return;
        }
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > cArr.length) {
            throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + cArr.length);
        }
        if (i2 == 0) {
            return;
        }
        int i4 = this.g + i2;
        if (i4 > this.f12796f.length) {
            j(i4);
        }
        System.arraycopy(cArr, i, this.f12796f, this.g, i2);
        this.g = i4;
    }

    public char[] g() {
        return this.f12796f;
    }

    public void h() {
        this.g = 0;
    }

    public void i(int i) {
        if (i <= 0) {
            return;
        }
        int length = this.f12796f.length;
        int i2 = this.g;
        if (i > length - i2) {
            j(i2 + i);
        }
    }

    public int k(int i) {
        return l(i, 0, this.g);
    }

    public int l(int i, int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i4 = this.g;
        if (i3 > i4) {
            i3 = i4;
        }
        if (i2 > i3) {
            return -1;
        }
        while (i2 < i3) {
            if (this.f12796f[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.g;
    }

    public boolean m() {
        return this.g == 0;
    }

    public String n(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Negative beginIndex: " + i);
        }
        if (i2 > this.g) {
            throw new IndexOutOfBoundsException("endIndex: " + i2 + " > length: " + this.g);
        }
        if (i <= i2) {
            return new String(this.f12796f, i, i2 - i);
        }
        throw new IndexOutOfBoundsException("beginIndex: " + i + " > endIndex: " + i2);
    }

    public String o(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Negative beginIndex: " + i);
        }
        if (i2 > this.g) {
            throw new IndexOutOfBoundsException("endIndex: " + i2 + " > length: " + this.g);
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException("beginIndex: " + i + " > endIndex: " + i2);
        }
        while (i < i2 && org.apache.http.i0.d.a(this.f12796f[i])) {
            i++;
        }
        while (i2 > i && org.apache.http.i0.d.a(this.f12796f[i2 - 1])) {
            i2--;
        }
        return new String(this.f12796f, i, i2 - i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Negative beginIndex: " + i);
        }
        if (i2 > this.g) {
            throw new IndexOutOfBoundsException("endIndex: " + i2 + " > length: " + this.g);
        }
        if (i <= i2) {
            return CharBuffer.wrap(this.f12796f, i, i2);
        }
        throw new IndexOutOfBoundsException("beginIndex: " + i + " > endIndex: " + i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.f12796f, 0, this.g);
    }
}
