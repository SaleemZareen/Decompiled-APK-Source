package com.google.android.libraries.places.internal;

import java.io.Serializable;
import java.lang.Comparable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class zzgr<C extends Comparable> extends zzgq implements Serializable {
    private static final zzgr<Comparable> zza = new zzgr<>(zzge.zzb, zzgc.zzb);
    private final zzgd<C> zzb;
    private final zzgd<C> zzc;

    private zzgr(zzgd<C> zzgdVar, zzgd<C> zzgdVar2) {
        this.zzb = (zzgd) zzft.zza(zzgdVar);
        this.zzc = (zzgd) zzft.zza(zzgdVar2);
        if (zzgdVar.compareTo((zzgd) zzgdVar2) > 0 || zzgdVar == zzgc.zzb || zzgdVar2 == zzge.zzb) {
            String strValueOf = String.valueOf(zzb((zzgd<?>) zzgdVar, (zzgd<?>) zzgdVar2));
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Invalid range: ".concat(strValueOf) : new String("Invalid range: "));
        }
    }

    private static <C extends Comparable<?>> zzgr<C> zza(zzgd<C> zzgdVar, zzgd<C> zzgdVar2) {
        return new zzgr<>(zzgdVar, zzgdVar2);
    }

    public static <C extends Comparable<?>> zzgr<C> zzb(C c2, C c3) {
        return zza(zzgd.zzb(c2), zzgd.zzb(c3));
    }

    static int zzc(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof zzgr) {
            zzgr zzgrVar = (zzgr) obj;
            if (this.zzb.equals(zzgrVar.zzb) && this.zzc.equals(zzgrVar.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zzb.hashCode() * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        return zzb((zzgd<?>) this.zzb, (zzgd<?>) this.zzc);
    }

    public static <C extends Comparable<?>> zzgr<C> zza(C c2, C c3) {
        return zza(zzgd.zzb(c2), (zzgd) new zzgf(c3));
    }

    public final boolean zzb(C c2) {
        zzft.zza(c2);
        return this.zzb.zza(c2) && !this.zzc.zza(c2);
    }

    private static String zzb(zzgd<?> zzgdVar, zzgd<?> zzgdVar2) {
        StringBuilder sb = new StringBuilder(16);
        zzgdVar.zza(sb);
        sb.append("..");
        zzgdVar2.zzb(sb);
        return sb.toString();
    }

    public static <C extends Comparable<?>> zzgr<C> zza(C c2) {
        return zza(zzgd.zzb(c2), (zzgd) zzgc.zzb);
    }
}
