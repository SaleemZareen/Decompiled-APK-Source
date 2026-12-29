package com.facebook;

/* JADX INFO: loaded from: classes.dex */
public class FacebookGraphResponseException extends FacebookException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f3673f;

    public FacebookGraphResponseException(k kVar, String str) {
        super(str);
        this.f3673f = kVar;
    }

    @Override // com.facebook.FacebookException, java.lang.Throwable
    public final String toString() {
        k kVar = this.f3673f;
        FacebookRequestError facebookRequestErrorG = kVar != null ? kVar.g() : null;
        StringBuilder sb = new StringBuilder();
        sb.append("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(" ");
        }
        if (facebookRequestErrorG != null) {
            sb.append("httpResponseCode: ");
            sb.append(facebookRequestErrorG.g());
            sb.append(", facebookErrorCode: ");
            sb.append(facebookRequestErrorG.c());
            sb.append(", facebookErrorType: ");
            sb.append(facebookRequestErrorG.e());
            sb.append(", message: ");
            sb.append(facebookRequestErrorG.d());
            sb.append("}");
        }
        return sb.toString();
    }
}
