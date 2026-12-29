package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.x1;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
final class v1<T extends x1<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final v1 f6646d = new v1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final f4<T, Object> f6647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6649c;

    private v1() {
        this.f6647a = f4.b(16);
    }

    static int a(i5 i5Var, int i, Object obj) {
        int iH0 = zzii.h0(i);
        if (i5Var == i5.q) {
            g2.g((j3) obj);
            iH0 <<= 1;
        }
        return iH0 + b(i5Var, obj);
    }

    private static int b(i5 i5Var, Object obj) {
        switch (u1.f6639b[i5Var.ordinal()]) {
            case 1:
                return zzii.z(((Double) obj).doubleValue());
            case 2:
                return zzii.A(((Float) obj).floatValue());
            case 3:
                return zzii.e0(((Long) obj).longValue());
            case 4:
                return zzii.j0(((Long) obj).longValue());
            case 5:
                return zzii.l0(((Integer) obj).intValue());
            case 6:
                return zzii.s0(((Long) obj).longValue());
            case 7:
                return zzii.x0(((Integer) obj).intValue());
            case 8:
                return zzii.L(((Boolean) obj).booleanValue());
            case 9:
                return zzii.W((j3) obj);
            case 10:
                return obj instanceof o2 ? zzii.d((o2) obj) : zzii.J((j3) obj);
            case 11:
                return obj instanceof x0 ? zzii.I((x0) obj) : zzii.K((String) obj);
            case 12:
                return obj instanceof x0 ? zzii.I((x0) obj) : zzii.M((byte[]) obj);
            case 13:
                return zzii.p0(((Integer) obj).intValue());
            case 14:
                return zzii.A0(((Integer) obj).intValue());
            case 15:
                return zzii.w0(((Long) obj).longValue());
            case 16:
                return zzii.t0(((Integer) obj).intValue());
            case 17:
                return zzii.o0(((Long) obj).longValue());
            case 18:
                return obj instanceof f2 ? zzii.C0(((f2) obj).zza()) : zzii.C0(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static <T extends x1<T>> v1<T> c() {
        return f6646d;
    }

    private static Object e(Object obj) {
        if (obj instanceof s3) {
            return ((s3) obj).zza();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    static void f(zzii zziiVar, i5 i5Var, int i, Object obj) throws IOException {
        if (i5Var == i5.q) {
            j3 j3Var = (j3) obj;
            g2.g(j3Var);
            zziiVar.m(i, 3);
            j3Var.a(zziiVar);
            zziiVar.m(i, 4);
        }
        zziiVar.m(i, i5Var.g());
        switch (u1.f6639b[i5Var.ordinal()]) {
            case 1:
                zziiVar.h(((Double) obj).doubleValue());
                break;
            case 2:
                zziiVar.i(((Float) obj).floatValue());
                break;
            case 3:
                zziiVar.t(((Long) obj).longValue());
                break;
            case 4:
                zziiVar.t(((Long) obj).longValue());
                break;
            case 5:
                zziiVar.j(((Integer) obj).intValue());
                break;
            case 6:
                zziiVar.a0(((Long) obj).longValue());
                break;
            case 7:
                zziiVar.f0(((Integer) obj).intValue());
                break;
            case 8:
                zziiVar.y(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((j3) obj).a(zziiVar);
                break;
            case 10:
                zziiVar.v((j3) obj);
                break;
            case 11:
                if (!(obj instanceof x0)) {
                    zziiVar.w((String) obj);
                } else {
                    zziiVar.u((x0) obj);
                }
                break;
            case 12:
                if (!(obj instanceof x0)) {
                    byte[] bArr = (byte[]) obj;
                    zziiVar.T(bArr, 0, bArr.length);
                } else {
                    zziiVar.u((x0) obj);
                }
                break;
            case 13:
                zziiVar.O(((Integer) obj).intValue());
                break;
            case 14:
                zziiVar.f0(((Integer) obj).intValue());
                break;
            case 15:
                zziiVar.a0(((Long) obj).longValue());
                break;
            case 16:
                zziiVar.X(((Integer) obj).intValue());
                break;
            case 17:
                zziiVar.S(((Long) obj).longValue());
                break;
            case 18:
                if (!(obj instanceof f2)) {
                    zziiVar.j(((Integer) obj).intValue());
                } else {
                    zziiVar.j(((f2) obj).zza());
                }
                break;
        }
    }

    private static <T extends x1<T>> boolean i(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == l5.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((j3) it.next()).c()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof j3)) {
                    if (value instanceof o2) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((j3) value).c()) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void l(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof o2) {
            o2.e();
            throw null;
        }
        if (key.zzd()) {
            Object objD = d(key);
            if (objD == null) {
                objD = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objD).add(e(it.next()));
            }
            this.f6647a.put(key, objD);
            return;
        }
        if (key.zzc() != l5.MESSAGE) {
            this.f6647a.put(key, e(value));
            return;
        }
        Object objD2 = d(key);
        if (objD2 == null) {
            this.f6647a.put(key, e(value));
        } else {
            this.f6647a.put(key, objD2 instanceof s3 ? key.l((s3) objD2, (s3) value) : key.C(((j3) objD2).e(), (j3) value).zzf());
        }
    }

    public static int m(x1<?> x1Var, Object obj) {
        i5 i5VarZzb = x1Var.zzb();
        int iZza = x1Var.zza();
        if (!x1Var.zzd()) {
            return a(i5VarZzb, iZza, obj);
        }
        int iA = 0;
        if (x1Var.zze()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iA += b(i5VarZzb, it.next());
            }
            return zzii.h0(iZza) + iA + zzii.E0(iA);
        }
        Iterator it2 = ((List) obj).iterator();
        while (it2.hasNext()) {
            iA += a(i5VarZzb, iZza, it2.next());
        }
        return iA;
    }

    private static int n(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() != l5.MESSAGE || key.zzd() || key.zze()) {
            return m(key, value);
        }
        return value instanceof o2 ? zzii.D(entry.getKey().zza(), (o2) value) : zzii.E(entry.getKey().zza(), (j3) value);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    /* JADX WARN: Code duplicated, block: B:4:0x0018  */
    private static void q(T t, Object obj) {
        boolean z;
        i5 i5VarZzb = t.zzb();
        g2.d(obj);
        switch (u1.f6638a[i5VarZzb.a().ordinal()]) {
            case 1:
                z = obj instanceof Integer;
                break;
            case 2:
                z = obj instanceof Long;
                break;
            case 3:
                z = obj instanceof Float;
                break;
            case 4:
                z = obj instanceof Double;
                break;
            case 5:
                z = obj instanceof Boolean;
                break;
            case 6:
                z = obj instanceof String;
                break;
            case 7:
                if ((obj instanceof x0) || (obj instanceof byte[])) {
                    z = true;
                } else {
                    z = false;
                }
                break;
            case 8:
                if ((obj instanceof Integer) || (obj instanceof f2)) {
                    z = true;
                } else {
                    z = false;
                }
                break;
            case 9:
                if ((obj instanceof j3) || (obj instanceof o2)) {
                    z = true;
                } else {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        v1 v1Var = new v1();
        for (int i = 0; i < this.f6647a.j(); i++) {
            Map.Entry<K, Object> entryH = this.f6647a.h(i);
            v1Var.h((x1) entryH.getKey(), entryH.getValue());
        }
        Iterator it = this.f6647a.m().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            v1Var.h((x1) entry.getKey(), entry.getValue());
        }
        v1Var.f6649c = this.f6649c;
        return v1Var;
    }

    public final Object d(T t) {
        Object obj = this.f6647a.get(t);
        if (!(obj instanceof o2)) {
            return obj;
        }
        o2.e();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v1) {
            return this.f6647a.equals(((v1) obj).f6647a);
        }
        return false;
    }

    public final void g(v1<T> v1Var) {
        for (int i = 0; i < v1Var.f6647a.j(); i++) {
            l(v1Var.f6647a.h(i));
        }
        Iterator it = v1Var.f6647a.m().iterator();
        while (it.hasNext()) {
            l((Map.Entry) it.next());
        }
    }

    public final void h(T t, Object obj) {
        if (!t.zzd()) {
            q(t, obj);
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
                q(t, obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof o2) {
            this.f6649c = true;
        }
        this.f6647a.put(t, obj);
    }

    public final int hashCode() {
        return this.f6647a.hashCode();
    }

    public final void j() {
        if (this.f6648b) {
            return;
        }
        this.f6647a.e();
        this.f6648b = true;
    }

    public final void k(T t, Object obj) {
        List arrayList;
        if (!t.zzd()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        q(t, obj);
        Object objD = d(t);
        if (objD == null) {
            arrayList = new ArrayList();
            this.f6647a.put(t, arrayList);
        } else {
            arrayList = (List) objD;
        }
        arrayList.add(obj);
    }

    public final boolean o() {
        return this.f6648b;
    }

    public final Iterator<Map.Entry<T, Object>> p() {
        return this.f6649c ? new p2(this.f6647a.entrySet().iterator()) : this.f6647a.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> r() {
        return this.f6649c ? new p2(this.f6647a.o().iterator()) : this.f6647a.o().iterator();
    }

    public final boolean s() {
        for (int i = 0; i < this.f6647a.j(); i++) {
            if (!i(this.f6647a.h(i))) {
                return false;
            }
        }
        Iterator it = this.f6647a.m().iterator();
        while (it.hasNext()) {
            if (!i((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int t() {
        int iN = 0;
        for (int i = 0; i < this.f6647a.j(); i++) {
            iN += n(this.f6647a.h(i));
        }
        Iterator it = this.f6647a.m().iterator();
        while (it.hasNext()) {
            iN += n((Map.Entry) it.next());
        }
        return iN;
    }

    private v1(boolean z) {
        this(f4.b(0));
        j();
    }

    private v1(f4<T, Object> f4Var) {
        this.f6647a = f4Var;
        j();
    }
}
