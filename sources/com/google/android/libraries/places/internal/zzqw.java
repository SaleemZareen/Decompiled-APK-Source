package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzqv;
import com.google.android.libraries.places.internal.zzqw;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzqw<MessageType extends zzqw<MessageType, BuilderType>, BuilderType extends zzqv<MessageType, BuilderType>> implements zzto {
    protected int zza = 0;

    @Override // com.google.android.libraries.places.internal.zzto
    public final zzrb b_() {
        try {
            zzrj zzrjVarZzc = zzrb.zzc(zzg());
            zza(zzrjVarZzc.zzb());
            return zzrjVarZzc.zza();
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

    void zza(int i) {
        throw new UnsupportedOperationException();
    }

    public final byte[] zzd() {
        try {
            byte[] bArr = new byte[zzg()];
            zzrs zzrsVarZza = zzrs.zza(bArr);
            zza(zzrsVarZza);
            zzrsVarZza.zzb();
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

    int zze() {
        throw new UnsupportedOperationException();
    }

    protected static <T> void zza(Iterable<T> iterable, List<? super T> list) {
        zzsg.zza(iterable);
        if (iterable instanceof zzsz) {
            List<?> listZzd = ((zzsz) iterable).zzd();
            zzsz zzszVar = (zzsz) list;
            int size = list.size();
            for (Object obj : listZzd) {
                if (obj == null) {
                    int size2 = zzszVar.size() - size;
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String string = sb.toString();
                    for (int size3 = zzszVar.size() - 1; size3 >= size; size3--) {
                        zzszVar.remove(size3);
                    }
                    throw new NullPointerException(string);
                }
                if (obj instanceof zzrb) {
                    zzszVar.zza((zzrb) obj);
                } else {
                    zzszVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof zzub) {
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
}
