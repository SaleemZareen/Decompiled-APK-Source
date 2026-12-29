package com.facebook.login;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: LoginFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3931f;
    private LoginClient g;
    private LoginClient.Request h;

    /* JADX INFO: compiled from: LoginFragment.java */
    class a implements LoginClient.c {
        a() {
        }

        @Override // com.facebook.login.LoginClient.c
        public void a(LoginClient.Result result) {
            d.this.F(result);
        }
    }

    /* JADX INFO: compiled from: LoginFragment.java */
    class b implements LoginClient.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f3933a;

        b(d dVar, View view) {
            this.f3933a = view;
        }

        @Override // com.facebook.login.LoginClient.b
        public void a() {
            this.f3933a.setVisibility(0);
        }

        @Override // com.facebook.login.LoginClient.b
        public void b() {
            this.f3933a.setVisibility(8);
        }
    }

    private void E(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return;
        }
        this.f3931f = callingActivity.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(LoginClient.Result result) {
        this.h = null;
        int i = result.f3924f == LoginClient.Result.b.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", result);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        if (isAdded()) {
            getActivity().setResult(i, intent);
            getActivity().finish();
        }
    }

    protected LoginClient B() {
        return new LoginClient(this);
    }

    protected int C() {
        return com.facebook.common.d.f3734c;
    }

    LoginClient D() {
        return this.g;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        this.g.w(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        if (bundle != null) {
            LoginClient loginClient = (LoginClient) bundle.getParcelable("loginClient");
            this.g = loginClient;
            loginClient.y(this);
        } else {
            this.g = B();
        }
        this.g.z(new a());
        androidx.fragment.app.c activity = getActivity();
        if (activity == null) {
            return;
        }
        E(activity);
        Intent intent = activity.getIntent();
        if (intent == null || (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) == null) {
            return;
        }
        this.h = (LoginClient.Request) bundleExtra.getParcelable("request");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(C(), viewGroup, false);
        this.g.x(new b(this, viewInflate.findViewById(com.facebook.common.c.f3729d)));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.g.c();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        View viewFindViewById = getView() == null ? null : getView().findViewById(com.facebook.common.c.f3729d);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f3931f != null) {
            this.g.A(this.h);
        } else {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("loginClient", this.g);
    }
}
