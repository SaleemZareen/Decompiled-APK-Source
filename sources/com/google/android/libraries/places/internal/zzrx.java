package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrz;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
final class zzrx<T extends zzrz<T>> {
    private static final zzrx zzd = new zzrx(true);
    final zzuj<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzrx() {
        this.zza = zzuj.zza(16);
    }

    public static <T extends zzrz<T>> zzrx<T> zza() {
        return zzd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzrx zzrxVar = new zzrx();
        for (int i = 0; i < this.zza.zzc(); i++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i);
            zzrxVar.zzb((zzrz) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzrxVar.zzb((zzrz) entry.getKey(), entry.getValue());
        }
        zzrxVar.zzc = this.zzc;
        return zzrxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzrx) {
            return this.zza.equals(((zzrx) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        return this.zzc ? new zzsu(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        return this.zzc ? new zzsu(this.zza.zze().iterator()) : this.zza.zze().iterator();
    }

    public final boolean zzf() {
        for (int i = 0; i < this.zza.zzc(); i++) {
            if (!zza((Map.Entry) this.zza.zzb(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            if (!zza((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int zzg() {
        int iZzc = 0;
        for (int i = 0; i < this.zza.zzc(); i++) {
            iZzc += zzc(this.zza.zzb(i));
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            iZzc += zzc((Map.Entry) it.next());
        }
        return iZzc;
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        if (!(obj instanceof zzst)) {
            return obj;
        }
        return zzst.zza();
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() != zzvr.MESSAGE || key.zzd() || key.zze()) {
            return zza((zzrz<?>) key, value);
        }
        return value instanceof zzst ? zzrs.zzb(entry.getKey().zza(), (zzst) value) : zzrs.zzb(entry.getKey().zza(), (zzto) value);
    }

    private zzrx(boolean z) {
        this(zzuj.zza(0));
        zzb();
    }

    private final void zzb(T t, Object obj) {
        if (t.zzd()) {
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((List) obj);
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    zza(t.zzb(), obj2);
                }
                obj = arrayList;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        } else {
            zza(t.zzb(), obj);
        }
        if (obj instanceof zzst) {
            this.zzc = true;
        }
        this.zza.put(t, obj);
    }

    private zzrx(zzuj<T, Object> zzujVar) {
        this.zza = zzujVar;
        zzb();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0014  */
    private static void zza(zzvk zzvkVar, Object obj) {
        zzsg.zza(obj);
        boolean z = true;
        switch (zzsa.zza[zzvkVar.zza().ordinal()]) {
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
                if (!(obj instanceof zzrb) && !(obj instanceof byte[])) {
                    z = false;
                }
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof zzsj)) {
                    z = false;
                }
                break;
            case 9:
                if (!(obj instanceof zzto) && !(obj instanceof zzst)) {
                    z = false;
                }
                break;
            default:
                z = false;
                break;
        }
        if (!z) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzto zztoVarZzg;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzst) {
            value = zzst.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzrz) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zza(it.next()));
            }
            this.zza.put(key, objZza);
            return;
        }
        if (key.zzc() == zzvr.MESSAGE) {
            Object objZza2 = zza((zzrz) key);
            if (objZza2 == null) {
                this.zza.put(key, zza(value));
                return;
            }
            if (objZza2 instanceof zztu) {
                zztoVarZzg = key.zza((zztu) objZza2, (zztu) value);
            } else {
                zztoVarZzg = key.zza(((zzto) objZza2).zzl(), (zzto) value).zzg();
            }
            this.zza.put(key, zztoVarZzg);
            return;
        }
        this.zza.put(key, zza(value));
    }

    private static <T extends zzrz<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzvr.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzto) it.next()).zzc()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzto) {
                    if (!((zzto) value).zzc()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzst) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzrx<T> zzrxVar) {
        for (int i = 0; i < zzrxVar.zza.zzc(); i++) {
            zzb(zzrxVar.zza.zzb(i));
        }
        Iterator it = zzrxVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zztu) {
            return ((zztu) obj).clone();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int zzb(zzvk zzvkVar, Object obj) {
        switch (zzsa.zzb[zzvkVar.ordinal()]) {
            case 1:
                return zzrs.zzb(((Double) obj).doubleValue());
            case 2:
                return zzrs.zzb(((Float) obj).floatValue());
            case 3:
                return zzrs.zzd(((Long) obj).longValue());
            case 4:
                return zzrs.zze(((Long) obj).longValue());
            case 5:
                return zzrs.zzf(((Integer) obj).intValue());
            case 6:
                return zzrs.zzg(((Long) obj).longValue());
            case 7:
                return zzrs.zzi(((Integer) obj).intValue());
            case 8:
                return zzrs.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzrs.zzc((zzto) obj);
            case 10:
                if (obj instanceof zzst) {
                    return zzrs.zza((zzst) obj);
                }
                return zzrs.zzb((zzto) obj);
            case 11:
                if (obj instanceof zzrb) {
                    return zzrs.zzb((zzrb) obj);
                }
                return zzrs.zzb((String) obj);
            case 12:
                if (obj instanceof zzrb) {
                    return zzrs.zzb((zzrb) obj);
                }
                return zzrs.zzb((byte[]) obj);
            case 13:
                return zzrs.zzg(((Integer) obj).intValue());
            case 14:
                return zzrs.zzj(((Integer) obj).intValue());
            case 15:
                return zzrs.zzh(((Long) obj).longValue());
            case 16:
                return zzrs.zzh(((Integer) obj).intValue());
            case 17:
                return zzrs.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzsj) {
                    return zzrs.zzk(((zzsj) obj).zza());
                }
                return zzrs.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    static void zza(zzrs zzrsVar, zzvk zzvkVar, int i, Object obj) throws IOException {
        if (zzvkVar == zzvk.zzj) {
            zzto zztoVar = (zzto) obj;
            zzsg.zza(zztoVar);
            zzrsVar.zza(i, 3);
            zztoVar.zza(zzrsVar);
            zzrsVar.zza(i, 4);
        }
        zzrsVar.zza(i, zzvkVar.zzb());
        switch (zzsa.zzb[zzvkVar.ordinal()]) {
            case 1:
                zzrsVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzrsVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzrsVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzrsVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzrsVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzrsVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzrsVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzrsVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzto) obj).zza(zzrsVar);
                break;
            case 10:
                zzrsVar.zza((zzto) obj);
                break;
            case 11:
                if (obj instanceof zzrb) {
                    zzrsVar.zza((zzrb) obj);
                } else {
                    zzrsVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzrb) {
                    zzrsVar.zza((zzrb) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzrsVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzrsVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzrsVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzrsVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzrsVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzrsVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzsj) {
                    zzrsVar.zza(((zzsj) obj).zza());
                } else {
                    zzrsVar.zza(((Integer) obj).intValue());
                }
                break;
        }
    }

    static int zza(zzvk zzvkVar, int i, Object obj) {
        int iZze = zzrs.zze(i);
        if (zzvkVar == zzvk.zzj) {
            zzsg.zza((zzto) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzvkVar, obj);
    }

    public static int zza(zzrz<?> zzrzVar, Object obj) {
        zzvk zzvkVarZzb = zzrzVar.zzb();
        int iZza = zzrzVar.zza();
        if (zzrzVar.zzd()) {
            int iZza2 = 0;
            if (zzrzVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzvkVarZzb, it.next());
                }
                return zzrs.zze(iZza) + iZza2 + zzrs.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzvkVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzvkVarZzb, iZza, obj);
    }
}
