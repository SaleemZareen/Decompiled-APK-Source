package com.facebook;

/* JADX INFO: loaded from: classes.dex */
public class FacebookServiceException extends FacebookException {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final FacebookRequestError f3678f;

    public FacebookServiceException(FacebookRequestError facebookRequestError, String str) {
        super(str);
        this.f3678f = facebookRequestError;
    }

    public final FacebookRequestError a() {
        return this.f3678f;
    }

    @Override // com.facebook.FacebookException, java.lang.Throwable
    public final String toString() {
        return "{FacebookServiceException: httpResponseCode: " + this.f3678f.g() + ", facebookErrorCode: " + this.f3678f.c() + ", facebookErrorType: " + this.f3678f.e() + ", message: " + this.f3678f.d() + "}";
    }
}
