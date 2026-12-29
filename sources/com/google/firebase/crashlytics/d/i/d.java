package com.google.firebase.crashlytics.d.i;

import java.util.Objects;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends v.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<v.c.b> f8350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8351b;

    /* JADX INFO: compiled from: AutoValue_CrashlyticsReport_FilesPayload.java */
    static final class b extends v.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private w<v.c.b> f8352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f8353b;

        b() {
        }

        @Override // com.google.firebase.crashlytics.d.i.v.c.a
        public v.c a() {
            w<v.c.b> wVar = this.f8352a;
            String str = BuildConfig.FLAVOR;
            if (wVar == null) {
                str = BuildConfig.FLAVOR + " files";
            }
            if (str.isEmpty()) {
                return new d(this.f8352a, this.f8353b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.d.i.v.c.a
        public v.c.a b(w<v.c.b> wVar) {
            Objects.requireNonNull(wVar, "Null files");
            this.f8352a = wVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.d.i.v.c.a
        public v.c.a c(String str) {
            this.f8353b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.d.i.v.c
    public w<v.c.b> b() {
        return this.f8350a;
    }

    @Override // com.google.firebase.crashlytics.d.i.v.c
    public String c() {
        return this.f8351b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v.c)) {
            return false;
        }
        v.c cVar = (v.c) obj;
        if (this.f8350a.equals(cVar.b())) {
            String str = this.f8351b;
            if (str == null) {
                if (cVar.c() == null) {
                    return true;
                }
            } else if (str.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f8350a.hashCode() ^ 1000003) * 1000003;
        String str = this.f8351b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.f8350a + ", orgId=" + this.f8351b + "}";
    }

    private d(w<v.c.b> wVar, String str) {
        this.f8350a = wVar;
        this.f8351b = str;
    }
}
