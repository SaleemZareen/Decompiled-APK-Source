package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class g implements DynamiteModule.a {
    g() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0180a interfaceC0180a) throws DynamiteModule.LoadingException {
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0180a.a(context, str);
        bVar.f5222a = iA;
        if (iA != 0) {
            bVar.f5224c = -1;
        } else {
            int iB = interfaceC0180a.b(context, str, true);
            bVar.f5223b = iB;
            if (iB != 0) {
                bVar.f5224c = 1;
            }
        }
        return bVar;
    }
}
