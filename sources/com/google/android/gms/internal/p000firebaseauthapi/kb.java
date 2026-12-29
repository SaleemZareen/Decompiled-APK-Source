package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class kb implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ub f5933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j2 f5934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5935c;

    public kb(ub ubVar, j2 j2Var, int i) {
        this.f5933a = ubVar;
        this.f5934b = j2Var;
        this.f5935c = i;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i = this.f5935c;
        if (length < i) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, length - i);
        this.f5934b.a(Arrays.copyOfRange(bArr, length - this.f5935c, length), ab.b(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f5933a.a(bArrCopyOfRange);
    }
}
