package com.google.firebase.j;

import android.net.Uri;
import com.google.android.gms.common.util.i;
import com.google.firebase.dynamiclinks.internal.DynamicLinkData;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DynamicLinkData f9257a;

    public c(DynamicLinkData dynamicLinkData) {
        if (dynamicLinkData == null) {
            this.f9257a = null;
            return;
        }
        if (dynamicLinkData.W1() == 0) {
            dynamicLinkData.X1(i.d().a());
        }
        this.f9257a = dynamicLinkData;
    }

    public Uri a() {
        String strY1;
        DynamicLinkData dynamicLinkData = this.f9257a;
        if (dynamicLinkData == null || (strY1 = dynamicLinkData.Y1()) == null) {
            return null;
        }
        return Uri.parse(strY1);
    }
}
