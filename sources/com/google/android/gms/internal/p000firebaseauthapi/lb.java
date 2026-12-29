package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.sb;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class lb<T_WRAPPER extends sb<T_ENGINE>, T_ENGINE> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f5955c = Logger.getLogger(lb.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<Provider> f5956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final lb<mb, Cipher> f5957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final lb<rb, Mac> f5958f;
    public static final lb<ob, KeyAgreement> g;
    public static final lb<qb, KeyPairGenerator> h;
    public static final lb<pb, KeyFactory> i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T_WRAPPER f5959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Provider> f5960b = f5956d;

    static {
        if (cc.a()) {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 2; i2++) {
                String str = strArr[i2];
                Provider provider = Security.getProvider(str);
                if (provider != null) {
                    arrayList.add(provider);
                } else {
                    f5955c.logp(Level.INFO, "com.google.crypto.tink.subtle.EngineFactory", "toProviderList", String.format("Provider %s not available", str));
                }
            }
            f5956d = arrayList;
        } else {
            f5956d = new ArrayList();
        }
        f5957e = new lb<>(new mb());
        f5958f = new lb<>(new rb());
        g = new lb<>(new ob());
        h = new lb<>(new qb());
        i = new lb<>(new pb());
    }

    public lb(T_WRAPPER t_wrapper) {
        this.f5959a = t_wrapper;
    }

    public final T_ENGINE a(String str) throws GeneralSecurityException {
        Iterator<Provider> it = this.f5960b.iterator();
        while (it.hasNext()) {
            try {
                return (T_ENGINE) this.f5959a.a(str, it.next());
            } catch (Exception unused) {
            }
        }
        return (T_ENGINE) this.f5959a.a(str, null);
    }
}
