package b.d.a.c.d.c;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.6.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends com.google.android.gms.common.internal.f {
    private final com.google.android.gms.auth.b.a.C0172a G;

    public e(Context context, Looper looper, com.google.android.gms.common.internal.d dVar, com.google.android.gms.auth.b.a.C0172a c0172a, com.google.android.gms.common.api.d.b bVar, com.google.android.gms.common.api.d.c cVar) {
        super(context, looper, 68, dVar, bVar, cVar);
        com.google.android.gms.auth.b.a.C0172a.C0173a c0173a = new com.google.android.gms.auth.b.a.C0172a.C0173a(c0172a == null ? com.google.android.gms.auth.b.a.C0172a.i : c0172a);
        c0173a.a(c.a());
        this.G = new com.google.android.gms.auth.b.a.C0172a(c0173a);
    }

    @Override // com.google.android.gms.common.internal.c
    protected final Bundle G() {
        return this.G.a();
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String K() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.c
    protected final String L() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // com.google.android.gms.common.internal.c, com.google.android.gms.common.api.a.f
    public final int k() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.c
    protected final /* synthetic */ IInterface y(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new f(iBinder);
    }
}
