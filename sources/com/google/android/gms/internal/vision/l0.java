package com.google.android.gms.internal.vision;

import com.google.android.gms.internal.vision.l0;
import com.google.android.gms.internal.vision.m0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.3 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0<MessageType extends m0<MessageType, BuilderType>, BuilderType extends l0<MessageType, BuilderType>> implements m3 {
    @Override // com.google.android.gms.internal.vision.m3
    public final /* synthetic */ m3 c0(j3 j3Var) {
        if (!d().getClass().isInstance(j3Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        h((m0) j3Var);
        return this;
    }

    protected abstract BuilderType h(MessageType messagetype);

    public abstract BuilderType k(byte[] bArr, int i, int i2, p1 p1Var) throws zzjk;
}
