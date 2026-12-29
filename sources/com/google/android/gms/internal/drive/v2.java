package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.u2;
import com.google.android.gms.internal.drive.v2;

/* JADX INFO: loaded from: classes.dex */
public abstract class v2<MessageType extends u2<MessageType, BuilderType>, BuilderType extends v2<MessageType, BuilderType>> implements e5 {
    @Override // com.google.android.gms.internal.drive.e5
    public final /* synthetic */ e5 D(d5 d5Var) {
        if (!d().getClass().isInstance(d5Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        i((u2) d5Var);
        return this;
    }

    protected abstract BuilderType i(MessageType messagetype);
}
