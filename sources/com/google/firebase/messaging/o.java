package com.google.firebase.messaging;

import android.content.Intent;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Intent f9302b;

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    static class a implements com.google.firebase.encoders.c<o> {
        a() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o oVar, com.google.firebase.encoders.d dVar) throws EncodingException, IOException {
            Intent intentB = oVar.b();
            dVar.a("ttl", s.q(intentB));
            dVar.g("event", oVar.a());
            dVar.g("instanceId", s.e());
            dVar.a("priority", s.n(intentB));
            dVar.g("packageName", s.m());
            dVar.g("sdkPlatform", "ANDROID");
            dVar.g("messageType", s.k(intentB));
            String strG = s.g(intentB);
            if (strG != null) {
                dVar.g("messageId", strG);
            }
            String strP = s.p(intentB);
            if (strP != null) {
                dVar.g("topic", strP);
            }
            String strB = s.b(intentB);
            if (strB != null) {
                dVar.g("collapseKey", strB);
            }
            if (s.h(intentB) != null) {
                dVar.g("analyticsLabel", s.h(intentB));
            }
            if (s.d(intentB) != null) {
                dVar.g("composerLabel", s.d(intentB));
            }
            String strO = s.o();
            if (strO != null) {
                dVar.g("projectNumber", strO);
            }
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f9303a;

        b(o oVar) {
            com.google.android.gms.common.internal.p.k(oVar);
            this.f9303a = oVar;
        }

        o a() {
            return this.f9303a;
        }
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@21.0.1 */
    static final class c implements com.google.firebase.encoders.c<b> {
        c() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(b bVar, com.google.firebase.encoders.d dVar) throws EncodingException, IOException {
            dVar.g("messaging_client_event", bVar.a());
        }
    }

    o(String str, Intent intent) {
        com.google.android.gms.common.internal.p.h("MESSAGE_DELIVERED", "evenType must be non-null");
        this.f9301a = "MESSAGE_DELIVERED";
        com.google.android.gms.common.internal.p.l(intent, "intent must be non-null");
        this.f9302b = intent;
    }

    String a() {
        return this.f9301a;
    }

    Intent b() {
        return this.f9302b;
    }
}
