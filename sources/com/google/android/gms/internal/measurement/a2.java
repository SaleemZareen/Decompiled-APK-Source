package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public enum a2 implements h6 {
    RADS(1),
    PROVISIONING(2);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6276f;

    a2(int i2) {
        this.f6276f = i2;
    }

    public static a2 a(int i2) {
        if (i2 == 1) {
            return RADS;
        }
        if (i2 != 2) {
            return null;
        }
        return PROVISIONING;
    }

    public static i6 g() {
        return z1.f6519a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + a2.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.f6276f + " name=" + name() + '>';
    }
}
