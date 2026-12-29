package com.facebook.v.q;

import android.content.res.Resources;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.v.r.g.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MetadataMatcher.java */
/* JADX INFO: loaded from: classes.dex */
final class b {
    static List<String> a(View view) {
        ArrayList<String> arrayList = new ArrayList();
        arrayList.add(f.h(view));
        Object tag = view.getTag();
        if (tag != null) {
            arrayList.add(tag.toString());
        }
        CharSequence contentDescription = view.getContentDescription();
        if (contentDescription != null) {
            arrayList.add(contentDescription.toString());
        }
        try {
            if (view.getId() != -1) {
                String[] strArrSplit = view.getResources().getResourceName(view.getId()).split("/");
                if (strArrSplit.length == 2) {
                    arrayList.add(strArrSplit[1]);
                }
            }
        } catch (Resources.NotFoundException unused) {
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str : arrayList) {
            if (!str.isEmpty() && str.length() <= 100) {
                arrayList2.add(str.toLowerCase());
            }
        }
        return arrayList2;
    }

    static List<String> b(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof EditText) {
            return arrayList;
        }
        if (!(view instanceof TextView)) {
            Iterator<View> it = f.b(view).iterator();
            while (it.hasNext()) {
                arrayList.addAll(b(it.next()));
            }
            return arrayList;
        }
        String string = ((TextView) view).getText().toString();
        if (!string.isEmpty() && string.length() < 100) {
            arrayList.add(string.toLowerCase());
        }
        return arrayList;
    }

    static boolean c(String str, List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    static boolean d(List<String> list, List<String> list2) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (c(it.next(), list2)) {
                return true;
            }
        }
        return false;
    }

    static boolean e(String str, String str2) {
        return str.matches(str2);
    }
}
