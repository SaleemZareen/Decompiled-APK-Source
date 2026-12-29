package com.google.firebase.auth.internal;

import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static Status a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return new Status(17499);
        }
        String[] strArrSplit = str.split(":", 2);
        strArrSplit[0] = strArrSplit[0].trim();
        if (strArrSplit.length > 1 && (str2 = strArrSplit[1]) != null) {
            strArrSplit[1] = str2.trim();
        }
        List listAsList = Arrays.asList(strArrSplit);
        return listAsList.size() > 1 ? b((String) listAsList.get(0), (String) listAsList.get(1)) : b((String) listAsList.get(0), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:209:0x0329  */
    private static Status b(String str, String str2) {
        int i;
        switch (str) {
            case "NO_SUCH_PROVIDER":
                i = 17016;
                break;
            case "CREDENTIAL_MISMATCH":
                i = 17002;
                break;
            case "INVALID_CUSTOM_TOKEN":
                i = 17000;
                break;
            case "INVALID_PENDING_TOKEN":
            case "INVALID_IDP_RESPONSE":
                i = 17004;
                break;
            case "USER_DISABLED":
                i = 17005;
                break;
            case "INVALID_IDENTIFIER":
            case "INVALID_EMAIL":
                i = 17008;
                break;
            case "EMAIL_NOT_FOUND":
            case "USER_NOT_FOUND":
                i = 17011;
                break;
            case "EMAIL_EXISTS":
                i = 17007;
                break;
            case "INVALID_PASSWORD":
                i = 17009;
                break;
            case "FEDERATED_USER_ID_ALREADY_LINKED":
                i = 17025;
                break;
            case "INVALID_ID_TOKEN":
                i = 17017;
                break;
            case "TIMEOUT":
            case "<<Network Error>>":
                i = 17020;
                break;
            case "WEAK_PASSWORD":
                i = 17026;
                break;
            case "OPERATION_NOT_ALLOWED":
            case "PASSWORD_LOGIN_DISABLED":
                i = 17006;
                break;
            case "INVALID_APP_CREDENTIAL":
                i = 17028;
                break;
            case "CREDENTIAL_TOO_OLD_LOGIN_AGAIN":
                i = 17014;
                break;
            case "TOO_MANY_ATTEMPTS_TRY_LATER":
            case "RESET_PASSWORD_EXCEED_LIMIT":
                i = 17010;
                break;
            case "TOKEN_EXPIRED":
                i = 17021;
                break;
            case "INVALID_OOB_CODE":
                i = 17030;
                break;
            case "EXPIRED_OOB_CODE":
                i = 17029;
                break;
            case "INVALID_MESSAGE_PAYLOAD":
                i = 17031;
                break;
            case "INVALID_SENDER":
                i = 17032;
                break;
            case "INVALID_RECIPIENT_EMAIL":
                i = 17033;
                break;
            case "MISSING_EMAIL":
                i = 17034;
                break;
            case "MISSING_PASSWORD":
                i = 17035;
                break;
            case "MISSING_PHONE_NUMBER":
                i = 17041;
                break;
            case "INVALID_PHONE_NUMBER":
                i = 17042;
                break;
            case "MISSING_CODE":
                i = 17043;
                break;
            case "INVALID_CODE":
                i = 17044;
                break;
            case "MISSING_SESSION_INFO":
                i = 17045;
                break;
            case "INVALID_SESSION_INFO":
                i = 17046;
                break;
            case "INVALID_VERIFICATION_PROOF":
                i = 17049;
                break;
            case "SESSION_EXPIRED":
                i = 17051;
                break;
            case "QUOTA_EXCEEDED":
                i = 17052;
                break;
            case "INVALID_CERT_HASH":
                i = 17064;
                break;
            case "WEB_NETWORK_REQUEST_FAILED":
                i = 17061;
                break;
            case "WEB_INTERNAL_ERROR":
                i = 17062;
                break;
            case "WEB_STORAGE_UNSUPPORTED":
                i = 17065;
                break;
            case "MISSING_CONTINUE_URI":
                i = 17040;
                break;
            case "DYNAMIC_LINK_NOT_ACTIVATED":
                i = 17068;
                break;
            case "INVALID_PROVIDER_ID":
                i = 17071;
                break;
            case "WEB_CONTEXT_ALREADY_PRESENTED":
                i = 17057;
                break;
            case "WEB_CONTEXT_CANCELED":
                i = 17058;
                break;
            case "UNSUPPORTED_TENANT_OPERATION":
                i = 17073;
                break;
            case "INVALID_TENANT_ID":
                i = 17079;
                break;
            case "INVALID_DYNAMIC_LINK_DOMAIN":
                i = 17074;
                break;
            case "REJECTED_CREDENTIAL":
                i = 17075;
                break;
            case "REQUIRES_SECOND_FACTOR_AUTH":
                i = 17078;
                break;
            case "MISSING_MFA_PENDING_CREDENTIAL":
                i = 17081;
                break;
            case "MISSING_MFA_ENROLLMENT_ID":
                i = 17082;
                break;
            case "INVALID_MFA_PENDING_CREDENTIAL":
                i = 17083;
                break;
            case "MFA_ENROLLMENT_NOT_FOUND":
                i = 17084;
                break;
            case "ADMIN_ONLY_OPERATION":
                i = 17085;
                break;
            case "UNVERIFIED_EMAIL":
                i = 17086;
                break;
            case "SECOND_FACTOR_EXISTS":
                i = 17087;
                break;
            case "SECOND_FACTOR_LIMIT_EXCEEDED":
                i = 17088;
                break;
            case "UNSUPPORTED_FIRST_FACTOR":
                i = 17089;
                break;
            case "EMAIL_CHANGE_NEEDS_VERIFICATION":
                i = 17090;
                break;
            case "INTERNAL_SUCCESS_SIGN_OUT":
                i = 17091;
                break;
            case "MISSING_CLIENT_IDENTIFIER":
                i = 17093;
                break;
            case "MISSING_OR_INVALID_NONCE":
                i = 17094;
                break;
            case "USER_CANCELLED":
                i = 18001;
                break;
            default:
                i = 17499;
                break;
        }
        if (i != 17499) {
            return new Status(i, str2);
        }
        if (str2 == null) {
            return new Status(17499, str);
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + str2.length());
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return new Status(17499, sb.toString());
    }
}
