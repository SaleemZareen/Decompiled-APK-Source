package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzgo<T> implements Comparator<T> {
    protected zzgo() {
    }

    public static <T> zzgo<T> zza(Comparator<T> comparator) {
        return comparator instanceof zzgo ? (zzgo) comparator : new zzga(comparator);
    }
}
