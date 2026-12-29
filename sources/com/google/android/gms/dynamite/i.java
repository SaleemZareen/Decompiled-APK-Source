package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class i implements DynamiteModule.a {
    i() {
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0180a interfaceC0180a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        bVar.f5222a = interfaceC0180a.a(context, str);
        int iB = interfaceC0180a.b(context, str, true);
        bVar.f5223b = iB;
        int i = bVar.f5222a;
        if (i != 0) {
            if (iB >= i) {
                bVar.f5224c = 1;
            } else {
                bVar.f5224c = -1;
            }
        } else if (iB == 0) {
            bVar.f5224c = 0;
        } else {
            i = 0;
            if (iB >= i) {
                bVar.f5224c = 1;
            } else {
                bVar.f5224c = -1;
            }
        }
        return bVar;
    }
}
