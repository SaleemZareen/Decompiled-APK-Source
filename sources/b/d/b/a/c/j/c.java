package b.d.b.a.c.j;

import b.d.b.a.c.f;
import b.d.b.a.c.i;
import b.d.b.a.d.x;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: GsonParser.java */
/* JADX INFO: loaded from: classes.dex */
class c extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.gson.stream.a f2731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.d.b.a.c.j.a f2732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f2733e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f2734f;
    private String g;

    /* JADX INFO: compiled from: GsonParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2736b;

        static {
            int[] iArr = new int[com.google.gson.stream.b.values().length];
            f2736b = iArr;
            try {
                iArr[com.google.gson.stream.b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2736b[com.google.gson.stream.b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2736b[com.google.gson.stream.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2736b[com.google.gson.stream.b.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2736b[com.google.gson.stream.b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f2736b[com.google.gson.stream.b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f2736b[com.google.gson.stream.b.STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f2736b[com.google.gson.stream.b.NUMBER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f2736b[com.google.gson.stream.b.NAME.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[i.values().length];
            f2735a = iArr2;
            try {
                iArr2[i.START_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f2735a[i.START_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    c(b.d.b.a.c.j.a aVar, com.google.gson.stream.a aVar2) {
        this.f2732d = aVar;
        this.f2731c = aVar2;
        aVar2.S(true);
    }

    private void D() {
        i iVar = this.f2734f;
        x.a(iVar == i.VALUE_NUMBER_INT || iVar == i.VALUE_NUMBER_FLOAT);
    }

    @Override // b.d.b.a.c.f
    public void a() throws IOException {
        this.f2731c.close();
    }

    @Override // b.d.b.a.c.f
    public BigInteger b() {
        D();
        return new BigInteger(this.g);
    }

    @Override // b.d.b.a.c.f
    public byte c() {
        D();
        return Byte.parseByte(this.g);
    }

    @Override // b.d.b.a.c.f
    public String e() {
        if (this.f2733e.isEmpty()) {
            return null;
        }
        List<String> list = this.f2733e;
        return list.get(list.size() - 1);
    }

    @Override // b.d.b.a.c.f
    public i f() {
        return this.f2734f;
    }

    @Override // b.d.b.a.c.f
    public BigDecimal g() {
        D();
        return new BigDecimal(this.g);
    }

    @Override // b.d.b.a.c.f
    public double h() {
        D();
        return Double.parseDouble(this.g);
    }

    @Override // b.d.b.a.c.f
    public b.d.b.a.c.c i() {
        return this.f2732d;
    }

    @Override // b.d.b.a.c.f
    public float j() {
        D();
        return Float.parseFloat(this.g);
    }

    @Override // b.d.b.a.c.f
    public int k() {
        D();
        return Integer.parseInt(this.g);
    }

    @Override // b.d.b.a.c.f
    public long l() {
        D();
        return Long.parseLong(this.g);
    }

    @Override // b.d.b.a.c.f
    public short m() {
        D();
        return Short.parseShort(this.g);
    }

    @Override // b.d.b.a.c.f
    public String n() {
        return this.g;
    }

    @Override // b.d.b.a.c.f
    public i o() throws IOException {
        com.google.gson.stream.b bVarM;
        i iVar = this.f2734f;
        if (iVar != null) {
            int i = a.f2735a[iVar.ordinal()];
            if (i == 1) {
                this.f2731c.a();
                this.f2733e.add(null);
            } else if (i == 2) {
                this.f2731c.b();
                this.f2733e.add(null);
            }
        }
        try {
            bVarM = this.f2731c.M();
        } catch (EOFException unused) {
            bVarM = com.google.gson.stream.b.END_DOCUMENT;
        }
        switch (a.f2736b[bVarM.ordinal()]) {
            case 1:
                this.g = "[";
                this.f2734f = i.START_ARRAY;
                break;
            case 2:
                this.g = "]";
                this.f2734f = i.END_ARRAY;
                List<String> list = this.f2733e;
                list.remove(list.size() - 1);
                this.f2731c.h();
                break;
            case 3:
                this.g = "{";
                this.f2734f = i.START_OBJECT;
                break;
            case 4:
                this.g = "}";
                this.f2734f = i.END_OBJECT;
                List<String> list2 = this.f2733e;
                list2.remove(list2.size() - 1);
                this.f2731c.i();
                break;
            case 5:
                if (!this.f2731c.s()) {
                    this.g = "false";
                    this.f2734f = i.VALUE_FALSE;
                } else {
                    this.g = "true";
                    this.f2734f = i.VALUE_TRUE;
                }
                break;
            case 6:
                this.g = "null";
                this.f2734f = i.VALUE_NULL;
                this.f2731c.E();
                break;
            case 7:
                this.g = this.f2731c.I();
                this.f2734f = i.VALUE_STRING;
                break;
            case 8:
                String strI = this.f2731c.I();
                this.g = strI;
                this.f2734f = strI.indexOf(46) == -1 ? i.VALUE_NUMBER_INT : i.VALUE_NUMBER_FLOAT;
                break;
            case 9:
                this.g = this.f2731c.y();
                this.f2734f = i.FIELD_NAME;
                List<String> list3 = this.f2733e;
                list3.set(list3.size() - 1, this.g);
                break;
            default:
                this.g = null;
                this.f2734f = null;
                break;
        }
        return this.f2734f;
    }

    @Override // b.d.b.a.c.f
    public f y() throws IOException {
        i iVar = this.f2734f;
        if (iVar != null) {
            int i = a.f2735a[iVar.ordinal()];
            if (i == 1) {
                this.f2731c.b0();
                this.g = "]";
                this.f2734f = i.END_ARRAY;
            } else if (i == 2) {
                this.f2731c.b0();
                this.g = "}";
                this.f2734f = i.END_OBJECT;
            }
        }
        return this;
    }
}
