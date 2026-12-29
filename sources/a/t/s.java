package a.t;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f734b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f733a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<m> f735c = new ArrayList<>();

    @Deprecated
    public s() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f734b == sVar.f734b && this.f733a.equals(sVar.f733a);
    }

    public int hashCode() {
        return (this.f734b.hashCode() * 31) + this.f733a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f734b + "\n") + "    values:";
        for (String str2 : this.f733a.keySet()) {
            str = str + "    " + str2 + ": " + this.f733a.get(str2) + "\n";
        }
        return str;
    }

    public s(View view) {
        this.f734b = view;
    }
}
