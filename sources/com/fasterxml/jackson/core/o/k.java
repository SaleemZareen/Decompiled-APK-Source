package com.fasterxml.jackson.core.o;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: VersionUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    static {
        Pattern.compile("[-_./;:]");
    }

    public static final void a() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }
}
