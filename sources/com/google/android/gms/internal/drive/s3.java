package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.u3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class s3<FieldDescriptorType extends u3<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s3 f5658d = new s3(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5661c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final u5<FieldDescriptorType, Object> f5659a = u5.f(16);

    private s3() {
    }

    static int e(w6 w6Var, int i, Object obj) {
        int iQ = zzjr.q(i);
        if (w6Var == w6.q) {
            b4.i((d5) obj);
            iQ <<= 1;
        }
        return iQ + l(w6Var, obj);
    }

    private final Object f(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f5659a.get(fielddescriptortype);
        if (!(obj instanceof f4)) {
            return obj;
        }
        f4.e();
        throw null;
    }

    static void g(zzjr zzjrVar, w6 w6Var, int i, Object obj) throws IOException {
        if (w6Var == w6.q) {
            d5 d5Var = (d5) obj;
            b4.i(d5Var);
            zzjrVar.J(i, 3);
            d5Var.e(zzjrVar);
            zzjrVar.J(i, 4);
        }
        zzjrVar.J(i, w6Var.g());
        switch (t3.f5665b[w6Var.ordinal()]) {
            case 1:
                zzjrVar.e(((Double) obj).doubleValue());
                break;
            case 2:
                zzjrVar.f(((Float) obj).floatValue());
                break;
            case 3:
                zzjrVar.s0(((Long) obj).longValue());
                break;
            case 4:
                zzjrVar.s0(((Long) obj).longValue());
                break;
            case 5:
                zzjrVar.D0(((Integer) obj).intValue());
                break;
            case 6:
                zzjrVar.w0(((Long) obj).longValue());
                break;
            case 7:
                zzjrVar.p(((Integer) obj).intValue());
                break;
            case 8:
                zzjrVar.W(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((d5) obj).e(zzjrVar);
                break;
            case 10:
                zzjrVar.N((d5) obj);
                break;
            case 11:
                if (!(obj instanceof a3)) {
                    zzjrVar.t0((String) obj);
                } else {
                    zzjrVar.n((a3) obj);
                }
                break;
            case 12:
                if (!(obj instanceof a3)) {
                    byte[] bArr = (byte[]) obj;
                    zzjrVar.f0(bArr, 0, bArr.length);
                } else {
                    zzjrVar.n((a3) obj);
                }
                break;
            case 13:
                zzjrVar.E0(((Integer) obj).intValue());
                break;
            case 14:
                zzjrVar.p(((Integer) obj).intValue());
                break;
            case 15:
                zzjrVar.w0(((Long) obj).longValue());
                break;
            case 16:
                zzjrVar.F0(((Integer) obj).intValue());
                break;
            case 17:
                zzjrVar.v0(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof c4)) {
                    zzjrVar.D0(((Integer) obj).intValue());
                } else {
                    zzjrVar.D0(((c4) obj).e());
                }
                break;
        }
    }

    private final void i(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.w()) {
            j(fielddescriptortype.G(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                j(fielddescriptortype.G(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof f4) {
            this.f5661c = true;
        }
        this.f5659a.put(fielddescriptortype, obj);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0011. Please report as an issue. */
    private static void j(w6 w6Var, Object obj) {
        b4.a(obj);
        boolean z = true;
        boolean z2 = false;
        switch (t3.f5664a[w6Var.a().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                z2 = z;
                break;
            case 2:
                z = obj instanceof Long;
                z2 = z;
                break;
            case 3:
                z = obj instanceof Float;
                z2 = z;
                break;
            case 4:
                z = obj instanceof Double;
                z2 = z;
                break;
            case 5:
                z = obj instanceof Boolean;
                z2 = z;
                break;
            case 6:
                z = obj instanceof String;
                z2 = z;
                break;
            case 7:
                if (!(obj instanceof a3) && !(obj instanceof byte[])) {
                    z = false;
                }
                z2 = z;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof c4)) {
                    z = false;
                }
                z2 = z;
                break;
            case 9:
                if (!(obj instanceof d5) && !(obj instanceof f4)) {
                    z = false;
                }
                z2 = z;
                break;
        }
        if (!z2) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static int k(u3<?> u3Var, Object obj) {
        w6 w6VarG = u3Var.G();
        int iE = u3Var.e();
        if (!u3Var.w()) {
            return e(w6VarG, iE, obj);
        }
        int iE2 = 0;
        if (u3Var.A()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iE2 += l(w6VarG, it.next());
            }
            return zzjr.q(iE) + iE2 + zzjr.y(iE2);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iE2 += e(w6VarG, iE, it2.next());
        }
        return iE2;
    }

    private static int l(w6 w6Var, Object obj) {
        switch (t3.f5665b[w6Var.ordinal()]) {
            case 1:
                return zzjr.z(((Double) obj).doubleValue());
            case 2:
                return zzjr.A(((Float) obj).floatValue());
            case 3:
                return zzjr.x0(((Long) obj).longValue());
            case 4:
                return zzjr.y0(((Long) obj).longValue());
            case 5:
                return zzjr.r(((Integer) obj).intValue());
            case 6:
                return zzjr.A0(((Long) obj).longValue());
            case 7:
                return zzjr.u(((Integer) obj).intValue());
            case 8:
                return zzjr.d0(((Boolean) obj).booleanValue());
            case 9:
                return zzjr.c0((d5) obj);
            case 10:
                return obj instanceof f4 ? zzjr.c((f4) obj) : zzjr.R((d5) obj);
            case 11:
                return obj instanceof a3 ? zzjr.H((a3) obj) : zzjr.u0((String) obj);
            case 12:
                return obj instanceof a3 ? zzjr.H((a3) obj) : zzjr.S((byte[]) obj);
            case 13:
                return zzjr.s(((Integer) obj).intValue());
            case 14:
                return zzjr.v(((Integer) obj).intValue());
            case 15:
                return zzjr.B0(((Long) obj).longValue());
            case 16:
                return zzjr.t(((Integer) obj).intValue());
            case 17:
                return zzjr.z0(((Long) obj).longValue());
            case 18:
                return obj instanceof c4 ? zzjr.w(((c4) obj).e()) : zzjr.w(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean m(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.n() == b7.MESSAGE) {
            if (key.w()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((d5) it.next()).a()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof d5)) {
                    if (value instanceof f4) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((d5) value).a()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void o(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof f4) {
            f4.e();
            throw null;
        }
        if (key.w()) {
            Object objF = f(key);
            if (objF == null) {
                objF = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objF).add(s(it.next()));
            }
            this.f5659a.put(key, objF);
            return;
        }
        if (key.n() != b7.MESSAGE) {
            this.f5659a.put(key, s(value));
            return;
        }
        Object objF2 = f(key);
        if (objF2 == null) {
            this.f5659a.put(key, s(value));
        } else {
            this.f5659a.put(key, objF2 instanceof j5 ? key.j((j5) objF2, (j5) value) : key.t(((d5) objF2).h(), (d5) value).c1());
        }
    }

    public static <T extends u3<T>> s3<T> p() {
        return f5658d;
    }

    private static int r(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (key.n() != b7.MESSAGE || key.w() || key.A()) {
            return k(key, value);
        }
        return value instanceof f4 ? zzjr.D(entry.getKey().e(), (f4) value) : zzjr.E(entry.getKey().e(), (d5) value);
    }

    private static Object s(Object obj) {
        if (obj instanceof j5) {
            return ((j5) obj).y1();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    final Iterator<Map.Entry<FieldDescriptorType, Object>> a() {
        return this.f5661c ? new i4(this.f5659a.o().iterator()) : this.f5659a.o().iterator();
    }

    public final boolean b() {
        return this.f5660b;
    }

    public final boolean c() {
        for (int i = 0; i < this.f5659a.m(); i++) {
            if (!m(this.f5659a.g(i))) {
                return false;
            }
        }
        Iterator it = this.f5659a.n().iterator();
        while (it.hasNext()) {
            if (!m((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        s3 s3Var = new s3();
        for (int i = 0; i < this.f5659a.m(); i++) {
            Map.Entry<K, Object> entryG = this.f5659a.g(i);
            s3Var.i((u3) entryG.getKey(), entryG.getValue());
        }
        Iterator it = this.f5659a.n().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s3Var.i((u3) entry.getKey(), entry.getValue());
        }
        s3Var.f5661c = this.f5661c;
        return s3Var;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> d() {
        return this.f5661c ? new i4(this.f5659a.entrySet().iterator()) : this.f5659a.entrySet().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s3) {
            return this.f5659a.equals(((s3) obj).f5659a);
        }
        return false;
    }

    public final void h(s3<FieldDescriptorType> s3Var) {
        for (int i = 0; i < s3Var.f5659a.m(); i++) {
            o(s3Var.f5659a.g(i));
        }
        Iterator it = s3Var.f5659a.n().iterator();
        while (it.hasNext()) {
            o((Map.Entry) it.next());
        }
    }

    public final int hashCode() {
        return this.f5659a.hashCode();
    }

    public final void n() {
        if (this.f5660b) {
            return;
        }
        this.f5659a.j();
        this.f5660b = true;
    }

    public final int q() {
        int iR = 0;
        for (int i = 0; i < this.f5659a.m(); i++) {
            iR += r(this.f5659a.g(i));
        }
        Iterator it = this.f5659a.n().iterator();
        while (it.hasNext()) {
            iR += r((Map.Entry) it.next());
        }
        return iR;
    }

    private s3(boolean z) {
        n();
    }
}
