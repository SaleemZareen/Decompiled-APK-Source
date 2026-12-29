package com.fasterxml.jackson.core.o;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: InternCache.java */
/* JADX INFO: loaded from: classes.dex */
public final class f extends ConcurrentHashMap<String, String> {
    public static final f g = new f();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f4330f;

    private f() {
        super(180, 0.8f, 4);
        this.f4330f = new Object();
    }

    public String a(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f4330f) {
                if (size() >= 180) {
                    clear();
                }
            }
        }
        String strIntern = str.intern();
        put(strIntern, strIntern);
        return strIntern;
    }
}
