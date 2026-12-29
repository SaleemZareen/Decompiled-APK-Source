package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.x0;
import com.google.android.gms.internal.auth.y0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0<MessageType extends y0<MessageType, BuilderType>, BuilderType extends x0<MessageType, BuilderType>> implements z2 {
    @Override // com.google.android.gms.internal.auth.z2
    public final /* bridge */ /* synthetic */ z2 M(a3 a3Var) {
        if (!zzh().getClass().isInstance(a3Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        a((y0) a3Var);
        return this;
    }

    protected abstract x0 a(y0 y0Var);
}
