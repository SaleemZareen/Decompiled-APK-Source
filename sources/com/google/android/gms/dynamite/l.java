package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class l implements DynamiteModule.a.InterfaceC0180a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5228a;

    public l(int i, int i2) {
        this.f5228a = i;
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0180a
    public final int a(Context context, String str) {
        return this.f5228a;
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a.InterfaceC0180a
    public final int b(Context context, String str, boolean z) {
        return 0;
    }
}
