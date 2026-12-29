package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* JADX INFO: loaded from: classes.dex */
final class r0 extends q0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f5335f;

    r0(Object obj) {
        this.f5335f = obj;
    }

    @Override // com.google.android.gms.internal.auth.q0
    public final Object a() {
        return this.f5335f;
    }

    @Override // com.google.android.gms.internal.auth.q0
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r0) {
            return this.f5335f.equals(((r0) obj).f5335f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5335f.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f5335f + ")";
    }
}
