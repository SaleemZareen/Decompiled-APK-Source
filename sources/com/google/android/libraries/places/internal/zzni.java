package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public enum zzni implements zzsj {
    TYPE_UNSPECIFIED(0),
    ENTER(1),
    EXIT(2),
    DWELL_DEPRECATED(3),
    DWELL(4);

    private static final zzsi<zzni> zzf = new zzsi<zzni>() { // from class: com.google.android.libraries.places.internal.zznk
    };
    private final int zzg;

    zzni(int i) {
        this.zzg = i;
    }

    public static zzsl zzb() {
        return zznj.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + zzni.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }

    @Override // com.google.android.libraries.places.internal.zzsj
    public final int zza() {
        return this.zzg;
    }
}
