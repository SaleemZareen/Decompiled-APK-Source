package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f6898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ k3 f6899d;

    i3(k3 k3Var, int i, boolean z, boolean z2) {
        this.f6899d = k3Var;
        this.f6896a = i;
        this.f6897b = z;
        this.f6898c = z2;
    }

    public final void a(String str) {
        this.f6899d.y(this.f6896a, this.f6897b, this.f6898c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.f6899d.y(this.f6896a, this.f6897b, this.f6898c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.f6899d.y(this.f6896a, this.f6897b, this.f6898c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f6899d.y(this.f6896a, this.f6897b, this.f6898c, str, obj, obj2, obj3);
    }
}
