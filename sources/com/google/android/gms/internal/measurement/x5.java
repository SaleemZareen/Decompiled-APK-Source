package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.w5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class x5<T extends w5<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x5 f6503d = new x5(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d8<T, Object> f6504a = new w7(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6506c;

    private x5() {
    }

    public static <T extends w5<T>> x5<T> a() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    private static final void d(T t, Object obj) {
        boolean z;
        t.zzb();
        n6.a(obj);
        z8 z8Var = z8.g;
        a9 a9Var = a9.INT;
        switch (r0.a()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof g5) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof h6)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            case MESSAGE:
                if (obj instanceof h7) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(t.zza()), t.zzb().a(), obj.getClass().getName()));
        }
    }

    public final void b() {
        if (this.f6505b) {
            return;
        }
        this.f6504a.a();
        this.f6505b = true;
    }

    public final void c(T t, Object obj) {
        if (!t.zzc()) {
            d(t, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d(t, arrayList.get(i));
            }
            obj = arrayList;
        }
        this.f6504a.put(t, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        x5 x5Var = new x5();
        for (int i = 0; i < this.f6504a.c(); i++) {
            Map.Entry<K, Object> entryD = this.f6504a.d(i);
            x5Var.c((w5) entryD.getKey(), entryD.getValue());
        }
        Iterator it = this.f6504a.e().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            x5Var.c((w5) entry.getKey(), entry.getValue());
        }
        x5Var.f6506c = this.f6506c;
        return x5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x5) {
            return this.f6504a.equals(((x5) obj).f6504a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6504a.hashCode();
    }

    private x5(boolean z) {
        b();
        b();
    }
}
