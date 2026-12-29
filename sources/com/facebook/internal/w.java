package com.facebook.internal;

import java.util.EnumSet;

/* JADX INFO: compiled from: SmartLoginOption.java */
/* JADX INFO: loaded from: classes.dex */
public enum w {
    None(0),
    Enabled(1),
    RequireConfirm(2);

    public static final EnumSet<w> j = EnumSet.allOf(w.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3868f;

    w(long j2) {
        this.f3868f = j2;
    }

    public static EnumSet<w> g(long j2) {
        EnumSet<w> enumSetNoneOf = EnumSet.noneOf(w.class);
        for (w wVar : j) {
            if ((wVar.a() & j2) != 0) {
                enumSetNoneOf.add(wVar);
            }
        }
        return enumSetNoneOf;
    }

    public long a() {
        return this.f3868f;
    }
}
