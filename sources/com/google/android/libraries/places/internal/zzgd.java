package com.google.android.libraries.places.internal;

import java.io.Serializable;
import java.lang.Comparable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzgd<C extends Comparable> implements Serializable, Comparable<zzgd<C>> {

    @NullableDecl
    final C zza;

    zzgd(@NullableDecl C c2) {
        this.zza = c2;
    }

    static <C extends Comparable> zzgd<C> zzb(C c2) {
        return new zzgh(c2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof zzgd) {
            try {
                if (compareTo((zzgd) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public int compareTo(zzgd<C> zzgdVar) {
        if (zzgdVar == zzge.zzb) {
            return 1;
        }
        if (zzgdVar == zzgc.zzb) {
            return -1;
        }
        int iZzc = zzgr.zzc(this.zza, zzgdVar.zza);
        if (iZzc != 0) {
            return iZzc;
        }
        boolean z = this instanceof zzgf;
        if (z == (zzgdVar instanceof zzgf)) {
            return 0;
        }
        return z ? 1 : -1;
    }

    abstract void zza(StringBuilder sb);

    abstract boolean zza(C c2);

    abstract void zzb(StringBuilder sb);
}
