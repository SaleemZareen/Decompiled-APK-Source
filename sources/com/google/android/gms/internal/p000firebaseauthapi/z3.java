package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class z3 implements r1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f6194c = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g9 f6195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r1 f6196b;

    public z3(g9 g9Var, r1 r1Var) {
        this.f6195a = g9Var;
        this.f6196b = r1Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((r1) w2.i(this.f6195a.y(), this.f6196b.b(bArr3, f6194c), r1.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e2) {
            throw new GeneralSecurityException("invalid ciphertext", e2);
        }
    }
}
