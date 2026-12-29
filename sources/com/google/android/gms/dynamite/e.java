package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class e implements DynamiteModule.a.InterfaceC0180a {
    e() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0180a
    public final int a(Context context, String str) {
        return DynamiteModule.a(context, str);
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0180a
    public final int b(Context context, String str, boolean z) throws DynamiteModule.LoadingException {
        return DynamiteModule.f(context, str, z);
    }
}
