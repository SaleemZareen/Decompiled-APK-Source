package com.google.firebase.encoders.h;

import com.google.firebase.encoders.f;
import java.io.IOException;

/* JADX INFO: compiled from: JsonDataEncoderBuilder.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class c implements com.google.firebase.encoders.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f9068a = new c();

    private c() {
    }

    public static com.google.firebase.encoders.e b() {
        return f9068a;
    }

    @Override // com.google.firebase.encoders.e
    public void a(Object obj, Object obj2) throws IOException {
        ((f) obj2).f(((Boolean) obj).booleanValue());
    }
}
