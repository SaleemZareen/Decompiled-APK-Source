package b.d.a.c.d.b;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.api.internal.t;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends com.google.android.gms.auth.b.d.b {
    public b(Context context) {
        super(context);
    }

    @Override // com.google.android.gms.auth.b.d.b
    public final com.google.android.gms.tasks.j<Void> y() {
        t.a aVarA = t.a();
        aVarA.b(new p() { // from class: b.d.a.c.d.b.j
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((f) ((i) obj).J()).z2(new k(this.f2451a, (com.google.android.gms.tasks.k) obj2));
            }
        });
        aVarA.d(c.f2448c);
        aVarA.e(1567);
        return n(aVarA.a());
    }
}
