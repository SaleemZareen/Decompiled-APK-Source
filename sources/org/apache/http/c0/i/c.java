package org.apache.http.c0.i;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements Iterable<i> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<i> f12453f = new LinkedList();
    private final Map<String, List<i>> g = new HashMap();

    public void b(i iVar) {
        if (iVar == null) {
            return;
        }
        String lowerCase = iVar.b().toLowerCase(Locale.ENGLISH);
        List<i> linkedList = this.g.get(lowerCase);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.g.put(lowerCase, linkedList);
        }
        linkedList.add(iVar);
        this.f12453f.add(iVar);
    }

    public i c(String str) {
        if (str == null) {
            return null;
        }
        List<i> list = this.g.get(str.toLowerCase(Locale.ENGLISH));
        if (list == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    @Override // java.lang.Iterable
    public Iterator<i> iterator() {
        return Collections.unmodifiableList(this.f12453f).iterator();
    }

    public String toString() {
        return this.f12453f.toString();
    }
}
