package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.2.0 */
/* JADX INFO: loaded from: classes.dex */
final class h implements DynamiteModule.a {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.a
    public final DynamiteModule.a.b a(Context context, String str, DynamiteModule.a.InterfaceC0180a interfaceC0180a) throws DynamiteModule.LoadingException {
        int iB;
        DynamiteModule.a.b bVar = new DynamiteModule.a.b();
        int iA = interfaceC0180a.a(context, str);
        bVar.f5222a = iA;
        int i = 0;
        if (iA != 0) {
            iB = interfaceC0180a.b(context, str, false);
            bVar.f5223b = iB;
        } else {
            iB = interfaceC0180a.b(context, str, true);
            bVar.f5223b = iB;
        }
        int i2 = bVar.f5222a;
        if (i2 == 0) {
            if (iB == 0) {
                bVar.f5224c = 0;
            }
            return bVar;
        }
        i = i2;
        if (i >= iB) {
            bVar.f5224c = -1;
        } else {
            bVar.f5224c = 1;
        }
        return bVar;
    }
}
