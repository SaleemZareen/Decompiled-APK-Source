package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class w1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final w1 f5358d = new w1(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final z3 f5359a = new p3(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5361c;

    private w1() {
    }

    public static w1 a() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    private static final void d(v1 v1Var, Object obj) {
        boolean z;
        v1Var.zzb();
        f2.e(obj);
        s4 s4Var = s4.g;
        t4 t4Var = t4.INT;
        switch (r0.a()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof l1) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case ENUM:
                if (obj instanceof Integer) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            case MESSAGE:
                if (obj instanceof a3) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(v1Var.zza()), v1Var.zzb().a(), obj.getClass().getName()));
        }
    }

    public final void b() {
        if (this.f5360b) {
            return;
        }
        this.f5359a.a();
        this.f5360b = true;
    }

    public final void c(v1 v1Var, Object obj) {
        if (!v1Var.zzc()) {
            d(v1Var, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d(v1Var, arrayList.get(i));
            }
            obj = arrayList;
        }
        this.f5359a.put(v1Var, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        w1 w1Var = new w1();
        for (int i = 0; i < this.f5359a.b(); i++) {
            Map.Entry entryG = this.f5359a.g(i);
            w1Var.c((v1) entryG.getKey(), entryG.getValue());
        }
        for (Map.Entry entry : this.f5359a.c()) {
            w1Var.c((v1) entry.getKey(), entry.getValue());
        }
        w1Var.f5361c = this.f5361c;
        return w1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w1) {
            return this.f5359a.equals(((w1) obj).f5359a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5359a.hashCode();
    }

    private w1(boolean z) {
        b();
        b();
    }
}
