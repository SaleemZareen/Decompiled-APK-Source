package com.google.firebase.components;

import java.util.Map;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map.Entry f8086f;
    private final com.google.firebase.m.a g;

    private r(Map.Entry entry, com.google.firebase.m.a aVar) {
        this.f8086f = entry;
        this.g = aVar;
    }

    public static Runnable a(Map.Entry entry, com.google.firebase.m.a aVar) {
        return new r(entry, aVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        ((com.google.firebase.m.b) this.f8086f.getKey()).a(this.g);
    }
}
