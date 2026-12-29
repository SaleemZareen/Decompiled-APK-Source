package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.p000firebaseauthapi.il;
import com.google.android.gms.internal.p000firebaseauthapi.jl;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jl<MessageType extends jl<MessageType, BuilderType>, BuilderType extends il<MessageType, BuilderType>> implements t {
    protected int zza = 0;

    public final byte[] a() {
        try {
            byte[] bArr = new byte[l()];
            km kmVarH = km.H(bArr);
            r(kmVarH);
            kmVarH.j();
            return bArr;
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    public final void b(OutputStream outputStream) throws IOException {
        km kmVarG = km.G(outputStream, km.F(l()));
        r(kmVarG);
        kmVarG.E();
    }

    int c() {
        throw null;
    }

    void d(int i) {
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t
    public final bm f() {
        try {
            xl xlVarB = bm.B(l());
            r(xlVarB.b());
            return xlVarB.a();
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }
}
