package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.JsonParseException;
import java.io.IOException;
import java.io.Reader;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: compiled from: ReaderBasedJsonParser.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends com.fasterxml.jackson.core.l.b {
    protected static final int T = com.fasterxml.jackson.core.e.a.ALLOW_TRAILING_COMMA.i();
    protected static final int[] U = com.fasterxml.jackson.core.io.a.g();
    protected Reader M;
    protected char[] N;
    protected boolean O;
    protected final com.fasterxml.jackson.core.n.b P;
    protected final int Q;
    protected boolean R;
    protected long S;

    public f(com.fasterxml.jackson.core.io.c cVar, int i, Reader reader, com.fasterxml.jackson.core.h hVar, com.fasterxml.jackson.core.n.b bVar, char[] cArr, int i2, int i3, boolean z) {
        super(cVar, i);
        this.M = reader;
        this.N = cArr;
        this.t = i2;
        this.u = i3;
        this.P = bVar;
        this.Q = bVar.p();
        this.O = z;
    }

    private final int G1() throws IOException {
        while (true) {
            if (this.t >= this.u && !g1()) {
                throw a("Unexpected end-of-input within/between " + this.A.g() + " entries");
            }
            char[] cArr = this.N;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            char c2 = cArr[i];
            if (c2 > ' ') {
                if (c2 == '/') {
                    R1();
                } else if (c2 != '#' || !Y1()) {
                    return c2;
                }
            } else if (c2 >= ' ') {
                continue;
            } else if (c2 == '\n') {
                this.w++;
                this.x = i2;
            } else if (c2 == '\r') {
                I1();
            } else if (c2 != '\t') {
                T(c2);
                throw null;
            }
        }
    }

    private void H1() throws IOException {
        while (true) {
            if (this.t >= this.u && !g1()) {
                break;
            }
            char[] cArr = this.N;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            char c2 = cArr[i];
            if (c2 <= '*') {
                if (c2 == '*') {
                    if (i2 >= this.u && !g1()) {
                        break;
                    }
                    char[] cArr2 = this.N;
                    int i3 = this.t;
                    if (cArr2[i3] == '/') {
                        this.t = i3 + 1;
                        return;
                    }
                } else if (c2 >= ' ') {
                    continue;
                } else if (c2 == '\n') {
                    this.w++;
                    this.x = i2;
                } else if (c2 == '\r') {
                    I1();
                } else if (c2 != '\t') {
                    T(c2);
                    throw null;
                }
            }
        }
        N(" in a comment", null);
        throw null;
    }

    private final int K1() throws IOException {
        int i = this.t;
        if (i + 4 >= this.u) {
            return M1(false);
        }
        char[] cArr = this.N;
        char c2 = cArr[i];
        if (c2 == ':') {
            int i2 = i + 1;
            this.t = i2;
            char c3 = cArr[i2];
            if (c3 > ' ') {
                if (c3 == '/' || c3 == '#') {
                    return M1(true);
                }
                this.t = i2 + 1;
                return c3;
            }
            if (c3 == ' ' || c3 == '\t') {
                int i3 = i2 + 1;
                this.t = i3;
                char c4 = cArr[i3];
                if (c4 > ' ') {
                    if (c4 == '/' || c4 == '#') {
                        return M1(true);
                    }
                    this.t = i3 + 1;
                    return c4;
                }
            }
            return M1(true);
        }
        if (c2 == ' ' || c2 == '\t') {
            int i4 = i + 1;
            this.t = i4;
            c2 = cArr[i4];
        }
        if (c2 != ':') {
            return M1(false);
        }
        int i5 = this.t + 1;
        this.t = i5;
        char c5 = cArr[i5];
        if (c5 > ' ') {
            if (c5 == '/' || c5 == '#') {
                return M1(true);
            }
            this.t = i5 + 1;
            return c5;
        }
        if (c5 == ' ' || c5 == '\t') {
            int i6 = i5 + 1;
            this.t = i6;
            char c6 = cArr[i6];
            if (c6 > ' ') {
                if (c6 == '/' || c6 == '#') {
                    return M1(true);
                }
                this.t = i6 + 1;
                return c6;
            }
        }
        return M1(true);
    }

    private final void M0(String str, int i, int i2) throws IOException {
        if (Character.isJavaIdentifierPart((char) i2)) {
            B1(str.substring(0, i));
            throw null;
        }
    }

    private final int M1(boolean z) throws IOException {
        while (true) {
            if (this.t >= this.u && !g1()) {
                N(" within/between " + this.A.g() + " entries", null);
                throw null;
            }
            char[] cArr = this.N;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            char c2 = cArr[i];
            if (c2 > ' ') {
                if (c2 == '/') {
                    R1();
                } else if (c2 != '#' || !Y1()) {
                    if (z) {
                        return c2;
                    }
                    if (c2 != ':') {
                        R(c2, "was expecting a colon to separate field name and value");
                        throw null;
                    }
                    z = true;
                }
            } else if (c2 >= ' ') {
                continue;
            } else if (c2 == '\n') {
                this.w++;
                this.x = i2;
            } else if (c2 == '\r') {
                I1();
            } else if (c2 != '\t') {
                T(c2);
                throw null;
            }
        }
    }

    private void N0(int i) throws JsonParseException {
        if (i == 93) {
            Z1();
            if (!this.A.d()) {
                p0(i, '}');
                throw null;
            }
            this.A = this.A.i();
            this.h = com.fasterxml.jackson.core.g.END_ARRAY;
        }
        if (i == 125) {
            Z1();
            if (!this.A.e()) {
                p0(i, ']');
                throw null;
            }
            this.A = this.A.i();
            this.h = com.fasterxml.jackson.core.g.END_OBJECT;
        }
    }

    private final int N1(int i) throws IOException {
        if (i != 44) {
            R(i, "was expecting comma to separate " + this.A.g() + " entries");
            throw null;
        }
        while (true) {
            int i2 = this.t;
            if (i2 >= this.u) {
                return G1();
            }
            char[] cArr = this.N;
            int i3 = i2 + 1;
            this.t = i3;
            char c2 = cArr[i2];
            if (c2 > ' ') {
                if (c2 != '/' && c2 != '#') {
                    return c2;
                }
                this.t = i3 - 1;
                return G1();
            }
            if (c2 < ' ') {
                if (c2 == '\n') {
                    this.w++;
                    this.x = i3;
                } else if (c2 == '\r') {
                    I1();
                } else if (c2 != '\t') {
                    T(c2);
                    throw null;
                }
            }
        }
    }

    private void R1() throws IOException {
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_COMMENTS)) {
            R(47, "maybe a (non-standard) comment? (not recognized as one since Feature 'ALLOW_COMMENTS' not enabled for parser)");
            throw null;
        }
        if (this.t >= this.u && !g1()) {
            N(" in a comment", null);
            throw null;
        }
        char[] cArr = this.N;
        int i = this.t;
        this.t = i + 1;
        char c2 = cArr[i];
        if (c2 == '/') {
            S1();
        } else if (c2 == '*') {
            H1();
        } else {
            R(c2, "was expecting either '*' or '/' for a comment");
            throw null;
        }
    }

    private void S1() throws IOException {
        while (true) {
            if (this.t >= this.u && !g1()) {
                return;
            }
            char[] cArr = this.N;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            char c2 = cArr[i];
            if (c2 < ' ') {
                if (c2 == '\n') {
                    this.w++;
                    this.x = i2;
                    return;
                } else if (c2 == '\r') {
                    I1();
                    return;
                } else if (c2 != '\t') {
                    T(c2);
                    throw null;
                }
            }
        }
    }

    private final int W1() throws IOException {
        if (this.t >= this.u && !g1()) {
            return h0();
        }
        char[] cArr = this.N;
        int i = this.t;
        int i2 = i + 1;
        this.t = i2;
        char c2 = cArr[i];
        if (c2 > ' ') {
            if (c2 != '/' && c2 != '#') {
                return c2;
            }
            this.t = i2 - 1;
            return X1();
        }
        if (c2 != ' ') {
            if (c2 == '\n') {
                this.w++;
                this.x = i2;
            } else if (c2 == '\r') {
                I1();
            } else if (c2 != '\t') {
                T(c2);
                throw null;
            }
        }
        while (true) {
            int i3 = this.t;
            if (i3 >= this.u) {
                return X1();
            }
            char[] cArr2 = this.N;
            int i4 = i3 + 1;
            this.t = i4;
            char c3 = cArr2[i3];
            if (c3 > ' ') {
                if (c3 != '/' && c3 != '#') {
                    return c3;
                }
                this.t = i4 - 1;
                return X1();
            }
            if (c3 != ' ') {
                if (c3 == '\n') {
                    this.w++;
                    this.x = i4;
                } else if (c3 == '\r') {
                    I1();
                } else if (c3 != '\t') {
                    T(c3);
                    throw null;
                }
            }
        }
    }

    private int X1() throws IOException {
        while (true) {
            if (this.t >= this.u && !g1()) {
                return h0();
            }
            char[] cArr = this.N;
            int i = this.t;
            int i2 = i + 1;
            this.t = i2;
            char c2 = cArr[i];
            if (c2 > ' ') {
                if (c2 == '/') {
                    R1();
                } else if (c2 != '#' || !Y1()) {
                    return c2;
                }
            } else if (c2 == ' ') {
                continue;
            } else if (c2 == '\n') {
                this.w++;
                this.x = i2;
            } else if (c2 == '\r') {
                I1();
            } else if (c2 != '\t') {
                T(c2);
                throw null;
            }
        }
    }

    private boolean Y1() throws IOException {
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_YAML_COMMENTS)) {
            return false;
        }
        S1();
        return true;
    }

    private final void Z1() {
        int i = this.t;
        this.y = this.w;
        this.z = i - this.x;
    }

    private final void a2() {
        this.S = this.t;
    }

    private char b2() throws IOException {
        char c2;
        if ((this.t >= this.u && !g1()) || (c2 = this.N[this.t]) < '0' || c2 > '9') {
            return '0';
        }
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_NUMERIC_LEADING_ZEROS)) {
            a0("Leading zeroes not allowed");
            throw null;
        }
        this.t++;
        if (c2 == '0') {
            do {
                if (this.t >= this.u && !g1()) {
                    break;
                }
                char[] cArr = this.N;
                int i = this.t;
                c2 = cArr[i];
                if (c2 < '0' || c2 > '9') {
                    return '0';
                }
                this.t = i + 1;
            } while (c2 == '0');
        }
        return c2;
    }

    private final char c2() throws IOException {
        char c2;
        int i = this.t;
        if (i >= this.u || ((c2 = this.N[i]) >= '0' && c2 <= '9')) {
            return b2();
        }
        return '0';
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[SYNTHETIC] */
    private String d1(int i, int i2, int[] iArr) throws IOException {
        int i3;
        this.C.v(this.N, i, this.t - i);
        char[] cArrO = this.C.o();
        int iP = this.C.p();
        int length = iArr.length;
        while (true) {
            if (this.t >= this.u && !g1()) {
                break;
            }
            char c2 = this.N[this.t];
            if (c2 <= length) {
                if (iArr[c2] != 0) {
                    break;
                }
                this.t++;
                i2 = (i2 * 33) + c2;
                i3 = iP + 1;
                cArrO[iP] = c2;
                if (i3 >= cArrO.length) {
                    cArrO = this.C.n();
                    iP = 0;
                } else {
                    iP = i3;
                }
            } else {
                if (!Character.isJavaIdentifierPart(c2)) {
                    break;
                }
                this.t++;
                i2 = (i2 * 33) + c2;
                i3 = iP + 1;
                cArrO[iP] = c2;
                if (i3 >= cArrO.length) {
                    cArrO = this.C.n();
                    iP = 0;
                } else {
                    iP = i3;
                }
            }
        }
        this.C.z(iP);
        com.fasterxml.jackson.core.o.i iVar = this.C;
        return this.P.o(iVar.q(), iVar.r(), iVar.A(), i2);
    }

    private final void d2(int i) throws IOException {
        int i2 = this.t + 1;
        this.t = i2;
        if (i != 9) {
            if (i == 10) {
                this.w++;
                this.x = i2;
            } else if (i == 13) {
                I1();
            } else {
                if (i == 32) {
                    return;
                }
                Q(i);
                throw null;
            }
        }
    }

    private final void h1() throws IOException {
        int i;
        char c2;
        int i2 = this.t;
        if (i2 + 4 < this.u) {
            char[] cArr = this.N;
            if (cArr[i2] == 'a') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'l') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 's') {
                        int i5 = i4 + 1;
                        if (cArr[i5] == 'e' && ((c2 = cArr[(i = i5 + 1)]) < '0' || c2 == ']' || c2 == '}')) {
                            this.t = i;
                            return;
                        }
                    }
                }
            }
        }
        k1("false", 1);
    }

    private final void i1() throws IOException {
        int i;
        char c2;
        int i2 = this.t;
        if (i2 + 3 < this.u) {
            char[] cArr = this.N;
            if (cArr[i2] == 'u') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'l') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 'l' && ((c2 = cArr[(i = i4 + 1)]) < '0' || c2 == ']' || c2 == '}')) {
                        this.t = i;
                        return;
                    }
                }
            }
        }
        k1("null", 1);
    }

    private final void n1(String str, int i) throws IOException {
        int i2;
        char c2;
        int length = str.length();
        do {
            if ((this.t >= this.u && !g1()) || this.N[this.t] != str.charAt(i)) {
                B1(str.substring(0, i));
                throw null;
            }
            i2 = this.t + 1;
            this.t = i2;
            i++;
        } while (i < length);
        if ((i2 < this.u || g1()) && (c2 = this.N[this.t]) >= '0' && c2 != ']' && c2 != '}') {
            M0(str, i, c2);
        }
    }

    private final void o1() throws IOException {
        int i;
        char c2;
        int i2 = this.t;
        if (i2 + 3 < this.u) {
            char[] cArr = this.N;
            if (cArr[i2] == 'r') {
                int i3 = i2 + 1;
                if (cArr[i3] == 'u') {
                    int i4 = i3 + 1;
                    if (cArr[i4] == 'e' && ((c2 = cArr[(i = i4 + 1)]) < '0' || c2 == ']' || c2 == '}')) {
                        this.t = i;
                        return;
                    }
                }
            }
        }
        k1("true", 1);
    }

    private final com.fasterxml.jackson.core.g q1() {
        com.fasterxml.jackson.core.g gVar = this.B;
        this.B = null;
        if (gVar == com.fasterxml.jackson.core.g.START_ARRAY) {
            this.A = this.A.j(this.y, this.z);
        } else if (gVar == com.fasterxml.jackson.core.g.START_OBJECT) {
            this.A = this.A.k(this.y, this.z);
        }
        this.h = gVar;
        return gVar;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0070 -> B:31:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v19 ??, r10v12 ??, r10v5 ??, r10v3 ??, r10v9 ??, r10v7 ??, r10v10 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    private final com.fasterxml.jackson.core.g s1(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v19 ??, r10v12 ??, r10v5 ??, r10v3 ??, r10v9 ??, r10v7 ??, r10v10 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:216)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    private String w1(int i, int i2, int i3) throws IOException {
        this.C.v(this.N, i, this.t - i);
        char[] cArrO = this.C.o();
        int iP = this.C.p();
        while (true) {
            if (this.t >= this.u && !g1()) {
                N(" in field name", com.fasterxml.jackson.core.g.FIELD_NAME);
                throw null;
            }
            char[] cArr = this.N;
            int i4 = this.t;
            this.t = i4 + 1;
            char cP0 = cArr[i4];
            if (cP0 <= '\\') {
                if (cP0 == '\\') {
                    cP0 = P0();
                } else if (cP0 <= i3) {
                    if (cP0 == i3) {
                        this.C.z(iP);
                        com.fasterxml.jackson.core.o.i iVar = this.C;
                        return this.P.o(iVar.q(), iVar.r(), iVar.A(), i2);
                    }
                    if (cP0 < ' ') {
                        V(cP0, "name");
                    }
                }
            }
            i2 = (i2 * 33) + cP0;
            int i5 = iP + 1;
            cArrO[iP] = cP0;
            if (i5 >= cArrO.length) {
                cArrO = this.C.n();
                iP = 0;
            } else {
                iP = i5;
            }
        }
    }

    private final com.fasterxml.jackson.core.g y1(boolean z, int i) throws IOException {
        int i2;
        char cF2;
        boolean z2;
        int i3;
        char cE2;
        this.t = z ? i + 1 : i;
        char[] cArrK = this.C.k();
        int i4 = 0;
        if (z) {
            cArrK[0] = '-';
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i5 = this.t;
        if (i5 < this.u) {
            char[] cArr = this.N;
            this.t = i5 + 1;
            cF2 = cArr[i5];
        } else {
            cF2 = f2("No digit following minus sign", com.fasterxml.jackson.core.g.VALUE_NUMBER_INT);
        }
        if (cF2 == '0') {
            cF2 = c2();
        }
        int i6 = 0;
        while (true) {
            if (cF2 >= '0' && cF2 <= '9') {
                i6++;
                if (i2 >= cArrK.length) {
                    cArrK = this.C.n();
                    i2 = 0;
                }
                int i7 = i2 + 1;
                cArrK[i2] = cF2;
                if (this.t >= this.u && !g1()) {
                    i2 = i7;
                    cF2 = 0;
                    z2 = true;
                    break;
                }
                char[] cArr2 = this.N;
                int i8 = this.t;
                this.t = i8 + 1;
                cF2 = cArr2[i8];
                i2 = i7;
            } else {
                z2 = false;
                break;
            }
        }
        if (i6 == 0) {
            return W0(cF2, z);
        }
        if (cF2 == '.') {
            if (i2 >= cArrK.length) {
                cArrK = this.C.n();
                i2 = 0;
            }
            cArrK[i2] = cF2;
            i2++;
            i3 = 0;
            while (true) {
                if (this.t >= this.u && !g1()) {
                    z2 = true;
                    break;
                }
                char[] cArr3 = this.N;
                int i9 = this.t;
                this.t = i9 + 1;
                cF2 = cArr3[i9];
                if (cF2 < '0' || cF2 > '9') {
                    break;
                }
                i3++;
                if (i2 >= cArrK.length) {
                    cArrK = this.C.n();
                    i2 = 0;
                }
                cArrK[i2] = cF2;
                i2++;
            }
            if (i3 == 0) {
                e0(cF2, "Decimal point not followed by a digit");
                throw null;
            }
        } else {
            i3 = 0;
        }
        if (cF2 == 'e' || cF2 == 'E') {
            if (i2 >= cArrK.length) {
                cArrK = this.C.n();
                i2 = 0;
            }
            int i10 = i2 + 1;
            cArrK[i2] = cF2;
            int i11 = this.t;
            if (i11 < this.u) {
                char[] cArr4 = this.N;
                this.t = i11 + 1;
                cE2 = cArr4[i11];
            } else {
                cE2 = e2("expected a digit for number exponent");
            }
            if (cE2 == '-' || cE2 == '+') {
                if (i10 >= cArrK.length) {
                    cArrK = this.C.n();
                    i10 = 0;
                }
                int i12 = i10 + 1;
                cArrK[i10] = cE2;
                int i13 = this.t;
                if (i13 < this.u) {
                    char[] cArr5 = this.N;
                    this.t = i13 + 1;
                    cE2 = cArr5[i13];
                } else {
                    cE2 = e2("expected a digit for number exponent");
                }
                i10 = i12;
            }
            cF2 = cE2;
            int i14 = 0;
            while (true) {
                if (cF2 <= '9' && cF2 >= '0') {
                    i14++;
                    if (i10 >= cArrK.length) {
                        cArrK = this.C.n();
                        i10 = 0;
                    }
                    int i15 = i10 + 1;
                    cArrK[i10] = cF2;
                    if (this.t >= this.u && !g1()) {
                        i2 = i15;
                        z2 = true;
                        i4 = i14;
                        break;
                    }
                    char[] cArr6 = this.N;
                    int i16 = this.t;
                    this.t = i16 + 1;
                    cF2 = cArr6[i16];
                    i10 = i15;
                } else {
                    i4 = i14;
                    i2 = i10;
                    break;
                }
            }
            if (i4 == 0) {
                e0(cF2, "Exponent indicator not followed by a digit");
                throw null;
            }
        }
        if (!z2) {
            this.t--;
            if (this.A.f()) {
                d2(cF2);
            }
        }
        this.C.z(i2);
        return G0(z, i6, i3, i4);
    }

    protected final com.fasterxml.jackson.core.g A1(int i) throws IOException {
        int i2 = this.t;
        int i3 = i2 - 1;
        int i4 = this.u;
        if (i == 48) {
            return y1(false, i3);
        }
        int i5 = 1;
        while (i2 < i4) {
            int i6 = i2 + 1;
            char c2 = this.N[i2];
            if (c2 < '0' || c2 > '9') {
                if (c2 == '.' || c2 == 'e' || c2 == 'E') {
                    this.t = i6;
                    return s1(c2, i3, i6, false, i5);
                }
                int i7 = i6 - 1;
                this.t = i7;
                if (this.A.f()) {
                    d2(c2);
                }
                this.C.v(this.N, i3, i7 - i3);
                return L0(false, i5);
            }
            i5++;
            i2 = i6;
        }
        this.t = i3;
        return y1(false, i3);
    }

    protected void B1(String str) throws IOException {
        F1(str, "'null', 'true', 'false' or NaN");
        throw null;
    }

    protected void F1(String str, String str2) throws IOException {
        StringBuilder sb = new StringBuilder(str);
        do {
            if (this.t < this.u || g1()) {
                char c2 = this.N[this.t];
                if (Character.isJavaIdentifierPart(c2)) {
                    this.t++;
                    sb.append(c2);
                }
            }
            K("Unrecognized token '%s': was expecting %s", sb, str2);
            throw null;
        } while (sb.length() < 256);
        sb.append("...");
        K("Unrecognized token '%s': was expecting %s", sb, str2);
        throw null;
    }

    protected final void I1() throws IOException {
        if (this.t < this.u || g1()) {
            char[] cArr = this.N;
            int i = this.t;
            if (cArr[i] == '\n') {
                this.t = i + 1;
            }
        }
        this.w++;
        this.x = this.t;
    }

    protected char P0() throws IOException {
        if (this.t >= this.u && !g1()) {
            N(" in character escape sequence", com.fasterxml.jackson.core.g.VALUE_STRING);
            throw null;
        }
        char[] cArr = this.N;
        int i = this.t;
        this.t = i + 1;
        char c2 = cArr[i];
        if (c2 == '\"' || c2 == '/' || c2 == '\\') {
            return c2;
        }
        if (c2 == 'b') {
            return '\b';
        }
        if (c2 == 'f') {
            return '\f';
        }
        if (c2 == 'n') {
            return '\n';
        }
        if (c2 == 'r') {
            return '\r';
        }
        if (c2 == 't') {
            return '\t';
        }
        if (c2 != 'u') {
            E(c2);
            return c2;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            if (this.t >= this.u && !g1()) {
                N(" in character escape sequence", com.fasterxml.jackson.core.g.VALUE_STRING);
                throw null;
            }
            char[] cArr2 = this.N;
            int i4 = this.t;
            this.t = i4 + 1;
            char c3 = cArr2[i4];
            int iB = com.fasterxml.jackson.core.io.a.b(c3);
            if (iB < 0) {
                R(c3, "expected a hex-digit for character escape sequence");
                throw null;
            }
            i2 = (i2 << 4) | iB;
        }
        return (char) i2;
    }

    protected final void R0() throws IOException {
        int i = this.t;
        int i2 = this.u;
        if (i < i2) {
            int[] iArr = U;
            int length = iArr.length;
            do {
                char[] cArr = this.N;
                char c2 = cArr[i];
                if (c2 < length && iArr[c2] != 0) {
                    if (c2 != '\"') {
                        break;
                    }
                    com.fasterxml.jackson.core.o.i iVar = this.C;
                    int i3 = this.t;
                    iVar.v(cArr, i3, i - i3);
                    this.t = i + 1;
                    return;
                }
                i++;
            } while (i < i2);
        }
        com.fasterxml.jackson.core.o.i iVar2 = this.C;
        char[] cArr2 = this.N;
        int i4 = this.t;
        iVar2.t(cArr2, i4, i - i4);
        this.t = i;
        S0();
    }

    protected void S0() throws IOException {
        char[] cArrO = this.C.o();
        int iP = this.C.p();
        int[] iArr = U;
        int length = iArr.length;
        while (true) {
            if (this.t >= this.u && !g1()) {
                N(": was expecting closing quote for a string value", com.fasterxml.jackson.core.g.VALUE_STRING);
                throw null;
            }
            char[] cArr = this.N;
            int i = this.t;
            this.t = i + 1;
            char cP0 = cArr[i];
            if (cP0 < length && iArr[cP0] != 0) {
                if (cP0 == '\"') {
                    this.C.z(iP);
                    return;
                } else if (cP0 == '\\') {
                    cP0 = P0();
                } else if (cP0 < ' ') {
                    V(cP0, "string value");
                }
            }
            if (iP >= cArrO.length) {
                cArrO = this.C.n();
                iP = 0;
            }
            cArrO[iP] = cP0;
            iP++;
        }
    }

    protected final String T0(com.fasterxml.jackson.core.g gVar) {
        if (gVar == null) {
            return null;
        }
        int iG = gVar.g();
        if (iG != 5) {
            return (iG == 6 || iG == 7 || iG == 8) ? this.C.j() : gVar.a();
        }
        return this.A.b();
    }

    protected com.fasterxml.jackson.core.g U0() throws IOException {
        char[] cArrK = this.C.k();
        int iP = this.C.p();
        while (true) {
            if (this.t >= this.u && !g1()) {
                N(": was expecting closing quote for a string value", com.fasterxml.jackson.core.g.VALUE_STRING);
                throw null;
            }
            char[] cArr = this.N;
            int i = this.t;
            this.t = i + 1;
            char cP0 = cArr[i];
            if (cP0 <= '\\') {
                if (cP0 == '\\') {
                    cP0 = P0();
                } else if (cP0 <= '\'') {
                    if (cP0 == '\'') {
                        this.C.z(iP);
                        return com.fasterxml.jackson.core.g.VALUE_STRING;
                    }
                    if (cP0 < ' ') {
                        V(cP0, "string value");
                    }
                }
            }
            if (iP >= cArrK.length) {
                cArrK = this.C.n();
                iP = 0;
            }
            cArrK[iP] = cP0;
            iP++;
        }
    }

    protected final void U1() throws IOException {
        this.R = false;
        int i = this.t;
        int i2 = this.u;
        char[] cArr = this.N;
        while (true) {
            if (i >= i2) {
                this.t = i;
                if (!g1()) {
                    N(": was expecting closing quote for a string value", com.fasterxml.jackson.core.g.VALUE_STRING);
                    throw null;
                }
                i = this.t;
                i2 = this.u;
            }
            int i3 = i + 1;
            char c2 = cArr[i];
            if (c2 <= '\\') {
                if (c2 == '\\') {
                    this.t = i3;
                    P0();
                    i = this.t;
                    i2 = this.u;
                } else if (c2 <= '\"') {
                    if (c2 == '\"') {
                        this.t = i3;
                        return;
                    } else if (c2 < ' ') {
                        this.t = i3;
                        V(c2, "string value");
                    }
                }
            }
            i = i3;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v4 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    protected com.fasterxml.jackson.core.g W0(
    /*  JADX ERROR: JadxRuntimeException in pass: InitCodeVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [int, char], vars: [r10v0 ??, r10v1 ??, r10v4 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:57)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:45)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r10v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:216)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    protected String c1(int i) throws IOException {
        boolean zIsJavaIdentifierPart;
        if (i == 39 && s(com.fasterxml.jackson.core.e.a.ALLOW_SINGLE_QUOTES)) {
            return r1();
        }
        if (!s(com.fasterxml.jackson.core.e.a.ALLOW_UNQUOTED_FIELD_NAMES)) {
            R(i, "was expecting double-quote to start field name");
            throw null;
        }
        int[] iArrH = com.fasterxml.jackson.core.io.a.h();
        int length = iArrH.length;
        if (i < length) {
            zIsJavaIdentifierPart = iArrH[i] == 0;
        } else {
            zIsJavaIdentifierPart = Character.isJavaIdentifierPart((char) i);
        }
        if (!zIsJavaIdentifierPart) {
            R(i, "was expecting either valid name character (for unquoted name) or double-quote (for quoted) to start field name");
            throw null;
        }
        int i2 = this.t;
        int i3 = this.Q;
        int i4 = this.u;
        if (i2 < i4) {
            do {
                char[] cArr = this.N;
                char c2 = cArr[i2];
                if (c2 < length) {
                    if (iArrH[c2] != 0) {
                        int i5 = this.t - 1;
                        this.t = i2;
                        return this.P.o(cArr, i5, i2 - i5, i3);
                    }
                } else if (!Character.isJavaIdentifierPart(c2)) {
                    int i6 = this.t - 1;
                    this.t = i2;
                    return this.P.o(this.N, i6, i2 - i6, i3);
                }
                i3 = (i3 * 33) + c2;
                i2++;
            } while (i2 < i4);
        }
        int i7 = this.t - 1;
        this.t = i2;
        return d1(i7, i3, iArrH);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    protected com.fasterxml.jackson.core.g e1(int i) throws IOException {
        if (i != 39) {
            if (i == 73) {
                k1("Infinity", 1);
                if (s(com.fasterxml.jackson.core.e.a.ALLOW_NON_NUMERIC_NUMBERS)) {
                    return I0("Infinity", Double.POSITIVE_INFINITY);
                }
                F("Non-standard token 'Infinity': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
                throw null;
            }
            if (i == 78) {
                k1("NaN", 1);
                if (s(com.fasterxml.jackson.core.e.a.ALLOW_NON_NUMERIC_NUMBERS)) {
                    return I0("NaN", Double.NaN);
                }
                F("Non-standard token 'NaN': enable JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS to allow");
                throw null;
            }
            if (i != 93) {
                if (i == 43) {
                    if (this.t >= this.u && !g1()) {
                        P(com.fasterxml.jackson.core.g.VALUE_NUMBER_INT);
                        throw null;
                    }
                    char[] cArr = this.N;
                    int i2 = this.t;
                    this.t = i2 + 1;
                    return W0(cArr[i2], false);
                }
                if (i == 44) {
                    if (s(com.fasterxml.jackson.core.e.a.ALLOW_MISSING_VALUES)) {
                        this.t--;
                        return com.fasterxml.jackson.core.g.VALUE_NULL;
                    }
                }
            } else if (this.A.d()) {
                if (s(com.fasterxml.jackson.core.e.a.ALLOW_MISSING_VALUES)) {
                    this.t--;
                    return com.fasterxml.jackson.core.g.VALUE_NULL;
                }
            }
        } else if (s(com.fasterxml.jackson.core.e.a.ALLOW_SINGLE_QUOTES)) {
            return U0();
        }
        if (!Character.isJavaIdentifierStart(i)) {
            R(i, "expected a valid value (number, String, array, object, 'true', 'false' or 'null')");
            throw null;
        }
        F1(BuildConfig.FLAVOR + ((char) i), "('true', 'false' or 'null')");
        throw null;
    }

    @Deprecated
    protected char e2(String str) throws IOException {
        return f2(str, null);
    }

    @Override // com.fasterxml.jackson.core.e
    public com.fasterxml.jackson.core.d f() {
        int i = (this.t - this.x) + 1;
        return new com.fasterxml.jackson.core.d(i0(), -1L, ((long) this.t) + this.v, this.w, i);
    }

    protected char f2(String str, com.fasterxml.jackson.core.g gVar) throws IOException {
        if (this.t >= this.u && !g1()) {
            N(str, gVar);
            throw null;
        }
        char[] cArr = this.N;
        int i = this.t;
        this.t = i + 1;
        return cArr[i];
    }

    @Override // com.fasterxml.jackson.core.l.b
    protected void g0() throws IOException {
        if (this.M != null) {
            if (this.r.l() || s(com.fasterxml.jackson.core.e.a.AUTO_CLOSE_SOURCE)) {
                this.M.close();
            }
            this.M = null;
        }
    }

    protected boolean g1() throws IOException {
        int i = this.u;
        long j = i;
        this.v += j;
        this.x -= i;
        this.S -= j;
        Reader reader = this.M;
        if (reader != null) {
            char[] cArr = this.N;
            int i2 = reader.read(cArr, 0, cArr.length);
            if (i2 > 0) {
                this.t = 0;
                this.u = i2;
                return true;
            }
            g0();
            if (i2 == 0) {
                throw new IOException("Reader returned 0 characters when trying to read " + this.u);
            }
        }
        return false;
    }

    protected final void k1(String str, int i) throws IOException {
        int length = str.length();
        if (this.t + length >= this.u) {
            n1(str, i);
            return;
        }
        while (this.N[this.t] == str.charAt(i)) {
            int i2 = this.t + 1;
            this.t = i2;
            i++;
            if (i >= length) {
                char c2 = this.N[i2];
                if (c2 < '0' || c2 == ']' || c2 == '}') {
                    return;
                }
                M0(str, i, c2);
                return;
            }
        }
        B1(str.substring(0, i));
        throw null;
    }

    @Override // com.fasterxml.jackson.core.l.b
    protected void n0() throws IOException {
        char[] cArr;
        super.n0();
        this.P.u();
        if (!this.O || (cArr = this.N) == null) {
            return;
        }
        this.N = null;
        this.r.p(cArr);
    }

    @Override // com.fasterxml.jackson.core.e
    public final String p() throws IOException {
        com.fasterxml.jackson.core.g gVar = this.h;
        if (gVar != com.fasterxml.jackson.core.g.VALUE_STRING) {
            return T0(gVar);
        }
        if (this.R) {
            this.R = false;
            R0();
        }
        return this.C.j();
    }

    protected String r1() throws IOException {
        int i = this.t;
        int i2 = this.Q;
        int i3 = this.u;
        if (i < i3) {
            int[] iArr = U;
            int length = iArr.length;
            do {
                char[] cArr = this.N;
                char c2 = cArr[i];
                if (c2 != '\'') {
                    if (c2 < length && iArr[c2] != 0) {
                        break;
                    }
                    i2 = (i2 * 33) + c2;
                    i++;
                } else {
                    int i4 = this.t;
                    this.t = i + 1;
                    return this.P.o(cArr, i4, i - i4, i2);
                }
            } while (i < i3);
        }
        int i5 = this.t;
        this.t = i;
        return w1(i5, i2, 39);
    }

    @Override // com.fasterxml.jackson.core.e
    public final com.fasterxml.jackson.core.g u() throws IOException {
        com.fasterxml.jackson.core.g gVarX1;
        com.fasterxml.jackson.core.g gVar = this.h;
        com.fasterxml.jackson.core.g gVar2 = com.fasterxml.jackson.core.g.FIELD_NAME;
        if (gVar == gVar2) {
            return q1();
        }
        this.E = 0;
        if (this.R) {
            U1();
        }
        int iW1 = W1();
        if (iW1 < 0) {
            close();
            this.h = null;
            return null;
        }
        if (iW1 == 93 || iW1 == 125) {
            N0(iW1);
            return this.h;
        }
        if (this.A.m()) {
            iW1 = N1(iW1);
            if ((this.f4244f & T) != 0 && (iW1 == 93 || iW1 == 125)) {
                N0(iW1);
                return this.h;
            }
        }
        boolean zE = this.A.e();
        if (zE) {
            a2();
            this.A.q(iW1 == 34 ? u1() : c1(iW1));
            this.h = gVar2;
            iW1 = K1();
        }
        Z1();
        if (iW1 == 34) {
            this.R = true;
            gVarX1 = com.fasterxml.jackson.core.g.VALUE_STRING;
        } else if (iW1 == 45) {
            gVarX1 = x1();
        } else if (iW1 == 91) {
            if (!zE) {
                this.A = this.A.j(this.y, this.z);
            }
            gVarX1 = com.fasterxml.jackson.core.g.START_ARRAY;
        } else if (iW1 == 102) {
            h1();
            gVarX1 = com.fasterxml.jackson.core.g.VALUE_FALSE;
        } else if (iW1 == 110) {
            i1();
            gVarX1 = com.fasterxml.jackson.core.g.VALUE_NULL;
        } else if (iW1 == 116) {
            o1();
            gVarX1 = com.fasterxml.jackson.core.g.VALUE_TRUE;
        } else if (iW1 == 123) {
            if (!zE) {
                this.A = this.A.k(this.y, this.z);
            }
            gVarX1 = com.fasterxml.jackson.core.g.START_OBJECT;
        } else {
            if (iW1 == 125) {
                R(iW1, "expected a value");
                throw null;
            }
            switch (iW1) {
                case R.styleable.AppCompatTheme_colorAccent /* 48 */:
                case R.styleable.AppCompatTheme_colorBackgroundFloating /* 49 */:
                case R.styleable.AppCompatTheme_colorButtonNormal /* 50 */:
                case R.styleable.AppCompatTheme_colorControlActivated /* 51 */:
                case R.styleable.AppCompatTheme_colorControlHighlight /* 52 */:
                case R.styleable.AppCompatTheme_colorControlNormal /* 53 */:
                case R.styleable.AppCompatTheme_colorError /* 54 */:
                case R.styleable.AppCompatTheme_colorPrimary /* 55 */:
                case R.styleable.AppCompatTheme_colorPrimaryDark /* 56 */:
                case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 57 */:
                    gVarX1 = A1(iW1);
                    break;
                default:
                    gVarX1 = e1(iW1);
                    break;
            }
        }
        if (zE) {
            this.B = gVarX1;
            return this.h;
        }
        this.h = gVarX1;
        return gVarX1;
    }

    protected final String u1() throws IOException {
        int i = this.t;
        int i2 = this.Q;
        int[] iArr = U;
        while (i < this.u) {
            char[] cArr = this.N;
            char c2 = cArr[i];
            if (c2 < iArr.length && iArr[c2] != 0) {
                if (c2 != '\"') {
                    break;
                }
                int i3 = this.t;
                this.t = i + 1;
                return this.P.o(cArr, i3, i - i3, i2);
            }
            i2 = (i2 * 33) + c2;
            i++;
        }
        int i4 = this.t;
        this.t = i;
        return w1(i4, i2, 34);
    }

    protected final com.fasterxml.jackson.core.g x1() throws IOException {
        int i = this.t;
        int i2 = i - 1;
        int i3 = this.u;
        if (i >= i3) {
            return y1(true, i2);
        }
        int i4 = i + 1;
        char c2 = this.N[i];
        if (c2 > '9' || c2 < '0') {
            this.t = i4;
            return W0(c2, true);
        }
        if (c2 == '0') {
            return y1(true, i2);
        }
        int i5 = 1;
        while (i4 < i3) {
            int i6 = i4 + 1;
            char c3 = this.N[i4];
            if (c3 < '0' || c3 > '9') {
                if (c3 == '.' || c3 == 'e' || c3 == 'E') {
                    this.t = i6;
                    return s1(c3, i2, i6, true, i5);
                }
                int i7 = i6 - 1;
                this.t = i7;
                if (this.A.f()) {
                    d2(c3);
                }
                this.C.v(this.N, i2, i7 - i2);
                return L0(true, i5);
            }
            i5++;
            i4 = i6;
        }
        return y1(true, i2);
    }

    public f(com.fasterxml.jackson.core.io.c cVar, int i, Reader reader, com.fasterxml.jackson.core.h hVar, com.fasterxml.jackson.core.n.b bVar) {
        super(cVar, i);
        this.M = reader;
        this.N = cVar.f();
        this.t = 0;
        this.u = 0;
        this.P = bVar;
        this.Q = bVar.p();
        this.O = true;
    }
}
