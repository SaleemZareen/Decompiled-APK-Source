package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.b2;
import com.google.android.gms.internal.auth.z1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
public class z1<MessageType extends b2<MessageType, BuilderType>, BuilderType extends z1<MessageType, BuilderType>> extends x0<MessageType, BuilderType> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b2 f5372f;
    protected b2 g;
    protected boolean h = false;

    protected z1(MessageType messagetype) {
        this.f5372f = messagetype;
        this.g = (b2) messagetype.g(4, null, null);
    }

    private static final void h(b2 b2Var, b2 b2Var2) {
        j3.a().b(b2Var.getClass()).e(b2Var, b2Var2);
    }

    @Override // com.google.android.gms.internal.auth.x0
    protected final /* synthetic */ x0 a(y0 y0Var) {
        d((b2) y0Var);
        return this;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final z1 clone() {
        z1 z1Var = (z1) this.f5372f.g(5, null, null);
        z1Var.d(zzg());
        return z1Var;
    }

    public final z1 d(b2 b2Var) {
        if (this.h) {
            g();
            this.h = false;
        }
        h(this.g, b2Var);
        return this;
    }

    @Override // com.google.android.gms.internal.auth.z2
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType zzg() {
        if (this.h) {
            return (MessageType) this.g;
        }
        b2 b2Var = this.g;
        j3.a().b(b2Var.getClass()).a(b2Var);
        this.h = true;
        return (MessageType) this.g;
    }

    protected void g() {
        b2 b2Var = (b2) this.g.g(4, null, null);
        h(b2Var, this.g);
        this.g = b2Var;
    }

    @Override // com.google.android.gms.internal.auth.b3
    public final /* synthetic */ a3 zzh() {
        return this.f5372f;
    }
}
