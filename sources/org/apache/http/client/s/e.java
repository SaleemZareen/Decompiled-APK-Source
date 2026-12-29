package org.apache.http.client.s;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import org.apache.http.c0.f;
import org.apache.http.f0.l;
import org.apache.http.f0.v;
import org.apache.http.j;
import org.apache.http.u;

/* JADX INFO: compiled from: URLEncodedUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BitSet f12506a = new BitSet(256);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final BitSet f12507b = new BitSet(256);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BitSet f12508c = new BitSet(256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BitSet f12509d = new BitSet(256);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BitSet f12510e = new BitSet(256);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BitSet f12511f = new BitSet(256);
    private static final BitSet g = new BitSet(256);

    static {
        for (int i = 97; i <= 122; i++) {
            f12506a.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            f12506a.set(i2);
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            f12506a.set(i3);
        }
        BitSet bitSet = f12506a;
        bitSet.set(95);
        bitSet.set(45);
        bitSet.set(46);
        bitSet.set(42);
        g.or(bitSet);
        bitSet.set(33);
        bitSet.set(126);
        bitSet.set(39);
        bitSet.set(40);
        bitSet.set(41);
        BitSet bitSet2 = f12507b;
        bitSet2.set(44);
        bitSet2.set(59);
        bitSet2.set(58);
        bitSet2.set(36);
        bitSet2.set(38);
        bitSet2.set(43);
        bitSet2.set(61);
        BitSet bitSet3 = f12508c;
        bitSet3.or(bitSet);
        bitSet3.or(bitSet2);
        BitSet bitSet4 = f12509d;
        bitSet4.or(bitSet);
        bitSet4.set(47);
        bitSet4.set(59);
        bitSet4.set(58);
        bitSet4.set(64);
        bitSet4.set(38);
        bitSet4.set(61);
        bitSet4.set(43);
        bitSet4.set(36);
        bitSet4.set(44);
        BitSet bitSet5 = f12511f;
        bitSet5.set(59);
        bitSet5.set(47);
        bitSet5.set(63);
        bitSet5.set(58);
        bitSet5.set(64);
        bitSet5.set(38);
        bitSet5.set(61);
        bitSet5.set(43);
        bitSet5.set(36);
        bitSet5.set(44);
        bitSet5.set(91);
        bitSet5.set(93);
        BitSet bitSet6 = f12510e;
        bitSet6.or(bitSet5);
        bitSet6.or(bitSet);
    }

    private static List<u> a() {
        return new ArrayList(0);
    }

    private static String b(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = org.apache.http.b.f12436a;
        }
        return l(str, charset, true);
    }

    static String c(String str, Charset charset) {
        return m(str, charset, f12509d, false);
    }

    static String d(String str, Charset charset) {
        return m(str, charset, f12510e, false);
    }

    static String e(String str, Charset charset) {
        return m(str, charset, f12508c, false);
    }

    private static String f(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        if (charset == null) {
            charset = org.apache.http.b.f12436a;
        }
        return m(str, charset, g, true);
    }

    public static String g(Iterable<? extends u> iterable, char c2, Charset charset) {
        org.apache.http.j0.a.i(iterable, "Parameters");
        StringBuilder sb = new StringBuilder();
        for (u uVar : iterable) {
            String strF = f(uVar.getName(), charset);
            String strF2 = f(uVar.getValue(), charset);
            if (sb.length() > 0) {
                sb.append(c2);
            }
            sb.append(strF);
            if (strF2 != null) {
                sb.append("=");
                sb.append(strF2);
            }
        }
        return sb.toString();
    }

    public static String h(Iterable<? extends u> iterable, Charset charset) {
        return g(iterable, '&', charset);
    }

    public static List<u> i(String str, Charset charset) {
        if (str == null) {
            return a();
        }
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(str.length());
        dVar.b(str);
        return k(dVar, charset, '&', ';');
    }

    public static List<u> j(j jVar) throws IOException {
        org.apache.http.j0.a.i(jVar, "HTTP entity");
        f fVarE = f.e(jVar);
        if (fVarE == null || !fVarE.g().equalsIgnoreCase("application/x-www-form-urlencoded")) {
            return a();
        }
        long jC = jVar.c();
        org.apache.http.j0.a.a(jC <= 2147483647L, "HTTP entity is too large");
        Charset charsetF = fVarE.f() != null ? fVarE.f() : org.apache.http.i0.d.f12627a;
        InputStream inputStreamM = jVar.m();
        if (inputStreamM == null) {
            return a();
        }
        try {
            org.apache.http.j0.d dVar = new org.apache.http.j0.d(jC > 0 ? (int) jC : 1024);
            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamM, charsetF);
            char[] cArr = new char[1024];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i == -1) {
                    break;
                }
                dVar.f(cArr, 0, i);
            }
            inputStreamM.close();
            return dVar.length() == 0 ? a() : k(dVar, charsetF, '&');
        } catch (Throwable th) {
            inputStreamM.close();
            throw th;
        }
    }

    public static List<u> k(org.apache.http.j0.d dVar, Charset charset, char... cArr) {
        org.apache.http.j0.a.i(dVar, "Char array buffer");
        v vVar = v.f12616a;
        BitSet bitSet = new BitSet();
        for (char c2 : cArr) {
            bitSet.set(c2);
        }
        org.apache.http.f0.u uVar = new org.apache.http.f0.u(0, dVar.length());
        ArrayList arrayList = new ArrayList();
        while (!uVar.a()) {
            bitSet.set(61);
            String strF = vVar.f(dVar, uVar, bitSet);
            String strG = null;
            if (!uVar.a()) {
                char cCharAt = dVar.charAt(uVar.b());
                uVar.d(uVar.b() + 1);
                if (cCharAt == '=') {
                    bitSet.clear(61);
                    strG = vVar.g(dVar, uVar, bitSet);
                    if (!uVar.a()) {
                        uVar.d(uVar.b() + 1);
                    }
                }
            }
            if (!strF.isEmpty()) {
                arrayList.add(new l(b(strF, charset), b(strG, charset)));
            }
        }
        return arrayList;
    }

    private static String l(String str, Charset charset, boolean z) {
        if (str == null) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length());
        CharBuffer charBufferWrap = CharBuffer.wrap(str);
        while (charBufferWrap.hasRemaining()) {
            char c2 = charBufferWrap.get();
            if (c2 == '%' && charBufferWrap.remaining() >= 2) {
                char c3 = charBufferWrap.get();
                char c4 = charBufferWrap.get();
                int iDigit = Character.digit(c3, 16);
                int iDigit2 = Character.digit(c4, 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    byteBufferAllocate.put((byte) 37);
                    byteBufferAllocate.put((byte) c3);
                    byteBufferAllocate.put((byte) c4);
                } else {
                    byteBufferAllocate.put((byte) ((iDigit << 4) + iDigit2));
                }
            } else if (z && c2 == '+') {
                byteBufferAllocate.put((byte) 32);
            } else {
                byteBufferAllocate.put((byte) c2);
            }
        }
        byteBufferAllocate.flip();
        return charset.decode(byteBufferAllocate).toString();
    }

    private static String m(String str, Charset charset, BitSet bitSet, boolean z) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ByteBuffer byteBufferEncode = charset.encode(str);
        while (byteBufferEncode.hasRemaining()) {
            int i = byteBufferEncode.get() & 255;
            if (bitSet.get(i)) {
                sb.append((char) i);
            } else if (z && i == 32) {
                sb.append('+');
            } else {
                sb.append("%");
                char upperCase = Character.toUpperCase(Character.forDigit((i >> 4) & 15, 16));
                char upperCase2 = Character.toUpperCase(Character.forDigit(i & 15, 16));
                sb.append(upperCase);
                sb.append(upperCase2);
            }
        }
        return sb.toString();
    }
}
