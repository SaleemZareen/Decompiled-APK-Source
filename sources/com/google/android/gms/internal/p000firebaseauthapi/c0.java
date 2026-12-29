package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class c0 implements o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zg f5771a;

    c0(zg zgVar) {
        this.f5771a = zgVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.o1
    public final /* bridge */ /* synthetic */ Iterator a(p1 p1Var, CharSequence charSequence) {
        return new b(this, p1Var, charSequence, this.f5771a.a(charSequence));
    }
}
