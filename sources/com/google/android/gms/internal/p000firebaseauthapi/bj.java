package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.b;
import com.google.android.gms.common.j.a;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class bj extends eh {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ej f5768d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(ej ejVar, eh ehVar, String str) {
        super(ehVar);
        this.f5768d = ejVar;
        this.f5767c = str;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.eh
    public final void h(String str) {
        ej.f5838d.a("onCodeSent", new Object[0]);
        dj djVar = (dj) this.f5768d.f5841c.get(this.f5767c);
        if (djVar == null) {
            return;
        }
        Iterator<eh> it = djVar.f5808b.iterator();
        while (it.hasNext()) {
            it.next().h(str);
        }
        djVar.g = true;
        djVar.f5810d = str;
        if (djVar.f5807a <= 0) {
            this.f5768d.g(this.f5767c);
        } else if (!djVar.f5809c) {
            this.f5768d.o(this.f5767c);
        } else {
            if (q1.b(djVar.f5811e)) {
                return;
            }
            ej.j(this.f5768d, this.f5767c);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.eh
    public final void k(Status status) {
        a aVar = ej.f5838d;
        String statusCodeString = b.getStatusCodeString(status.X1());
        String strY1 = status.Y1();
        StringBuilder sb = new StringBuilder(String.valueOf(statusCodeString).length() + 39 + String.valueOf(strY1).length());
        sb.append("SMS verification code request failed: ");
        sb.append(statusCodeString);
        sb.append(" ");
        sb.append(strY1);
        aVar.c(sb.toString(), new Object[0]);
        dj djVar = (dj) this.f5768d.f5841c.get(this.f5767c);
        if (djVar == null) {
            return;
        }
        Iterator<eh> it = djVar.f5808b.iterator();
        while (it.hasNext()) {
            it.next().k(status);
        }
        this.f5768d.e(this.f5767c);
    }
}
