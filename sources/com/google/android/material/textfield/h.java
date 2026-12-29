package com.google.android.material.textfield;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: NoEndIconDelegate.java */
/* JADX INFO: loaded from: classes.dex */
class h extends e {
    h(TextInputLayout textInputLayout) {
        super(textInputLayout);
    }

    @Override // com.google.android.material.textfield.e
    void a() {
        this.f7656a.setEndIconOnClickListener(null);
        this.f7656a.setEndIconDrawable((Drawable) null);
        this.f7656a.setEndIconContentDescription((CharSequence) null);
    }
}
