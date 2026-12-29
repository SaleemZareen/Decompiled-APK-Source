package com.google.android.gms.drive.metadata.internal;

import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.UserMetadata;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class s extends l<UserMetadata> {
    public s(String str, int i) {
        super(str, Arrays.asList(i(str, "permissionId"), i(str, "displayName"), i(str, "picture"), i(str, "isAuthenticatedUser"), i(str, "emailAddress")), Collections.emptyList(), 6000000);
    }

    private static String i(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(".");
        sb.append(str2);
        return sb.toString();
    }

    private final String j(String str) {
        return i(getName(), str);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final boolean g(DataHolder dataHolder, int i, int i2) {
        return dataHolder.d2(j("permissionId")) && !dataHolder.e2(j("permissionId"), i, i2);
    }

    @Override // com.google.android.gms.drive.metadata.c
    protected final /* synthetic */ Object h(DataHolder dataHolder, int i, int i2) {
        String strB2 = dataHolder.b2(j("permissionId"), i, i2);
        if (strB2 == null) {
            return null;
        }
        String strB3 = dataHolder.b2(j("displayName"), i, i2);
        String strB4 = dataHolder.b2(j("picture"), i, i2);
        Boolean boolValueOf = Boolean.valueOf(dataHolder.W1(j("isAuthenticatedUser"), i, i2));
        return new UserMetadata(strB2, strB3, strB4, boolValueOf.booleanValue(), dataHolder.b2(j("emailAddress"), i, i2));
    }
}
