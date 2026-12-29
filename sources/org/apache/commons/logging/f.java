package org.apache.commons.logging;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.PrivilegedAction;
import java.util.Properties;

/* JADX INFO: compiled from: LogFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class f implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ URL f12405a;

    f(URL url) {
        this.f12405a = url;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.security.PrivilegedAction
    public Object run() throws Throwable {
        Throwable th;
        InputStream inputStream;
        StringBuffer stringBuffer;
        InputStream inputStream2 = null;
        try {
            try {
                URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(this.f12405a.openConnection());
                uRLConnection.setUseCaches(false);
                inputStream = uRLConnection.getInputStream();
                if (inputStream == null) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            if (h.w()) {
                                stringBuffer = new StringBuffer();
                                stringBuffer.append("Unable to close stream for URL ");
                                stringBuffer.append(this.f12405a);
                                h.y(stringBuffer.toString());
                            }
                        }
                    }
                    return null;
                }
                try {
                    Properties properties = new Properties();
                    properties.load(inputStream);
                    inputStream.close();
                    return properties;
                } catch (IOException unused2) {
                    if (h.w()) {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Unable to read URL ");
                        stringBuffer2.append(this.f12405a);
                        h.y(stringBuffer2.toString());
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused3) {
                            if (h.w()) {
                                stringBuffer = new StringBuffer();
                                stringBuffer.append("Unable to close stream for URL ");
                                stringBuffer.append(this.f12405a);
                                h.y(stringBuffer.toString());
                            }
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        inputStream2.close();
                    } catch (IOException unused4) {
                        if (h.w()) {
                            StringBuffer stringBuffer3 = new StringBuffer();
                            stringBuffer3.append("Unable to close stream for URL ");
                            stringBuffer3.append(this.f12405a);
                            h.y(stringBuffer3.toString());
                        }
                    }
                }
                throw th;
            }
        } catch (IOException unused5) {
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
                inputStream2.close();
            }
            throw th;
        }
    }
}
