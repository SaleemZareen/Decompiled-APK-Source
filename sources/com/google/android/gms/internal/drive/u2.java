package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.u2;
import com.google.android.gms.internal.drive.v2;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class u2<MessageType extends u2<MessageType, BuilderType>, BuilderType extends v2<MessageType, BuilderType>> implements d5 {
    private static boolean zznf = false;
    protected int zzne = 0;

    public final byte[] b() {
        try {
            byte[] bArr = new byte[g()];
            zzjr zzjrVarI = zzjr.I(bArr);
            e(zzjrVarI);
            zzjrVarI.Y();
            return bArr;
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "byte array".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    @Override // com.google.android.gms.internal.drive.d5
    public final a3 c() {
        try {
            f3 f3VarT = a3.t(g());
            e(f3VarT.b());
            return f3VarT.a();
        } catch (IOException e2) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "ByteString".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e2);
        }
    }

    int f() {
        throw new UnsupportedOperationException();
    }

    void i(int i) {
        throw new UnsupportedOperationException();
    }
}
