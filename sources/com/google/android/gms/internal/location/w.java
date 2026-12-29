package com.google.android.gms.internal.location;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.location.a0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class w extends com.google.android.gms.common.internal.f<g> {
    private final String G;
    protected final s<g> H;

    public w(Context context, Looper looper, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar, String str, com.google.android.gms.common.internal.d dVar) {
        super(context, looper, 23, dVar, bVar, cVar);
        this.H = new v(this);
        this.G = str;
    }

    @Override // com.google.android.gms.common.internal.c
    public final Feature[] B() {
        return a0.f6693f;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Bundle G() {
        Bundle bundle = new Bundle();
        bundle.putString("client_name", this.G);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String K() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String L() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final int k() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final /* bridge */ /* synthetic */ IInterface y(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new f(iBinder);
    }
}
