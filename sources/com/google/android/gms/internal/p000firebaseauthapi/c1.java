package com.google.android.gms.internal.p000firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
abstract class c1 extends na<String> {
    final CharSequence h;
    int i = 0;
    int j;

    protected c1(p1 p1Var, CharSequence charSequence) {
        hf unused = p1Var.f6030a;
        this.j = Integer.MAX_VALUE;
        this.h = charSequence;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.na
    protected final /* bridge */ /* synthetic */ String e() {
        int iH;
        int i = this.i;
        while (true) {
            int i2 = this.i;
            if (i2 == -1) {
                f();
                return null;
            }
            int iG = g(i2);
            if (iG == -1) {
                iG = this.h.length();
                this.i = -1;
                iH = -1;
            } else {
                iH = h(iG);
                this.i = iH;
            }
            if (iH != i) {
                if (i < iG) {
                    this.h.charAt(i);
                }
                if (i < iG) {
                    this.h.charAt(iG - 1);
                }
                int i3 = this.j;
                if (i3 == 1) {
                    iG = this.h.length();
                    this.i = -1;
                    if (iG > i) {
                        this.h.charAt(iG - 1);
                    }
                } else {
                    this.j = i3 - 1;
                }
                return this.h.subSequence(i, iG).toString();
            }
            int i4 = iH + 1;
            this.i = i4;
            if (i4 > this.h.length()) {
                this.i = -1;
            }
        }
    }

    abstract int g(int i);

    abstract int h(int i);
}
