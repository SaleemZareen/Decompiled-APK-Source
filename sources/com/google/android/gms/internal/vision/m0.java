package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.l0;
import com.google.android.gms.internal.vision.m0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m0<MessageType extends m0<MessageType, BuilderType>, BuilderType extends l0<MessageType, BuilderType>> implements j3 {
    protected int zza = 0;

    protected static <T> void b(Iterable<T> iterable, List<? super T> list) {
        g2.d(iterable);
        if (iterable instanceof u2) {
            List<?> listZzd = ((u2) iterable).zzd();
            u2 u2Var = (u2) list;
            int size = list.size();
            for (Object obj : listZzd) {
                if (obj == null) {
                    int size2 = u2Var.size() - size;
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String string = sb.toString();
                    for (int size3 = u2Var.size() - 1; size3 >= size; size3--) {
                        u2Var.remove(size3);
                    }
                    throw new NullPointerException(string);
                }
                if (obj instanceof x0) {
                    u2Var.z0((x0) obj);
                } else {
                    u2Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof v3) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size4 = list.size();
        for (T t : iterable) {
            if (t == null) {
                int size5 = list.size() - size4;
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Element at index ");
                sb2.append(size5);
                sb2.append(" is null.");
                String string2 = sb2.toString();
                for (int size6 = list.size() - 1; size6 >= size4; size6--) {
                    list.remove(size6);
                }
                throw new NullPointerException(string2);
            }
            list.add(t);
        }
    }

    void f(int i) {
        throw new UnsupportedOperationException();
    }

    public final byte[] h() {
        try {
            byte[] bArr = new byte[g()];
            zzii zziiVarF = zzii.f(bArr);
            a(zziiVarF);
            zziiVarF.N();
            return bArr;
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "byte array".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    int j() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.vision.j3
    public final x0 zzg() {
        try {
            f1 f1VarT = x0.t(g());
            a(f1VarT.b());
            return f1VarT.a();
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "ByteString".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }
}
