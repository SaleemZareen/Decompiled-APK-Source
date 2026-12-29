package com.google.firebase.database.s.h0;

import com.google.firebase.database.s.o;

/* JADX INFO: compiled from: ParsedUrl.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f8811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.firebase.database.s.l f8812b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f8811a.equals(hVar.f8811a)) {
            return this.f8812b.equals(hVar.f8812b);
        }
        return false;
    }

    public int hashCode() {
        return (this.f8811a.hashCode() * 31) + this.f8812b.hashCode();
    }
}
