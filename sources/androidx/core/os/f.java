package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LocaleList f1538a;

    f(LocaleList localeList) {
        this.f1538a = localeList;
    }

    @Override // androidx.core.os.e
    public Object a() {
        return this.f1538a;
    }

    public boolean equals(Object obj) {
        return this.f1538a.equals(((e) obj).a());
    }

    @Override // androidx.core.os.e
    public Locale get(int i) {
        return this.f1538a.get(i);
    }

    public int hashCode() {
        return this.f1538a.hashCode();
    }

    public String toString() {
        return this.f1538a.toString();
    }
}
