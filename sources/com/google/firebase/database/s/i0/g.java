package com.google.firebase.database.s.i0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EventRaiser.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.database.s.k f8850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.database.t.c f8851b;

    /* JADX INFO: compiled from: EventRaiser.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f8852f;

        a(ArrayList arrayList) {
            this.f8852f = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (e eVar : this.f8852f) {
                if (g.this.f8851b.f()) {
                    g.this.f8851b.b("Raising " + eVar.toString(), new Object[0]);
                }
                eVar.a();
            }
        }
    }

    public g(com.google.firebase.database.s.g gVar) {
        this.f8850a = gVar.l();
        this.f8851b = gVar.n("EventRaiser");
    }

    public void b(List<? extends e> list) {
        if (this.f8851b.f()) {
            this.f8851b.b("Raising " + list.size() + " event(s)", new Object[0]);
        }
        this.f8850a.b(new a(new ArrayList(list)));
    }
}
