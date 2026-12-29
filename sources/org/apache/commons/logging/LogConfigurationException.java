package org.apache.commons.logging;

/* JADX INFO: loaded from: classes2.dex */
public class LogConfigurationException extends RuntimeException {
    private static final long serialVersionUID = 8486587136871052495L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Throwable f12398f;

    public LogConfigurationException() {
        this.f12398f = null;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f12398f;
    }

    public LogConfigurationException(Throwable th) {
        this(th == null ? null : th.toString(), th);
    }

    public LogConfigurationException(String str, Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(" (Caused by ");
        stringBuffer.append(th);
        stringBuffer.append(")");
        super(stringBuffer.toString());
        this.f12398f = null;
        this.f12398f = th;
    }
}
