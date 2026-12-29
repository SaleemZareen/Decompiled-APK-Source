package com.google.protobuf;

import com.google.protobuf.t.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: FieldSet.java */
/* JADX INFO: loaded from: classes.dex */
final class t<T extends b<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t f9849d = new t(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1<T, Object> f9850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9852c;

    /* JADX INFO: compiled from: FieldSet.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9854b;

        static {
            int[] iArr = new int[r1.b.values().length];
            f9854b = iArr;
            try {
                iArr[r1.b.h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9854b[r1.b.i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9854b[r1.b.j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9854b[r1.b.k.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9854b[r1.b.l.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9854b[r1.b.m.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9854b[r1.b.n.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9854b[r1.b.o.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f9854b[r1.b.q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f9854b[r1.b.r.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f9854b[r1.b.p.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f9854b[r1.b.s.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f9854b[r1.b.t.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f9854b[r1.b.v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f9854b[r1.b.w.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f9854b[r1.b.x.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f9854b[r1.b.y.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f9854b[r1.b.u.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[r1.c.values().length];
            f9853a = iArr2;
            try {
                iArr2[r1.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f9853a[r1.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f9853a[r1.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f9853a[r1.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f9853a[r1.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f9853a[r1.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f9853a[r1.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f9853a[r1.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f9853a[r1.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldSet.java */
    public interface b<T extends b<T>> extends Comparable<T> {
        r1.c D();

        boolean E();

        int c();

        boolean o();

        r1.b r();

        q0.a z(q0.a aVar, q0 q0Var);
    }

    private t() {
        this.f9850a = i1.q(16);
    }

    static void A(CodedOutputStream codedOutputStream, r1.b bVar, Object obj) throws IOException {
        switch (a.f9854b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.o0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.w0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.E0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.X0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.C0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.u0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.s0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.i0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.z0((q0) obj);
                break;
            case 10:
                codedOutputStream.G0((q0) obj);
                break;
            case 11:
                if (!(obj instanceof h)) {
                    codedOutputStream.S0((String) obj);
                } else {
                    codedOutputStream.m0((h) obj);
                }
                break;
            case 12:
                if (!(obj instanceof h)) {
                    codedOutputStream.j0((byte[]) obj);
                } else {
                    codedOutputStream.m0((h) obj);
                }
                break;
            case 13:
                codedOutputStream.V0(((Integer) obj).intValue());
                break;
            case 14:
                codedOutputStream.K0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.M0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.O0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.Q0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof z.c)) {
                    codedOutputStream.q0(((Integer) obj).intValue());
                } else {
                    codedOutputStream.q0(((z.c) obj).c());
                }
                break;
        }
    }

    private static Object c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static int d(r1.b bVar, int i, Object obj) {
        int iU = CodedOutputStream.U(i);
        if (bVar == r1.b.q) {
            iU *= 2;
        }
        return iU + e(bVar, obj);
    }

    static int e(r1.b bVar, Object obj) {
        switch (a.f9854b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.j(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.r(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.y(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.Y(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.w(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.p(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.n(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.e(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.t((q0) obj);
            case 10:
                return obj instanceof c0 ? CodedOutputStream.B((c0) obj) : CodedOutputStream.G((q0) obj);
            case 11:
                return obj instanceof h ? CodedOutputStream.h((h) obj) : CodedOutputStream.T((String) obj);
            case 12:
                return obj instanceof h ? CodedOutputStream.h((h) obj) : CodedOutputStream.f((byte[]) obj);
            case 13:
                return CodedOutputStream.W(((Integer) obj).intValue());
            case 14:
                return CodedOutputStream.L(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.N(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.P(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.R(((Long) obj).longValue());
            case 18:
                return obj instanceof z.c ? CodedOutputStream.l(((z.c) obj).c()) : CodedOutputStream.l(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int f(b<?> bVar, Object obj) {
        r1.b bVarR = bVar.r();
        int iC = bVar.c();
        if (!bVar.o()) {
            return d(bVarR, iC, obj);
        }
        int iD = 0;
        if (bVar.E()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iD += e(bVarR, it.next());
            }
            return CodedOutputStream.U(iC) + iD + CodedOutputStream.J(iD);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iD += d(bVarR, iC, it2.next());
        }
        return iD;
    }

    public static <T extends b<T>> t<T> h() {
        return f9849d;
    }

    private int k(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.D() != r1.c.MESSAGE || key.o() || key.E()) {
            return f(key, value);
        }
        return value instanceof c0 ? CodedOutputStream.z(entry.getKey().c(), (c0) value) : CodedOutputStream.D(entry.getKey().c(), (q0) value);
    }

    static int m(r1.b bVar, boolean z) {
        if (z) {
            return 2;
        }
        return bVar.g();
    }

    private static <T extends b<T>> boolean q(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.D() == r1.c.MESSAGE) {
            if (key.o()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((q0) it.next()).a()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof q0)) {
                    if (value instanceof c0) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((q0) value).a()) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean r(r1.b bVar, Object obj) {
        z.a(obj);
        switch (a.f9853a[bVar.a().ordinal()]) {
            case 1:
                return obj instanceof Integer;
            case 2:
                return obj instanceof Long;
            case 3:
                return obj instanceof Float;
            case 4:
                return obj instanceof Double;
            case 5:
                return obj instanceof Boolean;
            case 6:
                return obj instanceof String;
            case 7:
                return (obj instanceof h) || (obj instanceof byte[]);
            case 8:
                return (obj instanceof Integer) || (obj instanceof z.c);
            case 9:
                return (obj instanceof q0) || (obj instanceof c0);
            default:
                return false;
        }
    }

    private void v(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof c0) {
            value = ((c0) value).f();
        }
        if (key.o()) {
            Object objI = i(key);
            if (objI == null) {
                objI = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objI).add(c(it.next()));
            }
            this.f9850a.put(key, objI);
            return;
        }
        if (key.D() != r1.c.MESSAGE) {
            this.f9850a.put(key, c(value));
            return;
        }
        Object objI2 = i(key);
        if (objI2 == null) {
            this.f9850a.put(key, c(value));
        } else {
            this.f9850a.put(key, key.z(((q0) objI2).g(), (q0) value).b());
        }
    }

    public static <T extends b<T>> t<T> w() {
        return new t<>();
    }

    private void y(r1.b bVar, Object obj) {
        if (!r(bVar, obj)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    static void z(CodedOutputStream codedOutputStream, r1.b bVar, int i, Object obj) throws IOException {
        if (bVar == r1.b.q) {
            codedOutputStream.x0(i, (q0) obj);
        } else {
            codedOutputStream.T0(i, m(bVar, false));
            A(codedOutputStream, bVar, obj);
        }
    }

    public void a(T t, Object obj) {
        List arrayList;
        if (!t.o()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        y(t.r(), obj);
        Object objI = i(t);
        if (objI == null) {
            arrayList = new ArrayList();
            this.f9850a.put(t, arrayList);
        } else {
            arrayList = (List) objI;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t<T> clone() {
        t<T> tVarW = w();
        for (int i = 0; i < this.f9850a.k(); i++) {
            Map.Entry<K, Object> entryJ = this.f9850a.j(i);
            tVarW.x((b) entryJ.getKey(), entryJ.getValue());
        }
        Iterator it = this.f9850a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            tVarW.x((b) entry.getKey(), entry.getValue());
        }
        tVarW.f9852c = this.f9852c;
        return tVarW;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f9850a.equals(((t) obj).f9850a);
        }
        return false;
    }

    Iterator<Map.Entry<T, Object>> g() {
        return this.f9852c ? new c0.c(this.f9850a.h().iterator()) : this.f9850a.h().iterator();
    }

    public int hashCode() {
        return this.f9850a.hashCode();
    }

    public Object i(T t) {
        Object obj = this.f9850a.get(t);
        return obj instanceof c0 ? ((c0) obj).f() : obj;
    }

    public int j() {
        int iK = 0;
        for (int i = 0; i < this.f9850a.k(); i++) {
            iK += k(this.f9850a.j(i));
        }
        Iterator it = this.f9850a.m().iterator();
        while (it.hasNext()) {
            iK += k((Map.Entry) it.next());
        }
        return iK;
    }

    public int l() {
        int iF = 0;
        for (int i = 0; i < this.f9850a.k(); i++) {
            Map.Entry<K, Object> entryJ = this.f9850a.j(i);
            iF += f((b) entryJ.getKey(), entryJ.getValue());
        }
        Iterator it = this.f9850a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iF += f((b) entry.getKey(), entry.getValue());
        }
        return iF;
    }

    boolean n() {
        return this.f9850a.isEmpty();
    }

    public boolean o() {
        return this.f9851b;
    }

    public boolean p() {
        for (int i = 0; i < this.f9850a.k(); i++) {
            if (!q(this.f9850a.j(i))) {
                return false;
            }
        }
        Iterator it = this.f9850a.m().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator<Map.Entry<T, Object>> s() {
        return this.f9852c ? new c0.c(this.f9850a.entrySet().iterator()) : this.f9850a.entrySet().iterator();
    }

    public void t() {
        if (this.f9851b) {
            return;
        }
        this.f9850a.p();
        this.f9851b = true;
    }

    public void u(t<T> tVar) {
        for (int i = 0; i < tVar.f9850a.k(); i++) {
            v(tVar.f9850a.j(i));
        }
        Iterator it = tVar.f9850a.m().iterator();
        while (it.hasNext()) {
            v((Map.Entry) it.next());
        }
    }

    public void x(T t, Object obj) {
        if (!t.o()) {
            y(t.r(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                y(t.r(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof c0) {
            this.f9852c = true;
        }
        this.f9850a.put(t, obj);
    }

    private t(boolean z) {
        this(i1.q(0));
        t();
    }

    private t(i1<T, Object> i1Var) {
        this.f9850a = i1Var;
        t();
    }
}
