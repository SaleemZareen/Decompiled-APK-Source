package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.a0;

/* JADX INFO: compiled from: FragmentStateManager.java */
/* JADX INFO: loaded from: classes.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f1650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Fragment f1651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1652c = -1;

    /* JADX INFO: compiled from: FragmentStateManager.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1653a;

        static {
            int[] iArr = new int[androidx.lifecycle.g.b.values().length];
            f1653a = iArr;
            try {
                iArr[androidx.lifecycle.g.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1653a[androidx.lifecycle.g.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1653a[androidx.lifecycle.g.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    p(k kVar, Fragment fragment) {
        this.f1650a = kVar;
        this.f1651b = fragment;
    }

    private Bundle n() {
        Bundle bundle = new Bundle();
        this.f1651b.performSaveInstanceState(bundle);
        this.f1650a.j(this.f1651b, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f1651b.mView != null) {
            q();
        }
        if (this.f1651b.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f1651b.mSavedViewState);
        }
        if (!this.f1651b.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f1651b.mUserVisibleHint);
        }
        return bundle;
    }

    void a() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f1651b);
        }
        Fragment fragment = this.f1651b;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        k kVar = this.f1650a;
        Fragment fragment2 = this.f1651b;
        kVar.a(fragment2, fragment2.mSavedFragmentState, false);
    }

    void b(i<?> iVar, l lVar, Fragment fragment) {
        Fragment fragment2 = this.f1651b;
        fragment2.mHost = iVar;
        fragment2.mParentFragment = fragment;
        fragment2.mFragmentManager = lVar;
        this.f1650a.g(fragment2, iVar.e(), false);
        this.f1651b.performAttach();
        Fragment fragment3 = this.f1651b;
        Fragment fragment4 = fragment3.mParentFragment;
        if (fragment4 == null) {
            iVar.g(fragment3);
        } else {
            fragment4.onAttachFragment(fragment3);
        }
        this.f1650a.b(this.f1651b, iVar.e(), false);
    }

    int c() {
        int iMin = this.f1652c;
        Fragment fragment = this.f1651b;
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(iMin, 1);
            } else {
                iMin = iMin < 2 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.f1651b.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment2 = this.f1651b;
        if (fragment2.mRemoving) {
            iMin = fragment2.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        Fragment fragment3 = this.f1651b;
        if (fragment3.mDeferStart && fragment3.mState < 3) {
            iMin = Math.min(iMin, 2);
        }
        int i = a.f1653a[this.f1651b.mMaxState.ordinal()];
        if (i == 1) {
            return iMin;
        }
        if (i != 2) {
            return i != 3 ? Math.min(iMin, -1) : Math.min(iMin, 1);
        }
        return Math.min(iMin, 3);
    }

    void d() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f1651b);
        }
        Fragment fragment = this.f1651b;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.f1651b.mState = 1;
            return;
        }
        this.f1650a.h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.f1651b;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        k kVar = this.f1650a;
        Fragment fragment3 = this.f1651b;
        kVar.c(fragment3, fragment3.mSavedFragmentState, false);
    }

    void e(e eVar) {
        String resourceName;
        if (this.f1651b.mFromLayout) {
            return;
        }
        if (l.t0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f1651b);
        }
        ViewGroup viewGroup = null;
        Fragment fragment = this.f1651b;
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = fragment.mContainerId;
            if (i != 0) {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f1651b + " for a container view with no id");
                }
                viewGroup = (ViewGroup) eVar.b(i);
                if (viewGroup == null) {
                    Fragment fragment2 = this.f1651b;
                    if (!fragment2.mRestored) {
                        try {
                            resourceName = fragment2.getResources().getResourceName(this.f1651b.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f1651b.mContainerId) + " (" + resourceName + ") for fragment " + this.f1651b);
                    }
                }
            }
        }
        Fragment fragment3 = this.f1651b;
        fragment3.mContainer = viewGroup;
        fragment3.performCreateView(fragment3.performGetLayoutInflater(fragment3.mSavedFragmentState), viewGroup, this.f1651b.mSavedFragmentState);
        View view = this.f1651b.mView;
        if (view != null) {
            boolean z = false;
            view.setSaveFromParentEnabled(false);
            Fragment fragment4 = this.f1651b;
            fragment4.mView.setTag(a.l.b.f567a, fragment4);
            if (viewGroup != null) {
                viewGroup.addView(this.f1651b.mView);
            }
            Fragment fragment5 = this.f1651b;
            if (fragment5.mHidden) {
                fragment5.mView.setVisibility(8);
            }
            a.h.l.u.j0(this.f1651b.mView);
            Fragment fragment6 = this.f1651b;
            fragment6.onViewCreated(fragment6.mView, fragment6.mSavedFragmentState);
            k kVar = this.f1650a;
            Fragment fragment7 = this.f1651b;
            kVar.m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
            Fragment fragment8 = this.f1651b;
            if (fragment8.mView.getVisibility() == 0 && this.f1651b.mContainer != null) {
                z = true;
            }
            fragment8.mIsNewlyAdded = z;
        }
    }

    void f(i<?> iVar, n nVar) {
        if (l.t0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f1651b);
        }
        Fragment fragment = this.f1651b;
        boolean zIsChangingConfigurations = true;
        boolean z = fragment.mRemoving && !fragment.isInBackStack();
        if (!(z || nVar.j(this.f1651b))) {
            this.f1651b.mState = 0;
            return;
        }
        if (iVar instanceof a0) {
            zIsChangingConfigurations = nVar.h();
        } else if (iVar.e() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) iVar.e()).isChangingConfigurations();
        }
        if (z || zIsChangingConfigurations) {
            nVar.b(this.f1651b);
        }
        this.f1651b.performDestroy();
        this.f1650a.d(this.f1651b, false);
    }

    void g(n nVar) {
        if (l.t0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f1651b);
        }
        this.f1651b.performDetach();
        boolean z = false;
        this.f1650a.e(this.f1651b, false);
        Fragment fragment = this.f1651b;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z = true;
        }
        if (z || nVar.j(this.f1651b)) {
            if (l.t0(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f1651b);
            }
            this.f1651b.initState();
        }
    }

    void h() {
        Fragment fragment = this.f1651b;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (l.t0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f1651b);
            }
            Fragment fragment2 = this.f1651b;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f1651b.mSavedFragmentState);
            View view = this.f1651b.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f1651b;
                fragment3.mView.setTag(a.l.b.f567a, fragment3);
                Fragment fragment4 = this.f1651b;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                Fragment fragment5 = this.f1651b;
                fragment5.onViewCreated(fragment5.mView, fragment5.mSavedFragmentState);
                k kVar = this.f1650a;
                Fragment fragment6 = this.f1651b;
                kVar.m(fragment6, fragment6.mView, fragment6.mSavedFragmentState, false);
            }
        }
    }

    Fragment i() {
        return this.f1651b;
    }

    void j() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f1651b);
        }
        this.f1651b.performPause();
        this.f1650a.f(this.f1651b, false);
    }

    void k(ClassLoader classLoader) {
        Bundle bundle = this.f1651b.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f1651b;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f1651b;
        fragment2.mTargetWho = fragment2.mSavedFragmentState.getString("android:target_state");
        Fragment fragment3 = this.f1651b;
        if (fragment3.mTargetWho != null) {
            fragment3.mTargetRequestCode = fragment3.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment4 = this.f1651b;
        Boolean bool = fragment4.mSavedUserVisibleHint;
        if (bool != null) {
            fragment4.mUserVisibleHint = bool.booleanValue();
            this.f1651b.mSavedUserVisibleHint = null;
        } else {
            fragment4.mUserVisibleHint = fragment4.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment5 = this.f1651b;
        if (fragment5.mUserVisibleHint) {
            return;
        }
        fragment5.mDeferStart = true;
    }

    void l() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this.f1651b);
        }
        Fragment fragment = this.f1651b;
        if (fragment.mView != null) {
            fragment.restoreViewState(fragment.mSavedFragmentState);
        }
        this.f1651b.mSavedFragmentState = null;
    }

    void m() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f1651b);
        }
        this.f1651b.performResume();
        this.f1650a.i(this.f1651b, false);
        Fragment fragment = this.f1651b;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
    }

    Fragment.SavedState o() {
        Bundle bundleN;
        if (this.f1651b.mState <= -1 || (bundleN = n()) == null) {
            return null;
        }
        return new Fragment.SavedState(bundleN);
    }

    FragmentState p() {
        FragmentState fragmentState = new FragmentState(this.f1651b);
        Fragment fragment = this.f1651b;
        if (fragment.mState <= -1 || fragmentState.r != null) {
            fragmentState.r = fragment.mSavedFragmentState;
        } else {
            Bundle bundleN = n();
            fragmentState.r = bundleN;
            if (this.f1651b.mTargetWho != null) {
                if (bundleN == null) {
                    fragmentState.r = new Bundle();
                }
                fragmentState.r.putString("android:target_state", this.f1651b.mTargetWho);
                int i = this.f1651b.mTargetRequestCode;
                if (i != 0) {
                    fragmentState.r.putInt("android:target_req_state", i);
                }
            }
        }
        return fragmentState;
    }

    void q() {
        if (this.f1651b.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f1651b.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f1651b.mSavedViewState = sparseArray;
        }
    }

    void r(int i) {
        this.f1652c = i;
    }

    void s() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f1651b);
        }
        this.f1651b.performStart();
        this.f1650a.k(this.f1651b, false);
    }

    void t() {
        if (l.t0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f1651b);
        }
        this.f1651b.performStop();
        this.f1650a.l(this.f1651b, false);
    }

    p(k kVar, ClassLoader classLoader, h hVar, FragmentState fragmentState) {
        this.f1650a = kVar;
        Fragment fragmentInstantiate = hVar.instantiate(classLoader, fragmentState.f1594f);
        this.f1651b = fragmentInstantiate;
        Bundle bundle = fragmentState.o;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentInstantiate.setArguments(fragmentState.o);
        fragmentInstantiate.mWho = fragmentState.g;
        fragmentInstantiate.mFromLayout = fragmentState.h;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = fragmentState.i;
        fragmentInstantiate.mContainerId = fragmentState.j;
        fragmentInstantiate.mTag = fragmentState.k;
        fragmentInstantiate.mRetainInstance = fragmentState.l;
        fragmentInstantiate.mRemoving = fragmentState.m;
        fragmentInstantiate.mDetached = fragmentState.n;
        fragmentInstantiate.mHidden = fragmentState.p;
        fragmentInstantiate.mMaxState = androidx.lifecycle.g.b.values()[fragmentState.q];
        Bundle bundle2 = fragmentState.r;
        if (bundle2 != null) {
            fragmentInstantiate.mSavedFragmentState = bundle2;
        } else {
            fragmentInstantiate.mSavedFragmentState = new Bundle();
        }
        if (l.t0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentInstantiate);
        }
    }

    p(k kVar, Fragment fragment, FragmentState fragmentState) {
        this.f1650a = kVar;
        this.f1651b = fragment;
        fragment.mSavedViewState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = fragmentState.r;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }
}
