package com.jbs.hk.c.g.i;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.android.volley.AuthFailureError;
import com.android.volley.ServerError;
import com.android.volley.VolleyError;
import com.jbs.hk.c.R;
import com.jbs.hk.c.app.MyApplication;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import me.zhanghai.android.materialprogressbar.BuildConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FragmentNitForm.java */
/* JADX INFO: loaded from: classes2.dex */
public class l0 extends Fragment implements View.OnClickListener {
    Context A;
    com.jbs.hk.c.c.q B;
    Long C;
    ProgressBar D;
    LinearLayout E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Spinner f10860f;
    EditText g;
    EditText h;
    EditText i;
    EditText j;
    TextView k;
    TextView l;
    TextView m;
    TextView n;
    TextView o;
    int p;
    String q;
    String r;
    String s;
    String t;
    String u;
    Boolean v;
    Boolean w;
    View x;
    com.jbs.hk.c.helper.i y;
    com.jbs.hk.c.l.h z;

    /* JADX INFO: compiled from: FragmentNitForm.java */
    class a implements com.jbs.hk.c.c.q {
        a() {
        }

        @Override // com.jbs.hk.c.c.q
        public void a() {
            if (com.jbs.hk.c.k.n.f0(l0.this.getContext())) {
                try {
                    l0.this.E();
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: compiled from: FragmentNitForm.java */
    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            com.jbs.hk.c.k.n.e0(l0.this.getContext());
            l0.this.j.clearFocus();
            l0.this.f10860f.requestFocus();
            l0.this.f10860f.performClick();
            return true;
        }
    }

    /* JADX INFO: compiled from: FragmentNitForm.java */
    class c implements com.jbs.hk.c.c.y {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f10863f;

        c(ArrayList arrayList) {
            this.f10863f = arrayList;
        }

        @Override // com.jbs.hk.c.c.y
        public void a(String str) {
            l0.this.E.setVisibility(0);
            l0.this.D.setVisibility(8);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.jbs.hk.c.c.y
        public <T> T[] z(T t) {
            try {
                JSONObject jSONObject = (JSONObject) t;
                if (jSONObject.getJSONArray("data") == null) {
                    return null;
                }
                for (int i = 0; i < jSONObject.getJSONArray("data").length(); i++) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getJSONArray("data").get(i).toString());
                    l0.this.p = jSONObject2.getInt("id");
                    Log.d("investmentform", String.valueOf(l0.this.p));
                    JSONObject jSONObject3 = new JSONObject(jSONObject2.getJSONObject("attributes").toString());
                    JSONArray jSONArray = new JSONArray(jSONObject3.getJSONArray("TextField").toString());
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        JSONObject jSONObject4 = new JSONObject(jSONArray.get(i2).toString());
                        if (jSONObject4.getString("Type").equals("name")) {
                            l0.this.k.setVisibility(0);
                            l0.this.g.setVisibility(0);
                        }
                        if (jSONObject4.getString("Type").equals("email")) {
                            l0.this.l.setVisibility(0);
                            l0.this.h.setVisibility(0);
                        }
                        if (jSONObject4.getString("Type").equals("phone")) {
                            l0.this.m.setVisibility(0);
                            l0.this.i.setVisibility(0);
                            l0.this.v = Boolean.TRUE;
                        }
                        if (jSONObject4.getString("Type").equals("cnic")) {
                            l0.this.n.setVisibility(0);
                            l0.this.j.setVisibility(0);
                            l0.this.w = Boolean.TRUE;
                        }
                    }
                    JSONArray jSONArray2 = new JSONArray(jSONObject3.getJSONArray("Select").toString());
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        JSONObject jSONObject5 = new JSONObject(jSONArray2.get(i3).toString());
                        Log.d("CITYobj", jSONObject5.toString());
                        JSONArray jSONArray3 = new JSONArray(jSONObject5.getJSONArray("Values").toString());
                        for (int i4 = 0; i4 < jSONArray3.length(); i4++) {
                            JSONObject jSONObject6 = new JSONObject(jSONArray3.get(i4).toString());
                            if (!this.f10863f.contains(jSONObject6.getString("value"))) {
                                this.f10863f.add(jSONObject6.getString("value"));
                            }
                        }
                    }
                }
                l0.this.f10860f.setAdapter((SpinnerAdapter) new ArrayAdapter(l0.this.getContext(), R.layout.city_list_item, R.id.city_name, this.f10863f));
                l0.this.E.setVisibility(0);
                l0.this.D.setVisibility(8);
                return null;
            } catch (Exception e2) {
                Log.d("errorCatch", e2.toString());
                l0.this.D.setVisibility(8);
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: FragmentNitForm.java */
    class d implements com.android.volley.k.b<JSONObject> {
        d() {
        }

        @Override // com.android.volley.k.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(JSONObject jSONObject) {
            try {
                Log.d("NIT", "post form success");
                if (new JSONObject(jSONObject.toString()).getJSONObject("data").toString() != null) {
                    m0 m0Var = new m0();
                    Bundle bundle = new Bundle();
                    bundle.putString("nicDetails_title", l0.this.getArguments().getString("nicDetails_title", BuildConfig.FLAVOR));
                    m0Var.setArguments(bundle);
                    com.jbs.hk.c.a.a.i(m0Var);
                } else {
                    Toast.makeText(l0.this.getContext(), "Some Error Occured. Please try later", 0).show();
                }
            } catch (JSONException e2) {
                Log.d("JSONEXCEPTION", e2.getMessage().toString());
            }
        }
    }

    /* JADX INFO: compiled from: FragmentNitForm.java */
    class e implements com.android.volley.k.a {
        e() {
        }

        @Override // com.android.volley.k.a
        public void onErrorResponse(VolleyError volleyError) {
            Log.d("NIT", "post form failed");
            Toast.makeText(l0.this.A, "Some Error Occured. Please try later", 0).show();
            com.android.volley.h hVar = volleyError.f3022f;
            if (!(volleyError instanceof ServerError) || hVar == null) {
                return;
            }
            try {
                new JSONObject(new String(hVar.f3044b, com.android.volley.o.g.d(hVar.f3045c)));
            } catch (UnsupportedEncodingException e2) {
                e2.printStackTrace();
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: FragmentNitForm.java */
    class f extends com.android.volley.o.l {
        f(l0 l0Var, int i, String str, JSONObject jSONObject, com.android.volley.k.b bVar, com.android.volley.k.a aVar) {
            super(i, str, jSONObject, bVar, aVar);
        }

        @Override // com.android.volley.i
        public Map<String, String> getHeaders() throws AuthFailureError {
            HashMap map = new HashMap();
            map.put("Authorization", "Bearer " + com.jbs.hk.c.app.a.f10118e);
            map.put("Content-Type", "application/json");
            return map;
        }
    }

    public l0() {
        Boolean bool = Boolean.FALSE;
        this.v = bool;
        this.w = bool;
        this.B = new a();
    }

    public void A(int i) {
        ArrayList arrayList = new ArrayList();
        Log.d("StringID", String.valueOf(i));
        this.z.i(i, new c(arrayList));
    }

    public void B() {
        this.z = new com.jbs.hk.c.l.h();
        this.C = Long.valueOf(getArguments().getLong("nicDetails_id", 0L));
        this.E.setVisibility(8);
        this.D.setVisibility(0);
        this.j.setOnEditorActionListener(new b());
        if (com.jbs.hk.c.k.n.f0(getContext())) {
            A(this.C.intValue());
        }
        HashMap<String, String> mapQ = this.y.Q();
        if (mapQ != null) {
            this.g.setText(mapQ.get("name"));
            if (mapQ.get("email") == null || mapQ.get("email").equals(BuildConfig.FLAVOR)) {
                this.h.setVisibility(8);
            } else {
                this.h.setText(mapQ.get("email"));
            }
        }
    }

    public void C(View view) {
        this.f10860f = (Spinner) view.findViewById(R.id.et_city);
        this.j = (EditText) view.findViewById(R.id.et_cnic);
        this.g = (EditText) view.findViewById(R.id.et_name);
        this.h = (EditText) view.findViewById(R.id.et_email);
        this.k = (TextView) view.findViewById(R.id.tv_name);
        this.n = (TextView) view.findViewById(R.id.tv_cnic);
        this.l = (TextView) view.findViewById(R.id.tv_email);
        this.m = (TextView) view.findViewById(R.id.tv_phone);
        this.o = (TextView) view.findViewById(R.id.proceed_btn);
        this.i = (EditText) view.findViewById(R.id.et_phonenumber);
        this.D = (ProgressBar) view.findViewById(R.id.progress_circle);
        this.E = (LinearLayout) view.findViewById(R.id.linearLayout_NitForm);
        this.y = new com.jbs.hk.c.helper.i(getContext());
    }

    public void D() {
        this.o.setOnClickListener(this);
    }

    public void E() throws JSONException {
        String str = com.jbs.hk.c.app.a.i;
        JSONObject jSONObject = new JSONObject();
        Log.d("investment_plan", String.valueOf(this.C.intValue()));
        try {
            jSONObject.put("Name", this.q);
            jSONObject.put("Email", this.r);
            jSONObject.put("Phone", this.s);
            jSONObject.put("CNIC", this.t);
            jSONObject.put("City", this.u);
            jSONObject.put("investment_plan", String.valueOf(this.C.intValue()));
            new JSONObject().put("data", jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        HashMap map = new HashMap();
        map.put("Name", this.q);
        map.put("Email", this.r);
        map.put("Phone", this.s);
        map.put("CNIC", this.t);
        map.put("City", this.u);
        map.put("investment_plan", String.valueOf(this.C.intValue()));
        JSONObject jSONObject2 = new JSONObject(map);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("data", jSONObject2);
        Log.d("NIT", jSONObject3.toString());
        MyApplication.j().d(new f(this, 1, str, jSONObject3, new d(), new e()));
    }

    public void F() {
        this.q = this.g.getText().toString();
        this.r = this.h.getText().toString();
        this.s = this.i.getText().toString();
        this.t = this.j.getText().toString();
        this.u = this.f10860f.getSelectedItem().toString();
        if (this.q.equals(BuildConfig.FLAVOR) || this.r.equals(BuildConfig.FLAVOR)) {
            com.jbs.hk.c.k.m.c(((Activity) com.jbs.hk.c.a.a.o()).findViewById(android.R.id.content), "Please fill all the fields", -1);
            return;
        }
        try {
            if (!this.v.booleanValue() && !this.w.booleanValue()) {
                new com.jbs.hk.c.f.n(this.B).show(getFragmentManager(), BuildConfig.FLAVOR);
            } else {
                if (this.s.equals(BuildConfig.FLAVOR) || this.t.equals(BuildConfig.FLAVOR)) {
                    com.jbs.hk.c.k.m.c(((Activity) com.jbs.hk.c.a.a.o()).findViewById(android.R.id.content), "Please fill all the fields", -1);
                    return;
                }
                if (this.s.length() != 11 || !this.s.matches("^0?3(?:[0-46]\\d|55)\\d{7}$")) {
                    com.jbs.hk.c.k.m.c(((Activity) com.jbs.hk.c.a.a.o()).findViewById(android.R.id.content), "Please provide valid phone number", -1);
                } else {
                    if (this.t.length() != 13) {
                        com.jbs.hk.c.k.m.c(((Activity) com.jbs.hk.c.a.a.o()).findViewById(android.R.id.content), "Please provide valid cnic", -1);
                        return;
                    }
                    new com.jbs.hk.c.f.n(this.B).show(getFragmentManager(), BuildConfig.FLAVOR);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.proceed_btn) {
            F();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_nit_form, viewGroup, false);
        this.x = viewInflate;
        C(viewInflate);
        B();
        D();
        return this.x;
    }
}
