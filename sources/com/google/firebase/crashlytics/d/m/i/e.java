package com.google.firebase.crashlytics.d.m.i;

/* JADX INFO: compiled from: SettingsData.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f8534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f8535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f8536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8537d;

    public e(long j, a aVar, c cVar, b bVar, int i, int i2) {
        this.f8537d = j;
        this.f8534a = aVar;
        this.f8535b = cVar;
        this.f8536c = bVar;
    }

    @Override // com.google.firebase.crashlytics.d.m.i.d
    public c a() {
        return this.f8535b;
    }

    @Override // com.google.firebase.crashlytics.d.m.i.d
    public b b() {
        return this.f8536c;
    }

    public a c() {
        return this.f8534a;
    }

    public long d() {
        return this.f8537d;
    }

    public boolean e(long j) {
        return this.f8537d < j;
    }
}
