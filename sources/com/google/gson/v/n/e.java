package com.google.gson.v.n;

import com.google.gson.o;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: JsonTreeReader.java */
/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.gson.stream.a {
    private static final Object z;
    private Object[] v;
    private int w;
    private String[] x;
    private int[] y;

    /* JADX INFO: compiled from: JsonTreeReader.java */
    static class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }
    }

    static {
        new a();
        z = new Object();
    }

    private void e0(com.google.gson.stream.b bVar) throws IOException {
        if (M() == bVar) {
            return;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + M() + p());
    }

    private Object g0() {
        return this.v[this.w - 1];
    }

    private Object h0() {
        Object[] objArr = this.v;
        int i = this.w - 1;
        this.w = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    private void j0(Object obj) {
        int i = this.w;
        Object[] objArr = this.v;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.y, 0, iArr, 0, this.w);
            System.arraycopy(this.x, 0, strArr, 0, this.w);
            this.v = objArr2;
            this.y = iArr;
            this.x = strArr;
        }
        Object[] objArr3 = this.v;
        int i2 = this.w;
        this.w = i2 + 1;
        objArr3[i2] = obj;
    }

    private String p() {
        return " at path " + k();
    }

    @Override // com.google.gson.stream.a
    public void E() throws IOException {
        e0(com.google.gson.stream.b.NULL);
        h0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public String I() throws IOException {
        com.google.gson.stream.b bVarM = M();
        com.google.gson.stream.b bVar = com.google.gson.stream.b.STRING;
        if (bVarM == bVar || bVarM == com.google.gson.stream.b.NUMBER) {
            String strX = ((o) h0()).x();
            int i = this.w;
            if (i > 0) {
                int[] iArr = this.y;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return strX;
        }
        throw new IllegalStateException("Expected " + bVar + " but was " + bVarM + p());
    }

    @Override // com.google.gson.stream.a
    public com.google.gson.stream.b M() throws IOException {
        if (this.w == 0) {
            return com.google.gson.stream.b.END_DOCUMENT;
        }
        Object objG0 = g0();
        if (objG0 instanceof Iterator) {
            boolean z2 = this.v[this.w - 2] instanceof com.google.gson.n;
            Iterator it = (Iterator) objG0;
            if (!it.hasNext()) {
                return z2 ? com.google.gson.stream.b.END_OBJECT : com.google.gson.stream.b.END_ARRAY;
            }
            if (z2) {
                return com.google.gson.stream.b.NAME;
            }
            j0(it.next());
            return M();
        }
        if (objG0 instanceof com.google.gson.n) {
            return com.google.gson.stream.b.BEGIN_OBJECT;
        }
        if (objG0 instanceof com.google.gson.i) {
            return com.google.gson.stream.b.BEGIN_ARRAY;
        }
        if (!(objG0 instanceof o)) {
            if (objG0 instanceof com.google.gson.m) {
                return com.google.gson.stream.b.NULL;
            }
            if (objG0 == z) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        o oVar = (o) objG0;
        if (oVar.D()) {
            return com.google.gson.stream.b.STRING;
        }
        if (oVar.z()) {
            return com.google.gson.stream.b.BOOLEAN;
        }
        if (oVar.B()) {
            return com.google.gson.stream.b.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // com.google.gson.stream.a
    public void a() throws IOException {
        e0(com.google.gson.stream.b.BEGIN_ARRAY);
        j0(((com.google.gson.i) g0()).iterator());
        this.y[this.w - 1] = 0;
    }

    @Override // com.google.gson.stream.a
    public void b() throws IOException {
        e0(com.google.gson.stream.b.BEGIN_OBJECT);
        j0(((com.google.gson.n) g0()).o().iterator());
    }

    @Override // com.google.gson.stream.a
    public void b0() throws IOException {
        if (M() == com.google.gson.stream.b.NAME) {
            y();
            this.x[this.w - 2] = "null";
        } else {
            h0();
            int i = this.w;
            if (i > 0) {
                this.x[i - 1] = "null";
            }
        }
        int i2 = this.w;
        if (i2 > 0) {
            int[] iArr = this.y;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    @Override // com.google.gson.stream.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.v = new Object[]{z};
        this.w = 1;
    }

    @Override // com.google.gson.stream.a
    public void h() throws IOException {
        e0(com.google.gson.stream.b.END_ARRAY);
        h0();
        h0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.google.gson.stream.a
    public void i() throws IOException {
        e0(com.google.gson.stream.b.END_OBJECT);
        h0();
        h0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    public void i0() throws IOException {
        e0(com.google.gson.stream.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) g0()).next();
        j0(entry.getValue());
        j0(new o((String) entry.getKey()));
    }

    @Override // com.google.gson.stream.a
    public String k() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.w) {
            Object[] objArr = this.v;
            if (objArr[i] instanceof com.google.gson.i) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.y[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof com.google.gson.n) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.x;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.google.gson.stream.a
    public boolean m() throws IOException {
        com.google.gson.stream.b bVarM = M();
        return (bVarM == com.google.gson.stream.b.END_OBJECT || bVarM == com.google.gson.stream.b.END_ARRAY) ? false : true;
    }

    @Override // com.google.gson.stream.a
    public boolean s() throws IOException {
        e0(com.google.gson.stream.b.BOOLEAN);
        boolean zN = ((o) h0()).n();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return zN;
    }

    @Override // com.google.gson.stream.a
    public String toString() {
        return e.class.getSimpleName();
    }

    @Override // com.google.gson.stream.a
    public double u() throws IOException {
        com.google.gson.stream.b bVarM = M();
        com.google.gson.stream.b bVar = com.google.gson.stream.b.NUMBER;
        if (bVarM != bVar && bVarM != com.google.gson.stream.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarM + p());
        }
        double dQ = ((o) g0()).q();
        if (!n() && (Double.isNaN(dQ) || Double.isInfinite(dQ))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dQ);
        }
        h0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return dQ;
    }

    @Override // com.google.gson.stream.a
    public int v() throws IOException {
        com.google.gson.stream.b bVarM = M();
        com.google.gson.stream.b bVar = com.google.gson.stream.b.NUMBER;
        if (bVarM != bVar && bVarM != com.google.gson.stream.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarM + p());
        }
        int iR = ((o) g0()).r();
        h0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return iR;
    }

    @Override // com.google.gson.stream.a
    public long x() throws IOException {
        com.google.gson.stream.b bVarM = M();
        com.google.gson.stream.b bVar = com.google.gson.stream.b.NUMBER;
        if (bVarM != bVar && bVarM != com.google.gson.stream.b.STRING) {
            throw new IllegalStateException("Expected " + bVar + " but was " + bVarM + p());
        }
        long jT = ((o) g0()).t();
        h0();
        int i = this.w;
        if (i > 0) {
            int[] iArr = this.y;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return jT;
    }

    @Override // com.google.gson.stream.a
    public String y() throws IOException {
        e0(com.google.gson.stream.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) g0()).next();
        String str = (String) entry.getKey();
        this.x[this.w - 1] = str;
        j0(entry.getValue());
        return str;
    }
}
