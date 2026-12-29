package com.google.firebase.crashlytics.d.l;

import b.d.a.a.h;
import com.google.android.gms.tasks.k;
import com.google.firebase.crashlytics.d.g.o;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f8513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f8514b;

    private a(k kVar, o oVar) {
        this.f8513a = kVar;
        this.f8514b = oVar;
    }

    public static h b(k kVar, o oVar) {
        return new a(kVar, oVar);
    }

    @Override // b.d.a.a.h
    public void a(Exception exc) {
        c.b(this.f8513a, this.f8514b, exc);
    }
}
