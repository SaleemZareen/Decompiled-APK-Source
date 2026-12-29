package com.google.android.gms.internal.clearcut;

import java.io.IOException;
import me.zhanghai.android.materialprogressbar.R;

/* JADX INFO: loaded from: classes.dex */
public final class zzft extends IOException {
    zzft(int i, int i2) {
        StringBuilder sb = new StringBuilder(R.styleable.AppCompatTheme_textColorAlertDialogListItem);
        sb.append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ");
        sb.append(i);
        sb.append(" limit ");
        sb.append(i2);
        sb.append(").");
        super(sb.toString());
    }
}
