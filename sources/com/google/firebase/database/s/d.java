package com.google.firebase.database.s;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: Context.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class d implements com.google.firebase.database.r.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f8745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f8746b;

    private d(a aVar, ScheduledExecutorService scheduledExecutorService) {
        this.f8745a = aVar;
        this.f8746b = scheduledExecutorService;
    }

    public static com.google.firebase.database.r.c b(a aVar, ScheduledExecutorService scheduledExecutorService) {
        return new d(aVar, scheduledExecutorService);
    }

    @Override // com.google.firebase.database.r.c
    public void a(boolean z, com.google.firebase.database.r.c.a aVar) {
        this.f8745a.a(z, new g.a(this.f8746b, aVar));
    }
}
