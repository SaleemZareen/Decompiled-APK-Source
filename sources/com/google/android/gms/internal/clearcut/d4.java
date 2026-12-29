package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes.dex */
final class d4 extends IllegalArgumentException {
    d4(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unpaired surrogate at index ");
        sb.append(i);
        sb.append(" of ");
        sb.append(i2);
        super(sb.toString());
    }
}
