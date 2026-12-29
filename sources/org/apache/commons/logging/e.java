package org.apache.commons.logging;

import java.io.IOException;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: LogFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class e implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ClassLoader f12403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f12404b;

    e(ClassLoader classLoader, String str) {
        this.f12403a = classLoader;
        this.f12404b = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            ClassLoader classLoader = this.f12403a;
            return classLoader != null ? classLoader.getResources(this.f12404b) : ClassLoader.getSystemResources(this.f12404b);
        } catch (IOException e2) {
            if (h.w()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Exception while trying to find configuration file ");
                stringBuffer.append(this.f12404b);
                stringBuffer.append(":");
                stringBuffer.append(e2.getMessage());
                h.y(stringBuffer.toString());
            }
            return null;
        } catch (NoSuchMethodError unused) {
            return null;
        }
    }
}
