package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public enum zzms implements zzsj {
    UNKNOWN(0),
    TYPE_ADD(1),
    TYPE_REMOVE(2);

    private static final zzsi<zzms> zzd = new zzsi<zzms>() { // from class: com.google.android.libraries.places.internal.zzmr
    };
    private final int zze;

    zzms(int i) {
        this.zze = i;
    }

    public static zzsl zzb() {
        return zzmu.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzms.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
    }

    @Override // com.google.android.libraries.places.internal.zzsj
    public final int zza() {
        return this.zze;
    }
}
