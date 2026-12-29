package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgp<E> extends zzgj<E> implements Set<E> {

    @NullableDecl
    private transient zzgi<E> zza;

    zzgp() {
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        return zzgz.zza(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzgz.zza(this);
    }

    @Override // com.google.android.libraries.places.internal.zzgj, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* synthetic */ Iterator iterator() {
        return iterator();
    }

    zzgi<E> zza() {
        return zzgi.zzb(toArray());
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    public zzgi<E> zzc() {
        zzgi<E> zzgiVar = this.zza;
        if (zzgiVar != null) {
            return zzgiVar;
        }
        zzgi<E> zzgiVarZza = zza();
        this.zza = zzgiVarZza;
        return zzgiVarZza;
    }
}
