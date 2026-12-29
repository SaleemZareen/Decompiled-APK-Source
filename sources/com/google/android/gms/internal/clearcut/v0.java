package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.y0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class v0<FieldDescriptorType extends y0<FieldDescriptorType>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v0 f5508d = new v0(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5511c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d3<FieldDescriptorType, Object> f5509a = d3.f(16);

    private v0() {
    }

    private v0(boolean z) {
        u();
    }

    static int f(g4 g4Var, int i, Object obj) {
        int iC0 = zzbn.C0(i);
        if (g4Var == g4.q) {
            g1.i((i2) obj);
            iC0 <<= 1;
        }
        return iC0 + p(g4Var, obj);
    }

    private final Object g(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f5509a.get(fielddescriptortype);
        if (!(obj instanceof l1)) {
            return obj;
        }
        l1.e();
        throw null;
    }

    static void h(zzbn zzbnVar, g4 g4Var, int i, Object obj) throws IOException {
        if (g4Var == g4.q) {
            i2 i2Var = (i2) obj;
            g1.i(i2Var);
            zzbnVar.G(i, 3);
            i2Var.g(zzbnVar);
            zzbnVar.G(i, 4);
        }
        zzbnVar.G(i, g4Var.g());
        switch (w0.f5520b[g4Var.ordinal()]) {
            case 1:
                zzbnVar.h(((Double) obj).doubleValue());
                break;
            case 2:
                zzbnVar.i(((Float) obj).floatValue());
                break;
            case 3:
                zzbnVar.L(((Long) obj).longValue());
                break;
            case 4:
                zzbnVar.L(((Long) obj).longValue());
                break;
            case 5:
                zzbnVar.y0(((Integer) obj).intValue());
                break;
            case 6:
                zzbnVar.c0(((Long) obj).longValue());
                break;
            case 7:
                zzbnVar.B0(((Integer) obj).intValue());
                break;
            case 8:
                zzbnVar.t(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((i2) obj).g(zzbnVar);
                break;
            case 10:
                zzbnVar.M((i2) obj);
                break;
            case 11:
                if (!(obj instanceof a0)) {
                    zzbnVar.n0((String) obj);
                } else {
                    zzbnVar.q((a0) obj);
                }
                break;
            case 12:
                if (!(obj instanceof a0)) {
                    byte[] bArr = (byte[]) obj;
                    zzbnVar.d0(bArr, 0, bArr.length);
                } else {
                    zzbnVar.q((a0) obj);
                }
                break;
            case 13:
                zzbnVar.z0(((Integer) obj).intValue());
                break;
            case 14:
                zzbnVar.B0(((Integer) obj).intValue());
                break;
            case 15:
                zzbnVar.c0(((Long) obj).longValue());
                break;
            case 16:
                zzbnVar.A0(((Integer) obj).intValue());
                break;
            case 17:
                zzbnVar.V(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof h1)) {
                    zzbnVar.y0(((Integer) obj).intValue());
                } else {
                    zzbnVar.y0(((h1) obj).zzc());
                }
                break;
        }
    }

    private final void j(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.f()) {
            k(fielddescriptortype.d(), obj);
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
                k(fielddescriptortype.d(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof l1) {
            this.f5511c = true;
        }
        this.f5509a.put(fielddescriptortype, obj);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0011. Please report as an issue. */
    private static void k(g4 g4Var, Object obj) {
        g1.a(obj);
        boolean z = true;
        boolean z2 = false;
        switch (w0.f5519a[g4Var.a().ordinal()]) {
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
                if (!(obj instanceof a0) && !(obj instanceof byte[])) {
                    z = false;
                }
                z2 = z;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof h1)) {
                    z = false;
                }
                z2 = z;
                break;
            case 9:
                if (!(obj instanceof i2) && !(obj instanceof l1)) {
                    z = false;
                }
                z2 = z;
                break;
        }
        if (!z2) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static <T extends y0<T>> v0<T> l() {
        return f5508d;
    }

    private static int o(y0<?> y0Var, Object obj) {
        g4 g4VarD = y0Var.d();
        int iZzc = y0Var.zzc();
        if (!y0Var.f()) {
            return f(g4VarD, iZzc, obj);
        }
        int iF = 0;
        List list = (List) obj;
        if (y0Var.b()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iF += p(g4VarD, it.next());
            }
            return zzbn.C0(iZzc) + iF + zzbn.K0(iF);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            iF += f(g4VarD, iZzc, it2.next());
        }
        return iF;
    }

    private static int p(g4 g4Var, Object obj) {
        switch (w0.f5520b[g4Var.ordinal()]) {
            case 1:
                return zzbn.w(((Double) obj).doubleValue());
            case 2:
                return zzbn.x(((Float) obj).floatValue());
            case 3:
                return zzbn.f0(((Long) obj).longValue());
            case 4:
                return zzbn.i0(((Long) obj).longValue());
            case 5:
                return zzbn.D0(((Integer) obj).intValue());
            case 6:
                return zzbn.q0(((Long) obj).longValue());
            case 7:
                return zzbn.G0(((Integer) obj).intValue());
            case 8:
                return zzbn.F(((Boolean) obj).booleanValue());
            case 9:
                return zzbn.Z((i2) obj);
            case 10:
                return obj instanceof l1 ? zzbn.e((l1) obj) : zzbn.R((i2) obj);
            case 11:
                return obj instanceof a0 ? zzbn.D((a0) obj) : zzbn.r0((String) obj);
            case 12:
                return obj instanceof a0 ? zzbn.D((a0) obj) : zzbn.a0((byte[]) obj);
            case 13:
                return zzbn.E0(((Integer) obj).intValue());
            case 14:
                return zzbn.H0(((Integer) obj).intValue());
            case 15:
                return zzbn.t0(((Long) obj).longValue());
            case 16:
                return zzbn.F0(((Integer) obj).intValue());
            case 17:
                return zzbn.m0(((Long) obj).longValue());
            case 18:
                return obj instanceof h1 ? zzbn.I0(((h1) obj).zzc()) : zzbn.I0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static boolean q(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.B() == l4.MESSAGE) {
            boolean zF = key.f();
            Object value = entry.getValue();
            if (zF) {
                Iterator it = ((List) value).iterator();
                while (it.hasNext()) {
                    if (!((i2) it.next()).a()) {
                        return false;
                    }
                }
            } else {
                if (!(value instanceof i2)) {
                    if (value instanceof l1) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((i2) value).a()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void r(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof l1) {
            l1.e();
            throw null;
        }
        if (key.f()) {
            Object objG = g(key);
            if (objG == null) {
                objG = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objG).add(t(it.next()));
            }
            this.f5509a.put(key, objG);
            return;
        }
        if (key.B() != l4.MESSAGE) {
            this.f5509a.put(key, t(value));
            return;
        }
        Object objG2 = g(key);
        if (objG2 == null) {
            this.f5509a.put(key, t(value));
        } else {
            this.f5509a.put(key, objG2 instanceof p2 ? key.x((p2) objG2, (p2) value) : key.q(((i2) objG2).h(), (i2) value).o());
        }
    }

    private static int s(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (key.B() != l4.MESSAGE || key.f() || key.b()) {
            return o(key, value);
        }
        boolean z = value instanceof l1;
        int iZzc = entry.getKey().zzc();
        return z ? zzbn.A(iZzc, (l1) value) : zzbn.Y(iZzc, (i2) value);
    }

    private static Object t(Object obj) {
        if (obj instanceof p2) {
            return ((p2) obj).W();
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
        return this.f5511c ? new o1(this.f5509a.n().iterator()) : this.f5509a.n().iterator();
    }

    final boolean b() {
        return this.f5509a.isEmpty();
    }

    public final boolean c() {
        return this.f5510b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        v0 v0Var = new v0();
        for (int i = 0; i < this.f5509a.l(); i++) {
            Map.Entry<K, Object> entryG = this.f5509a.g(i);
            v0Var.j((y0) entryG.getKey(), entryG.getValue());
        }
        Iterator it = this.f5509a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            v0Var.j((y0) entry.getKey(), entry.getValue());
        }
        v0Var.f5511c = this.f5511c;
        return v0Var;
    }

    public final boolean d() {
        for (int i = 0; i < this.f5509a.l(); i++) {
            if (!q(this.f5509a.g(i))) {
                return false;
            }
        }
        Iterator it = this.f5509a.m().iterator();
        while (it.hasNext()) {
            if (!q((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> e() {
        return this.f5511c ? new o1(this.f5509a.entrySet().iterator()) : this.f5509a.entrySet().iterator();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            return this.f5509a.equals(((v0) obj).f5509a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5509a.hashCode();
    }

    public final void i(v0<FieldDescriptorType> v0Var) {
        for (int i = 0; i < v0Var.f5509a.l(); i++) {
            r(v0Var.f5509a.g(i));
        }
        Iterator it = v0Var.f5509a.m().iterator();
        while (it.hasNext()) {
            r((Map.Entry) it.next());
        }
    }

    public final int m() {
        int iO = 0;
        for (int i = 0; i < this.f5509a.l(); i++) {
            Map.Entry<K, Object> entryG = this.f5509a.g(i);
            iO += o((y0) entryG.getKey(), entryG.getValue());
        }
        Iterator it = this.f5509a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iO += o((y0) entry.getKey(), entry.getValue());
        }
        return iO;
    }

    public final int n() {
        int iS = 0;
        for (int i = 0; i < this.f5509a.l(); i++) {
            iS += s(this.f5509a.g(i));
        }
        Iterator it = this.f5509a.m().iterator();
        while (it.hasNext()) {
            iS += s((Map.Entry) it.next());
        }
        return iS;
    }

    public final void u() {
        if (this.f5510b) {
            return;
        }
        this.f5509a.q();
        this.f5510b = true;
    }
}
