package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.il;
import com.google.android.gms.internal.p000firebaseauthapi.jl;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class il<MessageType extends jl<MessageType, BuilderType>, BuilderType extends il<MessageType, BuilderType>> implements s {
    @Override // com.google.android.gms.internal.p000firebaseauthapi.s
    public final /* bridge */ /* synthetic */ s I(t tVar) {
        if (!m().getClass().isInstance(tVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        a((jl) tVar);
        return this;
    }

    protected abstract BuilderType a(MessageType messagetype);
}
