package com.google.gson.v.o;

import com.google.gson.v.e;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: ReflectionAccessor.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f9725a;

    static {
        f9725a = e.c() < 9 ? new a() : new c();
    }

    public static b a() {
        return f9725a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
