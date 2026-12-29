package com.facebook.login;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import com.facebook.FacebookException;
import com.facebook.internal.v;
import com.facebook.internal.x;

/* JADX INFO: loaded from: classes.dex */
abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {
    NativeAppLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
    }

    private String n(Bundle bundle) {
        String string = bundle.getString("error");
        return string == null ? bundle.getString("error_type") : string;
    }

    private String o(Bundle bundle) {
        String string = bundle.getString("error_message");
        return string == null ? bundle.getString("error_description") : string;
    }

    private LoginClient.Result p(LoginClient.Request request, Intent intent) {
        Bundle extras = intent.getExtras();
        String strN = n(extras);
        String string = extras.get("error_code") != null ? extras.get("error_code").toString() : null;
        return "CONNECTION_FAILURE".equals(string) ? LoginClient.Result.c(request, strN, o(extras), string) : LoginClient.Result.a(request, strN);
    }

    private LoginClient.Result q(LoginClient.Request request, Intent intent) {
        Bundle extras = intent.getExtras();
        String strN = n(extras);
        String string = extras.get("error_code") != null ? extras.get("error_code").toString() : null;
        String strO = o(extras);
        String string2 = extras.getString("e2e");
        if (!x.O(string2)) {
            h(string2);
        }
        if (strN == null && string == null && strO == null) {
            try {
                return LoginClient.Result.d(request, LoginMethodHandler.d(request.h(), extras, com.facebook.c.FACEBOOK_APPLICATION_WEB, request.a()));
            } catch (FacebookException e2) {
                return LoginClient.Result.b(request, null, e2.getMessage());
            }
        }
        if (v.f3866a.contains(strN)) {
            return null;
        }
        return v.f3867b.contains(strN) ? LoginClient.Result.a(request, null) : LoginClient.Result.c(request, strN, strO, string);
    }

    @Override // com.facebook.login.LoginMethodHandler
    boolean j(int i, int i2, Intent intent) {
        LoginClient.Result resultB;
        LoginClient.Request requestQ = this.g.q();
        if (intent == null) {
            resultB = LoginClient.Result.a(requestQ, "Operation canceled");
        } else if (i2 == 0) {
            resultB = p(requestQ, intent);
        } else {
            resultB = i2 != -1 ? LoginClient.Result.b(requestQ, "Unexpected resultCode from authorization.", null) : q(requestQ, intent);
        }
        if (resultB != null) {
            this.g.g(resultB);
            return true;
        }
        this.g.C();
        return true;
    }

    protected boolean r(Intent intent, int i) {
        if (intent == null) {
            return false;
        }
        try {
            this.g.l().startActivityForResult(intent, i);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    NativeAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
    }
}
