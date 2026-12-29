package org.apache.http.client;

import org.apache.http.ProtocolException;

/* JADX INFO: loaded from: classes2.dex */
public class RedirectException extends ProtocolException {
    private static final long serialVersionUID = 4418824536372559326L;

    public RedirectException() {
    }

    public RedirectException(String str) {
        super(str);
    }
}
