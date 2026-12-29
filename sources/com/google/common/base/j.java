package com.google.common.base;

import java.util.logging.Logger;

/* JADX INFO: compiled from: Platform.java */
/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: compiled from: Platform.java */
    private static final class b implements i {
        private b() {
        }
    }

    static {
        Logger.getLogger(j.class.getName());
        a();
    }

    private j() {
    }

    private static i a() {
        return new b();
    }

    static boolean b(String str) {
        return str == null || str.isEmpty();
    }
}
