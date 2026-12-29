package org.apache.http.f0;

import java.util.BitSet;

/* JADX INFO: compiled from: TokenParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f12616a = new v();

    public static BitSet a(int... iArr) {
        BitSet bitSet = new BitSet();
        for (int i : iArr) {
            bitSet.set(i);
        }
        return bitSet;
    }

    public static boolean e(char c2) {
        return c2 == ' ' || c2 == '\t' || c2 == '\r' || c2 == '\n';
    }

    public void b(org.apache.http.j0.d dVar, u uVar, BitSet bitSet, StringBuilder sb) {
        int iB = uVar.b();
        int iC = uVar.c();
        for (int iB2 = uVar.b(); iB2 < iC; iB2++) {
            char cCharAt = dVar.charAt(iB2);
            if ((bitSet != null && bitSet.get(cCharAt)) || e(cCharAt)) {
                break;
            }
            iB++;
            sb.append(cCharAt);
        }
        uVar.d(iB);
    }

    public void c(org.apache.http.j0.d dVar, u uVar, StringBuilder sb) {
        if (uVar.a()) {
            return;
        }
        int iB = uVar.b();
        int iB2 = uVar.b();
        int iC = uVar.c();
        if (dVar.charAt(iB) != '\"') {
            return;
        }
        int i = iB + 1;
        int i2 = iB2 + 1;
        boolean z = false;
        while (i2 < iC) {
            char cCharAt = dVar.charAt(i2);
            if (z) {
                if (cCharAt != '\"' && cCharAt != '\\') {
                    sb.append('\\');
                }
                sb.append(cCharAt);
                z = false;
            } else if (cCharAt == '\"') {
                i++;
                break;
            } else if (cCharAt == '\\') {
                z = true;
            } else if (cCharAt != '\r' && cCharAt != '\n') {
                sb.append(cCharAt);
            }
            i2++;
            i++;
        }
        uVar.d(i);
    }

    public void d(org.apache.http.j0.d dVar, u uVar, BitSet bitSet, StringBuilder sb) {
        int iB = uVar.b();
        int iC = uVar.c();
        for (int iB2 = uVar.b(); iB2 < iC; iB2++) {
            char cCharAt = dVar.charAt(iB2);
            if ((bitSet != null && bitSet.get(cCharAt)) || e(cCharAt) || cCharAt == '\"') {
                break;
            }
            iB++;
            sb.append(cCharAt);
        }
        uVar.d(iB);
    }

    public String f(org.apache.http.j0.d dVar, u uVar, BitSet bitSet) {
        StringBuilder sb = new StringBuilder();
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (!uVar.a()) {
                    char cCharAt = dVar.charAt(uVar.b());
                    if (bitSet != null && bitSet.get(cCharAt)) {
                        break loop0;
                    }
                    if (e(cCharAt)) {
                        h(dVar, uVar);
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
            if (z && sb.length() > 0) {
                sb.append(' ');
            }
            b(dVar, uVar, bitSet, sb);
        }
        return sb.toString();
    }

    public String g(org.apache.http.j0.d dVar, u uVar, BitSet bitSet) {
        char cCharAt;
        StringBuilder sb = new StringBuilder();
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (!uVar.a()) {
                    cCharAt = dVar.charAt(uVar.b());
                    if (bitSet != null && bitSet.get(cCharAt)) {
                        break loop0;
                    }
                    if (e(cCharAt)) {
                        h(dVar, uVar);
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
            if (cCharAt == '\"') {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                c(dVar, uVar, sb);
            } else {
                if (z && sb.length() > 0) {
                    sb.append(' ');
                }
                d(dVar, uVar, bitSet, sb);
            }
        }
        return sb.toString();
    }

    public void h(org.apache.http.j0.d dVar, u uVar) {
        int iB = uVar.b();
        int iC = uVar.c();
        for (int iB2 = uVar.b(); iB2 < iC && e(dVar.charAt(iB2)); iB2++) {
            iB++;
        }
        uVar.d(iB);
    }
}
