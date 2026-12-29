package com.google.android.gms.internal.clearcut;

import com.google.android.gms.internal.clearcut.q;
import com.google.android.gms.internal.clearcut.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class r<MessageType extends q<MessageType, BuilderType>, BuilderType extends r<MessageType, BuilderType>> implements j2 {
    @Override // com.google.android.gms.internal.clearcut.j2
    public final /* synthetic */ j2 S1(i2 i2Var) {
        if (!i().getClass().isInstance(i2Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        k((q) i2Var);
        return this;
    }

    protected abstract BuilderType k(MessageType messagetype);
}
