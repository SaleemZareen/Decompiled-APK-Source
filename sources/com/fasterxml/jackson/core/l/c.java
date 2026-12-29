package com.fasterxml.jackson.core.l;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.g;
import com.fasterxml.jackson.core.io.JsonEOFException;
import com.fasterxml.jackson.core.o.k;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: compiled from: ParserMinimalBase.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends e {
    protected static final byte[] i = new byte[0];
    protected static final BigInteger j;
    protected static final BigInteger k;
    protected static final BigInteger l;
    protected static final BigInteger m;
    protected static final BigDecimal n;
    protected static final BigDecimal o;
    protected static final BigDecimal p;
    protected static final BigDecimal q;
    protected g h;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        j = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        k = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        l = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        m = bigIntegerValueOf4;
        n = new BigDecimal(bigIntegerValueOf3);
        o = new BigDecimal(bigIntegerValueOf4);
        p = new BigDecimal(bigIntegerValueOf);
        q = new BigDecimal(bigIntegerValueOf2);
    }

    protected c(int i2) {
        super(i2);
    }

    protected static final String y(int i2) {
        char c2 = (char) i2;
        if (Character.isISOControl(c2)) {
            return "(CTRL-CHAR, code " + i2 + ")";
        }
        if (i2 <= 255) {
            return "'" + c2 + "' (code " + i2 + ")";
        }
        return "'" + c2 + "' (code " + i2 + " / 0x" + Integer.toHexString(i2) + ")";
    }

    protected abstract void D() throws JsonParseException;

    protected char E(char c2) throws JsonProcessingException {
        if (s(e.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER)) {
            return c2;
        }
        if (c2 == '\'' && s(e.a.ALLOW_SINGLE_QUOTES)) {
            return c2;
        }
        F("Unrecognized character escape " + y(c2));
        throw null;
    }

    protected final void F(String str) throws JsonParseException {
        throw a(str);
    }

    protected final void I(String str, Object obj) throws JsonParseException {
        throw a(String.format(str, obj));
    }

    protected final void K(String str, Object obj, Object obj2) throws JsonParseException {
        throw a(String.format(str, obj, obj2));
    }

    protected void M() throws JsonParseException {
        N(" in " + this.h, this.h);
        throw null;
    }

    protected void N(String str, g gVar) throws JsonParseException {
        throw new JsonEOFException(this, gVar, "Unexpected end-of-input" + str);
    }

    protected void P(g gVar) throws JsonParseException {
        String str;
        if (gVar != g.VALUE_STRING) {
            str = (gVar == g.VALUE_NUMBER_INT || gVar == g.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value";
        } else {
            str = " in a String value";
        }
        N(str, gVar);
        throw null;
    }

    protected void Q(int i2) throws JsonParseException {
        R(i2, "Expected space separating root-level values");
        throw null;
    }

    protected void R(int i2, String str) throws JsonParseException {
        if (i2 < 0) {
            M();
            throw null;
        }
        String str2 = String.format("Unexpected character (%s)", y(i2));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        F(str2);
        throw null;
    }

    protected final void S() {
        k.a();
        throw null;
    }

    protected void T(int i2) throws JsonParseException {
        F("Illegal character (" + y((char) i2) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
        throw null;
    }

    protected void V(int i2, String str) throws JsonParseException {
        if (!s(e.a.ALLOW_UNQUOTED_CONTROL_CHARS) || i2 > 32) {
            F("Illegal unquoted character (" + y((char) i2) + "): has to be escaped using backslash to be included in " + str);
            throw null;
        }
    }

    protected final void W(String str, Throwable th) throws JsonParseException {
        throw x(str, th);
    }

    protected void a0(String str) throws JsonParseException {
        F("Invalid numeric value: " + str);
        throw null;
    }

    protected void b0() throws IOException {
        F(String.format("Numeric value (%s) out of range of int (%d - %s)", p(), Integer.MIN_VALUE, Integer.MAX_VALUE));
        throw null;
    }

    protected void c0() throws IOException {
        F(String.format("Numeric value (%s) out of range of long (%d - %s)", p(), Long.MIN_VALUE, Long.MAX_VALUE));
        throw null;
    }

    protected void e0(int i2, String str) throws JsonParseException {
        String str2 = String.format("Unexpected character (%s) in numeric value", y(i2));
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        F(str2);
        throw null;
    }

    @Override // com.fasterxml.jackson.core.e
    public g h() {
        return this.h;
    }

    @Override // com.fasterxml.jackson.core.e
    public e v() throws IOException {
        g gVar = this.h;
        if (gVar != g.START_OBJECT && gVar != g.START_ARRAY) {
            return this;
        }
        int i2 = 1;
        while (true) {
            g gVarU = u();
            if (gVarU == null) {
                D();
                return this;
            }
            if (gVarU.i()) {
                i2++;
            } else if (gVarU.h()) {
                i2--;
                if (i2 == 0) {
                    return this;
                }
            } else if (gVarU == g.NOT_AVAILABLE) {
                I("Not enough content available for `skipChildren()`: non-blocking parser? (%s)", getClass().getName());
                throw null;
            }
        }
    }

    protected final JsonParseException x(String str, Throwable th) {
        return new JsonParseException(this, str, th);
    }
}
