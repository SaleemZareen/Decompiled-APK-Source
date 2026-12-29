package com.google.firebase.components;

/* JADX INFO: compiled from: ComponentDiscovery.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements com.google.firebase.o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8059a;

    private f(String str) {
        this.f8059a = str;
    }

    public static com.google.firebase.o.b a(String str) {
        return new f(str);
    }

    @Override // com.google.firebase.o.b
    public Object get() {
        return g.c(this.f8059a);
    }
}
