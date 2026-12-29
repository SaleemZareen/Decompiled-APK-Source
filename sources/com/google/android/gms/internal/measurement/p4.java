package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.p4;
import com.google.android.gms.internal.measurement.q4;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p4<MessageType extends q4<MessageType, BuilderType>, BuilderType extends p4<MessageType, BuilderType>> implements g7 {
    @Override // com.google.android.gms.internal.measurement.g7
    public final /* bridge */ /* synthetic */ g7 e1(byte[] bArr, s5 s5Var) throws zzic {
        k(bArr, 0, bArr.length, s5Var);
        return this;
    }

    public abstract BuilderType h(byte[] bArr, int i, int i2) throws zzic;

    public abstract BuilderType k(byte[] bArr, int i, int i2, s5 s5Var) throws zzic;

    protected abstract BuilderType l(MessageType messagetype);

    @Override // com.google.android.gms.internal.measurement.g7
    public final /* bridge */ /* synthetic */ g7 o1(h7 h7Var) {
        if (!e().getClass().isInstance(h7Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        l((q4) h7Var);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.g7
    public final /* bridge */ /* synthetic */ g7 w1(byte[] bArr) throws zzic {
        h(bArr, 0, bArr.length);
        return this;
    }
}
