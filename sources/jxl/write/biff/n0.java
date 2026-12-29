package jxl.write.biff;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: HyperlinkRecord.java */
/* JADX INFO: loaded from: classes2.dex */
public class n0 extends jxl.biff.l0 {
    private static final b n;
    private static final b o;
    private static final b p;
    private static final b q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12108f;
    private URL g;
    private File h;
    private String i;
    private String j;
    private b k;
    private byte[] l;
    private boolean m;

    /* JADX INFO: compiled from: HyperlinkRecord.java */
    private static class b {
        private b() {
        }
    }

    static {
        jxl.common.b.a(n0.class);
        n = new b();
        o = new b();
        p = new b();
        q = new b();
    }

    private byte[] A(byte[] bArr) {
        char cCharAt;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(this.h.getName());
        arrayList2.add(C(this.h.getName()));
        for (File parentFile = this.h.getParentFile(); parentFile != null; parentFile = parentFile.getParentFile()) {
            arrayList.add(parentFile.getName());
            arrayList2.add(C(parentFile.getName()));
        }
        int size = arrayList.size() - 1;
        boolean z = true;
        int i = 0;
        while (z) {
            if (((String) arrayList.get(size)).equals("..")) {
                i++;
                arrayList.remove(size);
                arrayList2.remove(size);
            } else {
                z = false;
            }
            size--;
        }
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        if (this.h.getPath().charAt(1) == ':' && (cCharAt = this.h.getPath().charAt(0)) != 'C' && cCharAt != 'c') {
            stringBuffer.append(cCharAt);
            stringBuffer.append(':');
            stringBuffer2.append(cCharAt);
            stringBuffer2.append(':');
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            stringBuffer.append((String) arrayList.get(size2));
            stringBuffer2.append((String) arrayList2.get(size2));
            if (size2 != 0) {
                stringBuffer.append("\\");
                stringBuffer2.append("\\");
            }
        }
        String string = stringBuffer.toString();
        String string2 = stringBuffer2.toString();
        int length = bArr.length + 4 + string2.length() + 1 + 16 + 2 + 8 + ((string.length() + 1) * 2) + 24;
        String str = this.j;
        if (str != null) {
            length += ((str.length() + 1) * 2) + 4;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int length2 = bArr.length;
        String str2 = this.j;
        if (str2 != null) {
            jxl.biff.d0.a(str2.length() + 1, bArr2, length2);
            jxl.biff.h0.e(this.j, bArr2, length2 + 4);
            length2 += ((this.j.length() + 1) * 2) + 4;
        }
        bArr2[length2] = 3;
        bArr2[length2 + 1] = 3;
        bArr2[length2 + 2] = 0;
        bArr2[length2 + 3] = 0;
        bArr2[length2 + 4] = 0;
        bArr2[length2 + 5] = 0;
        bArr2[length2 + 6] = 0;
        bArr2[length2 + 7] = 0;
        bArr2[length2 + 8] = -64;
        bArr2[length2 + 9] = 0;
        bArr2[length2 + 10] = 0;
        bArr2[length2 + 11] = 0;
        bArr2[length2 + 12] = 0;
        bArr2[length2 + 13] = 0;
        bArr2[length2 + 14] = 0;
        bArr2[length2 + 15] = 70;
        int i2 = length2 + 16;
        jxl.biff.d0.f(i, bArr2, i2);
        int i3 = i2 + 2;
        jxl.biff.d0.a(string2.length() + 1, bArr2, i3);
        jxl.biff.h0.a(string2, bArr2, i3 + 4);
        int length3 = i3 + string2.length() + 1 + 4;
        bArr2[length3] = -1;
        bArr2[length3 + 1] = -1;
        bArr2[length3 + 2] = -83;
        bArr2[length3 + 3] = -34;
        bArr2[length3 + 4] = 0;
        bArr2[length3 + 5] = 0;
        bArr2[length3 + 6] = 0;
        bArr2[length3 + 7] = 0;
        bArr2[length3 + 8] = 0;
        bArr2[length3 + 9] = 0;
        bArr2[length3 + 10] = 0;
        bArr2[length3 + 11] = 0;
        bArr2[length3 + 12] = 0;
        bArr2[length3 + 13] = 0;
        bArr2[length3 + 14] = 0;
        bArr2[length3 + 15] = 0;
        bArr2[length3 + 16] = 0;
        bArr2[length3 + 17] = 0;
        bArr2[length3 + 18] = 0;
        bArr2[length3 + 19] = 0;
        bArr2[length3 + 20] = 0;
        bArr2[length3 + 21] = 0;
        bArr2[length3 + 22] = 0;
        bArr2[length3 + 23] = 0;
        int i4 = length3 + 24;
        jxl.biff.d0.a((string.length() * 2) + 6, bArr2, i4);
        int i5 = i4 + 4;
        jxl.biff.d0.a(string.length() * 2, bArr2, i5);
        int i6 = i5 + 4;
        bArr2[i6] = 3;
        bArr2[i6 + 1] = 0;
        jxl.biff.h0.e(string, bArr2, i6 + 2);
        string.length();
        return bArr2;
    }

    private byte[] B(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 4 + ((this.i.length() + 1) * 2)];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int length = bArr.length;
        jxl.biff.d0.a(this.i.length() + 1, bArr2, length);
        jxl.biff.h0.e(this.i, bArr2, length + 4);
        return bArr2;
    }

    private String C(String str) {
        String strSubstring;
        int iIndexOf = str.indexOf(46);
        if (iIndexOf == -1) {
            strSubstring = BuildConfig.FLAVOR;
        } else {
            String strSubstring2 = str.substring(0, iIndexOf);
            strSubstring = str.substring(iIndexOf + 1);
            str = strSubstring2;
        }
        if (str.length() > 8) {
            str = (str.substring(0, 6) + "~" + (str.length() - 8)).substring(0, 8);
        }
        String strSubstring3 = strSubstring.substring(0, Math.min(3, strSubstring.length()));
        if (strSubstring3.length() <= 0) {
            return str;
        }
        return str + '.' + strSubstring3;
    }

    private byte[] D(byte[] bArr) {
        String path = this.h.getPath();
        byte[] bArr2 = new byte[bArr.length + (path.length() * 2) + 2 + 4];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int length = bArr.length;
        jxl.biff.d0.a(path.length() + 1, bArr2, length);
        jxl.biff.h0.e(path, bArr2, length + 4);
        return bArr2;
    }

    private byte[] E(byte[] bArr) {
        String string = this.g.toString();
        int length = bArr.length + 20 + ((string.length() + 1) * 2);
        String str = this.j;
        if (str != null) {
            length += ((str.length() + 1) * 2) + 4;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int length2 = bArr.length;
        String str2 = this.j;
        if (str2 != null) {
            jxl.biff.d0.a(str2.length() + 1, bArr2, length2);
            jxl.biff.h0.e(this.j, bArr2, length2 + 4);
            length2 += ((this.j.length() + 1) * 2) + 4;
        }
        bArr2[length2] = -32;
        bArr2[length2 + 1] = -55;
        bArr2[length2 + 2] = -22;
        bArr2[length2 + 3] = 121;
        bArr2[length2 + 4] = -7;
        bArr2[length2 + 5] = -70;
        bArr2[length2 + 6] = -50;
        bArr2[length2 + 7] = 17;
        bArr2[length2 + 8] = -116;
        bArr2[length2 + 9] = -126;
        bArr2[length2 + 10] = 0;
        bArr2[length2 + 11] = -86;
        bArr2[length2 + 12] = 0;
        bArr2[length2 + 13] = 75;
        bArr2[length2 + 14] = -87;
        bArr2[length2 + 15] = 11;
        jxl.biff.d0.a((string.length() + 1) * 2, bArr2, length2 + 16);
        jxl.biff.h0.e(string, bArr2, length2 + 20);
        return bArr2;
    }

    public boolean F() {
        return this.k == o;
    }

    public boolean G() {
        return this.k == q;
    }

    public boolean H() {
        return this.k == p;
    }

    public boolean I() {
        return this.k == n;
    }

    public String toString() {
        if (F()) {
            return this.h.toString();
        }
        if (I()) {
            return this.g.toString();
        }
        return H() ? this.h.toString() : BuildConfig.FLAVOR;
    }

    @Override // jxl.biff.l0
    public byte[] y() {
        if (!this.m) {
            return this.l;
        }
        int i = 0;
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0, -48, -55, -22, 121, -7, -70, -50, 17, -116, -126, 0, -86, 0, 75, -87, 11, 2, 0, 0, 0, 0, 0, 0, 0};
        jxl.biff.d0.f(this.f12105c, bArr, 0);
        jxl.biff.d0.f(this.f12106d, bArr, 2);
        jxl.biff.d0.f(this.f12107e, bArr, 4);
        jxl.biff.d0.f(this.f12108f, bArr, 6);
        if (I()) {
            i = 3;
            if (this.j != null) {
                i = 23;
            }
        } else if (F()) {
            i = 1;
            if (this.j != null) {
                i = 21;
            }
        } else if (G()) {
            i = 8;
        } else if (H()) {
            i = 259;
        }
        jxl.biff.d0.a(i, bArr, 28);
        if (I()) {
            this.l = E(bArr);
        } else if (F()) {
            this.l = A(bArr);
        } else if (G()) {
            this.l = B(bArr);
        } else if (H()) {
            this.l = D(bArr);
        }
        return this.l;
    }
}
