package com.facebook.v.w;

import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TimePicker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SuggestedEventViewHierarchy.java */
/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List<Class<? extends View>> f4224a = new ArrayList(Arrays.asList(Switch.class, Spinner.class, DatePicker.class, TimePicker.class, RadioGroup.class, RatingBar.class, EditText.class, AdapterView.class));

    static List<View> a(View view) {
        ArrayList arrayList = new ArrayList();
        Iterator<Class<? extends View>> it = f4224a.iterator();
        while (it.hasNext()) {
            if (it.next().isInstance(view)) {
                return arrayList;
            }
        }
        if (view.isClickable()) {
            arrayList.add(view);
        }
        Iterator<View> it2 = com.facebook.v.r.g.f.b(view).iterator();
        while (it2.hasNext()) {
            arrayList.addAll(a(it2.next()));
        }
        return arrayList;
    }

    static JSONObject b(View view, View view2) {
        JSONObject jSONObject = new JSONObject();
        if (view == view2) {
            try {
                jSONObject.put("is_interacted", true);
            } catch (JSONException unused) {
            }
        }
        c(view, jSONObject);
        JSONArray jSONArray = new JSONArray();
        List<View> listB = com.facebook.v.r.g.f.b(view);
        for (int i = 0; i < listB.size(); i++) {
            jSONArray.put(b(listB.get(i), view2));
        }
        jSONObject.put("childviews", jSONArray);
        return jSONObject;
    }

    static void c(View view, JSONObject jSONObject) {
        try {
            String strJ = com.facebook.v.r.g.f.j(view);
            String strH = com.facebook.v.r.g.f.h(view);
            jSONObject.put("classname", view.getClass().getSimpleName());
            jSONObject.put("classtypebitmask", com.facebook.v.r.g.f.c(view));
            if (!strJ.isEmpty()) {
                jSONObject.put("text", strJ);
            }
            if (!strH.isEmpty()) {
                jSONObject.put("hint", strH);
            }
            if (view instanceof EditText) {
                jSONObject.put("inputtype", ((EditText) view).getInputType());
            }
        } catch (JSONException unused) {
        }
    }
}
