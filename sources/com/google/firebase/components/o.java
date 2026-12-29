package com.google.firebase.components;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class o implements com.google.firebase.o.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f8077a;

    private o(i iVar) {
        this.f8077a = iVar;
    }

    public static com.google.firebase.o.b a(i iVar) {
        return new o(iVar);
    }

    @Override // com.google.firebase.o.b
    public Object get() {
        i iVar = this.f8077a;
        n.b.e(iVar);
        return iVar;
    }
}
