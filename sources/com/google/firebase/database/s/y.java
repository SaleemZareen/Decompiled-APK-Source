package com.google.firebase.database.s;

/* JADX INFO: compiled from: UserWriteRecord.java */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f8972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.database.u.n f8973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f8974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8975e;

    public y(long j, l lVar, com.google.firebase.database.u.n nVar, boolean z) {
        this.f8971a = j;
        this.f8972b = lVar;
        this.f8973c = nVar;
        this.f8974d = null;
        this.f8975e = z;
    }

    public b a() {
        b bVar = this.f8974d;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException("Can't access merge when write is an overwrite!");
    }

    public com.google.firebase.database.u.n b() {
        com.google.firebase.database.u.n nVar = this.f8973c;
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalArgumentException("Can't access overwrite when write is a merge!");
    }

    public l c() {
        return this.f8972b;
    }

    public long d() {
        return this.f8971a;
    }

    public boolean e() {
        return this.f8973c != null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y.class != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f8971a != yVar.f8971a || !this.f8972b.equals(yVar.f8972b) || this.f8975e != yVar.f8975e) {
            return false;
        }
        com.google.firebase.database.u.n nVar = this.f8973c;
        if (nVar == null ? yVar.f8973c != null : !nVar.equals(yVar.f8973c)) {
            return false;
        }
        b bVar = this.f8974d;
        b bVar2 = yVar.f8974d;
        return bVar == null ? bVar2 == null : bVar.equals(bVar2);
    }

    public boolean f() {
        return this.f8975e;
    }

    public int hashCode() {
        int iHashCode = ((((Long.valueOf(this.f8971a).hashCode() * 31) + Boolean.valueOf(this.f8975e).hashCode()) * 31) + this.f8972b.hashCode()) * 31;
        com.google.firebase.database.u.n nVar = this.f8973c;
        int iHashCode2 = (iHashCode + (nVar != null ? nVar.hashCode() : 0)) * 31;
        b bVar = this.f8974d;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "UserWriteRecord{id=" + this.f8971a + " path=" + this.f8972b + " visible=" + this.f8975e + " overwrite=" + this.f8973c + " merge=" + this.f8974d + "}";
    }

    public y(long j, l lVar, b bVar) {
        this.f8971a = j;
        this.f8972b = lVar;
        this.f8973c = null;
        this.f8974d = bVar;
        this.f8975e = true;
    }
}
