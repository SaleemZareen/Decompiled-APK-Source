package org.apache.commons.logging;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: LogFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class c implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f12399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ ClassLoader f12400b;

    c(String str, ClassLoader classLoader) {
        this.f12399a = str;
        this.f12400b = classLoader;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return h.d(this.f12399a, this.f12400b);
    }
}
