package com.google.firebase.database.s.i0.m;

import com.google.firebase.database.s.h0.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ChildChangeAccumulator.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<com.google.firebase.database.u.b, com.google.firebase.database.s.i0.c> f8880a = new HashMap();

    public List<com.google.firebase.database.s.i0.c> a() {
        return new ArrayList(this.f8880a.values());
    }

    public void b(com.google.firebase.database.s.i0.c cVar) {
        com.google.firebase.database.s.i0.e.a aVarJ = cVar.j();
        com.google.firebase.database.u.b bVarI = cVar.i();
        com.google.firebase.database.s.i0.e.a aVar = com.google.firebase.database.s.i0.e.a.CHILD_ADDED;
        l.g(aVarJ == aVar || aVarJ == com.google.firebase.database.s.i0.e.a.CHILD_CHANGED || aVarJ == com.google.firebase.database.s.i0.e.a.CHILD_REMOVED, "Only child changes supported for tracking");
        l.f(true ^ cVar.i().H());
        if (!this.f8880a.containsKey(bVarI)) {
            this.f8880a.put(cVar.i(), cVar);
            return;
        }
        com.google.firebase.database.s.i0.c cVar2 = this.f8880a.get(bVarI);
        com.google.firebase.database.s.i0.e.a aVarJ2 = cVar2.j();
        if (aVarJ == aVar && aVarJ2 == com.google.firebase.database.s.i0.e.a.CHILD_REMOVED) {
            this.f8880a.put(cVar.i(), com.google.firebase.database.s.i0.c.d(bVarI, cVar.k(), cVar2.k()));
            return;
        }
        com.google.firebase.database.s.i0.e.a aVar2 = com.google.firebase.database.s.i0.e.a.CHILD_REMOVED;
        if (aVarJ == aVar2 && aVarJ2 == aVar) {
            this.f8880a.remove(bVarI);
            return;
        }
        if (aVarJ == aVar2 && aVarJ2 == com.google.firebase.database.s.i0.e.a.CHILD_CHANGED) {
            this.f8880a.put(bVarI, com.google.firebase.database.s.i0.c.g(bVarI, cVar2.l()));
            return;
        }
        com.google.firebase.database.s.i0.e.a aVar3 = com.google.firebase.database.s.i0.e.a.CHILD_CHANGED;
        if (aVarJ == aVar3 && aVarJ2 == aVar) {
            this.f8880a.put(bVarI, com.google.firebase.database.s.i0.c.b(bVarI, cVar.k()));
            return;
        }
        if (aVarJ == aVar3 && aVarJ2 == aVar3) {
            this.f8880a.put(bVarI, com.google.firebase.database.s.i0.c.d(bVarI, cVar.k(), cVar2.l()));
            return;
        }
        throw new IllegalStateException("Illegal combination of changes: " + cVar + " occurred after " + cVar2);
    }
}
