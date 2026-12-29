package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.c6;
import com.google.android.gms.internal.measurement.f6;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
public class c6<MessageType extends f6<MessageType, BuilderType>, BuilderType extends c6<MessageType, BuilderType>> extends p4<MessageType, BuilderType> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MessageType f6297f;
    protected MessageType g;
    protected boolean h = false;

    protected c6(MessageType messagetype) {
        this.f6297f = messagetype;
        this.g = (MessageType) messagetype.v(4, null, null);
    }

    private static final void m(MessageType messagetype, MessageType messagetype2) {
        q7.a().b(messagetype.getClass()).e(messagetype, messagetype2);
    }

    @Override // com.google.android.gms.internal.measurement.i7
    public final /* bridge */ /* synthetic */ h7 e() {
        return this.f6297f;
    }

    @Override // com.google.android.gms.internal.measurement.p4
    public final /* bridge */ /* synthetic */ p4 h(byte[] bArr, int i, int i2) throws zzic {
        r(bArr, 0, i2, s5.a());
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.p4
    public final /* bridge */ /* synthetic */ p4 k(byte[] bArr, int i, int i2, s5 s5Var) throws zzic {
        r(bArr, 0, i2, s5Var);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.p4
    protected final /* bridge */ /* synthetic */ p4 l(q4 q4Var) {
        q((f6) q4Var);
        return this;
    }

    public final MessageType p() {
        MessageType messagetype = (MessageType) K1();
        boolean z = true;
        byte bByteValue = ((Byte) messagetype.v(1, null, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                z = false;
            } else {
                boolean zC = q7.a().b(messagetype.getClass()).c(messagetype);
                messagetype.v(2, true != zC ? null : messagetype, null);
                z = zC;
            }
        }
        if (z) {
            return messagetype;
        }
        throw new zzjv(messagetype);
    }

    public final BuilderType q(MessageType messagetype) {
        if (this.h) {
            s();
            this.h = false;
        }
        m(this.g, messagetype);
        return this;
    }

    public final BuilderType r(byte[] bArr, int i, int i2, s5 s5Var) throws zzic {
        if (this.h) {
            s();
            this.h = false;
        }
        try {
            q7.a().b(this.g.getClass()).f(this.g, bArr, 0, i2, new t4(s5Var));
            return this;
        } catch (zzic e2) {
            throw e2;
        } catch (IOException e3) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e3);
        } catch (IndexOutOfBoundsException unused) {
            throw zzic.a();
        }
    }

    protected void s() {
        MessageType messagetype = (MessageType) this.g.v(4, null, null);
        m(messagetype, this.g);
        this.g = messagetype;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final BuilderType clone() {
        BuilderType buildertype = (BuilderType) this.f6297f.v(5, null, null);
        buildertype.q(K1());
        return buildertype;
    }

    @Override // com.google.android.gms.internal.measurement.g7
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public MessageType K1() {
        if (this.h) {
            return this.g;
        }
        MessageType messagetype = this.g;
        q7.a().b(messagetype.getClass()).b(messagetype);
        this.h = true;
        return this.g;
    }
}
