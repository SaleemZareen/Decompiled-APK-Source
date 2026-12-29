package com.facebook;

/* JADX INFO: loaded from: classes.dex */
public class FacebookDialogException extends FacebookException {
    static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3671f;
    private String g;

    public FacebookDialogException(String str, int i, String str2) {
        super(str);
        this.f3671f = i;
        this.g = str2;
    }

    public int a() {
        return this.f3671f;
    }

    public String b() {
        return this.g;
    }

    @Override // com.facebook.FacebookException, java.lang.Throwable
    public final String toString() {
        return "{FacebookDialogException: errorCode: " + a() + ", message: " + getMessage() + ", url: " + b() + "}";
    }
}
