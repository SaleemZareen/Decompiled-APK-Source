package com.google.firebase.database.s.h0;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TreeNode.java */
/* JADX INFO: loaded from: classes.dex */
public class k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<com.google.firebase.database.u.b, k<T>> f8819a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public T f8820b;

    String a(String str) {
        String string = str + "<value>: " + this.f8820b + "\n";
        if (this.f8819a.isEmpty()) {
            return string + str + "<empty>";
        }
        for (Map.Entry<com.google.firebase.database.u.b, k<T>> entry : this.f8819a.entrySet()) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(str);
            sb.append(entry.getKey());
            sb.append(":\n");
            sb.append(entry.getValue().a(str + "\t"));
            sb.append("\n");
            string = sb.toString();
        }
        return string;
    }
}
