package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.internal.location.zzba;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class a extends com.google.android.gms.common.api.c<com.google.android.gms.common.api.a.d.c> {
    public a(@RecentlyNonNull Activity activity) {
        super(activity, d.f6699a, com.google.android.gms.common.api.a.d.f4771c, (com.google.android.gms.common.api.internal.r) new com.google.android.gms.common.api.internal.a());
    }

    private final com.google.android.gms.tasks.j<Void> D(final zzba zzbaVar, final b bVar, Looper looper, final i iVar, int i) {
        final com.google.android.gms.common.api.internal.j jVarA = com.google.android.gms.common.api.internal.k.a(bVar, com.google.android.gms.internal.location.t.a(looper), b.class.getSimpleName());
        final f fVar = new f(this, jVarA);
        com.google.android.gms.common.api.internal.p pVar = new com.google.android.gms.common.api.internal.p(this, fVar, bVar, iVar, zzbaVar, jVarA) { // from class: com.google.android.gms.location.e

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final a f6702a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final k f6703b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final b f6704c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final i f6705d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final zzba f6706e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final com.google.android.gms.common.api.internal.j f6707f;

            {
                this.f6702a = this;
                this.f6703b = fVar;
                this.f6704c = bVar;
                this.f6705d = iVar;
                this.f6706e = zzbaVar;
                this.f6707f = jVarA;
            }

            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                this.f6702a.B(this.f6703b, this.f6704c, this.f6705d, this.f6706e, this.f6707f, (com.google.android.gms.internal.location.o) obj, (com.google.android.gms.tasks.k) obj2);
            }
        };
        com.google.android.gms.common.api.internal.o.a aVarA = com.google.android.gms.common.api.internal.o.a();
        aVarA.b(pVar);
        aVarA.d(fVar);
        aVarA.e(jVarA);
        aVarA.c(i);
        return j(aVarA.a());
    }

    @RecentlyNonNull
    public com.google.android.gms.tasks.j<Void> A(@RecentlyNonNull LocationRequest locationRequest, @RecentlyNonNull b bVar, @RecentlyNonNull Looper looper) {
        return D(zzba.W1(null, locationRequest), bVar, looper, null, 2436);
    }

    final /* synthetic */ void B(final k kVar, final b bVar, final i iVar, zzba zzbaVar, com.google.android.gms.common.api.internal.j jVar, com.google.android.gms.internal.location.o oVar, com.google.android.gms.tasks.k kVar2) throws RemoteException {
        h hVar = new h(kVar2, new i(this, kVar, bVar, iVar) { // from class: com.google.android.gms.location.c0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final a f6695a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final k f6696b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final b f6697c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final i f6698d;

            {
                this.f6695a = this;
                this.f6696b = kVar;
                this.f6697c = bVar;
                this.f6698d = iVar;
            }

            @Override // com.google.android.gms.location.i
            public final void zza() {
                a aVar = this.f6695a;
                k kVar3 = this.f6696b;
                b bVar2 = this.f6697c;
                i iVar2 = this.f6698d;
                kVar3.c(false);
                aVar.z(bVar2);
                if (iVar2 != null) {
                    iVar2.zza();
                }
            }
        });
        zzbaVar.X1(r());
        oVar.t0(zzbaVar, jVar, hVar);
    }

    final /* synthetic */ void C(com.google.android.gms.internal.location.o oVar, com.google.android.gms.tasks.k kVar) throws RemoteException {
        kVar.c(oVar.v0(r()));
    }

    @RecentlyNonNull
    public com.google.android.gms.tasks.j<Location> y() {
        com.google.android.gms.common.api.internal.t.a aVarA = com.google.android.gms.common.api.internal.t.a();
        aVarA.b(new com.google.android.gms.common.api.internal.p(this) { // from class: com.google.android.gms.location.b0

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final a f6694a;

            {
                this.f6694a = this;
            }

            @Override // com.google.android.gms.common.api.internal.p
            public final void a(Object obj, Object obj2) throws RemoteException {
                this.f6694a.C((com.google.android.gms.internal.location.o) obj, (com.google.android.gms.tasks.k) obj2);
            }
        });
        aVarA.e(2414);
        return i(aVarA.a());
    }

    @RecentlyNonNull
    public com.google.android.gms.tasks.j<Void> z(@RecentlyNonNull b bVar) {
        return com.google.android.gms.common.api.internal.u.c(k(com.google.android.gms.common.api.internal.k.b(bVar, b.class.getSimpleName())));
    }

    public a(@RecentlyNonNull Context context) {
        super(context, d.f6699a, com.google.android.gms.common.api.a.d.f4771c, new com.google.android.gms.common.api.internal.a());
    }
}
