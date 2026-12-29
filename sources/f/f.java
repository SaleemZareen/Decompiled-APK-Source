package f;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes2.dex */
public class f implements Serializable, Comparable<f> {
    static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final f j = H(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final byte[] f11592f;
    transient int g;
    transient String h;

    f(byte[] bArr) {
        this.f11592f = bArr;
    }

    public static f H(byte... bArr) {
        if (bArr != null) {
            return new f((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public static f L(InputStream inputStream, int i2) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + i2);
        }
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 == -1) {
                throw new EOFException();
            }
            i3 += i4;
        }
        return new f(bArr);
    }

    static int g(String str, int i2) {
        int length = str.length();
        int iCharCount = 0;
        int i3 = 0;
        while (iCharCount < length) {
            if (i3 == i2) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i3++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }

    public static f i(String str) {
        if (str == null) {
            throw new IllegalArgumentException("hex == null");
        }
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: " + str);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) ((k(str.charAt(i3)) << 4) + k(str.charAt(i3 + 1)));
        }
        return H(bArr);
    }

    private static int k(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = 'a';
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                throw new IllegalArgumentException("Unexpected hex digit: " + c2);
            }
        }
        return (c2 - c3) + 10;
    }

    private f m(String str) {
        try {
            return H(MessageDigest.getInstance(str).digest(this.f11592f));
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }

    public static f p(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        f fVar = new f(str.getBytes(v.f11617a));
        fVar.h = str;
        return fVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        f fVarL = L(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = f.class.getDeclaredField("f");
            declaredField.setAccessible(true);
            declaredField.set(this, fVarL.f11592f);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f11592f.length);
        objectOutputStream.write(this.f11592f);
    }

    public boolean I(int i2, f fVar, int i3, int i4) {
        return fVar.J(i3, this.f11592f, i2, i4);
    }

    public boolean J(int i2, byte[] bArr, int i3, int i4) {
        if (i2 >= 0) {
            byte[] bArr2 = this.f11592f;
            if (i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && v.a(bArr2, i2, bArr, i3, i4)) {
                return true;
            }
        }
        return false;
    }

    public f M() {
        return m("SHA-1");
    }

    public f N() {
        return m("SHA-256");
    }

    public int O() {
        return this.f11592f.length;
    }

    public final boolean P(f fVar) {
        return I(0, fVar, 0, fVar.O());
    }

    public f Q(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f11592f;
        if (i3 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.f11592f.length + ")");
        }
        int i4 = i3 - i2;
        if (i4 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i2 == 0 && i3 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i2, bArr2, 0, i4);
        return new f(bArr2);
    }

    public f R() {
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f11592f;
            if (i2 >= bArr.length) {
                return this;
            }
            byte b2 = bArr[i2];
            if (b2 >= 65 && b2 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i2] = (byte) (b2 + 32);
                for (int i3 = i2 + 1; i3 < bArr2.length; i3++) {
                    byte b3 = bArr2[i3];
                    if (b3 >= 65 && b3 <= 90) {
                        bArr2[i3] = (byte) (b3 + 32);
                    }
                }
                return new f(bArr2);
            }
            i2++;
        }
    }

    public byte[] S() {
        return (byte[]) this.f11592f.clone();
    }

    public String T() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f11592f, v.f11617a);
        this.h = str2;
        return str2;
    }

    void U(c cVar) {
        byte[] bArr = this.f11592f;
        cVar.b0(bArr, 0, bArr.length);
    }

    public String a() {
        return b.a(this.f11592f);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            int iO = fVar.O();
            byte[] bArr = this.f11592f;
            if (iO == bArr.length && fVar.J(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int iO = O();
        int iO2 = fVar.O();
        int iMin = Math.min(iO, iO2);
        for (int i2 = 0; i2 < iMin; i2++) {
            int iU = u(i2) & 255;
            int iU2 = fVar.u(i2) & 255;
            if (iU != iU2) {
                return iU < iU2 ? -1 : 1;
            }
        }
        if (iO == iO2) {
            return 0;
        }
        return iO < iO2 ? -1 : 1;
    }

    public int hashCode() {
        int i2 = this.g;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.f11592f);
        this.g = iHashCode;
        return iHashCode;
    }

    public String toString() {
        if (this.f11592f.length == 0) {
            return "[size=0]";
        }
        String strT = T();
        int iG = g(strT, 64);
        if (iG == -1) {
            if (this.f11592f.length <= 64) {
                return "[hex=" + v() + "]";
            }
            return "[size=" + this.f11592f.length + " hex=" + Q(0, 64).v() + "…]";
        }
        String strReplace = strT.substring(0, iG).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iG >= strT.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.f11592f.length + " text=" + strReplace + "…]";
    }

    public byte u(int i2) {
        return this.f11592f[i2];
    }

    public String v() {
        byte[] bArr = this.f11592f;
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = i;
            cArr[i2] = cArr2[(b2 >> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }
}
