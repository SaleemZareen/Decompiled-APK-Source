package org.apache.commons.logging;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: LogFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class d implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ClassLoader f12401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f12402b;

    d(ClassLoader classLoader, String str) {
        this.f12401a = classLoader;
        this.f12402b = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        ClassLoader classLoader = this.f12401a;
        return classLoader != null ? classLoader.getResourceAsStream(this.f12402b) : ClassLoader.getSystemResourceAsStream(this.f12402b);
    }
}
