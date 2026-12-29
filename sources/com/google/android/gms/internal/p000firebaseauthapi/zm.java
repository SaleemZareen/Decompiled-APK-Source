package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.cn;
import com.google.android.gms.internal.p000firebaseauthapi.zm;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class zm<MessageType extends cn<MessageType, BuilderType>, BuilderType extends zm<MessageType, BuilderType>> extends il<MessageType, BuilderType> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MessageType f6209f;
    protected MessageType g;
    protected boolean h = false;

    protected zm(MessageType messagetype) {
        this.f6209f = messagetype;
        this.g = (MessageType) messagetype.o(4, null, null);
    }

    private static final void c(MessageType messagetype, MessageType messagetype2) {
        b0.a().b(messagetype.getClass()).e(messagetype, messagetype2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.il
    protected final /* bridge */ /* synthetic */ il a(jl jlVar) {
        i((cn) jlVar);
        return this;
    }

    protected void d() {
        MessageType messagetype = (MessageType) this.g.o(4, null, null);
        c(messagetype, this.g);
        this.g = messagetype;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final BuilderType clone() {
        BuilderType buildertype = (BuilderType) this.f6209f.o(5, null, null);
        buildertype.i(f());
        return buildertype;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.s
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public MessageType f() {
        if (this.h) {
            return this.g;
        }
        MessageType messagetype = this.g;
        b0.a().b(messagetype.getClass()).c(messagetype);
        this.h = true;
        return this.g;
    }

    public final MessageType h() {
        MessageType messagetype = (MessageType) f();
        if (messagetype.t()) {
            return messagetype;
        }
        throw new zzabq(messagetype);
    }

    public final BuilderType i(MessageType messagetype) {
        if (this.h) {
            d();
            this.h = false;
        }
        c(this.g, messagetype);
        return this;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.u
    public final /* bridge */ /* synthetic */ t m() {
        return this.f6209f;
    }
}
