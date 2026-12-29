package com.facebook.v.r.g;

import a.h.l.k;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.TimePicker;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.internal.x;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ViewHierarchy.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4149a = "com.facebook.v.r.g.f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WeakReference<View> f4150b = new WeakReference<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f4151c = null;

    public static View a(View view) {
        while (view != null) {
            if (p(view)) {
                return view;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
        return null;
    }

    public static List<View> b(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                arrayList.add(viewGroup.getChildAt(i));
            }
        }
        return arrayList;
    }

    public static int c(View view) {
        int i = view instanceof ImageView ? 2 : 0;
        if (view.isClickable()) {
            i |= 32;
        }
        if (n(view)) {
            i |= 512;
        }
        if (view instanceof TextView) {
            int i2 = i | 1024 | 1;
            if (view instanceof Button) {
                i2 |= 4;
                if (view instanceof Switch) {
                    i2 |= 8192;
                } else if (view instanceof CheckBox) {
                    i2 |= 32768;
                }
            }
            return view instanceof EditText ? i2 | RecyclerView.l.FLAG_MOVED : i2;
        }
        if ((view instanceof Spinner) || (view instanceof DatePicker)) {
            return i | RecyclerView.l.FLAG_APPEARED_IN_PRE_LAYOUT;
        }
        if (view instanceof RatingBar) {
            return i | 65536;
        }
        if (view instanceof RadioGroup) {
            return i | 16384;
        }
        return ((view instanceof ViewGroup) && o(view, f4150b.get())) ? i | 64 : i;
    }

    public static JSONObject d(View view) {
        if (view.getClass().getName().equals("com.facebook.react.ReactRootView")) {
            f4150b = new WeakReference<>(view);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            r(view, jSONObject);
            JSONArray jSONArray = new JSONArray();
            List<View> listB = b(view);
            for (int i = 0; i < listB.size(); i++) {
                jSONArray.put(d(listB.get(i)));
            }
            jSONObject.put("childviews", jSONArray);
        } catch (JSONException e2) {
            Log.e(f4149a, "Failed to create JSONObject for view.", e2);
        }
        return jSONObject;
    }

    private static JSONObject e(View view) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("top", view.getTop());
            jSONObject.put("left", view.getLeft());
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("scrollx", view.getScrollX());
            jSONObject.put("scrolly", view.getScrollY());
            jSONObject.put("visibility", view.getVisibility());
        } catch (JSONException e2) {
            Log.e(f4149a, "Failed to create JSONObject for dimension.", e2);
        }
        return jSONObject;
    }

    public static View.OnClickListener f(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (View.OnClickListener) declaredField.get(obj);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        }
    }

    public static View.OnTouchListener g(View view) {
        Field declaredField;
        try {
            Field declaredField2 = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
            if (declaredField2 != null) {
                declaredField2.setAccessible(true);
            }
            Object obj = declaredField2.get(view);
            if (obj == null || (declaredField = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnTouchListener")) == null) {
                return null;
            }
            declaredField.setAccessible(true);
            return (View.OnTouchListener) declaredField.get(obj);
        } catch (ClassNotFoundException e2) {
            x.S(f4149a, e2);
            return null;
        } catch (IllegalAccessException e3) {
            x.S(f4149a, e3);
            return null;
        } catch (NoSuchFieldException e4) {
            x.S(f4149a, e4);
            return null;
        }
    }

    public static String h(View view) {
        CharSequence hint;
        if (view instanceof EditText) {
            hint = ((EditText) view).getHint();
        } else {
            hint = view instanceof TextView ? ((TextView) view).getHint() : null;
        }
        return hint == null ? BuildConfig.FLAVOR : hint.toString();
    }

    public static ViewGroup i(View view) {
        if (view == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public static String j(View view) {
        CharSequence text;
        Object selectedItem;
        CharSequence charSequenceValueOf = null;
        if (view instanceof TextView) {
            charSequenceValueOf = ((TextView) view).getText();
            if (view instanceof Switch) {
                text = ((Switch) view).isChecked() ? "1" : "0";
                charSequenceValueOf = text;
                break;
            }
        } else if (view instanceof Spinner) {
            Spinner spinner = (Spinner) view;
            if (spinner.getCount() > 0 && (selectedItem = spinner.getSelectedItem()) != null) {
                charSequenceValueOf = selectedItem.toString();
            }
        } else {
            if (view instanceof DatePicker) {
                DatePicker datePicker = (DatePicker) view;
                charSequenceValueOf = String.format("%04d-%02d-%02d", Integer.valueOf(datePicker.getYear()), Integer.valueOf(datePicker.getMonth()), Integer.valueOf(datePicker.getDayOfMonth()));
            } else if (view instanceof TimePicker) {
                TimePicker timePicker = (TimePicker) view;
                charSequenceValueOf = String.format("%02d:%02d", Integer.valueOf(timePicker.getCurrentHour().intValue()), Integer.valueOf(timePicker.getCurrentMinute().intValue()));
            } else if (view instanceof RadioGroup) {
                RadioGroup radioGroup = (RadioGroup) view;
                int checkedRadioButtonId = radioGroup.getCheckedRadioButtonId();
                int childCount = radioGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = radioGroup.getChildAt(i);
                    if (childAt.getId() == checkedRadioButtonId && (childAt instanceof RadioButton)) {
                        text = ((RadioButton) childAt).getText();
                        charSequenceValueOf = text;
                        break;
                    }
                }
            } else if (view instanceof RatingBar) {
                charSequenceValueOf = String.valueOf(((RatingBar) view).getRating());
            }
        }
        return charSequenceValueOf == null ? BuildConfig.FLAVOR : charSequenceValueOf.toString();
    }

    public static View k(float[] fArr, View view) {
        View view2;
        m();
        Method method = f4151c;
        if (method != null && view != null) {
            try {
                View view3 = (View) method.invoke(null, fArr, view);
                if (view3 == null || view3.getId() <= 0 || (view2 = (View) view3.getParent()) == null) {
                    return null;
                }
                return view2;
            } catch (IllegalAccessException e2) {
                x.S(f4149a, e2);
            } catch (InvocationTargetException e3) {
                x.S(f4149a, e3);
            }
        }
        return null;
    }

    private static float[] l(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new float[]{iArr[0], iArr[1]};
    }

    private static void m() {
        if (f4151c != null) {
            return;
        }
        try {
            Method declaredMethod = Class.forName("com.facebook.react.uimanager.TouchTargetHelper").getDeclaredMethod("findTouchTargetView", float[].class, ViewGroup.class);
            f4151c = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (ClassNotFoundException e2) {
            x.S(f4149a, e2);
        } catch (NoSuchMethodException e3) {
            x.S(f4149a, e3);
        }
    }

    private static boolean n(View view) {
        ViewParent parent = view.getParent();
        return (parent instanceof AdapterView) || (parent instanceof k);
    }

    public static boolean o(View view, View view2) {
        View viewK;
        return view.getClass().getName().equals("com.facebook.react.views.view.ReactViewGroup") && (viewK = k(l(view), view2)) != null && viewK.getId() == view.getId();
    }

    public static boolean p(View view) {
        return view.getClass().getName().equals("com.facebook.react.ReactRootView");
    }

    public static void q(View view, View.OnClickListener onClickListener) {
        Field declaredField;
        Field declaredField2;
        Object obj = null;
        try {
            try {
                declaredField = Class.forName("android.view.View").getDeclaredField("mListenerInfo");
                try {
                    declaredField2 = Class.forName("android.view.View$ListenerInfo").getDeclaredField("mOnClickListener");
                } catch (ClassNotFoundException | NoSuchFieldException unused) {
                    declaredField2 = null;
                }
            } catch (Exception unused2) {
                return;
            }
        } catch (ClassNotFoundException | NoSuchFieldException unused3) {
            declaredField = null;
        }
        if (declaredField == null || declaredField2 == null) {
            view.setOnClickListener(onClickListener);
            return;
        }
        declaredField.setAccessible(true);
        declaredField2.setAccessible(true);
        try {
            declaredField.setAccessible(true);
            obj = declaredField.get(view);
        } catch (IllegalAccessException unused4) {
        }
        if (obj == null) {
            view.setOnClickListener(onClickListener);
        } else {
            declaredField2.set(obj, onClickListener);
        }
    }

    public static void r(View view, JSONObject jSONObject) {
        try {
            String strJ = j(view);
            String strH = h(view);
            Object tag = view.getTag();
            CharSequence contentDescription = view.getContentDescription();
            jSONObject.put("classname", view.getClass().getCanonicalName());
            jSONObject.put("classtypebitmask", c(view));
            jSONObject.put("id", view.getId());
            if (d.g(view)) {
                jSONObject.put("text", BuildConfig.FLAVOR);
                jSONObject.put("is_user_input", true);
            } else {
                jSONObject.put("text", x.i(x.o0(strJ), BuildConfig.FLAVOR));
            }
            jSONObject.put("hint", x.i(x.o0(strH), BuildConfig.FLAVOR));
            if (tag != null) {
                jSONObject.put("tag", x.i(x.o0(tag.toString()), BuildConfig.FLAVOR));
            }
            if (contentDescription != null) {
                jSONObject.put("description", x.i(x.o0(contentDescription.toString()), BuildConfig.FLAVOR));
            }
            jSONObject.put("dimension", e(view));
        } catch (JSONException e2) {
            x.S(f4149a, e2);
        }
    }
}
