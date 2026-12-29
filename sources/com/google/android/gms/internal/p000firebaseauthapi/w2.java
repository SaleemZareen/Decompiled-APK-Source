package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class w2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f6128a = Logger.getLogger(w2.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentMap<String, v2> f6129b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentMap<String, u2> f6130c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<String, Boolean> f6131d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ConcurrentMap<Class<?>, p2<?, ?>> f6132e;

    static {
        new ConcurrentHashMap();
        f6132e = new ConcurrentHashMap();
    }

    private w2() {
    }

    public static synchronized <KeyProtoT extends t> void a(d2<KeyProtoT> d2Var, boolean z) throws GeneralSecurityException {
        String strB = d2Var.b();
        o(strB, d2Var.getClass(), true);
        ConcurrentMap<String, v2> concurrentMap = f6129b;
        if (!concurrentMap.containsKey(strB)) {
            concurrentMap.put(strB, new s2(d2Var));
            f6130c.put(strB, new u2(d2Var));
        }
        f6131d.put(strB, Boolean.TRUE);
    }

    public static synchronized <KeyProtoT extends t, PublicKeyProtoT extends t> void b(r2<KeyProtoT, PublicKeyProtoT> r2Var, d2<PublicKeyProtoT> d2Var, boolean z) throws GeneralSecurityException {
        Class<?> clsZze;
        o("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", r2Var.getClass(), true);
        o("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", d2Var.getClass(), false);
        ConcurrentMap<String, v2> concurrentMap = f6129b;
        if (concurrentMap.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") && (clsZze = concurrentMap.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").zze()) != null && !clsZze.equals(d2Var.getClass())) {
            Logger logger = f6128a;
            Level level = Level.WARNING;
            StringBuilder sb = new StringBuilder(219);
            sb.append("Attempted overwrite of a registered key manager for key type ");
            sb.append("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
            sb.append(" with inconsistent public key type ");
            sb.append("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey");
            logger.logp(level, "com.google.crypto.tink.Registry", "registerAsymmetricKeyManagers", sb.toString());
            throw new GeneralSecurityException(String.format("public key manager corresponding to %s is already registered with %s, cannot be re-registered with %s", r2Var.getClass().getName(), clsZze.getName(), d2Var.getClass().getName()));
        }
        if (!concurrentMap.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey") || concurrentMap.get("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey").zze() == null) {
            concurrentMap.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new t2(r2Var, d2Var));
            f6130c.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new u2(r2Var));
        }
        ConcurrentMap<String, Boolean> concurrentMap2 = f6131d;
        concurrentMap2.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", Boolean.TRUE);
        if (!concurrentMap.containsKey("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
            concurrentMap.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new s2(d2Var));
        }
        concurrentMap2.put("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", Boolean.FALSE);
    }

    public static synchronized <B, P> void c(p2<B, P> p2Var) throws GeneralSecurityException {
        try {
            if (p2Var == null) {
                throw new IllegalArgumentException("wrapper must be non-null");
            }
            Class<P> clsZzb = p2Var.zzb();
            ConcurrentMap<Class<?>, p2<?, ?>> concurrentMap = f6132e;
            if (concurrentMap.containsKey(clsZzb)) {
                p2<?, ?> p2Var2 = concurrentMap.get(clsZzb);
                if (!p2Var.getClass().equals(p2Var2.getClass())) {
                    Logger logger = f6128a;
                    Level level = Level.WARNING;
                    String strValueOf = String.valueOf(clsZzb);
                    StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 56);
                    sb.append("Attempted overwrite of a registered SetWrapper for type ");
                    sb.append(strValueOf);
                    logger.logp(level, "com.google.crypto.tink.Registry", "registerPrimitiveWrapper", sb.toString());
                    throw new GeneralSecurityException(String.format("SetWrapper for primitive (%s) is already registered to be %s, cannot be re-registered with %s", clsZzb.getName(), p2Var2.getClass().getName(), p2Var.getClass().getName()));
                }
            }
            concurrentMap.put(clsZzb, p2Var);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static x1<?> d(String str) throws GeneralSecurityException {
        return n(str).zzb();
    }

    public static synchronized c9 e(g9 g9Var) throws GeneralSecurityException {
        x1<?> x1VarD;
        x1VarD = d(g9Var.y());
        if (!f6131d.get(g9Var.y()).booleanValue()) {
            String strValueOf = String.valueOf(g9Var.y());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
        }
        return x1VarD.a(g9Var.z());
    }

    public static synchronized t f(g9 g9Var) throws GeneralSecurityException {
        x1<?> x1VarD;
        x1VarD = d(g9Var.y());
        if (!f6131d.get(g9Var.y()).booleanValue()) {
            String strValueOf = String.valueOf(g9Var.y());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "newKey-operation not permitted for key type ".concat(strValueOf) : new String("newKey-operation not permitted for key type "));
        }
        return x1VarD.b(g9Var.z());
    }

    public static c9 g(String str, bm bmVar) throws GeneralSecurityException {
        x1 x1VarP = p(str, null);
        if (x1VarP instanceof q2) {
            return ((q2) x1VarP).g(bmVar);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48);
        sb.append("manager for key type ");
        sb.append(str);
        sb.append(" is not a PrivateKeyManager");
        throw new GeneralSecurityException(sb.toString());
    }

    public static <P> P h(String str, t tVar, Class<P> cls) throws GeneralSecurityException {
        return (P) p(str, cls).c(tVar);
    }

    public static <P> P i(String str, byte[] bArr, Class<P> cls) throws GeneralSecurityException {
        return (P) q(str, bm.t(bArr), cls);
    }

    @Deprecated
    public static <P> P j(c9 c9Var) throws GeneralSecurityException {
        return (P) q(c9Var.y(), c9Var.z(), null);
    }

    public static <P> P k(c9 c9Var, Class<P> cls) throws GeneralSecurityException {
        return (P) q(c9Var.y(), c9Var.z(), cls);
    }

    public static <B, P> P l(o2<B> o2Var, Class<P> cls) throws GeneralSecurityException {
        p2<?, ?> p2Var = f6132e.get(cls);
        if (p2Var == null) {
            String strValueOf = String.valueOf(o2Var.e().getName());
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "No wrapper found for ".concat(strValueOf) : new String("No wrapper found for "));
        }
        if (p2Var.zzc().equals(o2Var.e())) {
            return (P) p2Var.a(o2Var);
        }
        String strValueOf2 = String.valueOf(p2Var.zzc());
        String strValueOf3 = String.valueOf(o2Var.e());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf2).length() + 44 + String.valueOf(strValueOf3).length());
        sb.append("Wrong input primitive class, expected ");
        sb.append(strValueOf2);
        sb.append(", got ");
        sb.append(strValueOf3);
        throw new GeneralSecurityException(sb.toString());
    }

    public static Class<?> m(Class<?> cls) {
        p2<?, ?> p2Var = f6132e.get(cls);
        if (p2Var == null) {
            return null;
        }
        return p2Var.zzc();
    }

    private static synchronized v2 n(String str) throws GeneralSecurityException {
        ConcurrentMap<String, v2> concurrentMap;
        concurrentMap = f6129b;
        if (!concurrentMap.containsKey(str)) {
            String strValueOf = String.valueOf(str);
            throw new GeneralSecurityException(strValueOf.length() != 0 ? "No key manager found for key type ".concat(strValueOf) : new String("No key manager found for key type "));
        }
        return concurrentMap.get(str);
    }

    private static synchronized void o(String str, Class<?> cls, boolean z) throws GeneralSecurityException {
        ConcurrentMap<String, v2> concurrentMap = f6129b;
        if (concurrentMap.containsKey(str)) {
            v2 v2Var = concurrentMap.get(str);
            if (!v2Var.zzc().equals(cls)) {
                f6128a.logp(Level.WARNING, "com.google.crypto.tink.Registry", "ensureKeyManagerInsertable", str.length() != 0 ? "Attempted overwrite of a registered key manager for key type ".concat(str) : new String("Attempted overwrite of a registered key manager for key type "));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", str, v2Var.zzc().getName(), cls.getName()));
            }
            if (!z || f6131d.get(str).booleanValue()) {
            } else {
                throw new GeneralSecurityException(str.length() != 0 ? "New keys are already disallowed for key type ".concat(str) : new String("New keys are already disallowed for key type "));
            }
        }
    }

    private static <P> x1<P> p(String str, Class<P> cls) throws GeneralSecurityException {
        v2 v2VarN = n(str);
        if (cls == null) {
            return (x1<P>) v2VarN.zzb();
        }
        if (v2VarN.zzd().contains(cls)) {
            return v2VarN.zza(cls);
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(v2VarN.zzc());
        Set<Class<?>> setZzd = v2VarN.zzd();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Class<?> cls2 : setZzd) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(cls2.getCanonicalName());
            z = false;
        }
        String string = sb.toString();
        int length = String.valueOf(name).length();
        StringBuilder sb2 = new StringBuilder(length + 77 + String.valueOf(strValueOf).length() + String.valueOf(string).length());
        sb2.append("Primitive type ");
        sb2.append(name);
        sb2.append(" not supported by key manager of type ");
        sb2.append(strValueOf);
        sb2.append(", supported primitives: ");
        sb2.append(string);
        throw new GeneralSecurityException(sb2.toString());
    }

    private static <P> P q(String str, bm bmVar, Class<P> cls) throws GeneralSecurityException {
        return (P) p(str, cls).d(bmVar);
    }
}
