package com.google.android.gms.internal.p000firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class ib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ECPrivateKey f5906a;

    public ib(ECPrivateKey eCPrivateKey) {
        this.f5906a = eCPrivateKey;
    }

    public final byte[] a(byte[] bArr, String str, byte[] bArr2, byte[] bArr3, int i, int i2) throws GeneralSecurityException {
        ECPoint eCPoint;
        boolean z;
        ECParameterSpec params = this.f5906a.getParams();
        EllipticCurve curve = params.getCurve();
        int iC = jb.c(curve);
        int i3 = i2 - 1;
        int i4 = 1;
        if (i3 == 0) {
            int length = bArr.length;
            if (length != iC + iC + 1) {
                throw new GeneralSecurityException("invalid point size");
            }
            if (bArr[0] != 4) {
                throw new GeneralSecurityException("invalid point format");
            }
            int i5 = iC + 1;
            eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 1, i5)), new BigInteger(1, Arrays.copyOfRange(bArr, i5, length)));
            jb.a(eCPoint, curve);
        } else if (i3 != 2) {
            BigInteger bigIntegerB = jb.b(curve);
            int length2 = bArr.length;
            if (length2 != iC + 1) {
                throw new GeneralSecurityException("compressed point has wrong length");
            }
            byte b2 = bArr[0];
            if (b2 == 2) {
                z = false;
            } else {
                if (b2 != 3) {
                    throw new GeneralSecurityException("invalid format");
                }
                z = true;
            }
            BigInteger bigInteger = new BigInteger(1, Arrays.copyOfRange(bArr, 1, length2));
            if (bigInteger.signum() == -1 || bigInteger.compareTo(bigIntegerB) >= 0) {
                throw new GeneralSecurityException("x is out of range");
            }
            eCPoint = new ECPoint(bigInteger, jb.d(bigInteger, z, curve));
        } else {
            int length3 = bArr.length;
            if (length3 != iC + iC) {
                throw new GeneralSecurityException("invalid point size");
            }
            eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 0, iC)), new BigInteger(1, Arrays.copyOfRange(bArr, iC, length3)));
            jb.a(eCPoint, curve);
        }
        ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(eCPoint, params);
        lb<pb, KeyFactory> lbVar = lb.i;
        ECPublicKey eCPublicKey = (ECPublicKey) lbVar.a("EC").generatePublic(eCPublicKeySpec);
        ECPrivateKey eCPrivateKey = this.f5906a;
        try {
            ECParameterSpec params2 = eCPublicKey.getParams();
            ECParameterSpec params3 = eCPrivateKey.getParams();
            if (!params2.getCurve().equals(params3.getCurve()) || !params2.getGenerator().equals(params3.getGenerator()) || !params2.getOrder().equals(params3.getOrder()) || params2.getCofactor() != params3.getCofactor()) {
                throw new GeneralSecurityException("invalid public key spec");
            }
            ECPoint w = eCPublicKey.getW();
            jb.a(w, eCPrivateKey.getParams().getCurve());
            PublicKey publicKeyGeneratePublic = lbVar.a("EC").generatePublic(new ECPublicKeySpec(w, eCPrivateKey.getParams()));
            KeyAgreement keyAgreementA = lb.g.a("ECDH");
            keyAgreementA.init(eCPrivateKey);
            try {
                keyAgreementA.doPhase(publicKeyGeneratePublic, true);
                byte[] bArrGenerateSecret = keyAgreementA.generateSecret();
                EllipticCurve curve2 = eCPrivateKey.getParams().getCurve();
                BigInteger bigInteger2 = new BigInteger(1, bArrGenerateSecret);
                if (bigInteger2.signum() == -1 || bigInteger2.compareTo(jb.b(curve2)) >= 0) {
                    throw new GeneralSecurityException("shared secret is out of range");
                }
                jb.d(bigInteger2, true, curve2);
                byte[] bArrB = ab.b(bArr, bArrGenerateSecret);
                Mac macA = lb.f5958f.a(str);
                if (i > macA.getMacLength() * 255) {
                    throw new GeneralSecurityException("size too large");
                }
                if (bArr2 == null || bArr2.length == 0) {
                    macA.init(new SecretKeySpec(new byte[macA.getMacLength()], str));
                } else {
                    macA.init(new SecretKeySpec(bArr2, str));
                }
                byte[] bArr4 = new byte[i];
                macA.init(new SecretKeySpec(macA.doFinal(bArrB), str));
                byte[] bArrDoFinal = new byte[0];
                int i6 = 0;
                while (true) {
                    macA.update(bArrDoFinal);
                    macA.update((byte[]) null);
                    macA.update((byte) i4);
                    bArrDoFinal = macA.doFinal();
                    int length4 = bArrDoFinal.length;
                    int i7 = i6 + length4;
                    if (i7 >= i) {
                        System.arraycopy(bArrDoFinal, 0, bArr4, i6, i - i6);
                        return bArr4;
                    }
                    System.arraycopy(bArrDoFinal, 0, bArr4, i6, length4);
                    i4++;
                    i6 = i7;
                }
            } catch (IllegalStateException e2) {
                throw new GeneralSecurityException(e2.toString());
            }
        } catch (IllegalArgumentException | NullPointerException e3) {
            throw new GeneralSecurityException(e3.toString());
        }
    }
}
