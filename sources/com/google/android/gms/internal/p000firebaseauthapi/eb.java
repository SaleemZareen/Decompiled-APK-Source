package com.google.android.gms.internal.p000firebaseauthapi;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.AEADBadTagException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class eb implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cb f5824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cb f5825b;

    public eb(byte[] bArr) throws InvalidKeyException {
        this.f5824a = c(bArr, 1);
        this.f5825b = c(bArr, 0);
    }

    private final byte[] d(ByteBuffer byteBuffer, byte[] bArr) throws GeneralSecurityException {
        if (byteBuffer.remaining() < this.f5824a.c() + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        int iPosition = byteBuffer.position();
        byte[] bArr2 = new byte[16];
        byteBuffer.position(byteBuffer.limit() - 16);
        byteBuffer.get(bArr2);
        byteBuffer.position(iPosition);
        byteBuffer.limit(byteBuffer.limit() - 16);
        byte[] bArr3 = new byte[this.f5824a.c()];
        byteBuffer.get(bArr3);
        try {
            byte[] bArr4 = new byte[32];
            this.f5825b.e(bArr3, 0).get(bArr4);
            int length = bArr.length;
            int i = length & 15;
            int i2 = i == 0 ? length : (length + 16) - i;
            int iRemaining = byteBuffer.remaining();
            int i3 = iRemaining % 16;
            int i4 = (i3 == 0 ? iRemaining : (iRemaining + 16) - i3) + i2;
            ByteBuffer byteBufferOrder = ByteBuffer.allocate(i4 + 16).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put(bArr);
            byteBufferOrder.position(i2);
            byteBufferOrder.put(byteBuffer);
            byteBufferOrder.position(i4);
            byteBufferOrder.putLong(length);
            byteBufferOrder.putLong(iRemaining);
            if (!ab.a(vb.a(bArr4, byteBufferOrder.array()), bArr2)) {
                throw new GeneralSecurityException("invalid MAC");
            }
            byteBuffer.position(iPosition);
            return this.f5824a.d(byteBuffer);
        } catch (GeneralSecurityException e2) {
            throw new AEADBadTagException(e2.toString());
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return d(ByteBuffer.wrap(bArr), bArr2);
    }

    abstract cb c(byte[] bArr, int i) throws InvalidKeyException;
}
