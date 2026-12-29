package com.fasterxml.jackson.core.m;

import com.fasterxml.jackson.core.JsonParseException;
import java.util.HashSet;

/* JADX INFO: compiled from: DupDetector.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f4282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f4283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f4284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected HashSet<String> f4285d;

    private b(Object obj) {
        this.f4282a = obj;
    }

    public static b e(com.fasterxml.jackson.core.c cVar) {
        return new b(cVar);
    }

    public static b f(com.fasterxml.jackson.core.e eVar) {
        return new b(eVar);
    }

    public b a() {
        return new b(this.f4282a);
    }

    public Object b() {
        return this.f4282a;
    }

    public boolean c(String str) throws JsonParseException {
        String str2 = this.f4283b;
        if (str2 == null) {
            this.f4283b = str;
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        String str3 = this.f4284c;
        if (str3 == null) {
            this.f4284c = str;
            return false;
        }
        if (str.equals(str3)) {
            return true;
        }
        if (this.f4285d == null) {
            HashSet<String> hashSet = new HashSet<>(16);
            this.f4285d = hashSet;
            hashSet.add(this.f4283b);
            this.f4285d.add(this.f4284c);
        }
        return !this.f4285d.add(str);
    }

    public void d() {
        this.f4283b = null;
        this.f4284c = null;
        this.f4285d = null;
    }
}
