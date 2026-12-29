package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzqv;
import com.google.android.libraries.places.internal.zzqw;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@2.4.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzqv<MessageType extends zzqw<MessageType, BuilderType>, BuilderType extends zzqv<MessageType, BuilderType>> implements zztr {
    @Override // 
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    protected abstract BuilderType zza(MessageType messagetype);

    @Override // com.google.android.libraries.places.internal.zztr
    public final /* synthetic */ zztr zza(zzto zztoVar) {
        if (zzh().getClass().isInstance(zztoVar)) {
            return zza((zzqw) zztoVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}
