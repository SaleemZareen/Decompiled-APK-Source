package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class zzco extends IOException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i2 f5563f;

    public zzco(String str) {
        super(str);
    }

    static zzco a() {
        return new zzco("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static zzco b() {
        return new zzco("Protocol message contained an invalid tag (zero).");
    }

    static zzcp c() {
        return new zzcp("Protocol message tag had invalid wire type.");
    }

    static zzco d() {
        return new zzco("Failed to parse the message.");
    }

    static zzco e() {
        return new zzco("Protocol message had invalid UTF-8.");
    }

    public final zzco f(i2 i2Var) {
        this.f5563f = i2Var;
        return this;
    }
}
