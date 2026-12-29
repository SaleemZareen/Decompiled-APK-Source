package org.apache.commons.logging;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: LogFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class g implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f12406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f12407b;

    g(String str, String str2) {
        this.f12406a = str;
        this.f12407b = str2;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return System.getProperty(this.f12406a, this.f12407b);
    }
}
