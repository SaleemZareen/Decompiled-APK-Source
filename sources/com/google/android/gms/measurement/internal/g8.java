package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.measurement.oc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class g8 extends c4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f8 f6873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a3 f6874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f6875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f6876f;
    private final w8 g;
    private final List<Runnable> h;
    private final l i;

    protected g8(o4 o4Var) {
        super(o4Var);
        this.h = new ArrayList();
        this.g = new w8(o4Var.b());
        this.f6873c = new f8(this);
        this.f6876f = new p7(this, o4Var);
        this.i = new r7(this, o4Var);
    }

    private final boolean C() {
        this.f6902a.e();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.g.a();
        l lVar = this.f6876f;
        this.f6902a.z();
        lVar.b(x2.J.b(null).longValue());
    }

    private final void E(Runnable runnable) throws IllegalStateException {
        h();
        if (H()) {
            runnable.run();
            return;
        }
        int size = this.h.size();
        this.f6902a.z();
        if (size >= 1000) {
            this.f6902a.a().o().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.h.add(runnable);
        this.i.b(60000L);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F() {
        h();
        this.f6902a.a().w().b("Processing queued up service tasks", Integer.valueOf(this.h.size()));
        Iterator<Runnable> it = this.h.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (Exception e2) {
                this.f6902a.a().o().b("Task exception while flushing queue", e2);
            }
        }
        this.h.clear();
        this.i.d();
    }

    private final zzp G(boolean z) {
        Pair<String, Long> pairB;
        this.f6902a.e();
        c3 c3VarC = this.f6902a.c();
        String string = null;
        if (z) {
            k3 k3VarA = this.f6902a.a();
            if (k3VarA.f6902a.A().f7173d != null && (pairB = k3VarA.f6902a.A().f7173d.b()) != null && pairB != z3.C) {
                String strValueOf = String.valueOf(pairB.second);
                String str = (String) pairB.first;
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(str).length());
                sb.append(strValueOf);
                sb.append(":");
                sb.append(str);
                string = sb.toString();
            }
        }
        return c3VarC.o(string);
    }

    static /* synthetic */ void x(g8 g8Var, ComponentName componentName) {
        g8Var.h();
        if (g8Var.f6874d != null) {
            g8Var.f6874d = null;
            g8Var.f6902a.a().w().b("Disconnected from device MeasurementService", componentName);
            g8Var.h();
            g8Var.p();
        }
    }

    static /* synthetic */ a3 y(g8 g8Var, a3 a3Var) {
        g8Var.f6874d = null;
        return null;
    }

    public final boolean H() {
        h();
        j();
        return this.f6874d != null;
    }

    protected final void I() {
        h();
        j();
        E(new s7(this, G(true)));
    }

    protected final void J(boolean z) {
        com.google.android.gms.internal.measurement.o9.a();
        if (this.f6902a.z().w(null, x2.w0)) {
            h();
            j();
            if (z) {
                C();
                this.f6902a.I().o();
            }
            if (v()) {
                E(new t7(this, G(false)));
            }
        }
    }

    final void K(a3 a3Var, AbstractSafeParcelable abstractSafeParcelable, zzp zzpVar) {
        int size;
        h();
        j();
        C();
        this.f6902a.z();
        int i = 0;
        int i2 = 100;
        while (i < 1001 && i2 == 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> listS = this.f6902a.I().s(100);
            if (listS != null) {
                arrayList.addAll(listS);
                size = listS.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) arrayList.get(i3);
                if (abstractSafeParcelable2 instanceof zzas) {
                    try {
                        a3Var.Y1((zzas) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e2) {
                        this.f6902a.a().o().b("Failed to send event to the service", e2);
                    }
                } else if (abstractSafeParcelable2 instanceof zzkg) {
                    try {
                        a3Var.h0((zzkg) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e3) {
                        this.f6902a.a().o().b("Failed to send user property to the service", e3);
                    }
                } else if (abstractSafeParcelable2 instanceof zzaa) {
                    try {
                        a3Var.l1((zzaa) abstractSafeParcelable2, zzpVar);
                    } catch (RemoteException e4) {
                        this.f6902a.a().o().b("Failed to send conditional user property to the service", e4);
                    }
                } else {
                    this.f6902a.a().o().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i++;
            i2 = size;
        }
    }

    protected final void L(zzas zzasVar, String str) {
        com.google.android.gms.common.internal.p.k(zzasVar);
        h();
        j();
        C();
        E(new u7(this, true, G(true), this.f6902a.I().p(zzasVar), zzasVar, str));
    }

    protected final void M(zzaa zzaaVar) {
        com.google.android.gms.common.internal.p.k(zzaaVar);
        h();
        j();
        this.f6902a.e();
        E(new v7(this, true, G(true), this.f6902a.I().r(zzaaVar), new zzaa(zzaaVar), zzaaVar));
    }

    protected final void N(AtomicReference<List<zzaa>> atomicReference, String str, String str2, String str3) {
        h();
        j();
        E(new w7(this, atomicReference, null, str2, str3, G(false)));
    }

    protected final void O(oc ocVar, String str, String str2) {
        h();
        j();
        E(new x7(this, str, str2, G(false), ocVar));
    }

    protected final void P(AtomicReference<List<zzkg>> atomicReference, String str, String str2, String str3, boolean z) {
        h();
        j();
        E(new y7(this, atomicReference, null, str2, str3, G(false), z));
    }

    protected final void Q(oc ocVar, String str, String str2, boolean z) {
        h();
        j();
        E(new h7(this, str, str2, G(false), z, ocVar));
    }

    protected final void R(zzkg zzkgVar) {
        h();
        j();
        C();
        E(new i7(this, G(true), this.f6902a.I().q(zzkgVar), zzkgVar));
    }

    protected final void S() {
        h();
        j();
        zzp zzpVarG = G(false);
        C();
        this.f6902a.I().o();
        E(new j7(this, zzpVarG));
    }

    public final void T(AtomicReference<String> atomicReference) {
        h();
        j();
        E(new k7(this, atomicReference, G(false)));
    }

    public final void U(oc ocVar) {
        h();
        j();
        E(new l7(this, G(false), ocVar));
    }

    protected final void V() {
        h();
        j();
        zzp zzpVarG = G(true);
        this.f6902a.I().t();
        E(new m7(this, zzpVarG));
    }

    protected final void W(y6 y6Var) {
        h();
        j();
        E(new n7(this, y6Var));
    }

    @Override // com.google.android.gms.measurement.internal.c4
    protected final boolean m() {
        return false;
    }

    public final void o(Bundle bundle) {
        h();
        j();
        E(new o7(this, G(false), bundle));
    }

    final void p() {
        h();
        j();
        if (H()) {
            return;
        }
        if (r()) {
            this.f6873c.c();
            return;
        }
        if (this.f6902a.z().H()) {
            return;
        }
        this.f6902a.e();
        List<ResolveInfo> listQueryIntentServices = this.f6902a.f().getPackageManager().queryIntentServices(new Intent().setClassName(this.f6902a.f(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.size() <= 0) {
            this.f6902a.a().o().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextF = this.f6902a.f();
        this.f6902a.e();
        intent.setComponent(new ComponentName(contextF, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f6873c.a(intent);
    }

    final Boolean q() {
        return this.f6875e;
    }

    final boolean r() {
        h();
        j();
        if (this.f6875e == null) {
            h();
            j();
            z3 z3VarA = this.f6902a.A();
            z3VarA.h();
            boolean z = false;
            Boolean boolValueOf = !z3VarA.p().contains("use_service") ? null : Boolean.valueOf(z3VarA.p().getBoolean("use_service", false));
            boolean z2 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.f6902a.e();
                if (this.f6902a.c().u() == 1) {
                    z = true;
                } else {
                    this.f6902a.a().w().a("Checking service availability");
                    int iO = this.f6902a.G().O(12451000);
                    if (iO == 0) {
                        this.f6902a.a().w().a("Service available");
                    } else if (iO != 1) {
                        if (iO == 2) {
                            this.f6902a.a().v().a("Service container out of date");
                            if (this.f6902a.G().N() >= 17443) {
                                z = boolValueOf == null;
                            }
                        } else if (iO == 3) {
                            this.f6902a.a().r().a("Service disabled");
                        } else if (iO == 9) {
                            this.f6902a.a().r().a("Service invalid");
                        } else if (iO != 18) {
                            this.f6902a.a().r().b("Unexpected service status", Integer.valueOf(iO));
                        } else {
                            this.f6902a.a().r().a("Service updating");
                        }
                        z2 = false;
                    } else {
                        this.f6902a.a().w().a("Service missing");
                    }
                    z = true;
                }
                if (!z && this.f6902a.z().H()) {
                    this.f6902a.a().o().a("No way to upload. Consider using the full version of Analytics");
                } else if (z2) {
                    z3 z3VarA2 = this.f6902a.A();
                    z3VarA2.h();
                    SharedPreferences.Editor editorEdit = z3VarA2.p().edit();
                    editorEdit.putBoolean("use_service", z);
                    editorEdit.apply();
                }
                z2 = z;
            }
            this.f6875e = Boolean.valueOf(z2);
        }
        return this.f6875e.booleanValue();
    }

    protected final void s(a3 a3Var) {
        h();
        com.google.android.gms.common.internal.p.k(a3Var);
        this.f6874d = a3Var;
        D();
        F();
    }

    public final void t() {
        h();
        j();
        this.f6873c.b();
        try {
            com.google.android.gms.common.l.a.b().c(this.f6902a.f(), this.f6873c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f6874d = null;
    }

    public final void u(oc ocVar, zzas zzasVar, String str) {
        h();
        j();
        if (this.f6902a.G().O(12451000) == 0) {
            E(new q7(this, zzasVar, str, ocVar));
        } else {
            this.f6902a.a().r().a("Not bundling data. Service unavailable or out of date");
            this.f6902a.G().U(ocVar, new byte[0]);
        }
    }

    final boolean v() {
        h();
        j();
        if (this.f6902a.z().w(null, x2.y0)) {
            return !r() || this.f6902a.G().N() >= x2.z0.b(null).intValue();
        }
        return false;
    }
}
