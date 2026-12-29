package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.um;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class vm<T extends um<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final vm f6117d = new vm(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q0<T, Object> f6118a = new j0(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6120c;

    private vm() {
    }

    public static <T extends um<T>> vm<T> a() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    private static final void d(m1 m1Var, Object obj) {
        boolean z;
        hn.a(obj);
        m1 m1Var2 = m1.g;
        n1 n1Var = n1.INT;
        switch (m1Var.a()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case BYTE_STRING:
                if ((obj instanceof bm) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof en)) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            case MESSAGE:
                if (obj instanceof t) {
                    return;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            default:
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public final void b() {
        if (this.f6119b) {
            return;
        }
        this.f6118a.a();
        this.f6119b = true;
    }

    public final void c(T t, Object obj) {
        if (!t.zzb()) {
            d(t.zza(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d(t.zza(), arrayList.get(i));
            }
            obj = arrayList;
        }
        this.f6118a.put(t, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        vm vmVar = new vm();
        for (int i = 0; i < this.f6118a.c(); i++) {
            Map.Entry<K, Object> entryD = this.f6118a.d(i);
            vmVar.c((um) entryD.getKey(), entryD.getValue());
        }
        Iterator it = this.f6118a.e().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            vmVar.c((um) entry.getKey(), entry.getValue());
        }
        vmVar.f6120c = this.f6120c;
        return vmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vm) {
            return this.f6118a.equals(((vm) obj).f6118a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6118a.hashCode();
    }

    private vm(boolean z) {
        b();
        b();
    }
}
