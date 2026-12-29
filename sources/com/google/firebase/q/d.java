package com.google.firebase.q;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: GlobalLibraryVersionRegistrar.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f9504b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<f> f9505a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar = f9504b;
        if (dVar == null) {
            synchronized (d.class) {
                dVar = f9504b;
                if (dVar == null) {
                    dVar = new d();
                    f9504b = dVar;
                }
            }
        }
        return dVar;
    }

    Set<f> b() {
        Set<f> setUnmodifiableSet;
        synchronized (this.f9505a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f9505a);
        }
        return setUnmodifiableSet;
    }
}
